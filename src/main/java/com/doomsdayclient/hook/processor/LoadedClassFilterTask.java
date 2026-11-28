package com.doomsdayclient.hook.processor;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.agent.ClassLoaderHookInstaller;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedAppendable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.memory.UnsafeMemory;
import com.doomsdayclient.util.thread.BridgeWorkerTask;

public final class LoadedClassFilterTask extends BridgeWorkerTask {
  public static final ProtectedAppendable PROTECTED_APPENDABLE = new ProtectedAppendable();
  private FastArrayList fastArrayList;
  private FastArrayList fastArrayList2;
  private ClassLoaderHookInstaller classLoaderHookInstaller;
  private DoomsDay doomsDay;
  public FastArrayList fastArrayList3 = new FastArrayList();

  public LoadedClassFilterTask(
      FastArrayList fastArrayList4,
      FastArrayList fastArrayList22,
      ClassLoaderHookInstaller classLoaderHookInstaller2,
      DoomsDay doomsDay2) {
    super(393216);
    this.fastArrayList = fastArrayList4;
    this.fastArrayList2 = fastArrayList22;
    this.classLoaderHookInstaller = classLoaderHookInstaller2;
    this.doomsDay = doomsDay2;
  }

  @Override
  public final void execute() {
    for (int index = 0; index < this.fastArrayList3.getIndex(); index++) {
      byte[] bytes = null;

      try {
        Class type = (Class) this.fastArrayList3.getObject(index);
        Object bytes2;
        if (!((bytes2 = this.classLoaderHookInstaller.fastHashMap2.getObject(type))
            instanceof byte[])) {
          return;
        }

        bytes = (byte[]) bytes2;
        String text = Reflector.constructorInvoker.findString(type);
        bytes2 = this.doomsDay.transformerRegistry.createByteArray(text, bytes, true);
        synchronized (PROTECTED_APPENDABLE) {
          this.fastArrayList2.matchesObject(bytes2);
          this.fastArrayList.matchesObject(type);
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }

      UnsafeMemory.setByteArray(bytes);
    }
  }
}
