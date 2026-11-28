package com.doomsdayclient.loader;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.function.Function;

public class PayloadClassLoader extends ClassLoader implements Callable {
  public ClassLoader classLoader;
  public Map map = new HashMap();
  public Map map2 = new HashMap();
  public Object[] objects = new Object[1];

  @Override
  public Class<?> loadClass(String binaryName) throws ClassNotFoundException {
    if (binaryName.startsWith("java") || binaryName.startsWith("jdk")) {
      try {
        return ClassLoader.getSystemClassLoader().loadClass(binaryName);
      } catch (Throwable ignored) {
      }
    }

    Class<?> cached = this.map2 == null ? null : (Class<?>) this.map2.get(binaryName);
    if (cached != null) {
      return cached;
    }
    Class<?> loaded = this.findLoadedClass(binaryName);
    if (loaded != null) {
      return loaded;
    }
    synchronized (this) {
      byte[] classBytes = (byte[]) this.map.get(binaryName);
      try {
        if (this.objects[0] != null) {
          byte[] suppliedBytes = (byte[]) ((Function) this.objects[0]).apply(binaryName);
          if (suppliedBytes != null) {
            classBytes = suppliedBytes;
          }
        }
      } catch (Throwable failure) {
        failure.printStackTrace();
      }
      if (classBytes != null) {
        Class<?> defined = (Class<?>) this.defineRecoveredClass(binaryName, this, classBytes);
        this.map.remove(binaryName);
        return defined;
      }
      return this.classLoader == null
          ? super.loadClass(binaryName)
          : this.classLoader.loadClass(binaryName);
    }
  }

  private Object defineRecoveredClass(
      Object binaryName, Object definingLoader, Object classfileBytes) {
    byte[] classfileBytes2 = (byte[]) classfileBytes;
    if (classfileBytes2.length >= 4
        && classfileBytes2[0] == -54
        && classfileBytes2[1] == -2
        && classfileBytes2[2] == -70
        && classfileBytes2[3] == -66) {
      return ((PayloadClassLoader) definingLoader)
          .defineClass((String) binaryName, classfileBytes2, 0, classfileBytes2.length);
    } else {
      return com.doomsdayclient.bridge.NativeBridgeDispatcher.dispatch(
          null, 211L, new Object[] {new long[1], definingLoader, binaryName, classfileBytes2});
    }
  }

  @Override
  public Object call() {
    return new Object[] {this.classLoader, this.map, this.map2, this.objects};
  }
}
