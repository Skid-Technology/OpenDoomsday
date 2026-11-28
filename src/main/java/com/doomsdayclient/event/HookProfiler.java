package com.doomsdayclient.event;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.jvm.ClassLoaderHandleRef;
import com.doomsdayclient.jvm.EventHookSnapshot;
import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.LoadedClassSnapshot;
import com.doomsdayclient.jvm.classfile.AnnotationAttributeWriter;
import com.doomsdayclient.jvm.classfile.CodeAttributeWriter;
import com.doomsdayclient.jvm.classfile.MethodAttributeWriter;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.text.AsmSignaturePrinter;
import java.util.HashMap;
import java.util.HashSet;

public final class HookProfiler {
  private static HashMap hashMap = new HashMap();
  public static HotSpotVmStructs hotSpotVmStructs;
  public static ClassLoader classLoader;
  private static HashSet<ClassLoaderHandleRef> hashSet = new HashSet<>();

  public static FastArrayList getFastArrayList() {
    if (hotSpotVmStructs == null) {
      return null;
    }
    FastArrayList methods = new FastArrayList();
    for (ClassLoaderHandleRef hook : hashSet) {
      MethodAttributeWriter[] matches = findHookMethods(hook);
      if (matches != null) {
        for (MethodAttributeWriter method : matches) {
          if (!methods.supportsObject(method)) {
            methods.matchesObject(method);
          }
        }
      }
    }
    return methods;
  }

  public static void setObject(Object object) {
    try {
      if (hotSpotVmStructs != null) {
        EventHookSnapshot eventHookSnapshot;
        if ((eventHookSnapshot = (EventHookSnapshot) hashMap.get(object)) == null) {
          eventHookSnapshot = new EventHookSnapshot();
          hashMap.put(object, eventHookSnapshot);
        }

        if (eventHookSnapshot.index <= 100000) {
          Thread currentThread = Thread.currentThread();
          long address = DoomsDay.getLong();
          LoadedClassSnapshot loadedClassSnapshot;
          if ((loadedClassSnapshot =
                  (LoadedClassSnapshot) eventHookSnapshot.hashMap.get(currentThread))
              == null) {
            if (eventHookSnapshot.hashMap.size() > 32) {
              return;
            }

            loadedClassSnapshot = new LoadedClassSnapshot();
            eventHookSnapshot.hashMap.put(currentThread, loadedClassSnapshot);
          }

          if (loadedClassSnapshot.index < 16
              || loadedClassSnapshot.index % 10 == 0 && loadedClassSnapshot.index < 150
              || address - loadedClassSnapshot.address > 5000L && loadedClassSnapshot.index < 200
              || address - loadedClassSnapshot.address > 20000L) {
            StackTraceElement[] stackTrace = new Exception().getStackTrace();

            for (int stackTraceIndex = 3; stackTraceIndex < stackTrace.length; stackTraceIndex++) {
              StackTraceElement stackTraceElement = stackTrace[stackTraceIndex];
              Class type = null;

              try {
                type =
                    currentThread
                        .getContextClassLoader()
                        .loadClass(stackTraceElement.getClassName());
              } catch (Throwable exception) {
                if (classLoader != null) {
                  try {
                    type = classLoader.loadClass(stackTraceElement.getClassName());
                  } catch (Throwable exception2) {
                  }
                }
              }

              if (type != null) {
                int lineNumber = stackTraceElement.getLineNumber();
                String methodName = stackTraceElement.getMethodName();
                ClassLoaderHandleRef classLoaderHandleRef =
                    new ClassLoaderHandleRef(type, methodName, lineNumber);
                if (!hashSet.contains(classLoaderHandleRef)) {
                  hashSet.add(classLoaderHandleRef);
                }
              }
            }
          }

          loadedClassSnapshot.index++;
          loadedClassSnapshot.address = address;
          eventHookSnapshot.index++;
          eventHookSnapshot.address = address;
        }
      }
    } catch (Throwable exception3) {
      ClientLog.applyThrowable(exception3);
    }
  }

  private static MethodAttributeWriter[] findHookMethods(ClassLoaderHandleRef hook) {
    AnnotationAttributeWriter attributes =
        new AnnotationAttributeWriter(hook.classRef, hotSpotVmStructs);
    int requestedLine = hook.index;
    String methodName = hook.string;
    CodeAttributeWriter methods = attributes.readCodeAttributeWrite();
    if (methods == null) {
      return null;
    }
    FastArrayList matches = new FastArrayList(2);
    int methodCount = methods.readInt();
    for (int methodIndex = 0; methodIndex < methodCount; methodIndex++) {
      MethodAttributeWriter method = methods.readMethodAttributeWri(methodIndex);
      if (!method.getString().equals(methodName)) {
        continue;
      }
      if (requestedLine >= 0) {
        for (AsmSignaturePrinter line :
            method.readInstanceKlassReade().readAsmSignaturePrinteArray()) {
          if (requestedLine == (line.code & 0xffff)) {
            matches.matchesObject(method);
            return (MethodAttributeWriter[])
                matches.getObjectArray(new MethodAttributeWriter[matches.getIndex()]);
          }
        }
      }
      matches.matchesObject(method);
    }
    return (MethodAttributeWriter[])
        matches.getObjectArray(new MethodAttributeWriter[matches.getIndex()]);
  }
}
