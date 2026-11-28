package com.doomsdayclient.gui.render;

import com.doomsdayclient.gui.atlas.AtlasDrawQuadAdapter;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSHC;
import net.minecraft.obf.MC_CLASSOC;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSYC;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASScC;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSvA;

public class UiItemRendererPotion1_9 extends UiItemRendererAdapter {
  public MC_CLASSHC mcHC;
  public MC_CLASSOC mcOC;
  public MC_CLASSAA mcAA2 = MC_CLASSAA.MC_METHODAA();
  public String string = StringTable.STR_POTION.readString();
  public String string2 = StringTable.STR_MINECRAFT_STRONG_HARMING.readString();
  public String string3 = StringTable.STR_MINECRAFT_STRONG_HEALING.readString();
  public MC_CLASSaA mcaA;
  public MC_CLASSaA mcaA2;
  public MC_CLASSaA mcaA3;

  public UiItemRendererPotion1_9(Object value) {
    super(value);
  }

  @Override
  public int getInt(Object itemStack) {
    if (this.mcHC != super.mcAA.MC_METHODZD()) {
      this.mcOC =
          (MC_CLASSOC)
              super.moduleManager.combatStateAdapter.memberAccessorBase22.readObject(
                  super.mcAA.MC_METHODZD());
      this.mcHC = super.mcAA.MC_METHODZD();
    }

    return this.mcOC.MC_METHODoE((MC_CLASSaA) itemStack, 0);
  }

  @Override
  public Object getObject() {
    return MC_CLASSYC.MC_FIELDPD;
  }

  @Override
  public Object readObject() {
    return MC_CLASSYC.MC_FIELDQD;
  }

  @Override
  public Object buildObject() {
    return MC_CLASSYC.MC_FIELDRD;
  }

  @Override
  public Object getObject(Object itemStack) {
    return this.mcAA2
        .MC_METHODZD()
        .MC_METHODNE((MC_CLASSaA) itemStack, super.mcAA.MC_FIELDlA, super.mcAA.MC_FIELDDA);
  }

  @Override
  public boolean matchesObject(Object itemStack) {
    return (((MC_CLASSaA) itemStack).MC_METHODvA() == MC_CLASSYC.MC_FIELDPD);
  }

  @Override
  public AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(Object potionEffect) {
    return (AtlasDrawQuadAdapter)
        super.hashMap.get(MC_CLASSuA.MC_METHODiE(((MC_CLASSvA) potionEffect).MC_METHODbE()));
  }

  @Override
  public void applyRenderHelper(
      RenderHelper renderHelper,
      int intValue,
      float total,
      float total2,
      float floatValue,
      float floatValue2,
      int intValue2) {
    if (intValue == MC_CLASSuA.MC_METHODiE(MC_CLASSWB.MC_FIELDeD)) {
      if (this.mcaA == null) {
        MC_CLASScC nBTTagCompound;
        (nBTTagCompound = new MC_CLASScC()).MC_METHODqE(this.string, this.string2);
        this.mcaA = new MC_CLASSaA(MC_CLASSYC.MC_FIELDOD);
        this.mcaA.MC_METHODrE(nBTTagCompound);
      }

      MC_CLASSaA mcaA4 = this.mcaA;
      this.applyRenderHelper(renderHelper, mcaA4, total, total2, floatValue, floatValue2);
    } else if (intValue == MC_CLASSuA.MC_METHODiE(MC_CLASSWB.MC_FIELDfD)) {
      if (this.mcaA2 == null) {
        MC_CLASScC nBTTagCompound2;
        (nBTTagCompound2 = new MC_CLASScC()).MC_METHODqE(this.string, this.string3);
        this.mcaA2 = new MC_CLASSaA(MC_CLASSYC.MC_FIELDOD);
        this.mcaA2.MC_METHODrE(nBTTagCompound2);
      }

      MC_CLASSaA mcaA22 = this.mcaA2;
      this.applyRenderHelper(renderHelper, mcaA22, total, total2, floatValue, floatValue2);
    } else if (intValue == MC_CLASSuA.MC_METHODiE(MC_CLASSWB.MC_FIELDgD)) {
      if (this.mcaA3 == null) {
        this.mcaA3 = new MC_CLASSaA(MC_CLASSYC.MC_FIELDhD);
      }

      MC_CLASSaA mcaA32 = this.mcaA3;
      this.applyRenderHelper(renderHelper, mcaA32, total, total2, floatValue, floatValue2);
    } else {
      AtlasDrawQuadAdapter atlasDrawQuadAdapt;
      if ((atlasDrawQuadAdapt = this.findAtlasDrawQuadAdapt(intValue)) == null) {
        this.setInt(intValue);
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
        renderHelper.writeFloat(total, total2, sum, floatValue, x, y2, z, width, intValue2);
      }
    }
  }

  @Override
  public int getInt(int intValue) {
    return MC_CLASSuA.MC_METHODFB(intValue).MC_METHODpE();
  }
}
