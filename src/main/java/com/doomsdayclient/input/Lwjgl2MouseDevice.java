package com.doomsdayclient.input;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.MemberDescriptorPair;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.io.NativeByteBufferHelper;
import com.doomsdayclient.util.math.MathHelper;
import java.nio.ByteBuffer;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;

public class Lwjgl2MouseDevice extends MouseDevice {
  public ByteBuffer byteBuffer;
  public ByteBuffer byteBuffer2;
  public MemberAccessorBase memberAccessorBase;
  public Object object;
  public Boolean[] booleanRefs = new Boolean[16];

  public Lwjgl2MouseDevice() {
    try {
      MemberDescriptorPair memberDescriptorPa;
      if ((memberDescriptorPa =
              Reflector.createMemberDescriptorPa(Mouse.class, StringTable.STR_BUTTONS.readString()))
          == null) {
        memberDescriptorPa =
            Reflector.createMemberDescriptorPa(
                Mouse.class, StringTable.STR_BUTTONBUFFER.readString());
      }

      this.memberAccessorBase = Reflector.getJvmMemberAccessor(memberDescriptorPa);
      this.render();
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  private void render() {
    DisplayMode object2;
    if ((object2 = Display.getDisplayMode()) != this.object) {
      this.byteBuffer = (ByteBuffer) this.memberAccessorBase.readObject(null);
      this.object = object2;
    }
  }

  @Override
  public boolean matchesLong(long longValue, int booleanRefIndex) {
    if (booleanRefIndex < 0 || booleanRefIndex >= this.booleanRefs.length) {
      return false;
    } else {
      return (this.booleanRefs[booleanRefIndex] != null);
    }
  }

  @Override
  public void applyDoomsDay(DoomsDay doomsDay) {
    this.render();
    if (this.byteBuffer2 == null) {
      this.byteBuffer2 = NativeByteBufferHelper.getByteBuffer(this.byteBuffer.capacity());
    }

    for (int index2 = 0; index2 < this.byteBuffer.limit(); index2++) {
      this.byteBuffer2.put(index2, this.byteBuffer.get(index2));
    }

    int count = MathHelper.createInt(this.byteBuffer.limit(), this.booleanRefs.length);

    for (int booleanRefIndex = 0; booleanRefIndex < count; booleanRefIndex++) {
      if (this.booleanRefs[booleanRefIndex] != null) {
        if (this.booleanRefs[booleanRefIndex]) {
          this.byteBuffer.put(booleanRefIndex, (byte) 1);
        } else {
          this.byteBuffer.put(booleanRefIndex, (byte) 0);
        }
      }
    }
  }

  @Override
  public final void applyLong(long longValue, int booleanRefIndex, boolean flag) {
    if (booleanRefIndex >= 0 && booleanRefIndex < this.booleanRefs.length) {
      this.booleanRefs[booleanRefIndex] = flag;
      if (booleanRefIndex < this.byteBuffer.limit()) {
        if (flag) {
          this.byteBuffer.put(booleanRefIndex, (byte) 1);
          return;
        }

        this.byteBuffer.put(booleanRefIndex, (byte) 0);
      }
    }
  }

  @Override
  public boolean supportsLong(long longValue, int intValue) {
    if (intValue < 0) {
      intValue = -100 - intValue;
    }

    if (intValue >= 0 && intValue < this.byteBuffer2.limit()) {
      return (this.byteBuffer2.get(intValue) == 1);
    } else {
      return false;
    }
  }

  @Override
  public void applyLong(long longValue, int booleanRefIndex) {
    if (booleanRefIndex >= 0 && booleanRefIndex < this.booleanRefs.length) {
      this.booleanRefs[booleanRefIndex] = null;
      if (booleanRefIndex < this.byteBuffer.limit()) {
        this.byteBuffer.put(booleanRefIndex, this.byteBuffer2.get(booleanRefIndex));
      }
    }
  }

  @Override
  public int getInt(KeyNameRegistry keyNameRegistry) {
    return -100 - keyNameRegistry.count;
  }

  @Override
  public boolean containsLong(long longValue, int intValue) {
    if (intValue < 0) {
      intValue = -100 - intValue;
    }

    return Mouse.isButtonDown(intValue);
  }

  @Override
  public void updateLong(long longValue, int intValue) {
    Mouse.setGrabbed((intValue == 212995));
  }

  @Override
  public void applyLong(long longValue, double[] doubles, double[] doubles2) {
    doubles[0] = Mouse.getX();
    doubles2[0] = Mouse.getY();
  }

  @Override
  public void applyLong(long longValue, double intValue, double intValue2) {
    Mouse.setCursorPosition((int) intValue, (int) intValue2);
  }

  @Override
  public boolean matchesLong(long longValue) {
    return Mouse.isGrabbed();
  }

  @Override
  public int getInt() {
    return Mouse.getDX();
  }

  @Override
  public int readInt() {
    return Mouse.getDY();
  }

  @Override
  public Object getObject(int intValue) {
    return null;
  }

  @Override
  public void setDoomsDay(DoomsDay doomsDay) {}
}
