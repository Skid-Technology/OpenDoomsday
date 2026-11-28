package com.doomsdayclient.jvm;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.exception.ClientNoSuchElementException;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.jvm.classfile.AnnotationAttributeWriter;
import com.doomsdayclient.jvm.classfile.ClassDumpWriter;
import com.doomsdayclient.jvm.classfile.ClassFileReconstructor;
import com.doomsdayclient.jvm.classfile.CodeAttributeWriter;
import com.doomsdayclient.jvm.classfile.CompiledMethodPatcher;
import com.doomsdayclient.jvm.classfile.ConstantPoolEntryRef;
import com.doomsdayclient.jvm.classfile.ConstantPoolPatcher;
import com.doomsdayclient.jvm.classfile.ConstantPoolReconstructor;
import com.doomsdayclient.jvm.classfile.ConstantPoolWriter;
import com.doomsdayclient.jvm.classfile.FieldAttributeWriter;
import com.doomsdayclient.jvm.classfile.InstanceKlassReader;
import com.doomsdayclient.jvm.classfile.JarEntryClassSource;
import com.doomsdayclient.jvm.classfile.MethodAttributeWriter;
import com.doomsdayclient.jvm.classfile.MethodBytecodeRewriter;
import com.doomsdayclient.jvm.meta.BasicHashtableEntryStruct;
import com.doomsdayclient.jvm.meta.BasicHashtableStruct;
import com.doomsdayclient.jvm.meta.ByteArrayStruct;
import com.doomsdayclient.jvm.meta.ClassLoaderDataStruct;
import com.doomsdayclient.jvm.meta.CompiledMethodBlobStruct;
import com.doomsdayclient.jvm.meta.ConstMethodStruct;
import com.doomsdayclient.jvm.meta.ConstantPoolCacheEntryStruct;
import com.doomsdayclient.jvm.meta.ConstantPoolCacheStruct;
import com.doomsdayclient.jvm.meta.ConstantPoolStruct;
import com.doomsdayclient.jvm.meta.DictionaryEntryStruct;
import com.doomsdayclient.jvm.meta.InstanceKlassFieldsStruct;
import com.doomsdayclient.jvm.meta.InstanceKlassStruct;
import com.doomsdayclient.jvm.meta.IntptrHashtableEntryStruct;
import com.doomsdayclient.jvm.meta.JvmFlagStruct;
import com.doomsdayclient.jvm.meta.KlassArrayStruct;
import com.doomsdayclient.jvm.meta.MethodArrayStruct;
import com.doomsdayclient.jvm.meta.MethodCountersStruct;
import com.doomsdayclient.jvm.meta.MethodStruct;
import com.doomsdayclient.jvm.meta.PerfDataEntryStruct;
import com.doomsdayclient.jvm.meta.ResolvedIndyEntryStruct;
import com.doomsdayclient.jvm.meta.ShortArrayStruct;
import com.doomsdayclient.jvm.meta.SymbolStruct;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lib.asm.ClassWriter;
import com.doomsdayclient.lib.asm.tree.ClassNode;
import com.doomsdayclient.lib.asm.tree.FrameNode;
import com.doomsdayclient.lib.asm.tree.InsnList;
import com.doomsdayclient.lib.asm.tree.InsnNode;
import com.doomsdayclient.lib.asm.tree.IntInsnNode;
import com.doomsdayclient.lib.asm.tree.JumpInsnNode;
import com.doomsdayclient.lib.asm.tree.LabelNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.platform.cleanup.SelfDestructCoordinator;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.CaseInsensitiveMap;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.collections.FastHashSet;
import com.doomsdayclient.util.math.MathHelper;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.util.Arrays;
import sun.misc.Unsafe;

public class HotSpotVmStructs {
  public static boolean enabled;
  public static boolean active;
  public static int index;
  private static long address;
  private static long handle;
  private static long timestamp;
  private static long startTime;
  private static long lastTime;
  private static long duration;
  private static long pointer;
  private static long windowHandle;
  private static long seed;
  private final CaseInsensitiveMap caseInsensitiveMap = new CaseInsensitiveMap();
  private CaseInsensitiveMap caseInsensitiveMap2 = new CaseInsensitiveMap();
  private NativeBridge nativeBridge;
  public long mask;
  public final SymbolStruct symbolStruct;
  public final InstanceKlassStruct instanceKlassStruct;
  public final InstanceKlassFieldsStruct instanceKlassFieldsStruct;
  public final MethodArrayStruct methodArrayStruct;
  public final ByteArrayStruct byteArrayStruct;
  public final ShortArrayStruct shortArrayStruct;
  public final MethodStruct methodStruct;
  public final ConstMethodStruct constMethodStruct;
  public final ConstantPoolStruct constantPoolStruct;
  public final ConstantPoolCacheStruct constantPoolCacheStruct;
  public final ConstantPoolCacheEntryStruct constantPoolCacheEntryStru;
  public final KlassArrayStruct klassArrayStruct;
  public final MethodCountersStruct methodCountersStruct;
  public final ClassLoaderDataStruct classLoaderDataStruct;
  public final PerfDataEntryStruct perfDataEntryStruct;
  public final JvmFlagStruct jvmFlagStruct;
  private BasicHashtableStruct basicHashtableStruct;
  private BasicHashtableEntryStruct basicHashtableEntryStruct;
  private IntptrHashtableEntryStruct intptrHashtableEntryStruct;
  private DictionaryEntryStruct dictionaryEntryStruct;
  public final ResolvedIndyEntryStruct resolvedIndyEntryStruct;
  public final CompiledMethodBlobStruct compiledMethodBlobStruct;
  public final int count;
  private long id;
  private boolean visible;
  private boolean initialized = true;
  private FastArrayList fastArrayList = new FastArrayList();
  private FastHashMap fastHashMap = new FastHashMap();
  private long offset;
  public static final Unsafe UNSAFE;
  private AnnotationAttributeWriter annotationAttributeWriter;
  private int size = -1;
  private int length = -1;
  private int capacity = -1;
  private int delay = -1;
  private long[] longs;
  private long[] longs2;
  private FastArrayList fastArrayList2 = new FastArrayList();
  private int ticks = 1;
  private int color = 2;
  private int width;
  private long baseAddress;
  private long endAddress;
  private int height;

  static {
    byte byteValue = 0;
    String text;
    int intValue;
    if ((text =
                ((ProtectedString)
                        WindowsEnvironmentKeys.getFastHashMap2()
                            .getObject(StringTable.STR_JAVA_VERSION))
                    .readString())
            != null
        && (intValue = text.indexOf(95)) > 0) {
      text = text.substring(intValue + 1);

      try {
        if (Integer.parseInt(text) < 120) {
          byteValue = 1;
        }
      } catch (Throwable exception) {
      }
    }

    active = ((byteValue != 0));
    index = 6;
    address = -6389095233895684845L;
    handle = -8398707407239580854L;
    timestamp = -7408089406113180676L;
    startTime = 4915149842662943293L;
    lastTime = 2571662536053322224L;
    duration = -3159966443763529992L;
    pointer = -153837774030804428L;
    windowHandle = 1562939296616373701L;
    seed = -5554779873925592235L;
    UNSAFE = getUnsafe();
  }

  private long readLong() {
    try {
      long longValue =
          this.getVmTypeRegistry(StringTable.STR_COMPRESSEDOOPS)
              .getLong(StringTable.STR_NARROW_OOP_BASE);
      return UNSAFE.getInt(longValue);
    } catch (Exception exception) {
      long longValue2 =
          this.getVmTypeRegistry(StringTable.STR_UNIVERSE).getLong(StringTable.STR_NARROW_OOP_BASE);
      return UNSAFE.getAddress(longValue2);
    }
  }

  private long getLong() {
    try {
      long longValue =
          this.getVmTypeRegistry(StringTable.STR_COMPRESSEDOOPS)
              .getLong(StringTable.STR_NARROW_OOP_SHIFT);
      return UNSAFE.getInt(longValue);
    } catch (Exception exception) {
      long longValue2 =
          this.getVmTypeRegistry(StringTable.STR_UNIVERSE)
              .getLong(StringTable.STR_NARROW_OOP_SHIFT);
      return UNSAFE.getInt(longValue2);
    }
  }

