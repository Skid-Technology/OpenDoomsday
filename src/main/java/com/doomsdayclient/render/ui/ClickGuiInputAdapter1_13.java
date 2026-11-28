package com.doomsdayclient.render.ui;

import com.doomsdayclient.gui.component.GuiActionListener;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.input.KeyboardDevice;
import com.doomsdayclient.input.MouseDevice;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.render.Terminal;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.RenderSystemSettings;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSGA;

public class ClickGuiInputAdapter1_13 extends Terminal {
  public GuiActionListener guiActionListener2;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public RenderHelper renderHelper;
  public boolean running;

  public ClickGuiInputAdapter1_13(Terminal terminal2) {
    super(terminal2);
  }

  @Override
  public void execute2() {
    this.guiActionListener2 = ((Terminal) super.moduleFactory).getGuiActionListener(this);
  }

  @Override
  public void execute() {
    super.execute();
    this.guiActionListener2.update();
    if (this.isSupported()) {
      ;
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

  public Object createObject(Object keyBinding) {
    return MC_CLASSGA.MC_METHODbO(((MC_CLASSEA) keyBinding).MC_METHODaO());
  }

  @Override
  public boolean matchesLong(
      long longValue, KeyNameRegistry keyNameRegistry, int intValue, int intValue2, int intValue3) {
    if (super.keybindSetting.getKeyNameRegistry() == keyNameRegistry && intValue == 1) {
      this.refresh();
      return false;
    } else if (((MC_CLASSFA) this.createObject(this.mcAA.MC_FIELDEA.MC_FIELDUK)).MC_METHODCA()
        == keyNameRegistry.index) {
      return false;
    } else if (((MC_CLASSFA) this.createObject(this.mcAA.MC_FIELDEA.MC_FIELDoJ)).MC_METHODCA()
        == keyNameRegistry.index) {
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
  public boolean matchesLong(long longValue, int intValue, int intValue2) {
    return this.guiActionListener2.matchesInt(intValue, intValue2);
  }

  @Override
  public void tick() {
    super.moduleManager.clickGui.setBoolean(false);
    this.guiActionListener2.refresh();
    this.execute31();
    this.running = this.mcAA.MC_FIELDEA.MC_FIELDVK;
    this.mcAA.MC_FIELDEA.MC_FIELDVK = false;
    MC_CLASSEA.MC_METHODdO();
  }

  @Override
  public void update() {
    this.guiActionListener2.clearState();
    this.mcAA.MC_FIELDEA.MC_FIELDVK = this.running;
    this.execute29();
    int intValue;
    if (this.mcAA.MC_FIELDoG.MC_METHODEM()) {
      intValue = 212995;
    } else {
      intValue = 212993;
    }

    MouseDevice.writeLong(this.mcAA.MC_FIELDUA.MC_METHODSA(), intValue);
    this.mcAA.MC_FIELDoG.MC_METHODcO();
    super.moduleManager.tick();
  }

  private void execute29() {
    if (this.guiActionListener2.isActive()) {
      this.guiActionListener2.setActive(false);
      int intValue;
      if (this.mcAA.MC_FIELDoG.MC_METHODEM()) {
        intValue = 212995;
      } else {
        intValue = 212993;
      }

      try {
        for (int index2 = RenderSystemSettings.compactArrayList.getIndex() - 1;
            index2 >= 0;
            index2 += -1) {
          RenderSystemSettings renderSystemSettings =
              (RenderSystemSettings) RenderSystemSettings.compactArrayList.getObject(index2);
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }

      MouseDevice.writeLong(this.mcAA.MC_FIELDUA.MC_METHODSA(), intValue);
    }
  }

  private void execute30() {
    if (!this.guiActionListener2.isActive()) {
      this.guiActionListener2.setActive(true);
      double[] doubleValues = new double[1];
      double[] doubleValues2 = new double[1];
      MouseDevice.updateLong(this.mcAA.MC_FIELDUA.MC_METHODSA(), doubleValues, doubleValues2);

      try {
        for (int index2 = RenderSystemSettings.compactArrayList.getIndex() - 1;
            index2 >= 0;
            index2 += -1) {
          RenderSystemSettings renderSystemSettings =
              (RenderSystemSettings) RenderSystemSettings.compactArrayList.getObject(index2);
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }

      MouseDevice.writeLong(this.mcAA.MC_FIELDUA.MC_METHODSA(), 212994);
      this.guiActionListener2.applyFloat((float) doubleValues[0], (float) doubleValues2[0]);
    }
  }

  private void execute31() {
    if (this.mcAA.MC_FIELDoG.MC_METHODEM()) {
      MouseDevice.writeLong(this.mcAA.MC_FIELDUA.MC_METHODSA(), 212993);
    }

    if (this.guiActionListener2.isActive()) {
      this.execute29();
    }
  }

  @Override
  public String getString() {
    return this.mcAA.MC_FIELD4C.MC_METHODlD();
  }

  @Override
  public void setString(String string) {
    this.mcAA.MC_FIELD4C.MC_METHODmD(string);
  }

  @Override
  public boolean matchesKeyNameRegistry(KeyNameRegistry keyNameRegistry) {
    return KeyboardDevice.matchesLong(this.mcAA.MC_FIELDUA.MC_METHODSA(), keyNameRegistry);
  }

  @Override
  public int getInt() {
    return this.mcAA.MC_FIELDUA.MC_METHODBE();
  }

  @Override
  public int readInt() {
    return this.mcAA.MC_FIELDUA.MC_METHODCE();
  }

  @Override
  public float readFloat() {
    return (float) this.mcAA.MC_FIELDUA.MC_METHODfA();
  }

  @Override
  public float buildFloat() {
    return (float) this.mcAA.MC_FIELDEA.MC_FIELDWK;
  }

  @Override
  public boolean isActive() {
    return false;
  }
}
