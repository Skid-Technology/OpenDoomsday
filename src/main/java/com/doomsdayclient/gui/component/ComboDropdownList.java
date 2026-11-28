package com.doomsdayclient.gui.component;

import java.util.ArrayList;

public final class ComboDropdownList extends FlowContainerComponent {
  private ArrayList arrayList = new ArrayList();
  private ComboBoxComponent comboBoxComponent;
  private float speed;

  public ComboDropdownList(
      ComboBoxComponent comboBoxComponent2,
      float floatValue,
      float floatValue2,
      float floatValue3) {
    this.updateFloat(0.0F, floatValue, floatValue2, floatValue3);
    this.comboBoxComponent = comboBoxComponent2;
    super.active = false;
  }

  public final boolean matchesComboOptionItem(ComboOptionItem comboOptionItem) {
    return this.matchesGuiComponent(comboOptionItem);
  }

  public final int getInt() {
    return this.arrayList.size();
  }

  public final ComboSelectionListener getComboSelectionList(int arrayListIndex) {
    return arrayListIndex >= 0 && arrayListIndex < this.arrayList.size()
        ? (ComboSelectionListener) this.arrayList.get(arrayListIndex)
        : null;
  }

  public final int getInt(ComboSelectionListener comboSelectionListener) {
    for (int arrayListIndex = 0; arrayListIndex < this.arrayList.size(); arrayListIndex++) {
      if (this.arrayList.get(arrayListIndex) == comboSelectionListener) {
        return arrayListIndex;
      }
    }

    return -1;
  }

  @Override
  public final void e_() {
    super.e_();
    if (super.active) {
      this.speed = this.getZ2();
      float floatValue = this.getFloat13();
      if (this.getZ2() < floatValue) {
        this.setFloat4(floatValue);
        return;
      }
    } else if (this.speed != 0.0F) {
      this.setFloat4(this.speed);
    }
  }

  public final float getFloat13() {
    float floatValue = 0.0F;

    for (int arrayListIndex = 0; arrayListIndex < this.arrayList.size(); arrayListIndex++) {
      GuiComponent listItemComponent;
      if ((listItemComponent = (GuiComponent) this.arrayList.get(arrayListIndex))
          instanceof ListItemComponent) {
        ListItemComponent listItemComponent2;
        float floatValue2 =
            (listItemComponent2 = (ListItemComponent) listItemComponent)
                .getAbstractFontRenderer()
                .getFloat(listItemComponent2.getProtectedCharSequence());
        float x2 = 0.0F;
        if (listItemComponent2.getDialogModalOverlay() != null) {
          x2 = listItemComponent2.getDialogModalOverlay().x;
          float z2 = listItemComponent2.getDialogModalOverlay().z;
          if (x2 != 0.0F && z2 == 0.0F) {
            x2 = 0.0F + (x2 + x2);
          } else {
            x2 = 0.0F + (x2 + z2);
          }
        }

        if ((floatValue2 = floatValue2 + (listItemComponent2.getFloat7() + x2)) > floatValue) {
          floatValue = floatValue2;
        }
      }
    }

    return floatValue;
  }

  @Override
  public final boolean matchesGuiComponent(GuiComponent comboSelectionListener) {
    if (super.matchesGuiComponent(comboSelectionListener)) {
      if (comboSelectionListener instanceof ComboSelectionListener) {
        ComboSelectionListener comboSelectionListener2;
        (comboSelectionListener2 = (ComboSelectionListener) comboSelectionListener)
            .setComboBoxComponent(this.comboBoxComponent);
        this.arrayList.add(comboSelectionListener2);
        if (comboSelectionListener.getDialogModalOverlay() == null) {
          comboSelectionListener.setDialogModalOverlay(this.comboBoxComponent.dialogModalOverlay2);
        }

        HoverableComponent hoverableComponent;
        if (comboSelectionListener instanceof HoverableComponent
            && this.comboBoxComponent.getAbstractFontRenderer() != null
            && (hoverableComponent = (HoverableComponent) comboSelectionListener)
                    .getAbstractFontRenderer()
                == null) {
          hoverableComponent.setAbstractFontRender(
              this.comboBoxComponent.getAbstractFontRenderer());
        }

        this.execute2();
      }

      return true;
    } else {
      return false;
    }
  }

  private void execute2() {
    for (int index17 = 0; index17 < this.arrayList.size() - 1; index17++) {
      GuiComponent guiComponent;
      if ((guiComponent = (GuiComponent) this.arrayList.get(index17)).getAccountStatusHeader()
          == this.comboBoxComponent.getAccountStatusHeader3()) {
        guiComponent.setAccountStatusHeade(null);
      }
    }

    ((GuiComponent) this.arrayList.get(this.arrayList.size() - 1))
        .setAccountStatusHeade(this.comboBoxComponent.getAccountStatusHeader3());
  }

  @Override
  public final boolean supportsGuiComponent(GuiComponent comboSelectionListener) {
    if (super.supportsGuiComponent(comboSelectionListener)) {
      if (comboSelectionListener instanceof ComboSelectionListener) {
        ComboSelectionListener comboSelectionListener2;
        (comboSelectionListener2 = (ComboSelectionListener) comboSelectionListener)
            .setComboBoxComponent(this.comboBoxComponent);
        this.arrayList.add(comboSelectionListener2);
        this.execute2();
      }

      return true;
    } else {
      return false;
    }
  }

  @Override
  public final boolean containsGuiComponent(GuiComponent comboSelectionListener) {
    if (super.containsGuiComponent(comboSelectionListener)) {
      if (comboSelectionListener instanceof ComboSelectionListener) {
        ComboSelectionListener comboSelectionListener2;
        (comboSelectionListener2 = (ComboSelectionListener) comboSelectionListener)
            .setComboBoxComponent(null);
        this.arrayList.remove(comboSelectionListener2);
        this.execute2();
      }

      return true;
    } else {
      return false;
    }
  }
}
