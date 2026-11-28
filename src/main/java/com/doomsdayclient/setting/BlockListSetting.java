package com.doomsdayclient.setting;

import com.doomsdayclient.gui.click.BlockListSettingAction;
import com.doomsdayclient.setting.visitor.BlockListSettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.FastArrayList;

public class BlockListSetting extends Setting {
  private ProtectedString protectedString4 = ProtectedString.PROTECTED_STRING2;
  private ProtectedString protectedString5 = ProtectedString.PROTECTED_STRING2;
  public FastArrayList fastArrayList2 = new FastArrayList(2);

  public BlockListSetting(ProtectedString text) {
    super(text);
  }

  private void setBlockListSettingAc(BlockListSettingAction blockListSettingAc) {
    for (int index = 0; index < this.fastArrayList2.getIndex(); index++) {
      BlockListSettingVisitor blockListSettingVisitor;
      if ((blockListSettingVisitor = (BlockListSettingVisitor) this.fastArrayList2.getObject(index))
          != blockListSettingAc) {
        blockListSettingVisitor.setBlockListSetting(this);
      }
    }
  }

  public final BlockListSetting appendProtectedString2(ProtectedString protectedString52) {
    this.protectedString5 = protectedString52;
    if (!super.enabled) {
      this.protectedString4 = protectedString52;
    }

    return this;
  }

  @Override
  public final void update() {
    this.protectedString4 = this.protectedString5;
    this.setBlockListSettingAc(null);
  }

  @Override
  public final void setObject(Object protectedString6) {
    if (protectedString6 != null) {
      if (protectedString6 instanceof ProtectedString) {
        ProtectedString protectedString = (ProtectedString) protectedString6;
        this.protectedString4 = protectedString;
        super.enabled = true;
        this.setBlockListSettingAc(null);
        return;
      }

      String text = protectedString6.toString();
      this.protectedString4 = new ProtectedString(text);
    }
  }

  public final void applyProtectedString(
      ProtectedString protectedString42, BlockListSettingAction blockListSettingAction) {
    this.protectedString4 = protectedString42;
    super.enabled = true;
    this.setBlockListSettingAc(blockListSettingAction);
  }

  public final BlockListSetting build(ModeSetting modeSetting, int... integers) {
    return (BlockListSetting) super.configure(modeSetting, integers);
  }

  public final BlockListSetting append2(ModeSetting modeSetting, int... integers) {
    return (BlockListSetting) super.append(modeSetting, integers);
  }

  public final ProtectedString getProtectedString() {
    return this.protectedString4;
  }

  @Override
  public final Object getObject() {
    if (this.protectedString4 == null) {
      return null;
    } else {
      return this.protectedString4.getInt() > 512
          ? this.protectedString4.append(0, 512)
          : this.protectedString4;
    }
  }

  @Override
  public final Setting appendByte(byte byteValue) {
    return (BlockListSetting) super.appendByte(byteValue);
  }

  @Override
  public final Setting append(BooleanSetting booleanSetting, boolean flag) {
    return (BlockListSetting) super.append(booleanSetting, flag);
  }

  @Override
  public final Setting configure(BooleanSetting booleanSetting, boolean flag) {
    return (BlockListSetting) super.configure(booleanSetting, flag);
  }

  @Override
  public final Setting withProtectedString(ProtectedString text) {
    return (BlockListSetting) super.withProtectedString(text);
  }
}