  public HotSpotVmStructs(NativeBridge nativeBridge2) {
    this.nativeBridge = nativeBridge2;
    HotSpotVmStructs hotSpotVmStructs = this;
    long total = this.readLong(StringTable.STR_GHOTSPOTVMSTRUCTS);
    long address2 = this.readLong(StringTable.STR_GHOTSPOTVMSTRUCTENTRYTYPENAMEOFFSE);
    long longValue = this.readLong(StringTable.STR_GHOTSPOTVMSTRUCTENTRYFIELDNAMEOFFS);
    long longValue2 = this.readLong(StringTable.STR_GHOTSPOTVMSTRUCTENTRYTYPESTRINGOFF);
    long longValue3 = this.readLong(StringTable.STR_GHOTSPOTVMSTRUCTENTRYISSTATICOFFSE);
    long longValue4 = this.readLong(StringTable.STR_GHOTSPOTVMSTRUCTENTRYOFFSETOFFSET);
    long longValue5 = this.readLong(StringTable.STR_GHOTSPOTVMSTRUCTENTRYADDRESSOFFSET);
    long longValue6 = this.readLong(StringTable.STR_GHOTSPOTVMSTRUCTENTRYARRAYSTRIDE);
    FastHashMap fastHashMap2 = new FastHashMap();

    ProtectedString text = hotSpotVmStructs.getProtectedString(total + address2);
    ProtectedString text2;
    while ((text2 = hotSpotVmStructs.getProtectedString(total + longValue)) != null) {
      ProtectedString text5 = hotSpotVmStructs.getProtectedString(total + longValue2);
      long sum4 = total + longValue3;
      int intValue8 = UNSAFE.getInt(sum4) != 0 ? 1 : 0;
      sum4 = total + (intValue8 != 0 ? longValue5 : longValue4);
      long longValue12 = UNSAFE.getLong(sum4);
      FastHashSet fastHashSet2;
      if ((fastHashSet2 = (FastHashSet) fastHashMap2.getObject(text)) == null) {
        fastHashMap2.createObject(text, fastHashSet2 = new FastHashSet());
      }

      fastHashSet2.supportsObject(new VmStructField(text2, text5, longValue12, ((intValue8 != 0))));
      total += longValue6;
      text = hotSpotVmStructs.getProtectedString(total + address2);
    }
    FastHashMap fastHashMap3 = fastHashMap2;
    HotSpotVmStructs hotSpotVmStructs2 = this;
    long total2 = this.readLong(StringTable.STR_GHOTSPOTVMTYPES);
    long longValue7 = this.readLong(StringTable.STR_GHOTSPOTVMTYPEENTRYTYPENAMEOFFSET);
    long address3 = this.readLong(StringTable.STR_GHOTSPOTVMTYPEENTRYSUPERCLASSNAMEO);
    long address4 = this.readLong(StringTable.STR_GHOTSPOTVMTYPEENTRYISOOPTYPEOFFSET);
    long longValue8 = this.readLong(StringTable.STR_GHOTSPOTVMTYPEENTRYISINTEGERTYPEOF);
    long longValue9 = this.readLong(StringTable.STR_GHOTSPOTVMTYPEENTRYISUNSIGNEDOFFSE);
    long longValue10 = this.readLong(StringTable.STR_GHOTSPOTVMTYPEENTRYSIZEOFFSET);

    for (long index2 = this.readLong(StringTable.STR_GHOTSPOTVMTYPEENTRYARRAYSTRIDE);
        (text = hotSpotVmStructs2.getProtectedString(total2 + longValue7)) != null;
        total2 += index2) {
      text2 = hotSpotVmStructs2.getProtectedString(total2 + address3);
      long sum = total2 + address4;
      int intValue = UNSAFE.getInt(sum) != 0 ? 1 : 0;
      sum = total2 + longValue8;
      int intValue2 = UNSAFE.getInt(sum) != 0 ? 1 : 0;
      sum = total2 + longValue9;
      int intValue3 = UNSAFE.getInt(sum) != 0 ? 1 : 0;
      sum = total2 + longValue10;
      int intValue4 = UNSAFE.getInt(sum);
      FastHashSet fastHashSet = (FastHashSet) fastHashMap3.getObject(text);
      hotSpotVmStructs2.caseInsensitiveMap.createObject(
          text,
          new VmTypeRegistry(
              text,
              text2,
              intValue4,
              ((intValue != 0)),
              ((intValue2 != 0)),
              ((intValue3 != 0)),
              fastHashSet));
    }

    HotSpotVmStructs hotSpotVmStructs3 = this;
    total = this.readLong(StringTable.STR_GHOTSPOTVMINTCONSTANTS);
    address2 = this.readLong(StringTable.STR_GHOTSPOTVMINTCONSTANTENTRYNAMEOFFS);
    longValue = this.readLong(StringTable.STR_GHOTSPOTVMINTCONSTANTENTRYVALUEOFF);

    ProtectedString text3;
    for (long index3 = this.readLong(StringTable.STR_GHOTSPOTVMINTCONSTANTENTRYARRAYSTR);
        (text3 = hotSpotVmStructs3.getProtectedString(total + address2)) != null;
        total += index3) {
      long sum2 = total + longValue;
      int intValue5 = UNSAFE.getInt(sum2);
      hotSpotVmStructs3.caseInsensitiveMap2.createObject(text3, intValue5);
    }

    HotSpotVmStructs hotSpotVmStructs4 = this;
    total = this.readLong(StringTable.STR_GHOTSPOTVMLONGCONSTANTS);
    address2 = this.readLong(StringTable.STR_GHOTSPOTVMLONGCONSTANTENTRYNAMEOFF);
    longValue = this.readLong(StringTable.STR_GHOTSPOTVMLONGCONSTANTENTRYVALUEOF);

    ProtectedString text4;
    for (long index4 = this.readLong(StringTable.STR_GHOTSPOTVMLONGCONSTANTENTRYARRAYST);
        (text4 = hotSpotVmStructs4.getProtectedString(total + address2)) != null;
        total += index4) {
      long sum3 = total + longValue;
      longValue8 = UNSAFE.getLong(sum3);
      hotSpotVmStructs4.caseInsensitiveMap2.createObject(text4, longValue8);
    }

    this.count = this.getVmTypeRegistry(StringTable.STR_OOP).index;
    long longValue11 =
        this.getVmTypeRegistry(StringTable.STR_JAVA_LANG_CLASS)
            .getLong(StringTable.STR_KLASS_OFFSET);
    this.mask = UNSAFE.getInt(longValue11);
    this.symbolStruct = new SymbolStruct(this);
    this.instanceKlassStruct = new InstanceKlassStruct(this);
    this.instanceKlassFieldsStruct = new InstanceKlassFieldsStruct(this);
    this.methodArrayStruct = new MethodArrayStruct(this);
    this.methodStruct = new MethodStruct(this);
    this.constMethodStruct = new ConstMethodStruct(this);
    this.constantPoolStruct = new ConstantPoolStruct(this);
    this.constantPoolCacheStruct = new ConstantPoolCacheStruct(this);
    this.constantPoolCacheEntryStru = new ConstantPoolCacheEntryStruct(this);
    this.byteArrayStruct = new ByteArrayStruct(this);
    this.shortArrayStruct = new ShortArrayStruct(this);
    this.klassArrayStruct = new KlassArrayStruct(this);
    this.methodCountersStruct = new MethodCountersStruct(this);
    this.classLoaderDataStruct = new ClassLoaderDataStruct(this);
    this.perfDataEntryStruct = new PerfDataEntryStruct(this);
    this.jvmFlagStruct = new JvmFlagStruct(this);
    this.resolvedIndyEntryStruct = ResolvedIndyEntryStruct.getResolvedIndyEntryS(this);
    BasicHashtableStruct basicHashtableStruct2 = null;
    BasicHashtableEntryStruct basicHashtableEntryStruct2 = null;
    IntptrHashtableEntryStruct intptrHashtableEntryStruct2 = null;
    DictionaryEntryStruct dictionaryEntryStruct2 = null;

    try {
      basicHashtableStruct2 = new BasicHashtableStruct(this);
      basicHashtableEntryStruct2 = new BasicHashtableEntryStruct(this);
      intptrHashtableEntryStruct2 = new IntptrHashtableEntryStruct(this);
      dictionaryEntryStruct2 = new DictionaryEntryStruct(this);
    } catch (Exception exception) {
    }

    this.basicHashtableStruct = basicHashtableStruct2;
    this.basicHashtableEntryStruct = basicHashtableEntryStruct2;
    this.intptrHashtableEntryStruct = intptrHashtableEntryStruct2;
    this.dictionaryEntryStruct = dictionaryEntryStruct2;
    CompiledMethodBlobStruct compiledMethodBlobStruct2 = null;

    try {
      compiledMethodBlobStruct2 = new CompiledMethodBlobStruct(this);
    } catch (Throwable exception2) {
      ClientLog.applyThrowable(exception2);
    }

    this.compiledMethodBlobStruct = compiledMethodBlobStruct2;
    HotSpotVmStructs hotSpotVmStructs5 = this;
    if (this.classLoaderDataStruct.size == 0) {
      JarEntryClassSource jarEntryClassSourc =
          this.getAnnotationAttribut().readJarEntryClassSourc();

      for (int size2 = 0; size2 < hotSpotVmStructs5.classLoaderDataStruct.count; size2 += 4) {
        if (hotSpotVmStructs5.matchesLong(jarEntryClassSourc.getAddress() + size2)) {
          longValue11 = jarEntryClassSourc.getAddress() + size2;
          address2 = UNSAFE.getAddress(longValue11);
          address4 = hotSpotVmStructs5.getAnnotationAttribut().getAddress();
          address3 = address2;
          HotSpotVmStructs hotSpotVmStructs6 = hotSpotVmStructs5;

          boolean foundKlass = false;
          while (hotSpotVmStructs6.matchesLong(
              address3 + hotSpotVmStructs6.instanceKlassStruct.capacity)) {
            if (address3 == address4) {
              foundKlass = true;
              break;
            }
            longValue11 = address3 + hotSpotVmStructs6.instanceKlassStruct.capacity;
            address3 = UNSAFE.getAddress(longValue11);
          }

          if (foundKlass) {
            hotSpotVmStructs5.classLoaderDataStruct.size = size2;
            break;
          }
        }
      }
    }

    HotSpotVmStructs hotSpotVmStructs7 = this;
    AnnotationAttributeWriter annotationAttributeWriter2 =
        new AnnotationAttributeWriter(MethodStruct.class, this);
    ProtectedString init = StringTable.STR_INIT;
    AnnotationAttributeWriter annotationAttributeWriter3 = annotationAttributeWriter2;
    CodeAttributeWriter codeAttributeWrite;
    int intValue6 =
        (codeAttributeWrite = annotationAttributeWriter2.readCodeAttributeWrite()).readInt();
    ConstantPoolReconstructor constantPoolRecons =
        annotationAttributeWriter3.readConstantPoolRecons();
    int count2 = 0;
    MethodAttributeWriter methodAttributeWriter = null;

    for (; count2 < intValue6; count2++) {
      MethodAttributeWriter methodAttributeWri;
      int intValue7 =
          (methodAttributeWri = codeAttributeWrite.readMethodAttributeWri(count2))
              .readInstanceKlassReade()
              .buildInt();
      if (init.checkString(constantPoolRecons.getString(intValue7))) {
        methodAttributeWriter = methodAttributeWri;
        break;
      }
    }

    MethodAttributeWriter methodAttributeWriter2 = methodAttributeWriter;
    address2 = methodAttributeWriter.computeLong();
    if ((longValue = methodAttributeWriter2.createLong()) != 0L) {
      for (int slot = 0; slot < hotSpotVmStructs7.count << 3; slot += hotSpotVmStructs7.count) {
        longValue11 = longValue + slot;
        if (UNSAFE.getAddress(longValue11) == address2) {
          hotSpotVmStructs7.methodStruct.slot = slot;
          return;
        }
      }
    }

    return;
  }

