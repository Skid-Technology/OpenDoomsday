package com.doomsdayclient.bridge;

import com.doomsdayclient.DoomsDay;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.management.ManagementFactory;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import sun.misc.Unsafe;

/**
 * Pure-Java replacement for the legacy native bridge syscall dispatcher (opcodes 0-225). Eliminates
 * all JNI native methods while preserving JVM memory, reflection, socket, platform, and
 * class-loading operations in standard Java.
 */
public final class NativeBridgeDispatcher {

  private static final Unsafe UNSAFE = acquireUnsafe();

  private static final AtomicLong NEXT_MEMBER_ID = new AtomicLong(1L);
  private static final ConcurrentHashMap<Long, Field> FIELD_TABLE = new ConcurrentHashMap<>();
  private static final ConcurrentHashMap<Field, Long> FIELD_IDS = new ConcurrentHashMap<>();
  private static final ConcurrentHashMap<Long, Executable> EXEC_TABLE = new ConcurrentHashMap<>();
  private static final ConcurrentHashMap<Executable, Long> EXEC_IDS = new ConcurrentHashMap<>();

  private static final AtomicInteger NEXT_FD = new AtomicInteger(100);
  private static final ConcurrentHashMap<Integer, Object> SOCKET_TABLE = new ConcurrentHashMap<>();
  private static final ConcurrentHashMap<Integer, InputStream> FILE_TABLE =
      new ConcurrentHashMap<>();
  private static final ConcurrentHashMap<Class<?>, byte[]> REDEFINED_BYTES =
      new ConcurrentHashMap<>();

  private NativeBridgeDispatcher() {}

  private static Unsafe acquireUnsafe() {
    try {
      Field f = Unsafe.class.getDeclaredField("theUnsafe");
      f.setAccessible(true);
      return (Unsafe) f.get(null);
    } catch (ReflectiveOperationException e) {
      throw new ExceptionInInitializerError(e);
    }
  }

  public static Object dispatch(DoomsDay doomsDay, long opcode, Object[] args) {
    try {
      return switch ((int) opcode) {
        case 0,
            1,
            5,
            6,
            7,
            8,
            11,
            12,
            15,
            16,
            18,
            19,
            20,
            23,
            24,
            25,
            29,
            41,
            43,
            71,
            77,
            79,
            87,
            97,
            98,
            100,
            101,
            104,
            106,
            107,
            125,
            126,
            137,
            139,
            140,
            143,
            191,
            197,
            218,
            219 -> {
          setStatus(args, 0L);
          yield null;
        }
        case 13 -> null;
        case 14 -> readClassBytes(args);
        case 21 -> new Class<?>[0];
        case 40 -> writeNativeByte(args);
        case 68 -> allocateNativeMemory(args);
        case 69 -> freeNativeMemory(args);
        case 110 -> openReadOnlyFile(args);
        case 127 -> openSocket(args);
        case 128 -> closeSocket(args);
        case 129 -> socketSend(args);
        case 130 -> socketRecv(args);
        case 131 -> socketSetTimeout(args);
        case 132 -> null;
        case 133 -> listProcesses(args);
        case 134 -> processCommandLine(args);
        case 138 -> copyWholeByteArrayToNative(args);
        case 141 -> null;
        case 142 -> readOpenFile(args);
        case 144 -> currentPid(args);
        case 151 -> classSignature(args);
        case 152 -> declaredFieldIds(args);
        case 153 -> declaredMethodIds(args);
        case 155 -> fieldMetaBytes(args);
        case 156 -> methodMetaBytes(args);
        case 157 -> classStatus(args);
        case 158 -> currentProcessHandle(args);
        case 159 -> launchProcess(args);
        case 160 -> processorCount(args);
        case 161 -> hostName();
        case 162 -> getFieldId(args);
        case 163 -> getMethodId(args);
        case 164 -> setObjectField(args);
        case 165 -> getObjectField(args);
        case 166 -> setLongField(args);
        case 167 -> getLongField(args);
        case 168 -> setIntField(args);
        case 169 -> getIntField(args);
        case 170 -> setShortField(args);
        case 171 -> getShortField(args);
        case 172 -> setByteField(args);
        case 173 -> getByteField(args);
        case 174 -> setBooleanField(args);
        case 175 -> getBooleanField(args);
        case 176 -> setCharField(args);
        case 177 -> getCharField(args);
        case 178 -> setDoubleField(args);
        case 179 -> getDoubleField(args);
        case 180 -> setFloatField(args);
        case 181 -> getFloatField(args);
        case 182 -> invokeMethod(args);
        case 183 -> invokeConstructor(args);
        case 184 -> fieldModifiers(args);
        case 185 -> methodModifiers(args);
        case 186 -> allocateInstance(args);
        case 187 -> invokeSingleArgConstructor(args);
        case 192 -> copyBytesToNative(args);
        case 194 -> fillNativeMemory(args);
        case 198, 202, 210 -> listLoadedClasses(args);
        case 200 -> null;
        case 201 -> currentTicks(args);
        case 203 -> environmentOrProperties(args);
        case 204 -> mapPut(args);
        case 205 -> mapRemove(args);
        case 206 -> mapGet(args);
        case 207 -> jvmStartTime(args);
        case 208 -> addShutdownHook(args);
        case 209 -> removeShutdownHook(args);
        case 211, 212 -> defineClassCompat(args);
        case 213 -> clearMatchingNativeStrings(args);
        case 216, 225 -> new long[] {0L, 0L};
        case 220 -> openFileOutputStream(args);
        case 221 -> findClass(args);
        case 222 -> Boolean.TRUE;
        default -> {
          setStatus(args, 0L);
          yield null;
        }
      };
    } catch (RuntimeException e) {
      throw e;
    } catch (Exception e) {
      throw new RuntimeException("Pure-Java bridge dispatch failed for opcode " + opcode, e);
    }
  }

