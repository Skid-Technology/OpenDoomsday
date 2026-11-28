package com.doomsdayclient.jvm;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.cloud.packet.LoginSuccessModuleGuard;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.text.ProtectedAppendable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.thread.BridgeWorkerTask;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map.Entry;
import java.util.concurrent.locks.ReentrantLock;

public class GuiFontResourceCoordinator extends BridgeWorkerTask {
  public final ProtectedAppendable protectedAppendable = new ProtectedAppendable();
  public final ReentrantLock reentrantLock = new ReentrantLock();
  public HashSet hashSet = new HashSet();
  public LinkedList linkedList = new LinkedList();
  public HashMap hashMap = new HashMap();
  private long address;
  public static long handle;
  public int index;
  private DoomsDay doomsDay;
  public FastArrayList fastArrayList = new FastArrayList();
  private GuiResourceThread[] guiResourceThreads;

  public GuiFontResourceCoordinator(DoomsDay doomsDay2) {
    super(131072);
    this.doomsDay = doomsDay2;
    this.execute2();
    int intValue = doomsDay2.nativeBridge.createInt();
    byte length = 2;
    if (intValue > 3) {
      length = 5;
    } else if (intValue > 10) {
      length = 8;
    }

    this.guiResourceThreads = new GuiResourceThread[length];

    for (int guiResourceThreadIndex = 0;
        guiResourceThreadIndex < this.guiResourceThreads.length;
        guiResourceThreadIndex++) {
      this.guiResourceThreads[guiResourceThreadIndex] = new GuiResourceThread(this);
    }
  }

  @Override
  public void execute() {
    try {
      while (!this.isValid()) {
        long longValue = DoomsDay.getLong();
        Thread.sleep(1000L);
        if (DoomsDay.getLong() > this.address + 10000L) {
          this.address = DoomsDay.getLong();
          this.execute3();
        }

        long longValue2 = DoomsDay.getLong();
        handle += longValue2 - longValue;
      }
    } catch (InterruptedException interruptedException) {
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  @Override
  public final void tick() {
    super.tick();

    for (int guiResourceThreadIndex = 0;
        guiResourceThreadIndex < this.guiResourceThreads.length;
        guiResourceThreadIndex++) {
      this.guiResourceThreads[guiResourceThreadIndex].tick();
    }
  }

  public final void setInt(int length) {
    for (int guiResourceThreadIndex = 0;
        guiResourceThreadIndex < this.guiResourceThreads.length;
        guiResourceThreadIndex++) {
      if (this.guiResourceThreads[guiResourceThreadIndex] != null) {
        try {
          this.guiResourceThreads[guiResourceThreadIndex].update();
        } catch (Throwable exception) {
          ClientLog.resetState();
        }
      }
    }

    this.guiResourceThreads = new GuiResourceThread[length];

    for (int guiResourceThreadIndex2 = 0;
        guiResourceThreadIndex2 < this.guiResourceThreads.length;
        guiResourceThreadIndex2++) {
      this.guiResourceThreads[guiResourceThreadIndex2] = new GuiResourceThread(this);
      this.guiResourceThreads[guiResourceThreadIndex2].tick();
    }
  }

  public final void setObject(Object object) {
    synchronized (this.protectedAppendable) {
      Iterator iterator = this.linkedList.iterator();

      while (iterator.hasNext()) {
        NativeResourceQueue item;
        if ((item = (NativeResourceQueue) iterator.next()).getObject() == object) {
          iterator.remove();
          this.hashSet.remove(item);
        }
      }
    }
  }

  private void execute3() {
    synchronized (this.protectedAppendable) {
      long longValue = DoomsDay.getLong();
      Iterator iterator = this.hashMap.entrySet().iterator();

      while (iterator.hasNext()) {
        if (((NativeResourceQueue) ((Entry) iterator.next()).getKey()).address + 20000L
            < longValue) {
          iterator.remove();
        }
      }
    }
  }

  public final boolean isSupported() {
    this.reentrantLock.lock();
    try {
      for (int taskIndex = this.fastArrayList.getIndex() - 1; taskIndex >= 0; taskIndex--) {
        if (this.fastArrayList.getObject(taskIndex) instanceof LoginSuccessModuleGuard) {
          return true;
        }
      }
      return false;
    } finally {
      this.reentrantLock.unlock();
    }
  }

  public final void execute4() {
    try {
      this.reentrantLock.lock();

      for (int index2 = this.fastArrayList.getIndex() - 1; index2 >= 0; index2 += -1) {
        if (this.fastArrayList.getObject(index2) instanceof LoginSuccessModuleGuard) {
          this.fastArrayList.findObject(index2);
        }
      }
    } finally {
      this.reentrantLock.unlock();
    }
  }

  public final void setLifecycleBarrier(LifecycleBarrier lifecycleBarrier) {
    try {
      this.reentrantLock.lock();
      this.fastArrayList.matchesObject(lifecycleBarrier);
    } finally {
      this.reentrantLock.unlock();
    }
  }

  public final void setFontResourceTask(FontResourceTask fontResourceTask) {
    for (int guiResourceThreadIndex = 0;
        guiResourceThreadIndex < this.guiResourceThreads.length;
        guiResourceThreadIndex++) {
      if (this.guiResourceThreads[guiResourceThreadIndex].matchesFontResourceTask(
          fontResourceTask)) {
        return;
      }
    }

    synchronized (this.protectedAppendable) {
      NativeResourceQueue nativeResourceQueue;
      if (((nativeResourceQueue = (NativeResourceQueue) this.hashMap.get(fontResourceTask)) == null
              || DoomsDay.getLong() - nativeResourceQueue.address > 1500L)
          && !this.hashSet.contains(fontResourceTask)) {
        this.linkedList.add(fontResourceTask);
        this.hashSet.add(fontResourceTask);
      }
    }
  }

  public final void setAbstractFontRender(AbstractFontRenderer abstractFontRender) {
    synchronized (this.protectedAppendable) {
      Iterator iterator = this.hashMap.entrySet().iterator();

      while (iterator.hasNext()) {
        if (((NativeResourceQueue) ((Entry) iterator.next()).getKey()).getObject()
            == abstractFontRender) {
          iterator.remove();
        }
      }
    }
  }

  @Override
  public final void update() {
    try {
      for (int guiResourceThreadIndex = 0;
          guiResourceThreadIndex < this.guiResourceThreads.length;
          guiResourceThreadIndex++) {
        if (this.guiResourceThreads[guiResourceThreadIndex] != null) {
          try {
            this.guiResourceThreads[guiResourceThreadIndex].update();
          } catch (Throwable exception) {
            ClientLog.resetState();
          }
        }
      }
    } catch (Throwable exception2) {
      ClientLog.resetState();
    }

    super.update();
  }
}