  public final ClassDumpWriter readClassDumpWriter(int intValue) {
    if (this.offset == 0L) {
      this.offset =
          this.getVmTypeRegistry(StringTable.STR_SYMBOL)
              .getVmStructField(StringTable.STR_VM_SYMBOLS_0)
              .address;
    }

    if (this.offset != 0L) {
      long sum = this.offset + intValue * this.count;
      return new ClassDumpWriter(UNSAFE.getAddress(sum), this);
    } else {
      return null;
    }
  }

  public final CompiledMethodPatcher readCompiledMethodPatc(ProtectedString text) {
    int jvmFlagStructLength = this.jvmFlagStruct.length;
    long handle2 = this.jvmFlagStruct.address;
    long address2 = UNSAFE.getAddress(handle2);
    handle2 = this.jvmFlagStruct.handle;
    int intValue = UNSAFE.getInt(handle2);

    for (int index2 = 0; index2 < intValue - 1; index2++) {
      long longValue;
      handle2 = (longValue = address2 + index2 * jvmFlagStructLength) + this.jvmFlagStruct.count;
      long address3 = UNSAFE.getAddress(handle2);
      if (this.readProtectedString(address3).matchesProtectedCharSeque(text)) {
        return new CompiledMethodPatcher(this, longValue);
      }
    }

    return null;
  }

  public final int readInt(long longValue) {
    return UNSAFE.getByte(longValue) & 0xFF;
  }

  public final void writeLong(long longValue, byte byteValue) {
    UNSAFE.putByte(longValue, byteValue);
  }

  public final int getInt(long longValue) {
    return UNSAFE.getShort(longValue) & 65535;
  }

  public final void writeLong(long longValue, short shortValue) {
    UNSAFE.putShort(longValue, shortValue);
  }

  public final void writeLong(long longValue, int intValue) {
    UNSAFE.putInt(longValue, intValue);
  }

  private void writeLong(long longValue) {
    UNSAFE.putLong(longValue, 0L);
  }

  private boolean matchesLong(long address) {
    byte[] bytes = new byte[this.count];
    return this.nativeBridge.supportsLong(
        this.nativeBridge.getLong(), address, bytes, bytes.length, null);
  }

  private void writeVmSymbolLookup(VmSymbolLookup vmSymbolLookup) {
    long[] longs3 = vmSymbolLookup.longs;
    long[] longs22 = vmSymbolLookup.longs2;
    int longIndex = 0;

    for (int index2 = vmSymbolLookup.getSize(); longIndex < index2; longIndex++) {
      UNSAFE.putAddress(longs3[longIndex], longs22[longIndex]);
    }
  }

  public final void writeLong(long longValue, long longValue2) {
    UNSAFE.putAddress(longValue, longValue2);
  }

  private ProtectedString readProtectedString(long longValue) {
    if (longValue == 0L) {
      return null;
    } else {
      char[] characters = new char[40];
      int characterIndex = 0;

      while (true) {
        long sum = longValue + characterIndex;
        byte character;
        if ((character = UNSAFE.getByte(sum)) == 0) {
          ProtectedString text = new ProtectedString(characters, 0, characterIndex);
          UnsafeMemory.setCharArray(characters);
          return text;
        }

        if (characterIndex >= characters.length) {
          char[] characters2 = characters;
          characters = WindowsEnvironmentKeys.createCharArray(characters, characterIndex << 1);
          UnsafeMemory.setCharArray(characters2);
        }

        characters[characterIndex++] = (char) character;
      }
    }
  }

  private ProtectedString getProtectedString(long longValue) {
    return this.readProtectedString(UNSAFE.getAddress(longValue));
  }

  private long readLong(ProtectedString text) {
    long id2;
    if (WindowsEnvironmentKeys.isSupported()) {
      char[] characters = new char[] {'j', 'v', 'm', '.', 'd', 'l', 'l', '\u0000'};
      id2 = this.nativeBridge.getLong(characters);
    } else if (WindowsEnvironmentKeys.isActive2()) {
      byte[] byteValues = new byte[] {108, 105, 98, 106, 118, 109, 46, 115, 111, 0};
      id2 = this.nativeBridge.getLong(byteValues);
    } else {
      byte[] byteValues2 = new byte[] {108, 105, 98, 106, 118, 109, 46, 100, 121, 108, 105, 98, 0};
      id2 = this.nativeBridge.getLong(byteValues2);
    }

    if (id2 == 0L) {
      throw new ClientRuntimeException(StringTable.STR_JVM_NOT_FOUND);
    } else {
      this.id = id2;
      byte[] bytes = text.computeByteArray();
      long longValue = this.nativeBridge.createLong(id2, bytes);
      UnsafeMemory.setByteArray(bytes);
      if (longValue == 0L) {
        throw new ClientNoSuchElementException(
            new ProtectedStringBuilder(StringTable.STR_NO_SUCH_SYMBOL)
                .appendProtectedCharSeque(text)
                .getProtectedString());
      } else {
        return UNSAFE.getLong(longValue);
      }
    }
  }

  public final VmTypeRegistry getVmTypeRegistry(ProtectedString text) {
    VmTypeRegistry vmTypeRegistry;
    return (vmTypeRegistry = (VmTypeRegistry) this.caseInsensitiveMap.getObject(text)) == null
        ? null
        : vmTypeRegistry;
  }

  public final Number getNumber(ProtectedString text) {
    Number number;
    if ((number = (Number) this.caseInsensitiveMap2.getObject(text)) == null) {
      throw new ClientNoSuchElementException(
          new ProtectedStringBuilder(StringTable.STR_NO_SUCH_CONSTANT)
              .appendProtectedCharSeque(text)
              .getProtectedString());
    } else {
      return number;
    }
  }

  private static Unsafe getUnsafe() {
    try {
      Field declaredField;
      (declaredField = Unsafe.class.getDeclaredField("theUnsafe")).setAccessible(true);
      return (Unsafe) declaredField.get(null);
    } catch (Exception exception) {
      throw new ClientRuntimeException(StringTable.STR_UNABLE_TO_GET_UNSAFE);
    }
  }

  public final ClassFileReconstructor getClassFileReconstru(Class type) {
    return new ClassFileReconstructor(type, this);
  }

  private AnnotationAttributeWriter getAnnotationAttribut() {
    if (this.annotationAttributeWriter == null) {
      this.annotationAttributeWriter = new AnnotationAttributeWriter(Object.class, this);
    }

    return this.annotationAttributeWriter;
  }

  public final long getLong(int intValue) {
    return UNSAFE.allocateMemory(intValue);
  }

  public final void writeLong(long longValue, long longValue2, long longValue3) {
    UNSAFE.copyMemory(longValue, longValue2, longValue3);
  }