  private static void setStatus(Object[] args, long value) {
    if (args != null && args.length > 0 && args[0] instanceof long[] status && status.length > 0) {
      status[0] = value;
    }
  }

  private static long longArg(Object[] args, int idx) {
    return ((long[]) args[idx])[0];
  }

  private static String cString(byte[] bytes) {
    if (bytes == null) return "";
    int len = bytes.length;
    while (len > 0 && bytes[len - 1] == 0) {
      len--;
    }
    return new String(bytes, 0, len, StandardCharsets.UTF_8);
  }

  private static byte[] readClassBytes(Object[] args) {
    if (args.length < 2 || !(args[1] instanceof Class<?> cls)) return null;
    byte[] cached = REDEFINED_BYTES.get(cls);
    if (cached != null) return cached.clone();
    String res = cls.getName().replace('.', '/') + ".class";
    ClassLoader cl = cls.getClassLoader();
    try (InputStream in =
        cl != null ? cl.getResourceAsStream(res) : ClassLoader.getSystemResourceAsStream(res)) {
      return in != null ? in.readAllBytes() : null;
    } catch (IOException e) {
      return null;
    }
  }

  private static Object writeNativeByte(Object[] args) {
    UNSAFE.putByte(longArg(args, 1), (byte) longArg(args, 2));
    return null;
  }

  private static Object allocateNativeMemory(Object[] args) {
    long size = Math.max(1L, longArg(args, 1));
    long addr = UNSAFE.allocateMemory(size);
    UNSAFE.setMemory(addr, size, (byte) 0);
    setStatus(args, addr);
    return null;
  }

  private static Object freeNativeMemory(Object[] args) {
    long addr = longArg(args, 1);
    if (addr != 0L) {
      UNSAFE.freeMemory(addr);
    }
    setStatus(args, 0L);
    return null;
  }

  private static Object copyWholeByteArrayToNative(Object[] args) {
    long dst = longArg(args, 1);
    byte[] src = (byte[]) args[2];
    UNSAFE.copyMemory(src, UNSAFE.arrayBaseOffset(byte[].class), null, dst, src.length);
    return null;
  }

