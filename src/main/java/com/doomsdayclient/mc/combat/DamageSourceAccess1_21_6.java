package com.doomsdayclient.mc.combat;

import com.doomsdayclient.mc.inventory.InventoryClickTransaction;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.text.ProtectedAppendable;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.Iterator;
import java.util.function.Consumer;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS.B;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASS9A;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSHB;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSLB;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSMC;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSOC;
import net.minecraft.obf.MC_CLASSPB;
import net.minecraft.obf.MC_CLASSPC;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSsA;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSxA;
import net.minecraft.obf.MC_CLASSxB;
import net.minecraft.obf.MC_CLASSzA;

public class DamageSourceAccess1_21_6 extends DamageSourceAccess implements Consumer {
  public static MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODBA();
  public MC_CLASSMA mcMA = new MC_CLASSMA(MC_CLASSJA.MC_FIELDDB);
  public MC_CLASSMA mcMA2 = new MC_CLASSMA(MC_CLASSJA.MC_FIELD0A);
  public static final MC_CLASSIA[] MC_IAS =
      new MC_CLASSIA[] {
        MC_CLASSJA.MC_FIELDhA,
        MC_CLASSJA.MC_FIELDiA,
        MC_CLASSJA.MC_FIELDjA,
        MC_CLASSJA.MC_FIELDlA,
        MC_CLASSJA.MC_FIELDmA,
        MC_CLASSJA.MC_FIELDkA
      };
  public static final MC_CLASSIA[] MC_IAS2 =
      new MC_CLASSIA[] {
        MC_CLASSJA.MC_FIELD0A,
        MC_CLASSJA.MC_FIELD$A,
        MC_CLASSJA.MC_FIELD_A,
        MC_CLASSJA.MC_FIELDAB,
        MC_CLASSJA.MC_FIELDBB,
        MC_CLASSJA.MC_FIELDCB
      };
  public static final MC_CLASSIA[] MC_IAS3 =
      new MC_CLASSIA[] {
        MC_CLASSJA.MC_FIELDDA,
        MC_CLASSJA.MC_FIELDEA,
        MC_CLASSJA.MC_FIELDFA,
        MC_CLASSJA.MC_FIELDGA,
        MC_CLASSJA.MC_FIELDHA,
        MC_CLASSJA.MC_FIELDIA,
        MC_CLASSJA.MC_FIELDJA,
        MC_CLASSJA.MC_FIELDKA,
        MC_CLASSJA.MC_FIELDLA,
        MC_CLASSJA.MC_FIELDMA,
        MC_CLASSJA.MC_FIELDNA,
        MC_CLASSJA.MC_FIELDOA,
        MC_CLASSJA.MC_FIELDPA,
        MC_CLASSJA.MC_FIELDQA,
        MC_CLASSJA.MC_FIELDRA,
        MC_CLASSJA.MC_FIELDSA,
        MC_CLASSJA.MC_FIELDTA,
        MC_CLASSJA.MC_FIELDUA,
        MC_CLASSJA.MC_FIELDVA,
        MC_CLASSJA.MC_FIELDWA,
        MC_CLASSJA.MC_FIELDXA,
        MC_CLASSJA.MC_FIELDYA,
        MC_CLASSJA.MC_FIELDZA,
        MC_CLASSJA.MC_FIELDaA
      };
  public static final MC_CLASSIA[] MC_IAS4 =
      new MC_CLASSIA[] {
        MC_CLASSJA.MC_FIELD0A,
        MC_CLASSJA.MC_FIELD$A,
        MC_CLASSJA.MC_FIELD_A,
        MC_CLASSJA.MC_FIELDAB,
        MC_CLASSJA.MC_FIELDBB,
        MC_CLASSJA.MC_FIELDCB,
        MC_CLASSJA.MC_FIELDDB,
        MC_CLASSJA.MC_FIELDEB,
        MC_CLASSJA.MC_FIELDFB,
        MC_CLASSJA.MC_FIELDGB,
        MC_CLASSJA.MC_FIELDHB,
        MC_CLASSJA.MC_FIELDIB,
        MC_CLASSJA.MC_FIELDJB,
        MC_CLASSJA.MC_FIELDKB,
        MC_CLASSJA.MC_FIELDLB,
        MC_CLASSJA.MC_FIELDMB,
        MC_CLASSJA.MC_FIELDNB,
        MC_CLASSJA.MC_FIELDOB,
        MC_CLASSJA.MC_FIELDPB,
        MC_CLASSJA.MC_FIELDQB,
        MC_CLASSJA.MC_FIELDRB,
        MC_CLASSJA.MC_FIELDSB,
        MC_CLASSJA.MC_FIELDTB,
        MC_CLASSJA.MC_FIELDUB
      };
  public final int index = MC_CLASSZA.MC_FIELDzA.MC_METHODjA(36);
  public final int count = MC_CLASSZA.MC_FIELDxA.MC_METHODjA(36);
  public final int size = MC_CLASSZA.MC_FIELDyA.MC_METHODjA(36);
  public final int length = MC_CLASSZA.MC_FIELD1A.MC_METHODjA(36);
  public MC_CLASSsA mcsA = new MC_CLASSsA();
  public MC_CLASStA mctA;
  public MC_CLASSuA mcuA;
  public MC_CLASSvA mcvA;
  public MC_CLASSOC mcOC;
  public final ProtectedAppendable protectedAppendable = new ProtectedAppendable();

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object serverboundContainerClickPacket) {
    MC_CLASSxA serverboundContainerClickPacket2 = (MC_CLASSxA) serverboundContainerClickPacket;
    return new InventoryClickTransaction(
        serverboundContainerClickPacket2.MC_METHODkA(),
        serverboundContainerClickPacket2.MC_METHODlA(),
        serverboundContainerClickPacket2.MC_METHODmA(),
        serverboundContainerClickPacket2.MC_METHODnA().ordinal(),
        mcHA.MC_FIELDeA);
  }

  @Override
  public int findInt(Object minecraftValue2) {
    MC_CLASSMA minecraftValue = (MC_CLASSMA) minecraftValue2;
    if (this.isValidObject(minecraftValue)) {
      MC_CLASSIA item;
      if ((item = minecraftValue.MC_METHODGA()) == MC_CLASSJA.MC_FIELDZA
          || item == MC_CLASSJA.MC_FIELDHA
          || item == MC_CLASSJA.MC_FIELDNA
          || item == MC_CLASSJA.MC_FIELDTA) {
        return 5;
      } else if (item == MC_CLASSJA.MC_FIELDWA
          || item == MC_CLASSJA.MC_FIELDEA
          || item == MC_CLASSJA.MC_FIELDKA
          || item == MC_CLASSJA.MC_FIELDQA) {
        return 4;
      } else if (item == MC_CLASSJA.MC_FIELDYA
          || item == MC_CLASSJA.MC_FIELDGA
          || item == MC_CLASSJA.MC_FIELDMA
          || item == MC_CLASSJA.MC_FIELDSA) {
        return 3;
      } else if (item == MC_CLASSJA.MC_FIELDXA
          || item == MC_CLASSJA.MC_FIELDFA
          || item == MC_CLASSJA.MC_FIELDLA
          || item == MC_CLASSJA.MC_FIELDRA) {
        return 2;
      } else {
        return item != MC_CLASSJA.MC_FIELDaA
                && item != MC_CLASSJA.MC_FIELDIA
                && item != MC_CLASSJA.MC_FIELDOA
                && item != MC_CLASSJA.MC_FIELDUA
            ? 0
            : 6;
      }
    } else if (this.containsObject(minecraftValue)) {
      return (int)
          super.moduleManager.minecraftBridge.minecraftGameBridge.getDouble(
              minecraftValue.MC_METHODGA());
    } else if (minecraftValue.MC_METHODGA() instanceof MC_CLASSzA) {
      if (((MC_CLASSzA) minecraftValue.MC_METHODGA())
              .MC_METHODpA(minecraftValue, MC_CLASS2A.MC_FIELDVB.MC_METHODoA())
          > this.mcMA.MC_METHODGA().MC_METHODqA(this.mcMA, MC_CLASS2A.MC_FIELDVB.MC_METHODoA())) {
        return 6;
      } else if (minecraftValue.MC_METHODGA() == MC_CLASSJA.MC_FIELDDB) {
        return 5;
      } else if (minecraftValue.MC_METHODGA() == MC_CLASSJA.MC_FIELDFB) {
        return 4;
      } else {
        return minecraftValue.MC_METHODGA() == MC_CLASSJA.MC_FIELDEB ? 2 : 1;
      }
    } else if (!this.matchesObject2(minecraftValue)) {
      return 0;
    } else if (minecraftValue
            .MC_METHODGA()
            .MC_METHODqA(minecraftValue, MC_CLASS2A.MC_FIELDWB.MC_METHODoA())
        > this.mcMA2.MC_METHODGA().MC_METHODqA(this.mcMA2, MC_CLASS2A.MC_FIELDWB.MC_METHODoA())) {
      return 6;
    } else if (minecraftValue.MC_METHODGA() == MC_CLASSJA.MC_FIELD0A) {
      return 5;
    } else if (minecraftValue.MC_METHODGA() == MC_CLASSJA.MC_FIELD_A) {
      return 4;
    } else {
      return minecraftValue.MC_METHODGA() == MC_CLASSJA.MC_FIELD$A ? 2 : 1;
    }
  }

  @Override
  public int getInt(Object abstractTexture) {
    return ((MC_CLASS6A) ((MC_CLASS4A) abstractTexture).MC_METHODrA()).MC_METHODsA();
  }

  @Override
  public void update() {}

  @Override
  public boolean containsObject(Object item) {
    if (item instanceof MC_CLASSMA) {
      item = ((MC_CLASSMA) item).MC_METHODGA();
    }

    return (UnsafeMemory.createInt(MC_IAS, item) >= 0);
  }

  @Override
  public boolean matchesObject2(Object item) {
    if (item instanceof MC_CLASSMA) {
      item = ((MC_CLASSMA) item).MC_METHODGA();
    }

    return (UnsafeMemory.createInt(MC_IAS2, item) >= 0);
  }

  @Override
  public boolean isValidObject(Object item) {
    if (item instanceof MC_CLASSMA) {
      MC_CLASSYA equippable = (MC_CLASSYA) ((MC_CLASSMA) item).MC_METHODFA(MC_CLASSVA.MC_FIELDpA);
      item = ((MC_CLASSMA) item).MC_METHODGA();
      MC_CLASSZA equipmentSlot;
      if (equippable != null
          && item != MC_CLASSJA.MC_FIELDqA
          && item != MC_CLASSJA.MC_FIELDrA
          && item != MC_CLASSJA.MC_FIELDsA
          && item != MC_CLASSJA.MC_FIELDtA
          && item != MC_CLASSJA.MC_FIELDuA
          && item != MC_CLASSJA.MC_FIELDvA
          && item != MC_CLASSJA.MC_FIELDwA
          && ((equipmentSlot = equippable.MC_METHODIA()) == MC_CLASSZA.MC_FIELDxA
              || equipmentSlot == MC_CLASSZA.MC_FIELDyA
              || equipmentSlot == MC_CLASSZA.MC_FIELDzA
              || equipmentSlot == MC_CLASSZA.MC_FIELD1A)) {
        return true;
      }
    }

    return (UnsafeMemory.createInt(MC_IAS3, item) >= 0);
  }

  @Override
  public void execute() {
    mcHA.MC_METHOD2B().MC_METHODIE(mcHA.MC_METHOD2B().MC_METHODHE());
  }

  @Override
  public boolean checkObject(Object item) {
    if (item instanceof MC_CLASSMA) {
      item = ((MC_CLASSMA) item).MC_METHODGA();
    }

    return (UnsafeMemory.createInt(MC_IAS4, item) >= 0);
  }

  @Override
  public Object getObject(Object player) {
    return ((MC_CLASSGA) player).MC_METHODtA().MC_METHODuA(this.index);
  }

  @Override
  public Object findObject(Object player) {
    return ((MC_CLASSGA) player).MC_METHODtA().MC_METHODuA(this.count);
  }

  @Override
  public Object fromObject(Object player) {
    return ((MC_CLASSGA) player).MC_METHODtA().MC_METHODuA(this.size);
  }

  @Override
  public Object parseObject(Object player) {
    return ((MC_CLASSGA) player).MC_METHODtA().MC_METHODuA(this.length);
  }

  @Override
  public void applyObject(Object itemStack, int intValue) {
    ((MC_CLASSMA) itemStack).MC_METHODvA(MC_CLASSVA.MC_FIELDXB, new MC_CLASS8A(intValue));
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
    ((MC_CLASSDA) entity)
        .MC_METHODwA(
            new MC_CLASScA(doubleValue, doubleValue2, doubleValue3), floatValue, floatValue2);
  }

  @Override
  public int getInt() {
    return mcHA.MC_FIELDeA.MC_METHODxA().MC_METHODyA();
  }

  @Override
  public void setInt(int intValue) {
    mcHA.MC_FIELDeA.MC_METHODxA().MC_METHODzA(intValue);
  }

  @Override
  public final boolean supportsObject(Object abstractArrow) {
    return (!(((MC_CLASS9A) abstractArrow).MC_METHOD1A()));
  }

  @Override
  public double findDouble(Object item) {
    item = ((MC_CLASSMA) item).MC_METHODGA();
    double total = mcHA.MC_FIELDeA.MC_METHOD2A(A.MC_FIELDYB);
    Iterator iterator =
        ((MC_CLASSAB) ((MC_CLASSIA) item).MC_METHOD3A().MC_METHOD4A(MC_CLASSVA.MC_FIELDZB))
            .MC_METHOD5A()
            .iterator();

    while (iterator.hasNext()) {
      MC_CLASSBB item2;
      if ((item2 = (MC_CLASSBB) iterator.next()).MC_METHOD6A() == A.MC_FIELDYB) {
        total += item2.MC_METHOD7A().MC_METHOD8A();
      }
    }

    return total;
  }

  @Override
  public double getDouble(Object item) {
    if (item instanceof MC_CLASSMA) {
      item = ((MC_CLASSMA) item).MC_METHODGA();
    }

    return ((MC_CLASSAB) ((MC_CLASSIA) item).MC_METHOD3A().MC_METHOD4A(MC_CLASSVA.MC_FIELDZB))
        .MC_METHOD9A(0.0, MC_CLASSZA.MC_FIELDaB);
  }

  @Override
  public Object getObject() {
    if (ClientSessionStateAdapter.memberAccessorBase78 == null) {
      return null;
    } else {
      if (this.mctA == null) {
        this.mctA =
            (MC_CLASStA) ClientSessionStateAdapter.memberAccessorBase78.readObject(mcHA.MC_FIELDbB);
      }

      if (this.mcuA == null) {
        this.mcuA =
            (MC_CLASSuA) ClientSessionStateAdapter.memberAccessorBase79.readObject(mcHA.MC_FIELDbB);
      }

      if (this.mcvA == null) {
        this.mcvA =
            (MC_CLASSvA) ClientSessionStateAdapter.memberAccessorBase80.readObject(mcHA.MC_FIELDbB);
      }

      return this.mcvA == null ? null : new MC_CLASSJB(mcHA, this.mcuA);
    }
  }

  @Override
  public void setObject(Object object2) {
    if (this.mctA == null) {
      this.mctA =
          (MC_CLASStA) ClientSessionStateAdapter.memberAccessorBase78.readObject(mcHA.MC_FIELDbB);
    }

    if (this.mcuA == null) {
      this.mcuA =
          (MC_CLASSuA) ClientSessionStateAdapter.memberAccessorBase79.readObject(mcHA.MC_FIELDbB);
    }

    if (this.mcvA == null) {
      this.mcvA =
          (MC_CLASSvA) ClientSessionStateAdapter.memberAccessorBase80.readObject(mcHA.MC_FIELDbB);
    }

    this.mctA.MC_METHODCB(this.mcvA.MC_METHODBB(MC_CLASSHB.MC_FIELDcB));
    this.mctA.MC_METHODDB();
  }

  @Override
  public void tick() {
    mcHA.MC_FIELDdA.MC_METHODFB(MC_CLASSKB.MC_METHODEB(""));
  }

  @Override
  public void writeObject(Object guiGraphics) {
    ((MC_CLASSJB) guiGraphics).MC_METHODGB().popMatrix();
  }

  @Override
  public void onObject(Object guiGraphics) {
    ((MC_CLASSJB) guiGraphics).MC_METHODGB().pushMatrix();
  }

  @Override
  public void applyObject(
      Object guiGraphics, float floatValue, float floatValue2, float floatValue3) {
    ((MC_CLASSJB) guiGraphics).MC_METHODGB().scale(floatValue, floatValue2);
  }

  @Override
  public void applyObject(
      Object guiGraphics, double floatValue, double floatValue2, double doubleValue) {
    ((MC_CLASSJB) guiGraphics).MC_METHODGB().translate((float) floatValue, (float) floatValue2);
  }

  @Override
  public void applyObject(Object poseStack) {
    MC_CLASSEA poseStack2 = (MC_CLASSEA) poseStack;
    MC_CLASSLB mainCamera = MC_CLASSHA.MC_METHODBA().MC_FIELDbB.MC_METHODHB();
    poseStack2.MC_METHODKB(MC_CLASSMB.MC_FIELDdB.MC_METHODJB(mainCamera.MC_METHODIB()));
    poseStack2.MC_METHODKB(MC_CLASSMB.MC_FIELDeB.MC_METHODJB(mainCamera.MC_METHODLB() + 180.0F));
  }

  @Override
  public void applyObject(Object renderTarget, Object arguments) {
    Object value = ClientSessionStateAdapter.unsafeFieldAccessor.readObject(mcHA.MC_METHODNB());
    Object value2 = ClientSessionStateAdapter.unsafeFieldAccessor2.readObject(mcHA.MC_METHODNB());
    Object value3 = ClientSessionStateAdapter.unsafeFieldAccessor3.readObject(mcHA.MC_METHODNB());
    Object value4 = ClientSessionStateAdapter.unsafeFieldAccessor4.readObject(mcHA.MC_METHODNB());
    if (arguments instanceof Object[]) {
      Object[] arguments2;
      (arguments2 = (Object[]) arguments)[0] = value;
      arguments2[1] = value2;
      arguments2[2] = value3;
      arguments2[3] = value4;
    }

    MC_CLASSNB renderTarget2 = (MC_CLASSNB) renderTarget;
    ClientSessionStateAdapter.unsafeFieldAccessor.writeObject(
        mcHA.MC_METHODNB(), renderTarget2.MC_METHODMB());
    ClientSessionStateAdapter.unsafeFieldAccessor2.writeObject(
        mcHA.MC_METHODNB(), renderTarget2.MC_METHODOB());
    ClientSessionStateAdapter.unsafeFieldAccessor3.writeObject(
        mcHA.MC_METHODNB(), renderTarget2.MC_METHODPB());
    ClientSessionStateAdapter.unsafeFieldAccessor4.writeObject(
        mcHA.MC_METHODNB(), renderTarget2.MC_METHODQB());
  }

  @Override
  public void updateObject(Object arguments) {
    if (arguments instanceof Object[]) {
      Object[] arguments2;
      Object value = (arguments2 = (Object[]) arguments)[0];
      Object value2 = arguments2[1];
      Object value3 = arguments2[2];
      arguments = arguments2[3];
      ClientSessionStateAdapter.unsafeFieldAccessor.writeObject(mcHA.MC_METHODNB(), value);
      ClientSessionStateAdapter.unsafeFieldAccessor2.writeObject(mcHA.MC_METHODNB(), value2);
      ClientSessionStateAdapter.unsafeFieldAccessor3.writeObject(mcHA.MC_METHODNB(), value3);
      ClientSessionStateAdapter.unsafeFieldAccessor4.writeObject(mcHA.MC_METHODNB(), arguments);
    }
  }

  @Override
  public int createInt(
      Object guiGraphics, Object screen, String text, int intValue, int intValue2) {
    MC_CLASSJB guiGraphics2 = (MC_CLASSJB) guiGraphics;
    MC_CLASSPB screen2 = (MC_CLASSPB) screen;
    guiGraphics2.MC_METHODTB(
        screen2.MC_METHODRB(),
        text,
        screen2.MC_FIELDfB - screen2.MC_METHODRB().MC_METHODSB(text) - 10,
        40,
        -1);
    return 0;
  }

  @Override
  public Object readObject() {
    return MC_CLASSxB.MC_METHOD$C();
  }

  @Override
  public boolean isActive() {
    return mcHA.MC_METHOD_C().MC_METHODAD();
  }

  @Override
  public Object createObject(Object b, Object component) {
    B b2 = (B) b;
    MC_CLASSKB component2 = (MC_CLASSKB) component;
    return new B(b2.MC_METHODXD(), component2, b2.MC_METHODYD(), b2.MC_METHODZD());
  }

  @Override
  public boolean matchesObject(Object serverboundPlayerInputPacket) {
    return ((MC_CLASSMC) serverboundPlayerInputPacket).MC_METHODJE().MC_METHODKE();
  }

  @Override
  public void accept(Object mcOC2) {
    this.mcOC = (MC_CLASSOC) mcOC2;
    this.protectedAppendable.execute();
  }

  @Override
  public Object getObject3(Object mcOC2) {
    MC_CLASSPC.MC_METHODLE((MC_CLASSNB) mcOC2, this);
    this.protectedAppendable.setInt(60);
    mcOC2 = this.mcOC;
    this.mcOC = null;
    return mcOC2;
  }
}
