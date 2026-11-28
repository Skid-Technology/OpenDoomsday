package com.doomsdayclient.gui.render;

import com.doomsdayclient.gui.atlas.AtlasDrawQuadAdapter;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASS_A;

public class UiItemRendererPotion1_8_9 extends UiItemRendererAdapter {
  public MC_CLASSAA mcAA2 = MC_CLASSAA.MC_METHODAA();
  public String string = StringTable.STR_POTION.readString();
  public String string2 = StringTable.STR_MINECRAFT_STRONG_HARMING.readString();
  public String string3 = StringTable.STR_MINECRAFT_STRONG_HEALING.readString();
  public MC_CLASSNA mcNA;
  public MC_CLASSNA mcNA2;
  public MC_CLASSNA mcNA3;

  public UiItemRendererPotion1_8_9(Object value) {
    super(value);
  }

  @Override
  public int getInt(Object value) {
    return -1;
  }

  @Override
  public boolean matchesObject(Object itemStack) {
    return MC_CLASS_A.MC_METHODyB(((MC_CLASSNA) itemStack).MC_METHOD0A());
  }

  @Override
  public Object readObject() {
    return null;
  }

  @Override
  public Object getObject() {
    return null;
  }

  @Override
  public Object buildObject() {
    return null;
  }

  @Override
  public Object getObject(Object itemStack) {
    return this.mcAA2.MC_METHODCB().MC_METHODDB().MC_METHODEB((MC_CLASSNA) itemStack);
  }

  @Override
  public AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(Object potionEffect) {
    return (AtlasDrawQuadAdapter) super.hashMap.get(((MC_CLASSVA) potionEffect).MC_METHODTB());
  }

  @Override
  public void applyRenderHelper(
      RenderHelper renderHelper,
      int potionTypeIndex,
      float total,
      float total2,
      float floatValue,
      float floatValue2,
      int intValue) {
    MC_CLASSTA potion;
    if (!(potion = MC_CLASSTA.MC_FIELDMB[potionTypeIndex]).MC_METHODUB()) {
      if (potion == MC_CLASSTA.MC_FIELDPB) {
        if (this.mcNA == null) {
          MC_CLASSIB nBTTagCompound;
          (nBTTagCompound = new MC_CLASSIB()).MC_METHODhB(this.string, this.string2);
          this.mcNA = new MC_CLASSNA(A.MC_FIELD8A);
          this.mcNA.MC_METHODiB(nBTTagCompound);
        }

        MC_CLASSNA mcNA4 = this.mcNA;
        this.applyRenderHelper(renderHelper, mcNA4, total, total2, floatValue, floatValue2);
        return;
      }

      if (potion == MC_CLASSTA.MC_FIELDQB) {
        if (this.mcNA2 == null) {
          MC_CLASSIB nBTTagCompound2;
          (nBTTagCompound2 = new MC_CLASSIB()).MC_METHODhB(this.string, this.string3);
          this.mcNA2 = new MC_CLASSNA(A.MC_FIELD8A);
          this.mcNA2.MC_METHODiB(nBTTagCompound2);
        }

        MC_CLASSNA mcNA22 = this.mcNA2;
        this.applyRenderHelper(renderHelper, mcNA22, total, total2, floatValue, floatValue2);
        return;
      }

      if (potion == MC_CLASSTA.MC_FIELDRB) {
        if (this.mcNA3 == null) {
          this.mcNA3 = new MC_CLASSNA(A.MC_FIELDSB);
        }

        MC_CLASSNA mcNA32 = this.mcNA3;
        this.applyRenderHelper(renderHelper, mcNA32, total, total2, floatValue, floatValue2);
        return;
      }
    }

    AtlasDrawQuadAdapter atlasDrawQuadAdapt;
    if ((atlasDrawQuadAdapt = this.findAtlasDrawQuadAdapt(potionTypeIndex)) == null) {
      this.setInt(potionTypeIndex);
    } else {
      atlasDrawQuadAdapt.flags = 0;
      float floatValue3 = 1.0F;
      float floatValue4 = 1.0F;
      if (floatValue > 0.0F && floatValue2 > 0.0F) {
        floatValue3 = floatValue / (18.0F * this.getX());
        floatValue4 = floatValue2 / (18.0F * this.getX());
      }

      total += atlasDrawQuadAdapt.port * floatValue3;
      total2 += atlasDrawQuadAdapt.code * floatValue4;
      float sum = total + atlasDrawQuadAdapt.codePoint * floatValue3;
      floatValue = total2 + atlasDrawQuadAdapt.separator * floatValue4;
      float width = atlasDrawQuadAdapt.width;
      float z = atlasDrawQuadAdapt.z;
      float y2 = atlasDrawQuadAdapt.y;
      float x = atlasDrawQuadAdapt.x;
      renderHelper.writeFloat(total, total2, sum, floatValue, x, y2, z, width, intValue);
    }
  }

  @Override
  public int getInt(int potionTypeIndex) {
    return MC_CLASSTA.MC_FIELDMB[potionTypeIndex].MC_METHODgB();
  }
}