  private static Object copyBytesToNative(Object[] args) {
    long dst = longArg(args, 1);
    byte[] src = (byte[]) args[2];
    int off = (int) longArg(args, 3);
    int len = (int) longArg(args, 4);
    if (off < 0 || len < 0 || off > src.length - len) {
      throw new ArrayIndexOutOfBoundsException();
    }
    UNSAFE.copyMemory(src, (long) UNSAFE.arrayBaseOffset(byte[].class) + off, null, dst, len);
    return null;
  }

  private static Object fillNativeMemory(Object[] args) {
    long dst = longArg(args, 1);
    byte val = (byte) longArg(args, 2);
    int len = (int) longArg(args, 3);
    UNSAFE.setMemory(dst, len, val);
    return null;
  }

  private static Object clearMatchingNativeStrings(Object[] args) {
    long base = longArg(args, 1);
    int len = (int) longArg(args, 2);
    int[] hashes = (int[]) args[3];
    int runLen = 0;
    int hash = 0;
    for (int i = 0; i < len; i++) {
      byte b = UNSAFE.getByte(base + i);
      if (b != 0) {
        hash = hash * 31 + b;
        runLen++;
      } else if (runLen != 0) {
        for (int h : hashes) {
          if (h == hash) {
            UNSAFE.setMemory(base + i - runLen, runLen, (byte) 0);
          }
        }
        runLen = 0;
        hash = 0;
      }
    }
    return null;
  }

  private static Object openReadOnlyFile(Object[] args) {
    String path = cString((byte[]) args[1]);
    try {
      FileInputStream fis = new FileInputStream(path);
      int fd = NEXT_FD.getAndIncrement();
      FILE_TABLE.put(fd, fis);
      setStatus(args, fd);
    } catch (IOException e) {
      setStatus(args, -1L);
    }
    return null;
  }

  private static Object readOpenFile(Object[] args) {
    int fd = (int) longArg(args, 1);
    byte[] buf = (byte[]) args[2];
    int off = (int) longArg(args, 3);
    int len = (int) longArg(args, 4);
    InputStream in = FILE_TABLE.get(fd);
    if (in == null) {
      setStatus(args, 0L);
      return null;
    }
    try {
      int n = in.read(buf, off, len);
      if (n <= 0) {
        FILE_TABLE.remove(fd);
        in.close();
        setStatus(args, 0L);
      } else {
        setStatus(args, n);
      }
    } catch (IOException e) {
      setStatus(args, 0L);
    }
    return null;
  }

  private static Object openSocket(Object[] args) {
    byte[] addrBytes = (byte[]) args[1];
    int port = (int) longArg(args, 2);
    int type = (int) longArg(args, 3);
    int timeoutMs = (int) longArg(args, 4);
    int[] errOut = args.length > 5 && args[5] instanceof int[] a ? a : null;
    try {
      InetAddress addr =
          addrBytes != null && (addrBytes.length == 4 || addrBytes.length == 16)
              ? InetAddress.getByAddress(addrBytes)
              : InetAddress.getByName(cString(addrBytes));
      int fd = NEXT_FD.getAndIncrement();
      if (type == 2) {
        DatagramSocket ds = new DatagramSocket();
        ds.connect(new InetSocketAddress(addr, port));
        if (timeoutMs > 0) ds.setSoTimeout(timeoutMs);
        SOCKET_TABLE.put(fd, ds);
      } else {
        Socket s = new Socket();
        s.connect(new InetSocketAddress(addr, port), timeoutMs > 0 ? timeoutMs : 5000);
        SOCKET_TABLE.put(fd, s);
      }
      setStatus(args, fd);
    } catch (IOException e) {
      if (errOut != null && errOut.length > 0) errOut[0] = -1;
      setStatus(args, -1L);
    }
    return null;
  }

  private static Object closeSocket(Object[] args) {
    int fd = (int) longArg(args, 1);
    Object sock = SOCKET_TABLE.remove(fd);
    try {
      if (sock instanceof Socket s) s.close();
      else if (sock instanceof DatagramSocket ds) ds.close();
      setStatus(args, 0L);
    } catch (IOException e) {
      setStatus(args, -1L);
    }
    return null;
  }

