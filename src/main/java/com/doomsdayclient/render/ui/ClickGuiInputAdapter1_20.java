package com.doomsdayclient.render.ui;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.gui.component.GuiActionListener;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.input.KeyboardDevice;
import com.doomsdayclient.input.MouseDevice;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.render.Terminal;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.RenderSystemSettings;
import com.doomsdayclient.render.pipeline.DrawContextHelper;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSMD;
import net.minecraft.obf.MC_CLASSVD;
import net.minecraft.obf.MC_CLASSkF;

public class ClickGuiInputAdapter1_20 extends Terminal {
  public GuiActionListener guiActionListener2;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public RenderHelper renderHelper;
  public boolean running;

  public ClickGuiInputAdapter1_20(Terminal terminal2) {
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
      this.execute31();
      this.execute31();
    }
  }

  @Override
  public void onUpdate() {
    if (this.isActive8() && this.renderHelper != null) {
      MC_CLASS6B window;
      int width2 = (window = this.mcAA.MC_METHODhB()).MC_METHODqG();
      int height = window.MC_METHODrG();
      this.renderHelper.execute6();
      this.renderHelper.applyInt(width2, height);
      this.renderHelper.execute19();
      this.renderHelper.draw();
      this.guiActionListener2.applyRenderHelper(this.renderHelper);
      this.renderHelper.execute20();
      this.renderHelper.onUpdate();
      this.renderHelper.execute8();
      DrawContextHelper.initialize();
    }
  }

  @Override
  public void setRenderHelper(RenderHelper renderHelper2) {
    this.renderHelper = renderHelper2;
    if (!this.isActive8()) {
      if (ClientState.dirty) {
        MC_CLASS6B window;
        float quotient =
            (float) (window = this.mcAA.MC_METHODhB()).MC_METHODqG() / window.MC_METHODtJ();
        renderHelper2.execute6();
        renderHelper2.applyFloat(1.0F / quotient, 1.0F / quotient, 1.0F);
        this.guiActionListener2.applyRenderHelper(renderHelper2);
        renderHelper2.execute8();
        return;
      }

      MC_CLASS6B window2;
      int width2 = (window2 = this.mcAA.MC_METHODhB()).MC_METHODqG();
      int height = window2.MC_METHODrG();
      renderHelper2.applyInt(width2, height);
      this.guiActionListener2.applyRenderHelper(renderHelper2);
      renderHelper2.onUpdate();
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

  public Object createObject(Object keyMapping) {
    return MC_CLASSkF.MC_METHODxJ(((MC_CLASSMD) keyMapping).MC_METHODwJ());
  }

  @Override
  public boolean matchesLong(
      long longValue, KeyNameRegistry keyNameRegistry, int intValue, int intValue2, int intValue3) {
    if (super.keybindSetting.getKeyNameRegistry() == keyNameRegistry && intValue == 1) {
      this.refresh();
      return false;
    } else if (KeyboardDevice.fromInt(
            ((MC_CLASSVD) this.createObject(this.mcAA.MC_FIELDxB.MC_FIELDUE)).MC_METHODcC())
        == keyNameRegistry) {
      return false;
    } else if (KeyboardDevice.fromInt(
            ((MC_CLASSVD) this.createObject(this.mcAA.MC_FIELDxB.MC_FIELDVE)).MC_METHODcC())
        == keyNameRegistry) {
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
    this.running = this.mcAA.MC_FIELDxB.MC_FIELDWE;
    this.mcAA.MC_FIELDxB.MC_FIELDWE = false;
    MC_CLASSMD.MC_METHODyJ();
  }

  @Override
  public void update() {
    this.guiActionListener2.clearState();
    this.mcAA.MC_FIELDxB.MC_FIELDWE = this.running;
    this.execute29();
    KeyboardDevice.writeLong(this.mcAA.MC_METHODhB().MC_METHODiB());
    int intValue;
    if (this.mcAA.MC_FIELDxD.MC_METHOD6H()) {
      intValue = 212995;
    } else {
      intValue = 212993;
    }

    MouseDevice.writeLong(this.mcAA.MC_METHODhB().MC_METHODiB(), intValue);
    this.mcAA.MC_FIELDxD.MC_METHODzJ();
  }

  private void execute29() {
    if (this.guiActionListener2.isActive()) {
      this.guiActionListener2.setActive(false);
      int intValue;
      if (this.mcAA.MC_FIELDxD.MC_METHOD6H()) {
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

      MouseDevice.writeLong(this.mcAA.MC_METHODhB().MC_METHODiB(), intValue);
    }
  }

  private void execute30() {
    if (!this.guiActionListener2.isActive()) {
      this.guiActionListener2.setActive(true);
      double[] doubleValues = new double[1];
      double[] doubleValues2 = new double[1];
      MouseDevice.updateLong(this.mcAA.MC_METHODhB().MC_METHODiB(), doubleValues, doubleValues2);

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

      MouseDevice.writeLong(this.mcAA.MC_METHODhB().MC_METHODiB(), 212994);
      this.guiActionListener2.applyFloat((float) doubleValues[0], (float) doubleValues2[0]);
    }
  }

  private void execute31() {
    KeyboardDevice.onLong(this.mcAA.MC_METHODhB().MC_METHODiB());
    if (this.mcAA.MC_FIELDxD.MC_METHOD6H()) {
      MouseDevice.writeLong(this.mcAA.MC_METHODhB().MC_METHODiB(), 212993);
    }

    if (this.guiActionListener2.isActive()) {
      this.execute29();
    }
  }

  @Override
  public String getString() {
    return this.mcAA.MC_FIELDXE.MC_METHOD1J();
  }

  @Override
  public void setString(String string) {
    this.mcAA.MC_FIELDXE.MC_METHOD2J(string);
  }

  @Override
  public boolean matchesKeyNameRegistry(KeyNameRegistry keyNameRegistry) {
    return KeyboardDevice.matchesLong(this.mcAA.MC_METHODhB().MC_METHODiB(), keyNameRegistry);
  }

  @Override
  public int getInt() {
    return this.mcAA.MC_METHODhB().MC_METHODqG();
  }

  @Override
  public int readInt() {
    return this.mcAA.MC_METHODhB().MC_METHODrG();
  }

  @Override
  public float readFloat() {
    return (float) this.mcAA.MC_METHODhB().MC_METHODqG() / this.mcAA.MC_METHODhB().MC_METHODtJ();
  }

  @Override
  public float buildFloat() {
    return super.moduleManager.minecraftBridge.minecraftGameBridge == null
        ? 1.0F
        : super.moduleManager.minecraftBridge.minecraftGameBridge.createFloat();
  }

  @Override
  public boolean isActive() {
    return (!(super.moduleManager.minecraftBridge.minecraftGameBridge == null)
        && (super.moduleManager.minecraftBridge.minecraftGameBridge.isActive3()));
  }
}
