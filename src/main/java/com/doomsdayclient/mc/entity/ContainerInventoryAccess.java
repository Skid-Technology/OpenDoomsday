package com.doomsdayclient.mc.entity;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.versions.MethodMappings_1_12_2;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.module.helper.ModuleSessionAdapter;
import com.doomsdayclient.reflect.MethodInvoker;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSMD;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSQC;
import net.minecraft.obf.MC_CLASSSD;
import net.minecraft.obf.MC_CLASSYC;
import net.minecraft.obf.MC_CLASSZE;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASScC;
import net.minecraft.obf.MC_CLASSgD;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSxA;

public abstract class ContainerInventoryAccess extends MinecraftGameBridge {
  private MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MethodInvoker methodInvoker;
  public boolean active;
  public boolean visible;
  public MC_CLASScC mccC = new MC_CLASScC();
  public static final MC_CLASSQB MC_QB =
      new MC_CLASSQB(StringTable.STR_TEXTURES_GUI_CONTAINER_INVENTORY_P.readString());
  public long address;
  public int index;
  public MC_CLASSaA mcaA = new MC_CLASSaA(MC_CLASSYC.MC_FIELDHE);
  public MC_CLASSaA mcaA2 = new MC_CLASSaA(MC_CLASSYC.MC_FIELDME);
  public MC_CLASSaA mcaA3 = new MC_CLASSaA(MC_CLASSYC.MC_FIELDRE);
  public MC_CLASSaA mcaA4 = new MC_CLASSaA(MC_CLASSYC.MC_FIELDWE);

  @Override
  public boolean isValid() {
    return (this.mcAA.MC_FIELDDA.MC_FIELDGG == -1);
  }

  @Override
  public boolean isReady() {
    return (this.mcAA.MC_FIELDDA.MC_FIELDGG == 0);
  }

  @Override
  public boolean isSupported() {
    return (this.mcAA.MC_FIELDDA.MC_FIELDGG == 1);
  }

  @Override
  public boolean canRun() {
    return this.mcAA.MC_FIELDDA.MC_FIELD3A;
  }

  @Override
  public boolean matchesObject10(Object entity) {
    return ((MC_CLASSJA) entity).MC_FIELDyC;
  }

  @Override
  public void setBoolean(boolean onGround) {
    this.mcAA.MC_FIELDDA.MC_FIELD3A = onGround;
  }

  @Override
  public void applyObject(Object keyBinding, boolean flag) {
    MC_CLASSGA.MC_METHOD1H(((MC_CLASSGA) keyBinding).MC_METHODMA(), flag);
  }

  @Override
  public void execute7() {
    super.moduleManager.combatStateAdapter.memberAccessorBase39.writeObject(this.mcAA, 0);
  }

  @Override
  public void execute6() {
    if (super.moduleManager.combatStateAdapter.memberAccessorBase39 != null && this.isActive8()) {
      this.execute7();
    }
  }

  @Override
  public void execute() {}

  @Override
  public int getInt2() {
    return super.moduleManager.combatStateAdapter.memberAccessorBase39 != null
        ? super.moduleManager.combatStateAdapter.memberAccessorBase39.readInt(this.mcAA)
        : 0;
  }

  @Override
  public void refresh() {
    if (this.methodInvoker == null) {
      try {
        DoomsDay doomsDay = super.moduleManager.doomsDay;
        MethodMappings_1_12_2 methodMappings_1_1 =
            super.moduleManager
                .doomsDay
                .bootstrapContext
                .computeMappingRegistry()
                .methodMappingTable
                .buildMethodMappings_1_1();
        this.methodInvoker =
            ModuleSessionAdapter.createMethodInvoker(doomsDay, methodMappings_1_1.mappedMethod30);
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
        this.methodInvoker = MethodInvoker.METHOD_INVOKER;
      }
    }

    this.methodInvoker.createObject(this.mcAA.MC_FIELDkA);
  }

  @Override
  public void setObject4(Object object4) {
    if (object4 instanceof MC_CLASSjB) {
      this.active = true;
      if (((MC_CLASSjB) object4).MC_METHOD2H() == MC_CLASSgD.MC_FIELDOG) {
        this.visible = true;
      }
    }

    if (object4 instanceof MC_CLASSlA) {
      this.active = true;
    }
  }

  @Override
  public int getInt() {
    return this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_FIELD2A;
  }

  @Override
  public void setInt(int currentItem) {
    this.mcAA.MC_FIELDDA.MC_FIELDnA.MC_FIELD2A = currentItem;
  }

  @Override
  public void applyString(String text) {
    this.mcAA.MC_FIELDDA.MC_METHODkA(new MC_CLASSKA(text));
  }

  @Override
  public float getFloat2() {
    return this.mcAA.MC_FIELDDA.MC_FIELDrA;
  }

  @Override
  public float getFloat3() {
    return this.mcAA.MC_FIELDDA.MC_FIELDHA;
  }

  @Override
  public void applyFloat(float rotationPitch) {
    this.mcAA.MC_FIELDDA.MC_FIELDrA = rotationPitch;
  }

  @Override
  public void setFloat(float rotationYaw) {
    this.mcAA.MC_FIELDDA.MC_FIELDHA = rotationYaw;
  }

  @Override
  public boolean matchesObject4(Object value) {
    return false;
  }

  @Override
  public final boolean supportsObject(Object entityArrow) {
    ((MC_CLASSMD) entityArrow).MC_METHODvM(this.mccC);
    return (this.mccC.MC_METHODwM("inGround") == 1);
  }

  @Override
  public Object getObject() {
    return null;
  }

  @Override
  public void setObject(Object object) {}

  @Override
  public void tick() {
    this.mcAA.MC_FIELDlA.MC_METHODbM();
  }