  public final ClassDumpWriter getClassDumpWriter(ProtectedString text) {
    byte[] bytes = text.getByteArray(UnsafeMemory.charset);

    try {
      Class[] types = (Class[]) this.getObject();

      for (int typeIndex = 0; typeIndex < types.length; typeIndex++) {
        if (!types[typeIndex].isArray()) {
          ConstantPoolReconstructor constantPoolRecons =
              new AnnotationAttributeWriter(types[typeIndex], this).readConstantPoolRecons();

          for (int index2 = 0; index2 < constantPoolRecons.readInt(); index2++) {
            ClassDumpWriter classDumpWriter;
            if (constantPoolRecons.matchesInt(index2)
                && (classDumpWriter = constantPoolRecons.readClassDumpWriter(index2))
                    .readBoolean(bytes)) {
              return classDumpWriter;
            }
          }
        }
      }

      return null;
    } finally {
      UnsafeMemory.setByteArray(bytes);
    }
  }

  public final Object getObject(long longValue) {
    long longValue2 = this.readLong();
    long longValue3 = this.getLong();
    return this.nativeBridge.createObject(longValue, longValue3, longValue2);
  }

  private void writeMemory() {
    if (!this.visible) {
      for (int index2 = 0; index2 < 512; index2++) {
        long longValue = this.getLong(512);
        VmSymbolLookup vmSymbolLookup = new VmSymbolLookup();

        for (int index3 = 0; index3 < 64; index3++) {
          vmSymbolLookup.applyLong(longValue + (index3 << 3), longValue + (index3 << 3));
        }

        this.writeVmSymbolLookup(vmSymbolLookup);
        UNSAFE.setMemory(longValue, 512L, (byte) 0);
        UNSAFE.freeMemory(longValue);
      }

      this.visible = true;
    }
  }

  public final void applyObject(Object types, Object classFiles2) {
    Class[] types2 = (Class[]) types;
    byte[][] classFiles = (byte[][]) classFiles2;
    this.writeMemory();
    FastArrayList fastArrayList3 = new FastArrayList();
    FastHashSet fastHashSet = new FastHashSet();

    for (int typeIndex = 0; typeIndex < types2.length; typeIndex++) {
      new AnnotationAttributeWriter(types2[typeIndex], this).dispatch();
    }

    this.nativeBridge.sleep(1000L);

    for (int typeIndex2 = 0; typeIndex2 < types2.length; typeIndex2++) {
      byte[] bytes = classFiles[typeIndex2];
      Class type = types2[typeIndex2];
      FastHashSet fastHashSet2 = fastHashSet;
      FastArrayList fastArrayList4 = fastArrayList3;
      ClassReader classReader = new ClassReader(bytes);
      ClassNode classNode = new ClassNode();
      classReader.applyClassVisitor(classNode, 0);

      for (int list12Index = 0; list12Index < classNode.list12.size(); list12Index++) {
        if (((MethodNode) classNode.list12.get(list12Index)).string.equals("<clinit>")) {
          InsnList insnList = new InsnList();
          LabelNode labelNode = new LabelNode();
          insnList.setAbstractInsnNode(new IntInsnNode(16, 1));
          insnList.setAbstractInsnNode(new IntInsnNode(16, 1));
          insnList.setAbstractInsnNode(new JumpInsnNode(160, labelNode));
          insnList.setAbstractInsnNode(new InsnNode(177));
          insnList.setAbstractInsnNode(labelNode);
          insnList.setAbstractInsnNode(new FrameNode(3, 0, null, 0, null));
          ((MethodNode) classNode.list12.get(list12Index)).insnList.setInsnList(insnList);
          ((MethodNode) classNode.list12.get(list12Index)).capacity += 2;
          break;
        }
      }

      ClassWriter classWriter = new ClassWriter(classReader, 0);
      classNode.setClassWriter(classWriter);
      byte[] bytes2 = classWriter.getByteArray();
      UnsafeMemory.setByteArray(bytes);
      ConstantPoolEntryRef constantPoolEntryRef = new ConstantPoolEntryRef(type);
      this.fastHashMap.createObject(type, constantPoolEntryRef);
      AnnotationAttributeWriter annotationAttributeWriter2 =
          new AnnotationAttributeWriter(type, this);
      Class type2;
      if (UnsafeMemory.getInt() >= 17) {
        String text = annotationAttributeWriter2.readClassDumpWriter().toString();
        CompiledMethodPatcher compiledMethodPatc;
        if ((compiledMethodPatc =
                this.readCompiledMethodPatc(StringTable.STR_BYTECODEVERIFICATIONREMOTE))
            != null) {
          compiledMethodPatc.setBoolean(false);
        }

        NativeBridge nativeBridge2 = this.nativeBridge;
        String text2 = text.replace('/', '.');
        NativeBridge nativeBridge3 = nativeBridge2;
        Object[] request = new Object[5];
        long[] longValues = new long[] {212L};
        request[0] = longValues;
        request[1] = type;
        request[2] = text2;
        request[3] = bytes2;
        request[4] = null;
        type2 = (Class) nativeBridge3.doomsDay.getObject(request);
        if ((compiledMethodPatc =
                this.readCompiledMethodPatc(StringTable.STR_BYTECODEVERIFICATIONREMOTE))
            != null) {
          compiledMethodPatc.setBoolean(true);
        }
      } else {
        NativeBridge nativeBridge4 = this.nativeBridge;
        Object[] request2 = new Object[4];
        long[] longValues2 = new long[] {211L};
        request2[0] = longValues2;
        request2[1] = type;
        request2[2] = bytes2;
        request2[3] = null;
        type2 = (Class) nativeBridge4.doomsDay.getObject(request2);
      }

      AnnotationAttributeWriter annotationAttributeWriter3 =
          new AnnotationAttributeWriter(type2, this);
      Reflector.setClassRef(type);
      Reflector.setClassRef(type2);
      this.fastArrayList.matchesObject(type2);
      ConstantPoolReconstructor constantPoolReconstructor =
          annotationAttributeWriter2.readConstantPoolRecons();
      ConstantPoolReconstructor constantPoolReconstructor2;
      (constantPoolReconstructor2 = annotationAttributeWriter3.readConstantPoolRecons().append())
          .applyLong(constantPoolReconstructor.getLong());
      ConstantPoolWriter constantPoolWriter = constantPoolReconstructor.readConstantPoolWriter();
      ConstantPoolWriter constantPoolWriter2 = constantPoolReconstructor2.readConstantPoolWriter();
      constantPoolEntryRef.constantPoolReconstructor = constantPoolReconstructor;
      constantPoolEntryRef.constantPoolWriter = constantPoolWriter;
      constantPoolEntryRef.constantPoolReconstructor2 = constantPoolReconstructor2;
      constantPoolEntryRef.constantPoolWriter2 = constantPoolWriter2;
      VmSymbolLookup vmSymbolLookup = new VmSymbolLookup();
      CodeAttributeWriter codeAttributeWrite = annotationAttributeWriter2.readCodeAttributeWrite();
      FastHashMap fastHashMap2 = new FastHashMap();
      FastHashMap fastHashMap22 = new FastHashMap();
      constantPoolEntryRef.fastHashMap = fastHashMap2;
      constantPoolEntryRef.fastHashMap2 = fastHashMap22;
      ConstantPoolEntryRef constantPoolEntryRef2 = constantPoolEntryRef;
      AnnotationAttributeWriter annotationAttributeWriter4 = annotationAttributeWriter3;
      CodeAttributeWriter codeAttributeWrite2 = annotationAttributeWriter2.readCodeAttributeWrite();
      constantPoolEntryRef.fastHashMap3 = new FastHashMap();
      constantPoolEntryRef.fastHashMap4 = new FastHashMap();
      FastArrayList fastArrayList5 = new FastArrayList();

      for (int index2 = 0; index2 < codeAttributeWrite2.readInt(); index2++) {
        MethodAttributeWriter methodAttributeWri =
            codeAttributeWrite2.readMethodAttributeWri(index2);
        MethodAttributeWriter methodAttributeWri2 =
            annotationAttributeWriter4.getMethodAttributeWri(
                methodAttributeWri.getMethodMappingResol());
        constantPoolEntryRef2.fastHashMap3.createObject(
            methodAttributeWri2.getAddress(), methodAttributeWri2.createInt());
        constantPoolEntryRef2.fastHashMap4.createObject(
            methodAttributeWri2.getAddress(), methodAttributeWri2.getInt());
        methodAttributeWri2.setInt3(methodAttributeWri.createInt());
        methodAttributeWri2.readValue(methodAttributeWri.getInt());
        fastArrayList5.matchesObject(methodAttributeWri2);
      }

      CodeAttributeWriter codeAttributeWrite3 = annotationAttributeWriter4.readCodeAttributeWrite();

      for (int index3 = 0; index3 < fastArrayList5.getIndex(); index3++) {
        codeAttributeWrite3.applyInt(
            index3, (MethodAttributeWriter) fastArrayList5.getObject(index3));
      }

      CodeAttributeWriter codeAttributeWrite4 = annotationAttributeWriter3.readCodeAttributeWrite();
      if (this.resolvedIndyEntryStruct == null) {
        ConstantPoolWriter constantPoolWriter3 = constantPoolReconstructor.readConstantPoolWriter();
        ConstantPoolWriter constantPoolWriter4;
        (constantPoolWriter4 = constantPoolReconstructor2.readConstantPoolWriter())
            .readConstantPoolWriter();
        int intValue = constantPoolWriter3.buildInt();
        int intValue2 = constantPoolWriter4.buildInt();
        byte byteValue = 0;
        if (intValue >= 0) {
          int count2 = constantPoolWriter3.readInt() - intValue;
          constantPoolWriter4.readInt();

          for (int index4 = 0; index4 < count2; index4++) {
            long longValue = constantPoolWriter3.readLong(intValue + index4);
            long longValue2 = constantPoolWriter4.readLong(intValue2 + index4);
            int intValue3 = constantPoolWriter3.readInt(intValue + index4);
            int intValue4 = constantPoolWriter4.readInt(intValue2 + index4);
            if (longValue != longValue2 || intValue3 != intValue4) {
              byteValue = 1;
              constantPoolWriter4.applyInt(
                  intValue2 + index4, constantPoolWriter3.getMethodBytecodeRewr(intValue + index4));
            }
          }
        }

        if (byteValue != 0) {
          int count3 = intValue2;

          for (int index5 = codeAttributeWrite4.readInt() - 1; index5 >= 0; index5 += -1) {
            InstanceKlassReader instanceKlassReade;
            if ((instanceKlassReade =
                        codeAttributeWrite4.readMethodAttributeWri(index5).readInstanceKlassReade())
                    .getInt()
                != 0) {
              byte[] bytes3 = instanceKlassReade.readByteArray();
              int byteIndex = 0;

              while (byteIndex < bytes3.length) {
                int intValue5;
                if (BytecodeDisassembler.findInt(intValue5 = bytes3[byteIndex] & 255) == 186) {
                  intValue = ~InstanceKlassReader.createInt(bytes3, byteIndex + 1);
                  if (count3 != intValue) {
                    int sum = byteIndex + 1;
                    int byteValue2 = ~count3;
                    int byteIndex2 = sum;
                    bytes3[byteIndex2 + 3] = (byte) (byteValue2 >>> 24);
                    bytes3[byteIndex2 + 2] = (byte) (byteValue2 >>> 16);
                    bytes3[byteIndex2 + 1] = (byte) (byteValue2 >>> 8);
                    bytes3[byteIndex2] = (byte) byteValue2;
                  }

                  count3++;
                }

                int intValue6;
                if ((intValue6 = BytecodeDisassembler.getInt(intValue5)) <= 0) {
                  intValue6 = BytecodeDisassembler.computeInt(bytes3, byteIndex);
                }

                byteIndex += intValue6;
              }

              instanceKlassReade.setByteArray(bytes3);
            }
          }
        }
      }

      for (int index6 = 0; index6 < codeAttributeWrite.readInt(); index6++) {
        MethodAttributeWriter methodAttributeWri3;
        if (!(methodAttributeWri3 = codeAttributeWrite.readMethodAttributeWri(index6))
            .getString()
            .equals("<clinit>")) {
          fastArrayList4.matchesObject(methodAttributeWri3);
          MethodAttributeWriter methodAttributeWriter;
          (methodAttributeWriter =
                  annotationAttributeWriter3
                      .getMethodAttributeWri(methodAttributeWri3.getMethodMappingResol())
                      .appendConstantPoolRecons(constantPoolReconstructor2))
              .readInstanceKlassReade()
              .setConstantPoolRecons(constantPoolReconstructor2);
          if (methodAttributeWri3.readInstanceKlassReade().getInt()
              != methodAttributeWriter.readInstanceKlassReade().getInt()) {
            fastHashSet2.supportsObject(methodAttributeWriter.getAddress());
          }

          methodAttributeWriter.update();
          methodAttributeWriter.execute();
          codeAttributeWrite.applyVmSymbolLookup(vmSymbolLookup, index6, methodAttributeWriter);
          fastHashMap2.createObject(
              methodAttributeWri3.getAddress(), methodAttributeWriter.getAddress());
          fastHashMap22.createObject(
              methodAttributeWriter.getAddress(), methodAttributeWri3.getAddress());
        }
      }

      this.readValue(vmSymbolLookup, fastHashMap2, annotationAttributeWriter3);
      this.readValue(vmSymbolLookup, annotationAttributeWriter2, fastHashMap2);
      this.applyConstantPoolRecons(
          constantPoolReconstructor, constantPoolReconstructor2, fastHashMap2);
      this.applyConstantPoolRecons(constantPoolReconstructor, constantPoolReconstructor2);
      constantPoolReconstructor2.setAnnotationAttribut(
          constantPoolReconstructor.readAnnotationAttribut());
      if (constantPoolReconstructor.readFieldAttributeWrit() != null) {
        constantPoolReconstructor
            .readFieldAttributeWrit()
            .matchesFieldAttributeWrit(constantPoolReconstructor2.readFieldAttributeWrit());
      }

      FieldAttributeWriter fieldAttributeWrit = constantPoolReconstructor.getFieldAttributeWrit();
      FieldAttributeWriter fieldAttributeWrit2 = constantPoolReconstructor2.getFieldAttributeWrit();
      int intValue7 =
          fieldAttributeWrit != fieldAttributeWrit2
                  && !fieldAttributeWrit.matchesFieldAttributeWrit(fieldAttributeWrit2)
              ? 0
              : 1;
      Object[] objectArray = constantPoolReconstructor.getObjectArray();
      Object[] objectArray2 = constantPoolReconstructor2.getObjectArray();
      if (objectArray != null && objectArray2 != null) {
        int length2 = objectArray.length;
        length2 = objectArray2.length;
      }

      if (intValue7 != 0) {
        constantPoolEntryRef.address = constantPoolReconstructor2.readLong();
        constantPoolReconstructor2.setLong(constantPoolReconstructor.readLong());
      }

      annotationAttributeWriter2.setLong(constantPoolReconstructor2.getAddress());
      this.writeVmSymbolLookup(vmSymbolLookup);
      this.fastArrayList.containsObject(type2);
      this.fastArrayList2.update();
    }

    for (int typeIndex3 = 0; typeIndex3 < types2.length; typeIndex3++) {
      CodeAttributeWriter codeAttributeWrite5 =
          new AnnotationAttributeWriter(types2[typeIndex3], this).readCodeAttributeWrite();
      int count4 = 0;

      for (int index7 = codeAttributeWrite5.readInt(); count4 < index7; count4++) {
        MethodAttributeWriter methodAttributeWri4 =
            codeAttributeWrite5.readMethodAttributeWri(count4);
        if (index != 4 && index != 5 && index != 6
            || !fastHashSet.matchesObject(methodAttributeWri4.getAddress())) {
          methodAttributeWri4.tick();
        }
      }
    }

    this.nativeBridge.sleep(1000L);
    DoomsDay.buildLong();
    if (index == 0) {
      this.applyBoolean(true, true);
    } else if (index == 1) {
      this.readValue();
    } else if (index == 2) {
      this.getValue();
    } else if (index == 3) {
      this.readValue(fastArrayList3);
    } else if (index == 4) {
      this.readValue(fastArrayList3);
    } else if (index == 5) {
      this.getValue();
    } else if (index == 6) {
      this.readValue(fastArrayList3);
    }

    DoomsDay.buildLong();
  }

