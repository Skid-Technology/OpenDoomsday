package com.doomsdayclient.gui.click;

import com.doomsdayclient.module.FriendChangeListener;
import com.doomsdayclient.text.ProtectedString;

public final class ClickGuiFriendChangeAction implements FriendChangeListener {
  private final ClickGuiScreen clickGuiScreen;
  private final float x = 226.0F;
  private final float y = 103.0F;

  public ClickGuiFriendChangeAction(ClickGuiScreen clickGuiScreen2) {
    this.clickGuiScreen = clickGuiScreen2;
  }

  @Override
  public final void setProtectedString(ProtectedString protectedString) {
    ClickGuiScreenActionSupplier clickGuiScreenActionSupplier =
        (ClickGuiScreenActionSupplier) this.clickGuiScreen.fastHashMap3.getObject(protectedString);
    this.clickGuiScreen.settingRowPanel.containsGuiComponent(
        clickGuiScreenActionSupplier.flexPanelContainer);
    this.clickGuiScreen.fastHashMap3.findObject(protectedString);
  }

  @Override
  public final void applyProtectedString(
      ProtectedString text, ProtectedString protectedString, ProtectedString protectedString2) {
    ClickGuiScreenActionSupplier clickGuiScreenActionSupplier =
        (ClickGuiScreenActionSupplier) this.clickGuiScreen.fastHashMap3.getObject(text);
    this.clickGuiScreen.fastHashMap3.findObject(text);
    this.clickGuiScreen.fastHashMap3.createObject(protectedString, clickGuiScreenActionSupplier);
    clickGuiScreenActionSupplier.protectedString2 = protectedString2;
    clickGuiScreenActionSupplier.protectedString = protectedString;
    clickGuiScreenActionSupplier.imageButtonComponent.index18 = 1;
  }

  @Override
  public final void applyProtectedString(ProtectedString text, ProtectedString text2) {
    this.clickGuiScreen.applyFloat(
        this.x,
        this.y,
        this.clickGuiScreen.hueSaturationPanel,
        this.clickGuiScreen.settingRowPanel,
        text,
        text2);
  }
}