  private static Object socketSend(Object[] args) {
    int fd = (int) longArg(args, 1);
    byte[] buf = (byte[]) args[2];
    int off = (int) longArg(args, 3);
    int len = (int) longArg(args, 4);
    int[] errOut = args.length > 6 && args[6] instanceof int[] a ? a : null;
    Object sock = SOCKET_TABLE.get(fd);
    try {
      if (sock instanceof Socket s) {
        s.getOutputStream().write(buf, off, len);
        s.getOutputStream().flush();
        setStatus(args, len);
      } else if (sock instanceof DatagramSocket ds) {
        ds.send(new DatagramPacket(buf, off, len));
        setStatus(args, len);
      } else {
        if (errOut != null && errOut.length > 0) errOut[0] = -1;
        setStatus(args, -1L);
      }
    } catch (IOException e) {
      if (errOut != null && errOut.length > 0) errOut[0] = -1;
      setStatus(args, -1L);
    }
    return null;
  }

  private static Object socketRecv(Object[] args) {
    int fd = (int) longArg(args, 1);
    byte[] buf = (byte[]) args[2];
    int off = (int) longArg(args, 3);
    int len = (int) longArg(args, 4);
    int[] errOut = args.length > 6 && args[6] instanceof int[] a ? a : null;
    Object sock = SOCKET_TABLE.get(fd);
    try {
      if (sock instanceof Socket s) {
        int n = s.getInputStream().read(buf, off, len);
        setStatus(args, Math.max(0, n));
      } else if (sock instanceof DatagramSocket ds) {
        DatagramPacket pkt = new DatagramPacket(buf, off, len);
        ds.receive(pkt);
        setStatus(args, pkt.getLength());
      } else {
        if (errOut != null && errOut.length > 0) errOut[0] = -1;
        setStatus(args, -1L);
      }
    } catch (IOException e) {
      if (errOut != null && errOut.length > 0) errOut[0] = -1;
      setStatus(args, -1L);
    }
    return null;
  }

  private static Object socketSetTimeout(Object[] args) {
    int fd = (int) longArg(args, 1);
    int ms = (int) longArg(args, 2);
    Object sock = SOCKET_TABLE.get(fd);
    try {
      if (sock instanceof Socket s) s.setSoTimeout(ms);
      else if (sock instanceof DatagramSocket ds) ds.setSoTimeout(ms);
      setStatus(args, 0L);
    } catch (IOException e) {
      setStatus(args, -1L);
    }
    return null;
  }

  @SuppressWarnings("unchecked")
  private static Object listProcesses(Object[] args) {
    if (args.length > 1 && args[1] instanceof List list) {
      ProcessHandle.allProcesses().forEach(ph -> list.add((int) ph.pid()));
      setStatus(args, list.size());
    } else {
      setStatus(args, 0L);
    }
    return null;
  }

  private static Object processCommandLine(Object[] args) {
    long pid = longArg(args, 1);
    return ProcessHandle.of(pid)
        .flatMap(ph -> ph.info().commandLine())
        .map(String::toCharArray)
        .orElse(new char[0]);
  }

  private static Object currentPid(Object[] args) {
    setStatus(args, ProcessHandle.current().pid());
    return null;
  }

  private static Object currentProcessHandle(Object[] args) {
    setStatus(args, ProcessHandle.current().pid());
    return null;
  }

  private static Object classSignature(Object[] args) {
    if (args.length < 2 || !(args[1] instanceof Class<?> cls)) return null;
    String desc = cls.descriptorString();
    return desc.getBytes(StandardCharsets.UTF_8);
  }

  private static long registerField(Field f) {
    return FIELD_IDS.computeIfAbsent(
        f,
        k -> {
          long id = NEXT_MEMBER_ID.getAndIncrement();
          FIELD_TABLE.put(id, k);
          return id;
        });
  }

