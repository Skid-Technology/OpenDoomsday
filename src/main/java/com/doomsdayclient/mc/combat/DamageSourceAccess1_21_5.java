package com.doomsdayclient.mc.combat;

import com.doomsdayclient.mc.inventory.InventoryClickTransaction;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.text.ProtectedAppendable;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.Iterator;
import java.util.function.Consumer;
import net.minecraft.obf.MC_CLASS.B;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSLB;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSVC;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASScB;
import net.minecraft.obf.MC_CLASScC;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSdC;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSgC;
import net.minecraft.obf.MC_CLASSiC;
import net.minecraft.obf.MC_CLASSjC;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSxB;

public class DamageSourceAccess1_21_5 extends DamageSourceAccess implements Consumer {
  public static MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODPA();
  public MC_CLASSIB mcIB = new MC_CLASSIB(MC_CLASSLB.MC_FIELDuB);
  public MC_CLASSIB mcIB2 = new MC_CLASSIB(MC_CLASSLB.MC_FIELDQB);
  public static final MC_CLASSJB[] MC_JBS =
      new MC_CLASSJB[] {
        MC_CLASSLB.MC_FIELDKB,
        MC_CLASSLB.MC_FIELDLB,
        MC_CLASSLB.MC_FIELDMB,
        MC_CLASSLB.MC_FIELDNB,
        MC_CLASSLB.MC_FIELDOB,
        MC_CLASSLB.MC_FIELDPB
      };
  public static final MC_CLASSJB[] MC_JBS2 =
      new MC_CLASSJB[] {
        MC_CLASSLB.MC_FIELDQB,
        MC_CLASSLB.MC_FIELDRB,
        MC_CLASSLB.MC_FIELDSB,
        MC_CLASSLB.MC_FIELDTB,
        MC_CLASSLB.MC_FIELDUB,
        MC_CLASSLB.MC_FIELDVB
      };
  public static final MC_CLASSJB[] MC_JBS3 =
      new MC_CLASSJB[] {
        MC_CLASSLB.MC_FIELDWB,
        MC_CLASSLB.MC_FIELDXB,
        MC_CLASSLB.MC_FIELDYB,
        MC_CLASSLB.MC_FIELDZB,
        MC_CLASSLB.MC_FIELDaB,
        MC_CLASSLB.MC_FIELDbB,
        MC_CLASSLB.MC_FIELDcB,
        MC_CLASSLB.MC_FIELDdB,
        MC_CLASSLB.MC_FIELDeB,
        MC_CLASSLB.MC_FIELDfB,
        MC_CLASSLB.MC_FIELDgB,
        MC_CLASSLB.MC_FIELDhB,
        MC_CLASSLB.MC_FIELDiB,
        MC_CLASSLB.MC_FIELDjB,
        MC_CLASSLB.MC_FIELDkB,
        MC_CLASSLB.MC_FIELDlB,
        MC_CLASSLB.MC_FIELDmB,
        MC_CLASSLB.MC_FIELDnB,
        MC_CLASSLB.MC_FIELDoB,
        MC_CLASSLB.MC_FIELDpB,
        MC_CLASSLB.MC_FIELDqB,
        MC_CLASSLB.MC_FIELDrB,
        MC_CLASSLB.MC_FIELDsB,
        MC_CLASSLB.MC_FIELDtB
      };
  public static final MC_CLASSJB[] MC_JBS4 =
      new MC_CLASSJB[] {
        MC_CLASSLB.MC_FIELDQB,
        MC_CLASSLB.MC_FIELDRB,
        MC_CLASSLB.MC_FIELDSB,
        MC_CLASSLB.MC_FIELDTB,
        MC_CLASSLB.MC_FIELDUB,
        MC_CLASSLB.MC_FIELDVB,
        MC_CLASSLB.MC_FIELDuB,
        MC_CLASSLB.MC_FIELDvB,
        MC_CLASSLB.MC_FIELDwB,
        MC_CLASSLB.MC_FIELDxB,
        MC_CLASSLB.MC_FIELDyB,
        MC_CLASSLB.MC_FIELDzB,
        MC_CLASSLB.MC_FIELD1B,
        MC_CLASSLB.MC_FIELD2B,
        MC_CLASSLB.MC_FIELD3B,
        MC_CLASSLB.MC_FIELD4B,
        MC_CLASSLB.MC_FIELD5B,
        MC_CLASSLB.MC_FIELD6B,
        MC_CLASSLB.MC_FIELD7B,
        MC_CLASSLB.MC_FIELD8B,
        MC_CLASSLB.MC_FIELD9B,
        MC_CLASSLB.MC_FIELD0B,
        MC_CLASSLB.MC_FIELD$B,
        MC_CLASSLB.MC_FIELD_B
      };
  public final int index = MC_CLASSNB.MC_FIELDAC.MC_METHODaD(36);
  public final int count = MC_CLASSNB.MC_FIELDBC.MC_METHODaD(36);
  public final int size = MC_CLASSNB.MC_FIELDCC.MC_METHODaD(36);
  public final int length = MC_CLASSNB.MC_FIELDDC.MC_METHODaD(36);
  public MC_CLASSKB mcKB = new MC_CLASSKB();
  public MC_CLASSiC mciC;
  public final ProtectedAppendable protectedAppendable = new ProtectedAppendable();

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object serverboundContainerClickPacket) {
    MC_CLASSOB serverboundContainerClickPacket2 = (MC_CLASSOB) serverboundContainerClickPacket;
    return new InventoryClickTransaction(
        serverboundContainerClickPacket2.MC_METHODbD(),
        serverboundContainerClickPacket2.MC_METHODcD(),
        serverboundContainerClickPacket2.MC_METHODdD(),
        serverboundContainerClickPacket2.MC_METHODeD().ordinal(),
        mcMA.MC_FIELDaA);
  }

  @Override
  public int findInt(Object minecraftValue2) {
    MC_CLASSIB minecraftValue = (MC_CLASSIB) minecraftValue2;
    if (this.isValidObject(minecraftValue)) {
      MC_CLASSJB item;
      if ((item = minecraftValue.MC_METHODfD()) == MC_CLASSLB.MC_FIELDsB
          || item == MC_CLASSLB.MC_FIELDaB
          || item == MC_CLASSLB.MC_FIELDgB
          || item == MC_CLASSLB.MC_FIELDmB) {
        return 5;
      } else if (item == MC_CLASSLB.MC_FIELDpB
          || item == MC_CLASSLB.MC_FIELDXB
          || item == MC_CLASSLB.MC_FIELDdB
          || item == MC_CLASSLB.MC_FIELDjB) {
        return 4;
      } else if (item == MC_CLASSLB.MC_FIELDrB
          || item == MC_CLASSLB.MC_FIELDZB
          || item == MC_CLASSLB.MC_FIELDfB
          || item == MC_CLASSLB.MC_FIELDlB) {
        return 3;
      } else if (item == MC_CLASSLB.MC_FIELDqB
          || item == MC_CLASSLB.MC_FIELDYB
          || item == MC_CLASSLB.MC_FIELDeB
          || item == MC_CLASSLB.MC_FIELDkB) {
        return 2;
      } else {
        return item != MC_CLASSLB.MC_FIELDtB
                && item != MC_CLASSLB.MC_FIELDbB
                && item != MC_CLASSLB.MC_FIELDhB
                && item != MC_CLASSLB.MC_FIELDnB
            ? 0
            : 6;
      }
    } else if (this.containsObject(minecraftValue)) {
      return (int)
          super.moduleManager.minecraftBridge.minecraftGameBridge.getDouble(
              minecraftValue.MC_METHODfD());
    } else if (minecraftValue.MC_METHODfD() instanceof MC_CLASSQB) {
      if (((MC_CLASSQB) minecraftValue.MC_METHODfD())
              .MC_METHODhD(minecraftValue, MC_CLASSSB.MC_FIELDEC.MC_METHODgD())
          > this.mcIB.MC_METHODfD().MC_METHODiD(this.mcIB, MC_CLASSSB.MC_FIELDEC.MC_METHODgD())) {
        return 6;
      } else if (minecraftValue.MC_METHODfD() == MC_CLASSLB.MC_FIELDuB) {
        return 5;
      } else if (minecraftValue.MC_METHODfD() == MC_CLASSLB.MC_FIELDwB) {
        return 4;
      } else {
        return minecraftValue.MC_METHODfD() == MC_CLASSLB.MC_FIELDvB ? 2 : 1;
      }
    } else if (!this.matchesObject2(minecraftValue)) {
      return 0;
    } else if (minecraftValue
            .MC_METHODfD()
            .MC_METHODiD(minecraftValue, MC_CLASSSB.MC_FIELDFC.MC_METHODgD())
        > this.mcIB2.MC_METHODfD().MC_METHODiD(this.mcIB2, MC_CLASSSB.MC_FIELDFC.MC_METHODgD())) {
      return 6;
    } else if (minecraftValue.MC_METHODfD() == MC_CLASSLB.MC_FIELDQB) {
      return 5;
    } else if (minecraftValue.MC_METHODfD() == MC_CLASSLB.MC_FIELDSB) {
      return 4;
    } else {
      return minecraftValue.MC_METHODfD() == MC_CLASSLB.MC_FIELDRB ? 2 : 1;
    }
  }

  @Override
  public int getInt(Object abstractTexture) {
    MC_CLASSQA texture;
    return (texture = ((MC_CLASSZA) abstractTexture).MC_METHODjD()) instanceof MC_CLASSVA
        ? ((MC_CLASSVA) texture).MC_METHODtB()
        : 0;
  }

  @Override
  public void update() {}

  @Override
  public void execute() {
    mcMA.MC_METHODCE().MC_METHOD$F(mcMA.MC_METHODCE().MC_METHOD9E());
  }

  @Override
  public boolean containsObject(Object item) {
    if (item instanceof MC_CLASSIB) {
      item = ((MC_CLASSIB) item).MC_METHODfD();
    }

    return (UnsafeMemory.createInt(MC_JBS, item) >= 0);
  }

  @Override
  public boolean matchesObject2(Object item) {
    if (item instanceof MC_CLASSIB) {
      item = ((MC_CLASSIB) item).MC_METHODfD();
    }

    return (UnsafeMemory.createInt(MC_JBS2, item) >= 0);
  }

  @Override
  public boolean isValidObject(Object item) {
    if (item instanceof MC_CLASSIB) {
      MC_CLASSWB equippable = (MC_CLASSWB) ((MC_CLASSIB) item).MC_METHODkD(MC_CLASSVB.MC_FIELDGC);
      item = ((MC_CLASSIB) item).MC_METHODfD();
      MC_CLASSNB equipmentSlot;
      if (equippable != null
          && item != MC_CLASSLB.MC_FIELDHC
          && item != MC_CLASSLB.MC_FIELDIC
          && item != MC_CLASSLB.MC_FIELDJC
          && item != MC_CLASSLB.MC_FIELDKC
          && item != MC_CLASSLB.MC_FIELDLC
          && item != MC_CLASSLB.MC_FIELDMC
          && item != MC_CLASSLB.MC_FIELDNC
          && ((equipmentSlot = equippable.MC_METHODlD()) == MC_CLASSNB.MC_FIELDBC
              || equipmentSlot == MC_CLASSNB.MC_FIELDCC
              || equipmentSlot == MC_CLASSNB.MC_FIELDAC
              || equipmentSlot == MC_CLASSNB.MC_FIELDDC)) {
        return true;
      }
    }

    return (UnsafeMemory.createInt(MC_JBS3, item) >= 0);
  }

  @Override
  public boolean checkObject(Object item) {
    if (item instanceof MC_CLASSIB) {
      item = ((MC_CLASSIB) item).MC_METHODfD();
    }

    return (UnsafeMemory.createInt(MC_JBS4, item) >= 0);
  }

  @Override
  public Object getObject(Object player) {
    return ((MC_CLASSoA) player).MC_METHODCC().MC_METHODmD(this.index);
  }

  @Override
  public Object findObject(Object player) {
    return ((MC_CLASSoA) player).MC_METHODCC().MC_METHODmD(this.count);
  }

  @Override
  public Object fromObject(Object player) {
    return ((MC_CLASSoA) player).MC_METHODCC().MC_METHODmD(this.size);
  }

  @Override
  public Object parseObject(Object player) {
    return ((MC_CLASSoA) player).MC_METHODCC().MC_METHODmD(this.length);
  }

  @Override
  public void applyObject(Object itemStack, int intValue) {
    ((MC_CLASSIB) itemStack).MC_METHODnD(MC_CLASSVB.MC_FIELDOC, new MC_CLASSXB(intValue));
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
    ((MC_CLASSeA) entity)
        .MC_METHODoD(
            new MC_CLASSvA(doubleValue, doubleValue2, doubleValue3), floatValue, floatValue2);
  }

  @Override
  public int getInt() {
    return mcMA.MC_FIELDaA.MC_METHODpD().MC_METHODqD();
  }

  @Override
  public void setInt(int intValue) {
    mcMA.MC_FIELDaA.MC_METHODpD().MC_METHODrD(intValue);
  }

  @Override
  public final boolean supportsObject(Object abstractArrow) {
    return (!(((MC_CLASSYB) abstractArrow).MC_METHODsD()));
  }

  @Override
  public double findDouble(Object item) {
    item = ((MC_CLASSIB) item).MC_METHODfD();
    double total = mcMA.MC_FIELDaA.MC_METHODtD(MC_CLASSaB.MC_FIELDPC);
    Iterator iterator =
        ((MC_CLASScB) ((MC_CLASSJB) item).MC_METHODuD().MC_METHODvD(MC_CLASSVB.MC_FIELDQC))
            .MC_METHODwD().iterator();

    while (iterator.hasNext()) {
      MC_CLASSdB item2;
      if ((item2 = (MC_CLASSdB) iterator.next()).MC_METHODxD() == MC_CLASSaB.MC_FIELDPC) {
        total += item2.MC_METHODyD().MC_METHODzD();
      }
    }

    return total;
  }

  @Override
  public double getDouble(Object item) {
    if (item instanceof MC_CLASSIB) {
      item = ((MC_CLASSIB) item).MC_METHODfD();
    }

    return ((MC_CLASScB) ((MC_CLASSJB) item).MC_METHODuD().MC_METHODvD(MC_CLASSVB.MC_FIELDQC))
        .MC_METHOD1D(0.0, MC_CLASSNB.MC_FIELDRC);
  }

  @Override
  public Object getObject() {
    return new MC_CLASS_A(mcMA, mcMA.MC_METHOD5D().MC_METHOD6D());
  }

  @Override
  public void setObject(Object object2) {
    ((MC_CLASS_A) object2).MC_METHOD7D();
  }

  @Override
  public void tick() {
    mcMA.MC_FIELDYA.MC_METHOD8D();
  }

  @Override
  public void writeObject(Object guiGraphics) {
    ((MC_CLASS_A) guiGraphics).MC_METHODND().MC_METHOD9D();
  }

  @Override
  public void onObject(Object guiGraphics) {
    ((MC_CLASS_A) guiGraphics).MC_METHODND().MC_METHOD0D();
  }

  @Override
  public void applyObject(
      Object guiGraphics, float floatValue, float floatValue2, float floatValue3) {
    ((MC_CLASS_A) guiGraphics).MC_METHODND().MC_METHOD$D(floatValue, floatValue2, floatValue3);
  }

  @Override
  public void applyObject(Object guiGraphics, double x, double y, double z) {
    ((MC_CLASS_A) guiGraphics).MC_METHODND().MC_METHOD_D(x, y, z);
  }

  @Override
  public void applyObject(Object poseStack) {
    MC_CLASSAB poseStack2 = (MC_CLASSAB) poseStack;
    MC_CLASSxB mainCamera = MC_CLASSMA.MC_METHODPA().MC_FIELDcC.MC_METHODYE();
    poseStack2.MC_METHOD3E(B.MC_FIELDuC.MC_METHOD2E(mainCamera.MC_METHOD1E()));
    poseStack2.MC_METHOD3E(B.MC_FIELDvC.MC_METHOD2E(mainCamera.MC_METHOD4E() + 180.0F));
  }

  @Override
  public void applyObject(Object renderTarget, Object arguments) {
    Object value = ClientSessionStateAdapter.unsafeFieldAccessor.readObject(mcMA.MC_METHODQA());
    Object value2 = ClientSessionStateAdapter.unsafeFieldAccessor2.readObject(mcMA.MC_METHODQA());
    if (arguments instanceof Object[]) {
      Object[] arguments2;
      (arguments2 = (Object[]) arguments)[0] = value;
      arguments2[1] = value2;
    }

    MC_CLASSNA renderTarget2 = (MC_CLASSNA) renderTarget;
    ClientSessionStateAdapter.unsafeFieldAccessor.writeObject(
        mcMA.MC_METHODQA(), renderTarget2.MC_METHODTA());
    ClientSessionStateAdapter.unsafeFieldAccessor2.writeObject(
        mcMA.MC_METHODQA(), renderTarget2.MC_METHODUA());
  }

  @Override
  public void updateObject(Object arguments) {
    if (arguments instanceof Object[]) {
      Object[] arguments2;
      Object value = (arguments2 = (Object[]) arguments)[0];
      arguments = arguments2[1];
      ClientSessionStateAdapter.unsafeFieldAccessor.writeObject(mcMA.MC_METHODQA(), value);
      ClientSessionStateAdapter.unsafeFieldAccessor2.writeObject(mcMA.MC_METHODQA(), arguments);
    }
  }

  @Override
  public Object readObject() {
    return MC_CLASSVC.MC_METHODwF();
  }

  @Override
  public boolean isActive() {
    return mcMA.MC_METHODxF().MC_METHODyF();
  }

  @Override
  public Object createObject(Object guiMessage, Object component) {
    MC_CLASScC guiMessage2 = (MC_CLASScC) guiMessage;
    MC_CLASSdC component2 = (MC_CLASSdC) component;
    return new MC_CLASScC(
        guiMessage2.MC_METHOD6F(),
        component2,
        guiMessage2.MC_METHOD7F(),
        guiMessage2.MC_METHOD8F());
  }

  @Override
  public boolean matchesObject(Object serverboundPlayerInputPacket) {
    return ((MC_CLASSgC) serverboundPlayerInputPacket).MC_METHOD_F().MC_METHODAG();
  }

  @Override
  public void accept(Object mciC2) {
    this.mciC = (MC_CLASSiC) mciC2;
    this.protectedAppendable.execute();
  }

  @Override
  public Object getObject3(Object mciC2) {
    MC_CLASSjC.MC_METHODBG((MC_CLASSNA) mciC2, this);
    this.protectedAppendable.setInt(60);
    mciC2 = this.mciC;
    this.mciC = null;
    return mciC2;
  }
}