  private void applyBoolean(boolean flag, boolean flag2) {
    try {
      long id2 = this.id;
      long longValue;
      if ((longValue = this.createLong()) == address) {
        long sum = id2 + 2111888L;
        long sum2 = id2 + 2108560L;
        this.applyLong(sum, sum2, flag, flag2);
        return;
      }

      if (longValue == timestamp) {
        long sum3 = id2 + 2152784L;
        long sum4 = id2 + 2149696L;
        this.applyLong(sum3, sum4, flag, flag2);
        return;
      }

      if (longValue == windowHandle) {
        long sum5 = id2 + 2325728L;
        long sum6 = id2 + 2694800L;
        this.applyLong(sum5, sum6, flag, flag2);
        return;
      }

      if (longValue == seed) {
        long sum7 = id2 + 2320096L;
        long sum8 = id2 + 2688192L;
        this.applyLong(sum7, sum8, flag, flag2);
        return;
      }

      if (longValue == startTime) {
        long sum9 = id2 + 2110656L;
        long sum10 = id2 + 2107328L;
        this.applyLong(sum9, sum10, flag, flag2);
        return;
      }

      if (longValue == pointer) {
        long sum11 = id2 + 2110656L;
        long sum12 = id2 + 2107328L;
        this.applyLong(sum11, sum12, flag, flag2);
        return;
      }

      if (longValue == lastTime) {
        long sum13 = id2 + 2118176L;
        long sum14 = id2 + 2114944L;
        this.applyLong(sum13, sum14, flag, flag2);
        return;
      }

      if (longValue == handle) {
        long sum15 = id2 + 581872L;
        long sum16 = id2 + 582416L;
        this.applyLong(sum15, sum16, flag, flag2);
        return;
      }

      if (longValue == duration) {
        long sum17 = id2 + 461552L;
        long sum18 = id2 + 461296L;
        this.applyLong(sum17, sum18, flag, flag2);
        return;
      }
    } catch (Throwable exception) {
      exception.printStackTrace();
    }
  }

