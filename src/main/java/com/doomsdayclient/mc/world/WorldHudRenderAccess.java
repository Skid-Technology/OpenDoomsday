package com.doomsdayclient.mc.world;

import com.doomsdayclient.MinecraftVersionEntry;
import com.doomsdayclient.mc.combat.DamageSourceAccess;
import com.doomsdayclient.mc.inventory.InventoryClickTransaction;
import com.doomsdayclient.mc.physics.BoundingBoxAccess;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.render.texture.DynamicTexture;
import com.doomsdayclient.text.ProtectedAppendable;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.Iterator;
import java.util.function.Consumer;
import net.minecraft.obf.MC_CLASS2I;
import net.minecraft.obf.MC_CLASS3I;
import net.minecraft.obf.MC_CLASS4I;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS8I;
import net.minecraft.obf.MC_CLASS9I;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSII;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSJI;
import net.minecraft.obf.MC_CLASSPC;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSVF;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSWD;
import net.minecraft.obf.MC_CLASSXI;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSdG;
import net.minecraft.obf.MC_CLASShG;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSlC;
import net.minecraft.obf.MC_CLASSpH;
import net.minecraft.obf.MC_CLASSpI;
import net.minecraft.obf.MC_CLASSxI;

public abstract class WorldHudRenderAccess extends DamageSourceAccess implements Consumer {
  private static MC_CLASSAA mcAA3 = MC_CLASSAA.MC_METHODuA();
  private MinecraftVersionEntry minecraftVersionEntry =
      MinecraftVersionEntry.getMinecraftVersionEn(MC_CLASSRD.MC_FIELDUH);
  private MinecraftVersionEntry minecraftVersionEntry2 =
      MinecraftVersionEntry.getMinecraftVersionEn(MC_CLASSRD.MC_FIELD$J);
  public static final MC_CLASS6C[] MC6CS =
      new MC_CLASS6C[] {
        MC_CLASSRD.MC_FIELDzH,
        MC_CLASSRD.MC_FIELD1H,
        MC_CLASSRD.MC_FIELD2H,
        MC_CLASSRD.MC_FIELD4H,
        MC_CLASSRD.MC_FIELD5H,
        MC_CLASSRD.MC_FIELD3H
      };
  public static final MC_CLASS6C[] MC6CS2 =
      new MC_CLASS6C[] {
        MC_CLASSRD.MC_FIELD$J,
        MC_CLASSRD.MC_FIELD_J,
        MC_CLASSRD.MC_FIELDAK,
        MC_CLASSRD.MC_FIELDBK,
        MC_CLASSRD.MC_FIELDCK,
        MC_CLASSRD.MC_FIELDDK
      };
  public static final MC_CLASS6C[] MC6CS3 =
      new MC_CLASS6C[] {
        MC_CLASSRD.MC_FIELDjF,
        MC_CLASSRD.MC_FIELDiF,
        MC_CLASSRD.MC_FIELDlF,
        MC_CLASSRD.MC_FIELDkF,
        MC_CLASSRD.MC_FIELDhF,
        MC_CLASSRD.MC_FIELDrH,
        MC_CLASSRD.MC_FIELDcF,
        MC_CLASSRD.MC_FIELDbF,
        MC_CLASSRD.MC_FIELDeF,
        MC_CLASSRD.MC_FIELDdF,
        MC_CLASSRD.MC_FIELDaF,
        MC_CLASSRD.MC_FIELDsH,
        MC_CLASSRD.MC_FIELDpF,
        MC_CLASSRD.MC_FIELDoF,
        MC_CLASSRD.MC_FIELDrF,
        MC_CLASSRD.MC_FIELDqF,
        MC_CLASSRD.MC_FIELDnF,
        MC_CLASSRD.MC_FIELDtH,
        MC_CLASSRD.MC_FIELDvF,
        MC_CLASSRD.MC_FIELDuF,
        MC_CLASSRD.MC_FIELDxF,
        MC_CLASSRD.MC_FIELDwF,
        MC_CLASSRD.MC_FIELDtF,
        MC_CLASSRD.MC_FIELDuH
      };
  public static final MC_CLASS6C[] MC6CS4 =
      new MC_CLASS6C[] {
        MC_CLASSRD.MC_FIELD$J,
        MC_CLASSRD.MC_FIELD_J,
        MC_CLASSRD.MC_FIELDAK,
        MC_CLASSRD.MC_FIELDBK,
        MC_CLASSRD.MC_FIELDCK,
        MC_CLASSRD.MC_FIELDDK,
        MC_CLASSRD.MC_FIELDUH,
        MC_CLASSRD.MC_FIELDTH,
        MC_CLASSRD.MC_FIELD6F,
        MC_CLASSRD.MC_FIELD5F,
        MC_CLASSRD.MC_FIELD4F,
        MC_CLASSRD.MC_FIELDVH,
        MC_CLASSRD.MC_FIELDgH,
        MC_CLASSRD.MC_FIELDfH,
        MC_CLASSRD.MC_FIELDeH,
        MC_CLASSRD.MC_FIELDcH,
        MC_CLASSRD.MC_FIELDbH,
        MC_CLASSRD.MC_FIELDhH,
        MC_CLASSRD.MC_FIELDYH,
        MC_CLASSRD.MC_FIELD8F,
        MC_CLASSRD.MC_FIELD0F,
        MC_CLASSRD.MC_FIELD9F,
        MC_CLASSRD.MC_FIELD7F,
        MC_CLASSRD.MC_FIELDZH
      };
  public final int index = MC_CLASSVF.MC_FIELDZF.MC_METHODMS(36);
  public final int count = MC_CLASSVF.MC_FIELDgF.MC_METHODMS(36);
  public final int size = MC_CLASSVF.MC_FIELDmF.MC_METHODMS(36);
  public final int length = MC_CLASSVF.MC_FIELDsF.MC_METHODMS(36);
  public MC_CLASS2I mc2I = new MC_CLASS2I();
  public MC_CLASS3I mc3I;
  public final ProtectedAppendable protectedAppendable = new ProtectedAppendable();

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object serverboundContainerClickPacket) {
    MC_CLASSlC serverboundContainerClickPacket2 = (MC_CLASSlC) serverboundContainerClickPacket;
    return new InventoryClickTransaction(
        serverboundContainerClickPacket2.MC_METHODVM(),
        serverboundContainerClickPacket2.MC_METHODNS(),
        serverboundContainerClickPacket2.MC_METHODOS(),
        serverboundContainerClickPacket2.MC_METHODcB().ordinal(),
        mcAA3.MC_FIELDWA);
  }

  @Override
  public int findInt(Object itemStack) {
    MC_CLASS_A itemStack2 = (MC_CLASS_A) itemStack;
    if (this.isValidObject(itemStack2)) {
      MC_CLASS6C item;
      if ((item = itemStack2.MC_METHODlB()) == MC_CLASSRD.MC_FIELDtF
          || item == MC_CLASSRD.MC_FIELDhF
          || item == MC_CLASSRD.MC_FIELDaF
          || item == MC_CLASSRD.MC_FIELDnF) {
        return 5;
      } else if (item == MC_CLASSRD.MC_FIELDuF
          || item == MC_CLASSRD.MC_FIELDiF
          || item == MC_CLASSRD.MC_FIELDbF
          || item == MC_CLASSRD.MC_FIELDoF) {
        return 4;
      } else if (item == MC_CLASSRD.MC_FIELDwF
          || item == MC_CLASSRD.MC_FIELDkF
          || item == MC_CLASSRD.MC_FIELDdF
          || item == MC_CLASSRD.MC_FIELDqF) {
        return 3;
      } else if (item == MC_CLASSRD.MC_FIELDxF
          || item == MC_CLASSRD.MC_FIELDlF
          || item == MC_CLASSRD.MC_FIELDeF
          || item == MC_CLASSRD.MC_FIELDrF) {
        return 2;
      } else {
        return item != MC_CLASSRD.MC_FIELDuH
                && item != MC_CLASSRD.MC_FIELDrH
                && item != MC_CLASSRD.MC_FIELDsH
                && item != MC_CLASSRD.MC_FIELDtH
            ? 0
            : 6;
      }
    } else if (this.containsObject(itemStack2)) {
      return (int)
          super.moduleManager.minecraftBridge.minecraftGameBridge.getDouble(
              itemStack2.MC_METHODlB());
    } else if (BoundingBoxAccess.matchesObject6(itemStack2.MC_METHODlB())) {
      MC_CLASS6C item2 = itemStack2.MC_METHODlB();
      MC_CLASS_A mc_A = (MC_CLASS_A) this.minecraftVersionEntry.getMc_A();
      if (item2.MC_METHODPS(itemStack2, MC_CLASSWD.MC_FIELDEK.MC_METHODVG())
          > mc_A.MC_METHODlB().MC_METHODPS(mc_A, MC_CLASSWD.MC_FIELDEK.MC_METHODVG())) {
        return 6;
      } else if (itemStack2.MC_METHODlB() == MC_CLASSRD.MC_FIELDUH) {
        return 5;
      } else if (itemStack2.MC_METHODlB() == MC_CLASSRD.MC_FIELD6F) {
        return 4;
      } else {
        return itemStack2.MC_METHODlB() == MC_CLASSRD.MC_FIELDTH ? 2 : 1;
      }
    } else if (this.matchesObject2(itemStack2)) {
      MC_CLASS6C item3 = itemStack2.MC_METHODlB();
      MC_CLASS_A mc_A2 = (MC_CLASS_A) this.minecraftVersionEntry2.getMc_A();
      if (item3.MC_METHODPS(itemStack2, MC_CLASSWD.MC_FIELD7B.MC_METHODVG())
          > mc_A2.MC_METHODlB().MC_METHODPS(mc_A2, MC_CLASSWD.MC_FIELD7B.MC_METHODVG())) {
        return 6;
      } else if (itemStack2.MC_METHODlB() == MC_CLASSRD.MC_FIELD$J) {
        return 5;
      } else if (itemStack2.MC_METHODlB() == MC_CLASSRD.MC_FIELDAK) {
        return 4;
      } else {
        return itemStack2.MC_METHODlB() == MC_CLASSRD.MC_FIELD_J ? 2 : 1;
      }
    } else {
      return 0;
    }
  }

  @Override
  public int getInt(Object abstractTexture) {
    return getInt(((MC_CLASSXI) abstractTexture).MC_METHODQS());
  }

  private static int getInt(MC_CLASSWC glTexture) {
    if (glTexture instanceof MC_CLASSdG) {
      return ((MC_CLASSdG) glTexture).MC_METHODvL();
    } else {
      DynamicTexture dynamicTexture;
      return (dynamicTexture = DynamicTexture.getDynamicTexture()) != null
          ? dynamicTexture.getInt(glTexture)
          : ((MC_CLASSdG) glTexture).MC_METHODvL();
    }
  }

  @Override
  public void update() {}

  @Override
  public boolean containsObject(Object item) {
    if (item instanceof MC_CLASS_A) {
      item = ((MC_CLASS_A) item).MC_METHODlB();
    }

    return (UnsafeMemory.createInt(MC6CS, item) >= 0);
  }

  @Override
  public boolean matchesObject2(Object item) {
    if (item instanceof MC_CLASS_A) {
      item = ((MC_CLASS_A) item).MC_METHODlB();
    }

    return (UnsafeMemory.createInt(MC6CS2, item) >= 0);
  }

  @Override
  public boolean isValidObject(Object item) {
    if (item instanceof MC_CLASS_A) {
      MC_CLASSJI equippable = (MC_CLASSJI) ((MC_CLASS_A) item).MC_METHODOQ(MC_CLASSII.MC_FIELD7H);
      item = ((MC_CLASS_A) item).MC_METHODlB();
      MC_CLASSVF equipmentSlot;
      if (equippable != null
          && item != MC_CLASSRD.MC_FIELD8H
          && item != MC_CLASSRD.MC_FIELDfF
          && item != MC_CLASSRD.MC_FIELD9H
          && item != MC_CLASSRD.MC_FIELD0H
          && item != MC_CLASSRD.MC_FIELD$H
          && item != MC_CLASSRD.MC_FIELD_H
          && item != MC_CLASSRD.MC_FIELDAI
          && ((equipmentSlot = equippable.MC_METHODRQ()) == MC_CLASSVF.MC_FIELDgF
              || equipmentSlot == MC_CLASSVF.MC_FIELDmF
              || equipmentSlot == MC_CLASSVF.MC_FIELDZF
              || equipmentSlot == MC_CLASSVF.MC_FIELDsF)) {
        return true;
      }
    }

    return (UnsafeMemory.createInt(MC6CS3, item) >= 0);
  }

  @Override
  public boolean checkObject(Object item) {
    if (item instanceof MC_CLASS_A) {
      item = ((MC_CLASS_A) item).MC_METHODlB();
    }

    return (UnsafeMemory.createInt(MC6CS4, item) >= 0);
  }

  @Override
  public Object getObject(Object player) {
    return ((MC_CLASSkA) player).MC_METHODbD().MC_METHOD9D(this.index);
  }

  @Override
  public Object findObject(Object player) {
    return ((MC_CLASSkA) player).MC_METHODbD().MC_METHOD9D(this.count);
  }

  @Override
  public Object fromObject(Object player) {
    return ((MC_CLASSkA) player).MC_METHODbD().MC_METHOD9D(this.size);
  }

  @Override
  public Object parseObject(Object player) {
    return ((MC_CLASSkA) player).MC_METHODbD().MC_METHOD9D(this.length);
  }

  @Override
  public void applyObject(Object itemStack, int intValue) {
    ((MC_CLASS_A) itemStack).MC_METHODRS(MC_CLASSII.MC_FIELDsJ, new MC_CLASSpI(intValue));
  }

  @Override
  public void applyObject(
      Object entity,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      int intValue) {
    ((MC_CLASSVA) entity)
        .MC_METHODTD(
            new MC_CLASSDA(doubleValue, doubleValue2, doubleValue3), floatValue, floatValue2);
  }

  @Override
  public int getInt() {
    return mcAA3.MC_FIELDWA.MC_METHOD8D().MC_METHODSS();
  }

  @Override
  public void setInt(int intValue) {
    mcAA3.MC_FIELDWA.MC_METHOD8D().MC_METHODTS(intValue);
  }

  @Override
  public final boolean supportsObject(Object abstractArrow) {
    return (!(((MC_CLASSPC) abstractArrow).MC_METHODUS()));
  }

  @Override
  public double findDouble(Object item) {
    item = ((MC_CLASS_A) item).MC_METHODlB();
    double total = mcAA3.MC_FIELDWA.MC_METHODVS(MC_CLASSpH.MC_FIELDrJ);
    Iterator iterator =
        ((MC_CLASSxI) ((MC_CLASS6C) item).MC_METHOD_R().MC_METHODAS(MC_CLASSII.MC_FIELD1J))
            .MC_METHODWS()
            .iterator();

    while (iterator.hasNext()) {
      MC_CLASS4I item2;
      if ((item2 = (MC_CLASS4I) iterator.next()).MC_METHODXS() == MC_CLASSpH.MC_FIELDrJ) {
        total += item2.MC_METHODYS().MC_METHODZS();
      }
    }

    return total;
  }

  @Override
  public void tick() {
    mcAA3.MC_FIELDiB.MC_METHODaS(MC_CLASSQB.MC_METHODeO(""));
  }

  @Override
  public void writeObject(Object guiGraphicsExtractor) {
    ((MC_CLASSbB) guiGraphicsExtractor).MC_METHODoO().popMatrix();
  }

  @Override
  public void onObject(Object guiGraphicsExtractor) {
    ((MC_CLASSbB) guiGraphicsExtractor).MC_METHODoO().pushMatrix();
  }

  @Override
  public void applyObject(
      Object guiGraphicsExtractor, float floatValue, float floatValue2, float floatValue3) {
    ((MC_CLASSbB) guiGraphicsExtractor).MC_METHODoO().scale(floatValue, floatValue2);
  }

  @Override
  public void applyObject(
      Object guiGraphicsExtractor, double floatValue, double floatValue2, double doubleValue) {
    ((MC_CLASSbB) guiGraphicsExtractor)
        .MC_METHODoO().translate((float) floatValue, (float) floatValue2);
  }

  @Override
  public void applyObject(Object poseStack) {
    MC_CLASSGA poseStack2 = (MC_CLASSGA) poseStack;
    MC_CLASSAA.MC_METHODuA();
    MC_CLASSHA camera = (MC_CLASSHA) Vec3dAccess.getObject11();
    BoundingBoxAccess.writeObject(
        poseStack2, MC_CLASShG.MC_FIELDzF.MC_METHODxL(camera.MC_METHODUK()));
    BoundingBoxAccess.writeObject(
        poseStack2, MC_CLASShG.MC_FIELD1F.MC_METHODxL(camera.MC_METHODVK() + 180.0F));
  }

  @Override
  public void applyObject(Object renderTarget, Object arguments) {
    Object value =
        ClientSessionStateAdapter.unsafeFieldAccessor.readObject(Vec3dAccess.getObject12());
    Object value2 =
        ClientSessionStateAdapter.unsafeFieldAccessor2.readObject(Vec3dAccess.getObject12());
    Object value3 =
        ClientSessionStateAdapter.unsafeFieldAccessor3.readObject(Vec3dAccess.getObject12());
    Object value4 =
        ClientSessionStateAdapter.unsafeFieldAccessor4.readObject(Vec3dAccess.getObject12());
    if (arguments instanceof Object[]) {
      Object[] arguments2;
      (arguments2 = (Object[]) arguments)[0] = value;
      arguments2[1] = value2;
      arguments2[2] = value3;
      arguments2[3] = value4;
    }

    MC_CLASSJB renderTarget2 = (MC_CLASSJB) renderTarget;
    ClientSessionStateAdapter.unsafeFieldAccessor.writeObject(
        Vec3dAccess.getObject12(), renderTarget2.MC_METHODuL());
    ClientSessionStateAdapter.unsafeFieldAccessor2.writeObject(
        Vec3dAccess.getObject12(), renderTarget2.MC_METHODwL());
    ClientSessionStateAdapter.unsafeFieldAccessor3.writeObject(
        Vec3dAccess.getObject12(), renderTarget2.MC_METHODtI());
    ClientSessionStateAdapter.unsafeFieldAccessor4.writeObject(
        Vec3dAccess.getObject12(), renderTarget2.MC_METHODvI());
  }

  @Override
  public void updateObject(Object arguments) {
    if (arguments instanceof Object[]) {
      Object[] arguments2;
      Object value = (arguments2 = (Object[]) arguments)[0];
      Object value2 = arguments2[1];
      Object value3 = arguments2[2];
      arguments = arguments2[3];
      ClientSessionStateAdapter.unsafeFieldAccessor.writeObject(Vec3dAccess.getObject12(), value);
      ClientSessionStateAdapter.unsafeFieldAccessor2.writeObject(Vec3dAccess.getObject12(), value2);
      ClientSessionStateAdapter.unsafeFieldAccessor3.writeObject(Vec3dAccess.getObject12(), value3);
      ClientSessionStateAdapter.unsafeFieldAccessor4.writeObject(
          Vec3dAccess.getObject12(), arguments);
    }
  }

  @Override
  public int createInt(
      Object guiGraphicsExtractor, Object screen, String text, int intValue, int intValue2) {
    MC_CLASSbB guiGraphicsExtractor2 = (MC_CLASSbB) guiGraphicsExtractor;
    MC_CLASScA screen2 = (MC_CLASScA) screen;
    guiGraphicsExtractor2.MC_METHODdS(
        screen2.MC_METHODbS(),
        text,
        screen2.MC_FIELD9G - screen2.MC_METHODbS().MC_METHODcS(text) - 10,
        40,
        -1);
    return 0;
  }

  @Override
  public Object readObject() {
    return MC_CLASS8I.MC_METHODeS();
  }

  @Override
  public void accept(Object mc3I2) {
    this.mc3I = (MC_CLASS3I) mc3I2;
    this.protectedAppendable.execute();
  }

  @Override
  public Object getObject3(Object mc3I2) {
    MC_CLASS9I.MC_METHODfS((MC_CLASSJB) mc3I2, this);
    this.protectedAppendable.setInt(60);
    mc3I2 = this.mc3I;
    this.mc3I = null;
    return mc3I2;
  }
}
