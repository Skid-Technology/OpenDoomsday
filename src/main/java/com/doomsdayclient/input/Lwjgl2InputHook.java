package com.doomsdayclient.input;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.OnKeyEvent;
import com.doomsdayclient.event.OnMouseEvent;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;

public class Lwjgl2InputHook extends InputHookManager {
  public static ByteBuffer byteBuffer;
  public static ByteBuffer byteBuffer2;
  public static MemberAccessorBase memberAccessorBase;
  public static ByteBuffer byteBuffer3;
  public static ByteBuffer byteBuffer4;
  public static MemberAccessorBase memberAccessorBase2;
  public int index = -1;
  public int count = -1;
  public int size = -1;
  public int length = -1;
  public long address;
  public long handle;
  public boolean enabled;
  public Object object;
  public long timestamp;
  public long startTime;

  public Lwjgl2InputHook() {
    try {
      byteBuffer2 =
          (ByteBuffer)
              (memberAccessorBase =
                      Reflector.getJvmMemberAccessor(
                          Reflector.createMemberDescriptorPa(
                              Keyboard.class, StringTable.STR_READBUFFER.readString())))
                  .readObject(null);
      byteBuffer4 =
          (ByteBuffer)
              (memberAccessorBase2 =
                      Reflector.getJvmMemberAccessor(
                          Reflector.createMemberDescriptorPa(
                              Mouse.class, StringTable.STR_READBUFFER.readString())))
                  .readObject(null);
      this.object = Display.getDisplayMode();
      byteBuffer3 = NativeByteBufferHelper.getByteBuffer(byteBuffer4.capacity());
      byteBuffer = NativeByteBufferHelper.getByteBuffer(byteBuffer2.capacity());
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  @Override
  public void execute() {
    byte byteValue = 0;
    long handle2;
    if ((handle2 = DoomsDay.getLong()) - this.handle > 500L) {
      boolean enabled2;
      if ((enabled2 = Display.isActive()) != this.enabled) {
        byteValue = 1;
      }

      this.enabled = enabled2;
      this.handle = handle2;
    }

    if (handle2 - this.address > 4000L) {
      byteValue = 1;
    }

    if (Display.getDisplayMode() != this.object || byteValue != 0) {
      this.object = Display.getDisplayMode();
      byteBuffer2 = (ByteBuffer) memberAccessorBase.readObject(null);
      byteBuffer3 =
          NativeByteBufferHelper.getByteBuffer(
              (byteBuffer4 = (ByteBuffer) memberAccessorBase2.readObject(null)).capacity());
      byteBuffer = NativeByteBufferHelper.getByteBuffer(byteBuffer2.capacity());
      this.address = handle2;
    }

    this.refresh();
    this.clearState();
  }

  @Override
  public boolean isActive() {
    return true;
  }

  private int getInt(long longValue) {
    int position = byteBuffer4.position();
    ((Buffer) byteBuffer4).position(0);
    int position2 = 0;

    while (Mouse.next()) {
      if (longValue == Mouse.getEventNanoseconds()) {
        position2 = byteBuffer4.position();
      }
    }

    ((Buffer) byteBuffer4).position(position);
    return position2;
  }

  private void refresh() {
    int position = byteBuffer4.position();
    int intValue = this.getInt(this.timestamp);
    ((Buffer) byteBuffer4).position(intValue);

    int count2 = byteBuffer4.position();
    while (Mouse.next()) {
      int position2 = byteBuffer4.position();
      if (!OnMouseEvent.isValid()) {
        while (count2 < position2) {
          byteBuffer3.put(byteBuffer4.get(count2));
          count2++;
        }

        this.timestamp = Mouse.getEventNanoseconds();
      }
      count2 = byteBuffer4.position();
    }
    if (byteBuffer3.position() > 0) {
      ((Buffer) byteBuffer4).position(intValue);

      for (int index2 = 0; index2 < byteBuffer3.position(); index2++) {
        byteBuffer4.put(byteBuffer3.get(index2));
      }
    }

    ((Buffer) byteBuffer4).position(position);
    ((Buffer) byteBuffer4).limit(intValue + byteBuffer3.position());
    ((Buffer) byteBuffer3).clear();
  }

  private int findInt(long longValue) {
    int position = byteBuffer2.position();
    ((Buffer) byteBuffer2).position(0);
    int position2 = 0;

    while (Keyboard.next()) {
      if (longValue == Keyboard.getEventNanoseconds()) {
        position2 = byteBuffer2.position();
      }
    }

    ((Buffer) byteBuffer2).position(position);
    return position2;
  }

  private void clearState() {
    int position = byteBuffer2.position();
    int intValue = this.findInt(this.startTime);
    ((Buffer) byteBuffer2).position(intValue);

    int count2 = byteBuffer2.position();
    while (Keyboard.next()) {
      int position2 = byteBuffer2.position();
      if (!OnKeyEvent.isValid()) {
        while (count2 < position2) {
          byteBuffer.put(byteBuffer2.get(count2));
          count2++;
        }

        this.startTime = Keyboard.getEventNanoseconds();
      }
      count2 = byteBuffer2.position();
    }
    if (byteBuffer.position() > 0) {
      ((Buffer) byteBuffer2).position(intValue);

      for (int index2 = 0; index2 < byteBuffer.position(); index2++) {
        byteBuffer2.put(byteBuffer.get(index2));
      }
    }

    ((Buffer) byteBuffer2).position(position);
    ((Buffer) byteBuffer2).limit(intValue + byteBuffer.position());
    ((Buffer) byteBuffer).clear();
  }

  @Override
  public void update() {}
}
