package com.doomsdayclient.jvm;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedAppendable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.thread.ClientWorkerThread;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantLock;

public final class GuiResourceThread extends ClientWorkerThread {
  private final GuiFontResourceCoordinator guiFontResourceCoordinator;
  private NativeResourceQueue nativeResourceQueue;
  private ProtectedAppendable protectedAppendable = new ProtectedAppendable();

  public GuiResourceThread(GuiFontResourceCoordinator guiFontResourceCoordinator2) {
    super((byte) 0);
    this.guiFontResourceCoordinator = guiFontResourceCoordinator2;
    this.execute2();
  }

  @Override
  public final void execute() {
    try {
      ProtectedAppendable protectedAppendable2 =
          this.guiFontResourceCoordinator.protectedAppendable;
      ReentrantLock reentrantLock = this.guiFontResourceCoordinator.reentrantLock;
      FastArrayList fastArrayList = this.guiFontResourceCoordinator.fastArrayList;
      HashSet hashSet = this.guiFontResourceCoordinator.hashSet;
      LinkedList linkedList = this.guiFontResourceCoordinator.linkedList;
      HashMap hashMap = this.guiFontResourceCoordinator.hashMap;

      while (!this.isValid()) {
        Thread.sleep(10L);
        this.guiFontResourceCoordinator.index++;
        NativeResourceQueue nativeResourceQueue2;
        synchronized (protectedAppendable2) {
          if (linkedList.size() > 0) {
            nativeResourceQueue2 = (NativeResourceQueue) linkedList.removeFirst();
            synchronized (this.protectedAppendable) {
              this.nativeResourceQueue = nativeResourceQueue2;
            }

            hashSet.remove(nativeResourceQueue2);
          } else {
            nativeResourceQueue2 = null;
          }
        }

        if (nativeResourceQueue2 != null) {
          try {
            nativeResourceQueue2.execute();
          } catch (Throwable exception) {
            if (exception instanceof InterruptedException) {
              throw exception;
            }

            ClientLog.applyThrowable(exception);
          }

          synchronized (protectedAppendable2) {
            hashMap.put(nativeResourceQueue2, nativeResourceQueue2);
            nativeResourceQueue2.address = DoomsDay.getLong();
          }

          synchronized (this.protectedAppendable) {
            this.nativeResourceQueue = null;
          }
        }

        if (reentrantLock.tryLock()) {
          try {
            int count = 0;

            for (int index = fastArrayList.getIndex(); count < index; count++) {
              LifecycleBarrier lifecycleBarrier = (LifecycleBarrier) fastArrayList.getObject(count);
              if (DoomsDay.getLong() - lifecycleBarrier.address > lifecycleBarrier.getInt()) {
                lifecycleBarrier.execute();
                lifecycleBarrier.address = DoomsDay.getLong();
              }
            }
          } catch (Throwable exception2) {
            ClientLog.applyThrowable(exception2);
          } finally {
            reentrantLock.unlock();
          }
        }
      }
    } catch (InterruptedException interruptedException) {
    } catch (Exception exception3) {
      ClientLog.applyThrowable(exception3);
    }
  }

  public final boolean matchesFontResourceTask(FontResourceTask fontResourceTask) {
    NativeResourceQueue nativeResourceQueue2;
    synchronized (this.protectedAppendable) {
      nativeResourceQueue2 = this.nativeResourceQueue;
    }

    return (fontResourceTask.equals(nativeResourceQueue2));
  }
}
