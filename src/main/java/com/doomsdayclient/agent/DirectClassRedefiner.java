package com.doomsdayclient.agent;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.jvm.HotSpotVmStructs;
import com.doomsdayclient.jvm.classfile.AnnotationAttributeWriter;
import com.doomsdayclient.jvm.classfile.MethodResetAction;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.memory.UnsafeMemory;
import com.doomsdayclient.util.thread.ClientWorkerThread;

public final class DirectClassRedefiner extends ClientWorkerThread {
  private final ClassLoaderHookInstaller classLoaderHookInstaller;
  private final String string;
  private final ClassLoader classLoader;
  private final byte[] bytes;
  private final CollectionPredicate collectionPredicate;
  private final byte[] bytes2;

  public DirectClassRedefiner(
      ClassLoaderHookInstaller classLoaderHookInstaller2,
      String string2,
      ClassLoader classLoader2,
      byte[] bytes3,
      CollectionPredicate collectionPredicate2,
      byte[] bytes22) {
    super();
    this.classLoaderHookInstaller = classLoaderHookInstaller2;
    this.string = string2;
    this.classLoader = classLoader2;
    this.bytes = bytes3;
    this.collectionPredicate = collectionPredicate2;
    this.bytes2 = bytes22;
  }

  @Override
  public final void execute() {
    synchronized (ClassLoaderHookInstaller.getCharSink()) {
      this.classLoaderHookInstaller.active = true;
      ProtectedStringBuilder builder;
      (builder = new ProtectedStringBuilder(StringTable.STR_DIRECT)).appendString(this.string);
      builder.appendProtectedCharSeque(StringTable.STR_COLON_SPACE);

      try {
        Class type = this.classLoader.loadClass(this.string.replace('/', '.'));
        this.classLoaderHookInstaller.fastHashMap.createObject(type, this.bytes);
        HotSpotVmStructs hotSpotVmStructs;
        if (this.classLoaderHookInstaller.enabled
            && ClientConfig.cached
            && (hotSpotVmStructs = this.classLoaderHookInstaller.doomsDay.getHotSpotVmStructs())
                != null
            && this.classLoaderHookInstaller.doomsDay.getInt(type) > 0) {
          MethodResetAction methodResetAction;
          AnnotationAttributeWriter annotationAttribut;
          if ((methodResetAction =
                  (annotationAttribut =
                          hotSpotVmStructs.getClassFileReconstru(type).getAnnotationAttribut())
                      .readMethodResetAction())
              != null) {
            ClientLog.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_RESET_CACHED_FOR)
                    .withObject(annotationAttribut.readClassDumpWriter()));
            annotationAttribut.tick();
            methodResetAction.readValue();
          }

          if (annotationAttribut.readAnnotationAttribut() != null) {
            ClientLog.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_RESET_PREVIOUS_FOR)
                    .withObject(annotationAttribut.readClassDumpWriter()));
            annotationAttribut.execute();
          }
        }

        int intValue =
            this.classLoaderHookInstaller.doomsDay.nativeBridge.computeInt(
                new Object[] {type}, new Object[] {this.bytes});
        builder.appendInt(intValue);
        ClientLog.setProtectedCharSeque(builder);
        this.classLoaderHookInstaller.fastHashMap.findObject(type);
      } catch (Throwable exception) {
        this.classLoaderHookInstaller.compactArrayList.matchesObject(this.collectionPredicate);
        ClientLog.setProtectedCharSeque(builder);
        ClientLog.applyThrowable(exception);
      }

      UnsafeMemory.setByteArray(this.bytes2);
      UnsafeMemory.setByteArray(this.bytes);
      this.classLoaderHookInstaller.active = false;
    }
  }
}
