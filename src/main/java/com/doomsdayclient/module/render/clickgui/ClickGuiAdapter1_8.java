package com.doomsdayclient.module.render.clickgui;

import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.input.KeyboardDevice;
import com.doomsdayclient.input.MouseDevice;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.render.ClickGui;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.render.RenderHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSRA;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class ClickGuiAdapter1_8 extends ClickGui {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public int index;
  public int count;
  public int size;
  public int length = 1;
  public double scale;
  public double factor;
  public int capacity;
  public int offset;
  public int delay;
  public RenderHelper renderHelper;
  public MemberAccessorBase memberAccessorBase;
  public MemberAccessorBase memberAccessorBase2;
  public int ticks;
  public int color;
  public boolean running;
  public boolean loaded;
  public int height;
  public int keyCode;

  public ClickGuiAdapter1_8(ClickGui clickGui) {
    super(clickGui);
  }

  @Override
  public void execute() {
    super.execute();
    this.setMcAA(this.mcAA);
    super.guiActionListener.update();
    if (this.isSupported()) {
      this.mcAA.MC_FIELDaJ = false;
      this.execute31();
    }
  }

  @Override
  public void onUpdate() {
    if (this.isActive8() && this.renderHelper != null) {
      this.renderHelper.clearState();
      this.renderHelper.execute19();
      this.renderHelper.applyInt(this.getInt(), this.readInt());
      this.renderHelper.draw();
      super.guiActionListener.applyRenderHelper(this.renderHelper);
      this.renderHelper.onUpdate();
      this.renderHelper.execute20();
    }

    if (this.memberAccessorBase != null) {
      this.memberAccessorBase.writeObject(null, this.ticks);
      this.memberAccessorBase2.writeObject(null, this.color);
    }
  }

  @Override
  public void setRenderHelper(RenderHelper renderHelper2) {
    this.renderHelper = renderHelper2;
    if (!this.isActive8()) {
      renderHelper2.execute6();
      float quotient = 1.0F / this.readFloat();
      renderHelper2.applyFloat(quotient, quotient, quotient);
      super.guiActionListener.applyRenderHelper(renderHelper2);
      renderHelper2.execute8();
    }
  }

  @Override
  public boolean matchesLong(long longValue, double doubleValue, double doubleValue2) {
    return super.guiActionListener.supportsDouble(doubleValue, doubleValue2);
  }

  @Override
  public boolean supportsLong(long longValue, double doubleValue, double doubleValue2) {
    return super.guiActionListener.matchesDouble(doubleValue, doubleValue2);
  }

  @Override
  public boolean matchesLong(
      long longValue, KeyNameRegistry keyNameRegistry, int intValue, int intValue2, int intValue3) {
    if (super.keybindSetting.getKeyNameRegistry() == keyNameRegistry && intValue == 1) {
      this.refresh();
      return false;
    } else if (this.mcAA.MC_FIELDAA.MC_FIELDwJ.MC_METHODMA() == keyNameRegistry.count) {
      return false;
    } else if (this.mcAA.MC_FIELDAA.MC_FIELDxJ.MC_METHODMA() == keyNameRegistry.count) {
      return false;
    } else {
      if (!super.guiActionListener.matchesKeyNameRegistry(
              keyNameRegistry, intValue, intValue2, intValue3)
          && keyNameRegistry == KeyCode.keyNameRegistry12
          && intValue == 1) {
        this.refresh();
      }

      return true;
    }
  }

  @Override
  public boolean matchesLong(long longValue, KeyNameRegistry keyNameRegistry, int intValue) {
    if (super.keybindSetting.getKeyNameRegistry() == keyNameRegistry && intValue == 1) {
      this.refresh();
      return true;
    } else {
      return super.guiActionListener.matchesKeyNameRegistry(keyNameRegistry, intValue);
    }
  }

  @Override
  public boolean isActive4() {
    char eventCharacter;
    if ((eventCharacter = Keyboard.getEventCharacter()) >= ' ') {
      this.matchesLong(0L, eventCharacter, 0);
    }

    byte byteValue;
    if (Keyboard.getEventKeyState()) {
      if (Keyboard.isRepeatEvent()) {
        byteValue = 2;
      } else {
        byteValue = 1;
      }
    } else {
      byteValue = 0;
    }

    return this.matchesLong(
        0L, KeyCode.findKeyNameRegistry(Keyboard.getEventKey()), byteValue, 0, 0);
  }

  @Override
  public boolean isActive3() {
    int eventDWheel = (int) MouseDevice.getDouble(0L);
    int difference = super.moduleManager.clickGui.readInt() - (int) MouseDevice.findDouble(0L) - 1;
    double doubleValue = eventDWheel;
    double doubleValue2 = difference;
    this.matchesLong(0L, doubleValue, doubleValue2);
    if (Mouse.getEventButtonState()) {
      eventDWheel = -Mouse.getEventButton() - 100;
      this.matchesLong(0L, KeyCode.getKeyNameRegistry(eventDWheel), 1);
    } else if (Mouse.getEventButton() != -1) {
      eventDWheel = -Mouse.getEventButton() - 100;
      this.matchesLong(0L, KeyCode.getKeyNameRegistry(eventDWheel), 0);
    } else if (Mouse.getEventDWheel() != 0) {
      if ((difference = (eventDWheel = Mouse.getEventDWheel()) / 120) == 0) {
        if (eventDWheel > 0) {
          difference = 1;
        } else {
          difference = -1;
        }
      }

      double doubleValue3 = difference;
      double doubleValue4 = 0.0;
      this.supportsLong(0L, doubleValue4, doubleValue3);
    }

    return true;
  }

  @Override
  public void execute4() {}

  @Override
  public void dispatch() {}

  @Override
  public boolean matchesLong(long longValue, int intValue, int intValue2) {
    return super.guiActionListener.matchesInt(intValue, intValue2);
  }

  @Override
  public void tick() {
    try {
      if (this.memberAccessorBase == null) {
        this.memberAccessorBase = Reflector.createJvmMemberAccessor(Mouse.class, "x");
        this.memberAccessorBase2 = Reflector.createJvmMemberAccessor(Mouse.class, "y");
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    super.moduleManager.terminal.setBoolean(false);
    super.guiActionListener.refresh();
    this.execute31();
    this.running = this.mcAA.MC_FIELDAA.MC_FIELDyJ;
    this.mcAA.MC_FIELDAA.MC_FIELDyJ = false;
    this.loaded = KeyboardDevice.isValid();
    KeyboardDevice.applyBoolean(true);
    this.height = (int) MouseDevice.getDouble(0L);
    this.keyCode = (int) MouseDevice.findDouble(0L);
    this.mcAA.MC_METHODRN();
    MC_CLASSGA.MC_METHODSN();
  }

  @Override
  public boolean isActive2() {
    if (this.memberAccessorBase != null) {
      this.ticks = (int) MouseDevice.getDouble(0L);
      this.color = (int) MouseDevice.findDouble(0L);
      this.memberAccessorBase.writeObject(null, this.height);
      this.memberAccessorBase2.writeObject(null, this.keyCode);
    }

    return super.isActive2();
  }

  @Override
  public void update() {
    super.guiActionListener.clearState();
    this.mcAA.MC_FIELDAA.MC_FIELDyJ = this.running;
    this.mcAA.MC_FIELDaJ = (this.mcAA.MC_FIELDiA == null);
    KeyboardDevice.applyBoolean(this.loaded);
    MouseDevice.writeLong(0L, this.mcAA.MC_FIELDiA == null ? 212995 : 212993);
    super.moduleManager.tick();
  }

  private void execute29() {}

  private void execute30() {}

  private void execute31() {
    MouseDevice.writeLong(0L, 212993);
  }

  @Override
  public String getString() {
    return MC_CLASSOA.MC_METHODVD();
  }

  @Override
  public void setString(String string) {
    MC_CLASSOA.MC_METHODWD(string);
  }

  @Override
  public boolean matchesKeyNameRegistry(KeyNameRegistry keyNameRegistry) {
    return KeyboardDevice.matchesLong(0L, keyNameRegistry);
  }

  @Override
  public int getInt() {
    return this.mcAA.MC_FIELDVA;
  }

  @Override
  public int readInt() {
    return this.mcAA.MC_FIELDWA;
  }

  @Override
  public float readFloat() {
    return this.delay;
  }

  @Override
  public float buildFloat() {
    return 1.0F;
  }

  @Override
  public boolean isActive() {
    return false;
  }

  public void setMcAA(MC_CLASSAA mcAA2) {
    if (mcAA2.MC_FIELDWA != this.count
        || mcAA2.MC_FIELDVA != this.index
        || mcAA2.MC_FIELDAA.MC_FIELDXA != this.size) {
      this.capacity = mcAA2.MC_FIELDVA;
      this.offset = mcAA2.MC_FIELDWA;
      this.delay = 1;
      boolean unicode = mcAA2.MC_METHODTA();
      int guiScale = mcAA2.MC_FIELDAA.MC_FIELDXA;
      if (mcAA2.MC_FIELDAA.MC_FIELDXA == 0) {
        guiScale = 1000;
      }

      while (this.delay < guiScale
          && this.capacity / (this.delay + 1) >= 320
          && this.offset / (this.delay + 1) >= 240) {
        this.delay++;
      }

      if (unicode && this.delay % 2 != 0 && this.delay != 1) {
        this.delay--;
      }

      this.scale = (double) this.capacity / this.delay;
      this.factor = (double) this.offset / this.delay;
      this.capacity = MC_CLASSRA.MC_METHODlA(this.scale);
      this.offset = MC_CLASSRA.MC_METHODlA(this.factor);
    }

    this.count = mcAA2.MC_FIELDWA;
    this.index = mcAA2.MC_FIELDVA;
    this.size = mcAA2.MC_FIELDAA.MC_FIELDXA;
  }
}