  private static long registerExecutable(Executable ex) {
    return EXEC_IDS.computeIfAbsent(
        ex,
        k -> {
          long id = NEXT_MEMBER_ID.getAndIncrement();
          EXEC_TABLE.put(id, k);
          return id;
        });
  }

  private static Object declaredFieldIds(Object[] args) {
    if (args.length < 2 || !(args[1] instanceof Class<?> cls)) return new long[0];
    Field[] fields = cls.getDeclaredFields();
    long[] ids = new long[fields.length];
    for (int i = 0; i < fields.length; i++) {
      ids[i] = registerField(fields[i]);
    }
    return ids;
  }

  private static Object declaredMethodIds(Object[] args) {
    if (args.length < 2 || !(args[1] instanceof Class<?> cls)) return new long[0];
    Constructor<?>[] ctors = cls.getDeclaredConstructors();
    Method[] methods = cls.getDeclaredMethods();
    long[] ids = new long[ctors.length + methods.length];
    int k = 0;
    for (Constructor<?> c : ctors) ids[k++] = registerExecutable(c);
    for (Method m : methods) ids[k++] = registerExecutable(m);
    return ids;
  }

  private static Object fieldMetaBytes(Object[] args) {
    long id = longArg(args, 2);
    Field f = FIELD_TABLE.get(id);
    if (f == null) return null;
    return new byte[][] {
      f.getName().getBytes(StandardCharsets.UTF_8),
      f.getType().descriptorString().getBytes(StandardCharsets.UTF_8)
    };
  }

  private static String methodDescriptor(Executable ex) {
    StringBuilder sb = new StringBuilder("(");
    for (Class<?> p : ex.getParameterTypes()) {
      sb.append(p.descriptorString());
    }
    sb.append(')');
    if (ex instanceof Method m) {
      sb.append(m.getReturnType().descriptorString());
    } else {
      sb.append('V');
    }
    return sb.toString();
  }

  private static Object methodMetaBytes(Object[] args) {
    long id = longArg(args, 1);
    Executable ex = EXEC_TABLE.get(id);
    if (ex == null) return null;
    String name = ex instanceof Constructor<?> ? "<init>" : ex.getName();
    return new byte[][] {
      name.getBytes(StandardCharsets.UTF_8), methodDescriptor(ex).getBytes(StandardCharsets.UTF_8)
    };
  }

  private static Object classStatus(Object[] args) {
    setStatus(args, 7L);
    return null;
  }

  private static Object launchProcess(Object[] args) throws IOException {
    Process p = Runtime.getRuntime().exec((String[]) args[1], (String[]) args[2], (File) args[3]);
    return new Object[] {p, p.getInputStream()};
  }

  private static Object processorCount(Object[] args) {
    setStatus(args, Runtime.getRuntime().availableProcessors());
    return null;
  }

  private static Object hostName() throws UnknownHostException {
    return InetAddress.getLocalHost().getHostName();
  }

  private static Object getFieldId(Object[] args) {
    Class<?> cls = args[1] instanceof Class<?> c ? c : args[1].getClass();
    String name = cString((byte[]) args[2]);
    String desc = cString((byte[]) args[3]);
    for (Class<?> cur = cls; cur != null; cur = cur.getSuperclass()) {
      for (Field f : cur.getDeclaredFields()) {
        if (f.getName().equals(name)
            && (desc.isEmpty() || f.getType().descriptorString().equals(desc))) {
          setStatus(args, registerField(f));
          return null;
        }
      }
    }
    setStatus(args, 0L);
    return null;
  }

  private static Object getMethodId(Object[] args) {
    Class<?> cls = args[1] instanceof Class<?> c ? c : args[1].getClass();
    String name = cString((byte[]) args[2]);
    String desc = cString((byte[]) args[3]);
    if ("<init>".equals(name)) {
      for (Constructor<?> c : cls.getDeclaredConstructors()) {
        if (desc.isEmpty() || methodDescriptor(c).equals(desc)) {
          setStatus(args, registerExecutable(c));
          return null;
        }
      }
      setStatus(args, 0L);
      return null;
    }
    Executable found = findMethodInHierarchy(cls, name, desc);
    setStatus(args, found != null ? registerExecutable(found) : 0L);
    return null;
  }

