package com.doomsdayclient.gui.component;

import com.doomsdayclient.gui.click.GuiActionListenerAction;
import com.doomsdayclient.gui.click.GuiActionListenerPanelLayoutAction;
import com.doomsdayclient.gui.render.UiItemRenderer;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.theme.DialogStylePalette;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.font.BitmapFontRenderer;
import com.doomsdayclient.text.ProtectedString;

public interface GuiActionListener {
  void setUiRenderHelper(UiRenderHelper uiRenderHelper);

  void setRenderHelper(RenderHelper renderHelper);

  GuiActionListenerEntry getGuiActionListenerEntry();

  float getFloat();

  void setGuiActionListenerEntry(GuiActionListenerEntry guiActionListenerEntry);

  void setGuiComponent(GuiComponent guiComponent);

  void setFlexPanelContainer(FlexPanelContainer flexPanelContainer);

  float readFloat();

  float buildFloat();

  int getInt();

  int readInt();

  void applyGuiComponent(GuiComponent guiComponent);

  boolean isActive();

  void setActive(boolean active);

  void applyFloat(float floatValue, float floatValue2);

  void update();

  boolean matchesDouble(double doubleValue, double doubleValue2);

  boolean matchesKeyNameRegistry(
      KeyNameRegistry keyNameRegistry, int intValue, int intValue2, int intValue3);

  boolean matchesInt(int intValue, int intValue2);

  boolean supportsDouble(double doubleValue, double doubleValue2);

  boolean matchesKeyNameRegistry(KeyNameRegistry keyNameRegistry, int intValue);

  boolean isValid();

  boolean isReady();

  boolean matchesKeyNameRegistry(KeyNameRegistry keyNameRegistry);

  String getString();

  void setString(String string);

  void applyProtectedString(ProtectedString text, float floatValue, float floatValue2);

  void applyProtectedString(ProtectedString text, int intValue, int intValue2);

  void setBitmapFontRenderer(BitmapFontRenderer bitmapFontRenderer);

  void refresh();

  void clearState();

  void reset2();

  ListItemComponent getListItemComponent();

  void setGuiActionListenerP(GuiActionListenerPanelLayoutAction guiActionListenerP);

  void setGuiActionListenerA(GuiActionListenerAction guiActionListenerA);

  void onGuiComponent(GuiComponent guiComponent);

  GuiComponent getGuiComponent4();

  void reset3();

  GuiComponent getGuiComponent5();

  FlowContainerComponent getFlowContainerComponent2();

  void setFlowContainerCompo(FlowContainerComponent flowContainerCompo);

  void reset4();

  void setDialogStylePalette(DialogStylePalette dialogStylePalette);

  void applyFlexPanelContainer(FlexPanelContainer flexPanelContainer);

  boolean isSupported();

  void setTextFieldComponent(TextFieldComponent textFieldComponent);

  void applyRenderHelper(RenderHelper renderHelper);

  UiItemRenderer getUiItemRenderer(float floatValue);

  int buildInt();

  PopupMenuOverlay getPopupMenuOverlay(int intValue);

  int getInt(int intValue);

  boolean canRun();

  double getMinX();

  double getMinY();
}
