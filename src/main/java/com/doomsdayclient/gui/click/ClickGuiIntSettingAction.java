package com.doomsdayclient.gui.click;

import com.doomsdayclient.gui.component.ExpandableModulePanel;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.visitor.IntSettingVisitor;
import com.doomsdayclient.util.collections.CollectionPredicate;
import java.util.Iterator;

public final class ClickGuiIntSettingAction implements IntSettingVisitor {
  private final ClickGuiScreen clickGuiScreen;

  public ClickGuiIntSettingAction(ClickGuiScreen clickGuiScreen2) {
    super();
    this.clickGuiScreen = clickGuiScreen2;
  }

  @Override
  public final void setIntSetting(IntSetting intSetting) {
    Iterator iterator = this.clickGuiScreen.fastHashMap.iterator();

    while (iterator.hasNext()) {
      ExpandableModulePanel expandableModulePanel;
      ExpandableModulePanel expandableModulePanel2 =
          expandableModulePanel =
              ((ClickGuiScreenActionConsumer) ((CollectionPredicate) iterator.next()).object2)
                  .expandableModulePanel;
      expandableModulePanel2.dispatch(
          expandableModulePanel2.getX()
              + (expandableModulePanel.getZ2() - intSetting.getIndex()) / 2.0F,
          expandableModulePanel.getY());
      expandableModulePanel.setFloat4(intSetting.getIndex());
    }
  }
}