  private static Method findMethodInHierarchy(Class<?> cls, String name, String desc) {
    for (Class<?> cur = cls; cur != null; cur = cur.getSuperclass()) {
      for (Method m : cur.getDeclaredMethods()) {
        if (m.getName().equals(name) && (desc.isEmpty() || methodDescriptor(m).equals(desc))) {
          return m;
        }
      }
      for (Class<?> itf : cur.getInterfaces()) {
        Method m = findMethodInHierarchy(itf, name, desc);
        if (m != null) return m;
      }
    }
    return null;
  }

  private static Field resolveAccessibleField(Object[] args) {
    Field f = FIELD_TABLE.get(longArg(args, 2));
    if (f != null) {
      f.setAccessible(true);
    }
    return f;
  }

  private static Object fieldTarget(Object[] args, int staticSlot) {
    boolean isStatic = args.length > staticSlot && longArg(args, staticSlot) != 0L;
    return isStatic ? null : args[1];
  }

  private static Object setObjectField(Object[] args) throws IllegalAccessException {
    Field f = resolveAccessibleField(args);
    if (f != null) f.set(fieldTarget(args, 4), args[3]);
    return null;
  }

  private static Object getObjectField(Object[] args) throws IllegalAccessException {
    Field f = resolveAccessibleField(args);
    return f != null ? f.get(fieldTarget(args, 3)) : null;
  }

  private static Object setLongField(Object[] args) throws IllegalAccessException {
    Field f = resolveAccessibleField(args);
    if (f != null) f.setLong(fieldTarget(args, 4), longArg(args, 3));
    return null;
  }

  private static Object getLongField(Object[] args) throws IllegalAccessException {
    Field f = resolveAccessibleField(args);
    setStatus(args, f != null ? f.getLong(fieldTarget(args, 3)) : 0L);
    return null;
  }

  private static Object setIntField(Object[] args) throws IllegalAccessException {
    Field f = resolveAccessibleField(args);
    if (f != null) f.setInt(fieldTarget(args, 4), (int) longArg(args, 3));
    return null;
  }

  private static Object getIntField(Object[] args) throws IllegalAccessException {
    Field f = resolveAccessibleField(args);
    setStatus(args, f != null ? f.getInt(fieldTarget(args, 3)) : 0L);
    return null;
  }

  private static Object setShortField(Object[] args) throws IllegalAccessException {
    Field f = resolveAccessibleField(args);
    if (f != null) f.setShort(fieldTarget(args, 4), (short) longArg(args, 3));
    return null;
  }

  private static Object getShortField(Object[] args) throws IllegalAccessException {
    Field f = resolveAccessibleField(args);
    setStatus(args, f != null ? f.getShort(fieldTarget(args, 3)) : 0L);
    return null;
  }

  private static Object setByteField(Object[] args) throws IllegalAccessException {
    Field f = resolveAccessibleField(args);
    if (f != null) f.setByte(fieldTarget(args, 4), (byte) longArg(args, 3));
    return null;
  }

  private static Object getByteField(Object[] args) throws IllegalAccessException {
    Field f = resolveAccessibleField(args);
    setStatus(args, f != null ? f.getByte(fieldTarget(args, 3)) : 0L);
    return null;
  }

  private static Object setBooleanField(Object[] args) throws IllegalAccessException {
    Field f = resolveAccessibleField(args);
    if (f != null) f.setBoolean(fieldTarget(args, 4), longArg(args, 3) != 0L);
    return null;
  }

  private static Object getBooleanField(Object[] args) throws IllegalAccessException {
    Field f = resolveAccessibleField(args);
    setStatus(args, f != null && f.getBoolean(fieldTarget(args, 3)) ? 1L : 0L);
    return null;
  }

  private static Object setCharField(Object[] args) throws IllegalAccessException {
    Field f = resolveAccessibleField(args);
    if (f != null) f.setChar(fieldTarget(args, 4), (char) longArg(args, 3));
    return null;
  }