  @Override
  public void writeObject(Object value) {}

  @Override
  public void onObject(Object value) {}

  @Override
  public void applyObject(Object value, float floatValue, float floatValue2, float floatValue3) {}

  @Override
  public void applyObject(
      Object value, double doubleValue, double doubleValue2, double doubleValue3) {}

  @Override
  public boolean matchesObject7(Object value) {
    return false;
  }

  @Override
  public void applyObject(Object value) {}

  @Override
  public int computeInt() {
    MC_CLASSZE texture;
    if ((texture = this.mcAA.MC_METHOD8D().MC_METHOD7K(MC_QB)) == null) {
      this.mcAA.MC_METHOD8D().MC_METHOD9D(MC_QB);
      texture = this.mcAA.MC_METHOD8D().MC_METHOD7K(MC_QB);
      MC_CLASSIA.MC_METHODaA(0);
    }

    return texture != null ? texture.MC_METHOD8K() : -1;
  }

  @Override
  public void applyObject(Object framebuffer, Object value) {
    if (framebuffer instanceof MC_CLASSQC) {
      ((MC_CLASSQC) framebuffer).MC_METHOD1D(false);
    } else {
      if (framebuffer instanceof FramebufferAdapter) {
        ((FramebufferAdapter) framebuffer).applyBoolean(false);
      }
    }
  }

  @Override
  public void updateObject(Object value) {
    FramebufferAdapter.initialize();
  }

  @Override
  public double getDouble() {
    return this.mcAA.MC_FIELDAA.MC_FIELDbJ;
  }

  @Override
  public Object getObject10(Object cPacketUseEntity) {
    return ((MC_CLASSjB) cPacketUseEntity).MC_METHODqC(this.mcAA.MC_FIELDlA);
  }

  @Override
  public void updateObject(Object value, int intValue) {
    if (value instanceof MC_CLASSjB) {
      super.moduleManager.combatStateAdapter.memberAccessorBase44.writeObject(value, intValue);
    }

    throw new ClientRuntimeException(StringTable.STR_NOT_ATTACK_PACKET);
  }

  @Override
  public int lookupInt(Object value) {
    if (value instanceof MC_CLASSjB) {
      return super.moduleManager.combatStateAdapter.memberAccessorBase44.readInt(value);
    } else {
      throw new ClientRuntimeException(StringTable.STR_NOT_ATTACK_PACKET);
    }
  }

  @Override
  public boolean matchesObject5(Object cPacketUseEntity) {
    if (cPacketUseEntity instanceof MC_CLASSjB) {
      return (((MC_CLASSjB) cPacketUseEntity).MC_METHOD2H() == MC_CLASSgD.MC_FIELDOG);
    } else {
      return false;
    }
  }

  @Override
  public int getInt9(Object itemStack) {
    return ((MC_CLASSaA) itemStack).MC_METHODmE();
  }

  @Override
  public int getInt10(Object itemStack) {
    return ((MC_CLASSaA) itemStack).MC_METHOD_A();
  }

  @Override
  public int getInt3(Object sPacketEntityStatus) {
    MC_CLASSJA entity;
    MC_CLASSSD sPacketEntityStatus2;
    return sPacketEntityStatus instanceof MC_CLASSSD
            && (entity =
                    (sPacketEntityStatus2 = (MC_CLASSSD) sPacketEntityStatus)
                        .MC_METHODTH(this.mcAA.MC_FIELDlA))
                != null
            && sPacketEntityStatus2.MC_METHODVH() == 2
        ? entity.MC_METHODPG()
        : -1;
  }

  @Override
  public boolean matchesObject6(Object sPacketEntityStatus) {
    MC_CLASSSD sPacketEntityStatus2;
    return (sPacketEntityStatus instanceof MC_CLASSSD
        && (sPacketEntityStatus2 = (MC_CLASSSD) sPacketEntityStatus)
                .MC_METHODTH(this.mcAA.MC_FIELDlA)
            != null
        && sPacketEntityStatus2.MC_METHODVH() == 2);
  }

  @Override
  public boolean matchesObject3(Object cPacketEntityAction) {
    MC_CLASSwA cPacketEntityAction2;
    return (!(!(cPacketEntityAction instanceof MC_CLASSwA)
        || (cPacketEntityAction2 = (MC_CLASSwA) cPacketEntityAction).MC_METHODIB()
                != MC_CLASSxA.MC_FIELD_A
            && cPacketEntityAction2.MC_METHODIB() != MC_CLASSxA.MC_FIELD$A));
  }

  @Override
  public boolean matchesObject(Object minecraftValue2) {
    MC_CLASSwA minecraftValue;
    if (minecraftValue2 instanceof MC_CLASSwA) {
      if ((minecraftValue = (MC_CLASSwA) minecraftValue2).MC_METHODIB() == MC_CLASSxA.MC_FIELD_A) {
        return true;
      }

      if (minecraftValue.MC_METHODIB() == MC_CLASSxA.MC_FIELD$A) {
        return false;
      }
    }

    return false;
  }

  @Override
  public int readInt() {
    long address2;
    if ((address2 = DoomsDay.getLong()) - this.address > 250L) {
      try {
        this.index =
            super.moduleManager.combatStateAdapter.memberAccessorBase32.readInt(MC_CLASSAA.class);
      } catch (Throwable exception) {
        this.index = -1;
      }

      this.address = address2;
    }

    return this.index;
  }

  @Override
  public Object getObject2() {
    return this.mcaA;
  }

  @Override
  public Object getObject3() {
    return this.mcaA2;
  }

  @Override
  public Object getObject4() {
    return this.mcaA3;
  }

  @Override
  public Object getObject5() {
    return this.mcaA4;
  }
}