  private void applyLong(long longValue, long longValue2, boolean flag, boolean flag2) {
    if (flag) {
      this.nativeBridge.applyLong(longValue);
    }

    if (flag2) {
      this.nativeBridge.applyLong(longValue2);
    }
  }

  public final void execute() {
    Class[] types = new Class[this.fastHashMap.getInt()];
    int count2 = 0;

    for (CollectionPredicate collectionPredicate : this.fastHashMap) {
      types[count2++] = (Class) collectionPredicate.object;
    }

    this.applyClassRefArray(types);
  }

  public final void setClassRefArray(Class[] classRefArray) {
    this.applyClassRefArray(classRefArray);
  }

  private void readValue() {
    this.applyBoolean(true, false);
    Class[] types = (Class[]) this.getObject();
    int keyCode = this.methodStruct.keyCode;
    int button = this.methodStruct.button;
    if (keyCode != 0) {
      for (int typeIndex = 0; typeIndex < types.length; typeIndex++) {
        AnnotationAttributeWriter annotationAttributeWriter2;
        String text;
        if (!types[typeIndex].isArray()
            && ((text =
                        (annotationAttributeWriter2 =
                                new AnnotationAttributeWriter(types[typeIndex], this))
                            .readClassDumpWriter()
                            .toString())
                    .startsWith("org/apache")
                || text.startsWith("java")
                || text.startsWith("sun")
                || text.startsWith("it/unimi")
                || text.startsWith("com/google"))) {
          CodeAttributeWriter codeAttributeWrite =
              annotationAttributeWriter2.readCodeAttributeWrite();

          for (int index2 = 0; index2 < codeAttributeWrite.readInt(); index2++) {
            MethodAttributeWriter methodAttributeWri;
            long longValue;
            if ((methodAttributeWri = codeAttributeWrite.readMethodAttributeWri(index2))
                        .computeInt()
                    == 0
                && (longValue = methodAttributeWri.buildLong()) != 0L) {
              long sum = longValue + keyCode;
              if (UNSAFE.getByte(sum) == 1) {
                this.writeLong(longValue + keyCode, (byte) 0);
              }

              if (button != 0) {
                sum = longValue + button;
                if (UNSAFE.getLong(sum) != 0L) {
                  this.writeLong(longValue + button);
                }
              }
            }
          }
        }
      }
    }

    this.applyBoolean(false, true);
  }

  private void getValue() {
    this.applyBoolean(true, false);
    Class[] types = (Class[]) this.getObject();
    int keyCode = this.methodStruct.keyCode;
    int button = this.methodStruct.button;
    if (keyCode != 0) {
      for (int typeIndex = 0; typeIndex < types.length; typeIndex++) {
        AnnotationAttributeWriter annotationAttributeWriter2;
        String text;
        if (!types[typeIndex].isArray()
            && ((text =
                        (annotationAttributeWriter2 =
                                new AnnotationAttributeWriter(types[typeIndex], this))
                            .readClassDumpWriter()
                            .toString())
                    .startsWith("org/apache")
                || text.startsWith("java")
                || text.startsWith("sun")
                || text.startsWith("it/unimi")
                || text.startsWith("com/google")
                || text.startsWith("com/sun")
                || text.startsWith("com/mojang")
                || text.startsWith("jdk"))) {
          CodeAttributeWriter codeAttributeWrite =
              annotationAttributeWriter2.readCodeAttributeWrite();

          for (int index2 = 0; index2 < codeAttributeWrite.readInt(); index2++) {
            MethodAttributeWriter methodAttributeWri;
            long longValue;
            if ((methodAttributeWri = codeAttributeWrite.readMethodAttributeWri(index2))
                        .computeInt()
                    == 0
                && (longValue = methodAttributeWri.buildLong()) != 0L) {
              long sum = longValue + keyCode;
              if (UNSAFE.getByte(sum) == 1) {
                this.writeLong(longValue + keyCode, (byte) 0);
              }

              if (button != 0) {
                sum = longValue + button;
                if (UNSAFE.getLong(sum) != 0L) {
                  this.writeLong(longValue + button);
                }
              }
            }
          }
        }
      }
    }

    this.applyBoolean(false, true);
  }

  private void readValue(FastArrayList fastArrayList3) {
    FastHashSet fastHashSet = new FastHashSet();

    for (int index2 = 0; index2 < fastArrayList3.getIndex(); index2++) {
      fastHashSet.supportsObject(
          ((MethodAttributeWriter) fastArrayList3.getObject(index2)).getAddress());
    }

    this.applyBoolean(true, false);
    Class[] types = (Class[]) this.getObject();
    int keyCode = this.methodStruct.keyCode;
    int button = this.methodStruct.button;
    if (keyCode != 0) {
      for (int typeIndex = 0; typeIndex < types.length; typeIndex++) {
        AnnotationAttributeWriter annotationAttributeWriter2;
        String text;
        if (!types[typeIndex].isArray()
            && !(text =
                    (annotationAttributeWriter2 =
                            new AnnotationAttributeWriter(types[typeIndex], this))
                        .readClassDumpWriter()
                        .toString())
                .startsWith("io/netty")
            && !text.startsWith("org/lwjgl/glfw")) {
          CodeAttributeWriter codeAttributeWrite =
              annotationAttributeWriter2.readCodeAttributeWrite();

          for (int index3 = 0; index3 < codeAttributeWrite.readInt(); index3++) {
            MethodAttributeWriter methodAttributeWri =
                codeAttributeWrite.readMethodAttributeWri(index3);
            long longValue;
            if (!fastHashSet.matchesObject(methodAttributeWri.getAddress())
                && methodAttributeWri.computeInt() == 0
                && (longValue = methodAttributeWri.buildLong()) != 0L) {
              long sum = longValue + keyCode;
              if (UNSAFE.getByte(sum) == 1) {
                this.writeLong(longValue + keyCode, (byte) 0);
              }

              if (button != 0) {
                sum = longValue + button;
                if (UNSAFE.getLong(sum) != 0L) {
                  this.writeLong(longValue + button);
                }
              }
            }
          }
        }
      }
    }

    this.applyBoolean(false, true);
  }

  private void applyClassRefArray(Class[] types) {
    this.writeMemory();
    ClientLog.setProtectedCharSeque(StringTable.STR_SETNOTCOMPILABLE_UNREDEFINE);

    for (int typeIndex = 0; typeIndex < types.length; typeIndex++) {
      new AnnotationAttributeWriter(types[typeIndex], this).dispatch();
    }

    this.nativeBridge.sleep(1000L);
    ClientLog.setProtectedCharSeque(StringTable.STR_SETTED_UNREDEFINE);
    FastArrayList fastArrayList3 = new FastArrayList();

    for (int typeIndex2 = 0; typeIndex2 < types.length; typeIndex2++) {
      this.applyClassRef(types[typeIndex2], fastArrayList3);
    }

    ClientLog.setProtectedCharSeque(StringTable.STR_SETCOMPILABLE_UNREDEFINE);

    for (int typeIndex3 = 0; typeIndex3 < types.length; typeIndex3++) {
      new AnnotationAttributeWriter(types[typeIndex3], this).onUpdate();
    }

    ClientLog.setProtectedCharSeque(StringTable.STR_SETTED_UNREDEFINE);
    this.nativeBridge.sleep(300L);
    if (index == 0) {
      this.applyBoolean(true, true);
    } else if (index == 1) {
      this.readValue();
    } else if (index == 2) {
      this.getValue();
    } else if (index == 3) {
      this.readValue(fastArrayList3);
    } else if (index == 4) {
      this.readValue(fastArrayList3);
    } else if (index == 5) {
      this.readValue(fastArrayList3);
    } else if (index == 6) {
      fastArrayList3.matchesFastArrayList(HookProfiler.getFastArrayList());
      this.readValue(fastArrayList3);
    }

    this.nativeBridge.sleep(4000L);
  }

  private void readValue(
      VmSymbolLookup vmSymbolLookup,
      AnnotationAttributeWriter annotationAttributeWriter2,
      FastHashMap fastHashMap2) {
    if (annotationAttributeWriter2.readLong() != 0L) {
      long longValue = annotationAttributeWriter2.readLong();
      int count2 = (int) UNSAFE.getAddress(longValue);

      for (int index2 = 0; index2 < count2; index2++) {
        longValue = annotationAttributeWriter2.readLong() + this.count + this.count * index2;
        long address2;
        if ((address2 = UNSAFE.getAddress(longValue)) != 0L) {
          long address3 = UNSAFE.getAddress(address2);
          Long longValue2;
          if ((longValue2 = (Long) fastHashMap2.getObject(address3)) != null) {
            vmSymbolLookup.applyLong(address2, longValue2);
          }
        }
      }
    }
  }