  private static Object getCharField(Object[] args) throws IllegalAccessException {
    Field f = resolveAccessibleField(args);
    setStatus(args, f != null ? f.getChar(fieldTarget(args, 3)) : 0L);
    return null;
  }

  private static Object setDoubleField(Object[] args) throws IllegalAccessException {
    Field f = resolveAccessibleField(args);
    if (f != null) f.setDouble(fieldTarget(args, 4), ((double[]) args[3])[0]);
    return null;
  }

  private static Object getDoubleField(Object[] args) throws IllegalAccessException {
    Field f = resolveAccessibleField(args);
    ((double[]) args[4])[0] = f != null ? f.getDouble(fieldTarget(args, 3)) : 0.0;
    return null;
  }

  private static Object setFloatField(Object[] args) throws IllegalAccessException {
    Field f = resolveAccessibleField(args);
    if (f != null) f.setFloat(fieldTarget(args, 4), ((float[]) args[3])[0]);
    return null;
  }

  private static Object getFloatField(Object[] args) throws IllegalAccessException {
    Field f = resolveAccessibleField(args);
    ((float[]) args[4])[0] = f != null ? f.getFloat(fieldTarget(args, 3)) : 0.0f;
    return null;
  }

  private static Object unwrapTypedArg(Object raw, byte sort) {
    return switch (sort) {
      case 1 -> ((boolean[]) raw)[0];
      case 2 -> ((char[]) raw)[0];
      case 3 -> ((byte[]) raw)[0];
      case 4 -> ((short[]) raw)[0];
      case 5 -> ((int[]) raw)[0];
      case 6 -> ((float[]) raw)[0];
      case 7 -> ((long[]) raw)[0];
      case 8 -> ((double[]) raw)[0];
      default -> raw;
    };
  }

  private static Object invokeMethod(Object[] args) throws Exception {
    Executable ex = EXEC_TABLE.get(longArg(args, 2));
    if (!(ex instanceof Method m)) return null;
    m.setAccessible(true);
    boolean isStatic = longArg(args, 3) != 0L;
    byte[] types = (byte[]) args[4];
    int argc = types[0] & 0xFF;
    Object[] callArgs = new Object[argc];
    for (int i = 0; i < argc; i++) {
      callArgs[i] = unwrapTypedArg(args[5 + i], types[2 + i]);
    }
    Object result = m.invoke(isStatic ? null : args[1], callArgs);
    return switch (types[1]) {
      case 1 -> new boolean[] {(Boolean) result};
      case 2 -> new char[] {(Character) result};
      case 3 -> new byte[] {(Byte) result};
      case 4 -> new short[] {(Short) result};
      case 5 -> new int[] {(Integer) result};
      case 6 -> new float[] {(Float) result};
      case 7 -> new long[] {(Long) result};
      case 8 -> new double[] {(Double) result};
      default -> result;
    };
  }

  private static Object invokeConstructor(Object[] args) throws Exception {
    Executable ex = EXEC_TABLE.get(longArg(args, 2));
    if (!(ex instanceof Constructor<?> c)) return null;
    c.setAccessible(true);
    byte[] types = (byte[]) args[3];
    int argc = types[0] & 0xFF;
    Object[] callArgs = new Object[argc];
    for (int i = 0; i < argc; i++) {
      callArgs[i] = unwrapTypedArg(args[4 + i], types[1 + i]);
    }
    return c.newInstance(callArgs);
  }

  private static Object fieldModifiers(Object[] args) {
    Field f = FIELD_TABLE.get(longArg(args, 2));
    setStatus(args, f != null ? f.getModifiers() : 0L);
    return null;
  }

  private static Object methodModifiers(Object[] args) {
    Executable ex = EXEC_TABLE.get(longArg(args, 1));
    setStatus(args, ex != null ? ex.getModifiers() : 0L);
    return null;
  }

