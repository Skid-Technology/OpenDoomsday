package com.doomsdayclient.render.ui;

import com.doomsdayclient.gui.component.GuiActionListener;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.input.KeyboardDevice;
import com.doomsdayclient.input.MouseDevice;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.render.Terminal;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.render.RenderHelper;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSRA;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class ClickGuiInputAdapterLegacy extends Terminal {
  public GuiActionListener guiActionListener2;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public int count;
  public int size;
  public int length;
  public int capacity = 1;
  public double scale;
  public double factor;
  public int offset;
  public int delay;
  public int ticks;
  public RenderHelper renderHelper;
  public MemberAccessorBase memberAccessorBase;
  public MemberAccessorBase memberAccessorBase2;
  public int color;
  public int height;
  public boolean running;
  public boolean loaded;
  public int keyCode;
  public int button;

  public ClickGuiInputAdapterLegacy(Terminal terminal2) {
    super(terminal2);
  }

  @Override
  public void execute2() {
    this.guiActionListener2 = ((Terminal) super.moduleFactory).getGuiActionListener(this);
  }

  @Override
  public void execute() {
    super.execute();
    this.setMcAA(this.mcAA);
    this.guiActionListener2.update();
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
      this.guiActionListener2.applyRenderHelper(this.renderHelper);
      this.renderHelper.onUpdate();
      this.renderHelper.execute20();
    }

    if (this.memberAccessorBase != null) {
      this.memberAccessorBase.writeObject(null, this.color);
      this.memberAccessorBase2.writeObject(null, this.height);
    }
  }

  @Override
  public void setRenderHelper(RenderHelper renderHelper2) {
    this.renderHelper = renderHelper2;
    if (!this.isActive8()) {
      renderHelper2.execute6();
      float quotient = 1.0F / this.readFloat();
      renderHelper2.applyFloat(quotient, quotient, quotient);
      this.guiActionListener2.applyRenderHelper(renderHelper2);
      renderHelper2.execute8();
    }
  }

  @Override
  public boolean matchesLong(long longValue, double doubleValue, double doubleValue2) {
    return this.guiActionListener2.supportsDouble(doubleValue, doubleValue2);
  }

  @Override
  public boolean supportsLong(long longValue, double doubleValue, double doubleValue2) {
    return this.guiActionListener2.matchesDouble(doubleValue, doubleValue2);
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
      if (!this.guiActionListener2.matchesKeyNameRegistry(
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
      return this.guiActionListener2.matchesKeyNameRegistry(keyNameRegistry, intValue);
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

    MouseDevice.getDouble(0L);
    MouseDevice.buildInt();
    MouseDevice.createInt();
    return true;
  }

  @Override
  public void execute4() {}

  @Override
  public void dispatch() {}

  @Override
  public boolean matchesLong(long longValue, int intValue, int intValue2) {
    return this.guiActionListener2.matchesInt(intValue, intValue2);
  }

  @Override
  public void tick() {
    try {
      if (this.memberAccessorBase == null) {
        this.memberAccessorBase = Reflector.createJvmMemberAccessor(Mouse.class, "x");
        this.memberAccessorBase2 = Reflector.createJvmMemberAccessor(Mouse.class, "y");
      }
    } catch (Throwable exception) {
      ClientLog.resetState();
    }

    super.moduleManager.clickGui.setBoolean(false);
    this.guiActionListener2.refresh();
    this.execute31();
    this.running = this.mcAA.MC_FIELDAA.MC_FIELDyJ;
    this.mcAA.MC_FIELDAA.MC_FIELDyJ = false;
    this.loaded = KeyboardDevice.isValid();
    KeyboardDevice.applyBoolean(true);
    this.keyCode = (int) MouseDevice.getDouble(0L);
    this.button = (int) MouseDevice.findDouble(0L);
    MC_CLASSGA.MC_METHODSN();
  }

  @Override
  public boolean isActive2() {
    if (this.memberAccessorBase != null) {
      this.color = (int) MouseDevice.getDouble(0L);
      this.height = (int) MouseDevice.findDouble(0L);
      this.memberAccessorBase.writeObject(null, this.keyCode);
      this.memberAccessorBase2.writeObject(null, this.button);
    }

    return super.isActive2();
  }

  @Override
  public void update() {
    this.guiActionListener2.clearState();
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
    return this.ticks;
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
    if (mcAA2.MC_FIELDWA != this.size
        || mcAA2.MC_FIELDVA != this.count
        || mcAA2.MC_FIELDAA.MC_FIELDXA != this.length) {
      this.offset = mcAA2.MC_FIELDVA;
      this.delay = mcAA2.MC_FIELDWA;
      this.ticks = 1;
      boolean unicode = mcAA2.MC_METHODTA();
      int guiScale = mcAA2.MC_FIELDAA.MC_FIELDXA;
      if (mcAA2.MC_FIELDAA.MC_FIELDXA == 0) {
        guiScale = 1000;
      }

      while (this.ticks < guiScale
          && this.offset / (this.ticks + 1) >= 320
          && this.delay / (this.ticks + 1) >= 240) {
        this.ticks++;
      }

      if (unicode && this.ticks % 2 != 0 && this.ticks != 1) {
        this.ticks--;
      }

      this.scale = (double) this.offset / this.ticks;
      this.factor = (double) this.delay / this.ticks;
      this.offset = MC_CLASSRA.MC_METHODlA(this.scale);
      this.delay = MC_CLASSRA.MC_METHODlA(this.factor);
    }

    this.size = mcAA2.MC_FIELDWA;
    this.count = mcAA2.MC_FIELDVA;
    this.length = mcAA2.MC_FIELDAA.MC_FIELDXA;
  }
}