  public final Object getObject(Object value) {
    if (this.longs == null) {
      long longValue =
          this.getVmTypeRegistry(StringTable.STR_CLASSLOADERDATAGRAPH)
              .getLong(StringTable.STR_HEAD2);
      this.longs =
          new long[] {
            longValue,
            this.classLoaderDataStruct.size,
            this.classLoaderDataStruct.count,
            this.instanceKlassStruct.delay,
            this.instanceKlassStruct.capacity,
            this.classLoaderDataStruct.index,
            this.instanceKlassStruct.enabled ? 1 : 0
          };
    }

    long[] longs3 = this.longs;
    NativeBridge nativeBridge2 = this.nativeBridge;
    Object[] request = new Object[4];
    long[] longValues = new long[] {202L};
    request[0] = longValues;
    request[1] = longs3;
    request[2] = new Class[65536];
    request[3] = value;
    Class[] types = (Class[]) nativeBridge2.doomsDay.getObject(request);
    int typeIndex = (int) longValues[0];
    types[typeIndex] = value.getClass();
    return Arrays.copyOf(types, ++typeIndex);
  }

  public final Object getObject() {
    if (this.longs2 == null) {
      long longValue =
          this.getVmTypeRegistry(StringTable.STR_CLASSLOADERDATAGRAPH)
              .getLong(StringTable.STR_HEAD2);
      this.longs2 =
          new long[] {
            longValue,
            this.classLoaderDataStruct.size,
            this.classLoaderDataStruct.count,
            this.instanceKlassStruct.delay,
            this.instanceKlassStruct.capacity,
            this.instanceKlassStruct.enabled ? 1 : 0
          };
    }

    long[] longs22 = this.longs2;
    return this.nativeBridge.getObject(longs22);
  }

  private void readValue(
      VmSymbolLookup vmSymbolLookup,
      FastHashMap fastHashMap2,
      AnnotationAttributeWriter annotationAttributeWriter2) {
    DoomsDay.buildLong();
    Class[] types = (Class[]) this.getObject();
    this.fastArrayList2.matchesObject(types);
    long longValue =
        annotationAttributeWriter2 == null ? 0L : annotationAttributeWriter2.getAddress();

    for (int typeIndex = 0; typeIndex < types.length && types[typeIndex] != null; typeIndex++) {
      AnnotationAttributeWriter annotationAttributeWriter3;
      ConstantPoolReconstructor constantPoolRecons;
      if (!types[typeIndex].isArray()
          && (annotationAttributeWriter3 = new AnnotationAttributeWriter(types[typeIndex], this))
                  .getAddress()
              != longValue
          && (constantPoolRecons = annotationAttributeWriter3.readConstantPoolRecons()) != null) {
        long total = annotationAttributeWriter3.getLong();
        int count2 = annotationAttributeWriter3.buildInt() + annotationAttributeWriter3.createInt();

        for (int index2 = 0; index2 < count2; index2++) {
          long address2 = UNSAFE.getAddress(total);
          Long longValue2;
          if ((longValue2 = (Long) fastHashMap2.getObject(address2)) != null) {
            vmSymbolLookup.applyLong(total, longValue2);
          }

          total += this.count;
        }

        ConstantPoolWriter constantPoolWriter;
        if ((constantPoolWriter = constantPoolRecons.readConstantPoolWriter()) != null) {
          for (int index3 = 0; index3 < constantPoolWriter.readInt(); index3++) {
            MethodBytecodeRewriter methodBytecodeRewr;
            long longValue3 =
                (methodBytecodeRewr = constantPoolWriter.getMethodBytecodeRewr(index3)).getLong();
            long longValue4 = methodBytecodeRewr.buildLong();
            Long longValue5;
            if ((longValue5 = (Long) fastHashMap2.getObject(longValue3)) != null) {
              vmSymbolLookup.applyLong(methodBytecodeRewr.computeLong(), longValue5);
            }

            Long longValue6;
            if ((longValue6 = (Long) fastHashMap2.getObject(longValue4)) != null) {
              vmSymbolLookup.applyLong(methodBytecodeRewr.getLong2(), longValue6);
            }
          }
        }
      }
    }
  }

  private void applyConstantPoolRecons(
      ConstantPoolReconstructor constantPoolReconstructor,
      ConstantPoolReconstructor constantPoolReconstructor2) {
    int count2 =
        MathHelper.createInt(
            constantPoolReconstructor.readInt(), constantPoolReconstructor2.readInt());

    for (int index2 = 0; index2 < count2; index2++) {
      if (constantPoolReconstructor.readLong(index2) != constantPoolReconstructor2.readLong(index2)
          && constantPoolReconstructor.checkInt(index2)) {
        constantPoolReconstructor2.applyInt(index2, constantPoolReconstructor.readLong(index2));
        constantPoolReconstructor2.readValue(index2, constantPoolReconstructor.readByte(index2));
      }
    }
  }

  private void applyConstantPoolRecons(
      ConstantPoolReconstructor constantPoolReconstructor,
      ConstantPoolReconstructor constantPoolReconstructor2,
      FastHashMap fastHashMap2) {
    ConstantPoolWriter constantPoolWriter = constantPoolReconstructor.readConstantPoolWriter();
    ConstantPoolWriter constantPoolWriter2 = constantPoolReconstructor2.readConstantPoolWriter();
    if (this.resolvedIndyEntryStruct != null) {
      int count2 = constantPoolWriter.getInt();

      for (int index2 = 0; index2 < count2; index2++) {
        ConstantPoolPatcher constantPoolPatche;
        int intValue =
            (constantPoolPatche = constantPoolWriter2.readConstantPoolPatche(index2)).getInt();
        ConstantPoolPatcher constantPoolPatche2 =
            constantPoolWriter.createConstantPoolPatche(intValue, constantPoolPatche.readInt());
        constantPoolPatche.readInt();
        constantPoolPatche2.readInt();
        if (constantPoolPatche2.readBoolean()) {
          constantPoolPatche.readBoolean();
        }

        constantPoolPatche.setConstantPoolPatche(constantPoolPatche2);
      }
    }

    for (int index3 = 0; index3 < constantPoolWriter2.readInt(); index3++) {
      MethodBytecodeRewriter methodBytecodeRewr;
      int intValue2 =
          (methodBytecodeRewr = constantPoolWriter2.getMethodBytecodeRewr(index3)).getInt();
      byte byteValue;
      if ((byteValue = constantPoolReconstructor2.readByte(intValue2)) != 18 && byteValue != 17) {
        MethodBytecodeRewriter methodBytecodeRewr2;
        if (index3 >= constantPoolWriter.readInt()) {
          methodBytecodeRewr2 = constantPoolWriter.findMethodBytecodeRewr(intValue2);
        } else if ((methodBytecodeRewr2 = constantPoolWriter.getMethodBytecodeRewr(index3)).getInt()
            != intValue2) {
          methodBytecodeRewr2 = constantPoolWriter.findMethodBytecodeRewr(intValue2);
        }

        if (methodBytecodeRewr2 != null) {
          if (methodBytecodeRewr2.isActive()) {
            constantPoolWriter2.applyInt(index3, methodBytecodeRewr2);
            Long longValue;
            if ((longValue = (Long) fastHashMap2.getObject(methodBytecodeRewr.getLong())) != null) {
              methodBytecodeRewr.applyLong(longValue);
            }

            Long longValue2;
            if ((longValue2 = (Long) fastHashMap2.getObject(methodBytecodeRewr.buildLong()))
                != null) {
              methodBytecodeRewr.onLong(longValue2);
            }
          } else if (byteValue == 9) {
            if (methodBytecodeRewr2.getLong() != 0L) {
              constantPoolWriter2.applyInt(index3, methodBytecodeRewr2);
            }
          } else if (methodBytecodeRewr2.getLong() == 0L) {
            methodBytecodeRewr2.buildLong();
          }
        }
      } else {
        MethodBytecodeRewriter methodBytecodeRewr3;
        if ((methodBytecodeRewr3 =
                constantPoolWriter.createMethodBytecodeRewr(
                    intValue2, methodBytecodeRewr.buildLong()))
            != null) {
          methodBytecodeRewr.buildLong();
          methodBytecodeRewr3.buildLong();
          if (methodBytecodeRewr3.isActive()) {
            methodBytecodeRewr.isActive();
          }

          methodBytecodeRewr.applyLong(methodBytecodeRewr3.getLong());
          methodBytecodeRewr.onLong(methodBytecodeRewr3.buildLong());
          methodBytecodeRewr.writeLong(methodBytecodeRewr3.createLong());
          methodBytecodeRewr.setLong(methodBytecodeRewr3.readLong());
        }
      }
    }
  }