  private static Object allocateInstance(Object[] args) throws Exception {
    Executable ex = EXEC_TABLE.get(longArg(args, 2));
    if (ex instanceof Constructor<?> c) {
      c.setAccessible(true);
      return c.newInstance();
    }
    if (args[1] instanceof Class<?> cls) {
      return UNSAFE.allocateInstance(cls);
    }
    return null;
  }

  private static Object invokeSingleArgConstructor(Object[] args) throws Exception {
    Executable ex = EXEC_TABLE.get(longArg(args, 2));
    if (ex instanceof Constructor<?> c) {
      c.setAccessible(true);
      return c.newInstance(args[3]);
    }
    return null;
  }

  private static Object listLoadedClasses(Object[] args) {
    if (args.length > 2 && args[2] instanceof Class<?>[] out) {
      setStatus(args, 0L);
      return out;
    }
    setStatus(args, 0L);
    return new Class<?>[0];
  }

  private static Object currentTicks(Object[] args) {
    setStatus(args, System.currentTimeMillis());
    return null;
  }

  private static Object environmentOrProperties(Object[] args) {
    Map<?, ?> map = longArg(args, 1) == 0L ? System.getenv() : System.getProperties();
    Object[] keys = new Object[map.size()];
    Object[] vals = new Object[map.size()];
    int i = 0;
    for (Map.Entry<?, ?> e : map.entrySet()) {
      keys[i] = e.getKey();
      vals[i] = e.getValue();
      i++;
    }
    return new Object[] {keys, vals};
  }

  @SuppressWarnings("unchecked")
  private static Object mapPut(Object[] args) {
    return ((Map<Object, Object>) args[1]).put(args[2], args[3]);
  }

  private static Object mapRemove(Object[] args) {
    return ((Map<?, ?>) args[1]).remove(args[2]);
  }

  private static Object mapGet(Object[] args) {
    return ((Map<?, ?>) args[1]).get(args[2]);
  }

  private static Object jvmStartTime(Object[] args) {
    setStatus(args, ManagementFactory.getRuntimeMXBean().getStartTime());
    return null;
  }

  private static Object addShutdownHook(Object[] args) {
    Runtime.getRuntime().addShutdownHook((Thread) args[1]);
    return null;
  }

  private static Object removeShutdownHook(Object[] args) {
    Runtime.getRuntime().removeShutdownHook((Thread) args[1]);
    return null;
  }

  private static Object defineClassCompat(Object[] args) {
    byte[] bytes =
        args.length >= 4 && args[3] instanceof byte[] b
            ? b
            : (args.length >= 3 && args[2] instanceof byte[] b ? b : null);
    if (bytes == null) return null;
    String binaryName = args.length >= 3 && args[2] instanceof String s ? s : null;
    ClassLoader parent =
        args[1] instanceof Class<?> c
            ? c.getClassLoader()
            : (args[1] instanceof ClassLoader cl
                ? cl
                : NativeBridgeDispatcher.class.getClassLoader());
    ClassLoader temp =
        new ClassLoader(parent) {
          Class<?> define() {
            return defineClass(binaryName, bytes, 0, bytes.length);
          }
        };
    try {
      Method m = temp.getClass().getDeclaredMethod("define");
      m.setAccessible(true);
      return m.invoke(temp);
    } catch (Exception e) {
      return null;
    }
  }

  private static Object openFileOutputStream(Object[] args) throws IOException {
    String path = (String) args[1];
    if (path == null) return null;
    File file = new File(path);
    File parent = file.getParentFile();
    if (parent == null) return null;
    parent.mkdirs();
    return new FileOutputStream(file);
  }

  private static Object findClass(Object[] args) {
    String raw = cString((byte[]) args[1]).replace('/', '.');
    ClassLoader loader =
        args.length > 2 && args[2] instanceof ClassLoader cl
            ? cl
            : NativeBridgeDispatcher.class.getClassLoader();
    try {
      return Class.forName(raw, false, loader);
    } catch (Throwable ignored) {
      try {
        return Class.forName(raw);
      } catch (Throwable ignored2) {
        return null;
      }
    }
  }
}
