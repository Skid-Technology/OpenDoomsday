package com.doomsdayclient.module.helper;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.input.MouseDevice;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.MemberDescriptorPair;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.util.collections.ShortArrayList;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.lwjgl.input.Mouse;

public class Lwjgl2InputBufferReader extends InputBufferReader {
  public ByteBuffer byteBuffer;
  public MemberAccessorBase memberAccessorBase;
  private static ShortArrayList shortArrayList = new ShortArrayList();

  public Lwjgl2InputBufferReader() {
    try {
      MemberDescriptorPair memberDescriptorPa =
          Reflector.createMemberDescriptorPa(Mouse.class, "readBuffer");
      this.memberAccessorBase = Reflector.getJvmMemberAccessor(memberDescriptorPa);
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public static boolean matchesLong(long longValue) {
    for (int index = 0; index < shortArrayList.getSize(); index++) {
      if (shortArrayList.getLong(index) == longValue) {
        return true;
      }
    }

    return false;
  }

  private void setLong(long longValue) {
    while (shortArrayList.getSize() > 12) {
      shortArrayList.update();
    }

    shortArrayList.setLong(longValue);
  }

  @Override
  public void execute() {
    try {
      this.byteBuffer = (ByteBuffer) this.memberAccessorBase.readObject(null);
      if (this.byteBuffer.limit() < this.byteBuffer.capacity() - 22) {
        ((Buffer) this.byteBuffer).position(this.byteBuffer.limit());
        ((Buffer) this.byteBuffer).limit(this.byteBuffer.limit() + 22);
        this.byteBuffer.put((byte) 0);
        this.byteBuffer.put((byte) 1);
        if (MouseDevice.supportsLong(0L)) {
          this.byteBuffer.putInt(0);
          this.byteBuffer.putInt(0);
        } else {
          this.byteBuffer.putInt((int) MouseDevice.getDouble(0L));
          this.byteBuffer.putInt((int) MouseDevice.findDouble(0L));
        }

        this.byteBuffer.putInt(0);
        long longValue = DoomsDay.buildLong();
        this.byteBuffer.putLong(longValue);
        this.setLong(longValue);
        ((Buffer) this.byteBuffer).position(0);
        return;
      }
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  @Override
  public void tick() {
    try {
      this.byteBuffer = (ByteBuffer) this.memberAccessorBase.readObject(null);
      if (this.byteBuffer.limit() < this.byteBuffer.capacity() - 22) {
        ((Buffer) this.byteBuffer).position(this.byteBuffer.limit());
        ((Buffer) this.byteBuffer).limit(this.byteBuffer.limit() + 22);
        this.byteBuffer.put((byte) 0);
        this.byteBuffer.put((byte) 0);
        if (MouseDevice.supportsLong(0L)) {
          this.byteBuffer.putInt(0);
          this.byteBuffer.putInt(0);
        } else {
          this.byteBuffer.putInt((int) MouseDevice.getDouble(0L));
          this.byteBuffer.putInt((int) MouseDevice.findDouble(0L));
        }

        this.byteBuffer.putInt(0);
        long longValue = DoomsDay.buildLong();
        this.byteBuffer.putLong(longValue);
        this.setLong(longValue);
        ((Buffer) this.byteBuffer).position(0);
        return;
      }
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
    }
  }
}