  private void applyClassRef(Class type, FastArrayList fastArrayList3) {
    ConstantPoolEntryRef constantPoolEntryRef;
    if ((constantPoolEntryRef = (ConstantPoolEntryRef) this.fastHashMap.getObject(type)) != null) {
      AnnotationAttributeWriter annotationAttributeWriter2 =
          new AnnotationAttributeWriter(type, this);
      ConstantPoolReconstructor constantPoolReconstructor =
          constantPoolEntryRef.constantPoolReconstructor;
      ConstantPoolReconstructor constantPoolReconstructor2 =
          constantPoolEntryRef.constantPoolReconstructor2;
      this.fastArrayList.containsObject(constantPoolEntryRef.classRef2);
      VmSymbolLookup vmSymbolLookup = new VmSymbolLookup();
      CodeAttributeWriter codeAttributeWrite = annotationAttributeWriter2.readCodeAttributeWrite();

      for (int index2 = 0; index2 < codeAttributeWrite.readInt(); index2++) {
        MethodAttributeWriter methodAttributeWri =
            codeAttributeWrite.readMethodAttributeWri(index2);
        Long longValue;
        if ((longValue =
                (Long) constantPoolEntryRef.fastHashMap2.getObject(methodAttributeWri.getAddress()))
            != null) {
          MethodAttributeWriter methodAttributeWriter = new MethodAttributeWriter(this, longValue);
          codeAttributeWrite.applyVmSymbolLookup(vmSymbolLookup, index2, methodAttributeWriter);
          fastArrayList3.matchesObject(methodAttributeWri);
          fastArrayList3.matchesObject(methodAttributeWriter);
        }
      }

      DoomsDay.buildLong();
      this.readValue(vmSymbolLookup, constantPoolEntryRef.fastHashMap2, null);
      this.readValue(vmSymbolLookup, annotationAttributeWriter2, constantPoolEntryRef.fastHashMap2);
      DoomsDay.buildLong();
      this.applyConstantPoolRecons(
          constantPoolReconstructor2, constantPoolReconstructor, constantPoolEntryRef.fastHashMap2);
      this.applyConstantPoolRecons(constantPoolReconstructor2, constantPoolReconstructor);
      annotationAttributeWriter2.setLong(constantPoolReconstructor.getAddress());
      this.writeVmSymbolLookup(vmSymbolLookup);
    }
  }

  private int getInt() {
    if (this.width == 0) {
      long longValue = this.nativeBridge.getLong(this.nativeBridge.buildInt());
      long[] longValues = new long[8];
      char[][] charactersArray = new char[2][];
      SelfDestructCoordinator selfDestructCoordinator = null;

      while (this.nativeBridge.matchesLong(longValue, longValues, charactersArray)) {
        if (StringTable.STR_JVM_DLL.matchesCharArray(charactersArray[0])) {
          char[] characters = charactersArray[0];
          char[] characters2 = charactersArray[1];
          selfDestructCoordinator =
              new SelfDestructCoordinator(longValues, characters, characters2);
          UnsafeMemory.setCharArray(charactersArray[0]);
          UnsafeMemory.setCharArray(charactersArray[1]);
          break;
        }

        UnsafeMemory.setCharArray(charactersArray[0]);
        UnsafeMemory.setCharArray(charactersArray[1]);
      }

      this.nativeBridge.matchesLong(longValue);
      if (selfDestructCoordinator != null) {
        this.width = (int) selfDestructCoordinator.pointer;
      }
    }

    return this.width;
  }

  public final long getId() {
    return this.id;
  }

  public final long buildLong() {
    if (!WindowsEnvironmentKeys.isSupported()) {
      return 0L;
    } else {
      int total;
      if (this.baseAddress == 0L
          && (total =
                  0
                      + (this.readInt(this.id + 63L) << 24)
                      + (this.readInt(this.id + 62L) << 16)
                      + (this.readInt(this.id + 61L) << 8)
                      + this.readInt(this.id + 60L))
              >= 0
          && total < 4096) {
        int sum =
            0
                + (this.readInt(this.id + total + 11L) << 24)
                + (this.readInt(this.id + total + 10L) << 16)
                + (this.readInt(this.id + total + 9L) << 8)
                + this.readInt(this.id + total + 8L);
        total += 24;
        total =
            0
                + (this.readInt(this.id + total + 7L) << 24)
                + (this.readInt(this.id + total + 6L) << 16)
                + (this.readInt(this.id + total + 5L) << 8)
                + this.readInt(this.id + total + 4L);
        long baseAddress2 = (long) sum << 32 | total;
        this.baseAddress = baseAddress2;
      }

      return this.baseAddress;
    }
  }

  private long createLong() {
    if (this.endAddress != 0L) {
      return this.endAddress;
    } else {
      if (WindowsEnvironmentKeys.isSupported()) {
        long longValue = this.nativeBridge.getLong(this.nativeBridge.buildInt());
        long[] longValues = new long[8];
        char[][] charactersArray = new char[2][];
        SelfDestructCoordinator selfDestructCoordinator = null;

        while (this.nativeBridge.matchesLong(longValue, longValues, charactersArray)) {
          if (StringTable.STR_JVM_DLL.matchesCharArray(charactersArray[0])) {
            char[] characters = charactersArray[0];
            char[] characters2 = charactersArray[1];
            selfDestructCoordinator =
                new SelfDestructCoordinator(longValues, characters, characters2);
            UnsafeMemory.setCharArray(charactersArray[0]);
            UnsafeMemory.setCharArray(charactersArray[1]);
            break;
          }

          UnsafeMemory.setCharArray(charactersArray[0]);
          UnsafeMemory.setCharArray(charactersArray[1]);
        }

        this.nativeBridge.matchesLong(longValue);
        if (selfDestructCoordinator != null) {
          try {
            RandomAccessFile randomAccessFile;
            byte[] byteValues =
                new byte
                    [(int)
                        (randomAccessFile =
                                new RandomAccessFile(
                                    selfDestructCoordinator.protectedString2.readString(), "r"))
                            .length()];
            randomAccessFile.readFully(byteValues);
            randomAccessFile.close();
            long endAddress2 = UnsafeMemory.getLong(byteValues);
            UnsafeMemory.setByteArray(byteValues);
            this.endAddress = endAddress2;
            return endAddress2;
          } catch (Exception exception) {
            ClientLog.applyThrowable(exception);
          }
        }
      }

      return 0L;
    }
  }

  public final byte[] readByteArray(int[] integers) {
    if (!WindowsEnvironmentKeys.isSupported()) {
      return null;
    } else {
      byte[] byteValues = new byte[integers.length];
      long id2 = this.id;

      for (int integerIndex = 0; integerIndex < integers.length; integerIndex++) {
        long sum = id2 + integers[integerIndex];
        byteValues[integerIndex] = UNSAFE.getByte(sum);
      }

      return byteValues;
    }
  }

  public final void applyIntArray(int[] integers, byte[] bytes) {
    if (WindowsEnvironmentKeys.isSupported()) {
      long id2 = this.id;

      for (int integerIndex = 0; integerIndex < integers.length; integerIndex++) {
        this.writeLong(id2 + integers[integerIndex], bytes[integerIndex]);
      }
    }
  }

  public final byte[] readByteArray() {
    if (!WindowsEnvironmentKeys.isSupported()) {
      return null;
    } else {
      byte[] byteValues = new byte[this.getInt()];
      long id2 = this.id;

      for (int byteValueIndex = 0; byteValueIndex < byteValues.length; byteValueIndex++) {
        long sum = id2 + byteValueIndex;
        byteValues[byteValueIndex] = UNSAFE.getByte(sum);
      }

      return byteValues;
    }
  }

  public final void putMemory(long longValue) {
    int intValue = this.findInt(0L);
    long id2 = this.id;
    UNSAFE.putAddress(id2 + intValue, longValue);
  }

  public final int findInt(long longValue) {
    if (this.height != 0) {
      return this.height;
    } else if (!WindowsEnvironmentKeys.isSupported()) {
      return 0;
    } else {
      int count2 = this.count;
      int count3 = this.getInt();
      if (longValue != 0L) {
        for (int index2 = 0; index2 < count3; index2 += count2) {
          long sum = this.id + index2;
          if (UNSAFE.getAddress(sum) == longValue) {
            return index2;
          }
        }
      }

      long longValue2 = this.nativeBridge.getLong();
      byte[] byteValues = new byte[16];

      for (int height2 = count3 - count2; height2 >= count2; height2 -= count2) {
        long sum2 = this.id + height2;
        long address2 = UNSAFE.getAddress(sum2);
        int length2 = byteValues.length;
        Object integers = null;
        if (this.nativeBridge.supportsLong(
            longValue2, address2, byteValues, length2, (int[]) integers)) {
          sum2 = address2 + count2;
          if ((count3 = UNSAFE.getInt(sum2)) == 29166 || count3 == 57084) {
            sum2 = address2 + count2 + 8L;
            long address3;
            if ((address3 = UNSAFE.getAddress(sum2)) == 0L) {
              this.height = height2;
              return height2;
            }

            Object integers2 = null;
            if (this.nativeBridge.supportsLong(
                longValue2, address3, byteValues, count2, (int[]) integers2)) {
              sum2 = address3 + count2;
              if ((count3 = UNSAFE.getInt(sum2)) == 29166 || count3 == 57084) {
                this.height = height2;
                return height2;
              }
            }
          }
        }
      }

      return 0;
    }
  }
}
