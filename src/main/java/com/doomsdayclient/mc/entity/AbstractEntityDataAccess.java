package com.doomsdayclient.mc.entity;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.listener.ClickMouseListener;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.versions.MethodMappings_1_16_5;
import com.doomsdayclient.mc.inventory.InventoryClickTransaction;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.module.helper.ModuleSessionAdapter;
import com.doomsdayclient.reflect.MethodInvoker;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS1C;
import net.minecraft.obf.MC_CLASS1E;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASS5F;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSEH;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSFH;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSVD;
import net.minecraft.obf.MC_CLASSWE;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSYE;
import net.minecraft.obf.MC_CLASSaD;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASScF;
import net.minecraft.obf.MC_CLASSdF;
import net.minecraft.obf.MC_CLASSgE;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSjC;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSkE;
import net.minecraft.obf.MC_CLASSlH;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSrD;
import net.minecraft.obf.MC_CLASSuB;
import net.minecraft.obf.MC_CLASSvE;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSxA;
import net.minecraft.obf.MC_CLASSxB;
import net.minecraft.obf.MC_CLASSyA;
import net.minecraft.obf.MC_CLASSzA;

public abstract class AbstractEntityDataAccess extends MinecraftGameBridge {
  private MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public boolean active;
  public boolean visible;
  public MethodInvoker methodInvoker;
  private MC_CLASS1C mc1C = new MC_CLASS1C();
  public long address;
  public int index;
  public MC_CLASSpA mcpA = new MC_CLASSpA(MC_CLASS5B.MC_FIELDsE);
  public MC_CLASSpA mcpA2 = new MC_CLASSpA(MC_CLASS5B.MC_FIELDzE);
  public MC_CLASSpA mcpA3 = new MC_CLASSpA(MC_CLASS5B.MC_FIELD6E);
  public MC_CLASSpA mcpA4 = new MC_CLASSpA(MC_CLASS5B.MC_FIELD_E);

  @Override
  public boolean matchesObject19(Object value) {
    return value instanceof MC_CLASSgE;
  }

  @Override
  public void execute7() {
    super.moduleManager.worldStateAdapter.memberAccessorBase78.writeObject(this.mcAA, 0);
  }

  @Override
  public float createFloat(Object value, Object value2, Object blockPos) {
    return this.mcAA
        .MC_FIELDjA
        .MC_METHOD4A((MC_CLASSkA) blockPos)
        .MC_METHOD1K(this.mcAA.MC_FIELDjA, (MC_CLASSkA) blockPos);
  }

  @Override
  public void execute4() {
    this.mcAA.MC_FIELDFA.MC_METHODMH();
  }

  @Override
  public Object getObject8(Object playerEntity) {
    return ((MC_CLASSGA) playerEntity).MC_METHODEG();
  }

  @Override
  public Object getObject7(Object playerEntity) {
    return ((MC_CLASSGA) playerEntity).MC_METHODCG();
  }

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object cClickWindowPacket) {
    MC_CLASSVD cClickWindowPacket2 = (MC_CLASSVD) cClickWindowPacket;
    int windowId = cClickWindowPacket2.MC_METHOD7R();
    int slotId = cClickWindowPacket2.MC_METHOD8R();
    int usedButton = cClickWindowPacket2.MC_METHOD9R();
    int ordinal = cClickWindowPacket2.MC_METHOD0R().ordinal();
    MC_CLASSFA player = this.mcAA.MC_FIELDFA;
    return new InventoryClickTransaction(windowId, slotId, usedButton, ordinal, player);
  }

  @Override
  public void applyObject(Object value, InventoryClickTransaction inventoryClickTransaction) {
    this.mcAA.MC_FIELDnA.MC_METHODJH(
        inventoryClickTransaction.index,
        inventoryClickTransaction.count,
        inventoryClickTransaction.size,
        MC_CLASSaD.MC_METHODoJ()[inventoryClickTransaction.length],
        this.mcAA.MC_FIELDFA);
  }

  @Override
  public void execute6() {
    if (super.moduleManager.worldStateAdapter.memberAccessorBase78 != null && this.isActive8()) {
      this.execute7();
    }
  }

  @Override
  public Object getObject13(Object keyBinding) {
    return MC_CLASSIA.MC_METHODwR(((MC_CLASSCA) keyBinding).MC_METHODvR());
  }

  @Override
  public Object getObject9(Object entity) {
    return ((MC_CLASSPA) entity).MC_METHODhI();
  }

  @Override
  public int getInt2() {
    return super.moduleManager.worldStateAdapter.memberAccessorBase78 != null
        ? super.moduleManager.worldStateAdapter.memberAccessorBase78.readInt(this.mcAA)
        : 0;
  }

  @Override
  public boolean matchesObject8(Object itemStack) {
    return ((MC_CLASSpA) itemStack).MC_METHODZF();
  }

  @Override
  public int getInt4(Object itemStack) {
    return ((MC_CLASSpA) itemStack).MC_METHODjF();
  }

  @Override
  public Object buildObject() {
    return MC_CLASSpA.MC_FIELDbD;
  }

  @Override
  public int buildInt() {
    return this.mcAA.MC_FIELDAA.MC_FIELDBC;
  }

  @Override
  public int createInt() {
    return super.moduleManager.worldStateAdapter.memberAccessorBase66.readInt(
        this.mcAA.MC_FIELDFA.MC_FIELDqA);
  }

  @Override
  public Object createObject() {
    return this.mcAA.MC_FIELDFA.MC_METHODcB();
  }

  @Override
  public Object computeObject() {
    return this.mcAA.MC_FIELDFA.MC_METHODbB();
  }

  @Override
  public boolean isActive() {
    return this.mcAA.MC_FIELDAA.MC_FIELDWC;
  }

  @Override
  public void applyInt(int intValue, Object entity) {
    this.mcAA.MC_FIELDjA.MC_METHODLB(intValue, (MC_CLASSPA) entity);
  }

  @Override
  public float getFloat(Object entity) {
    return ((MC_CLASSPA) entity).MC_FIELDGG;
  }

  @Override
  public void applyObject(Object entity, float stepHeight) {
    ((MC_CLASSPA) entity).MC_FIELDGG = stepHeight;
  }

  @Override
  public void setObject4(Object object4) {
    if (object4 instanceof MC_CLASSxB) {
      this.active = true;
      if (((MC_CLASSxB) object4).MC_METHODOK() == MC_CLASSvE.MC_FIELDzH) {
        this.visible = true;
      }
    }

    if (object4 instanceof MC_CLASS2A) {
      this.active = true;
    }
  }

  @Override
  public int getInt9(Object itemStack) {
    return ((MC_CLASSpA) itemStack).MC_METHOD9F();
  }

  @Override
  public int getInt10(Object itemStack) {
    return ((MC_CLASSpA) itemStack).MC_METHOD8A();
  }

  @Override
  public void setObject3(Object object3) {
    MC_CLASShA objectMouseOver = (MC_CLASShA) object3;
    this.active = false;
    if (this.isActive7()) {
      if (this.mcAA.MC_FIELDiA instanceof MC_CLASSiA) {
        if (!super.enabled) {
          this.execute7();
        }

        super.enabled = true;
      } else {
        super.enabled = false;
      }

      this.execute6();
    } else {
      this.execute7();
    }

    MC_CLASShA objectMouseOver2 = this.mcAA.MC_FIELDiA;
    this.mcAA.MC_FIELDiA = objectMouseOver;
    this.clearState();
    ClickMouseListener.enabled = true;
    if (super.moduleManager.worldStateAdapter.methodInvoker10 != null) {
      super.moduleManager.worldStateAdapter.methodInvoker10.setObject(this.mcAA);
    }

    ClickMouseListener.enabled = false;
    this.mcAA.MC_FIELDiA = objectMouseOver2;
    if (!this.active) {
      this.setObject9(object3);
    }
  }

  public void setObject9(Object minecraftValue2) {
    MC_CLASShA minecraftValue = (MC_CLASShA) minecraftValue2;
    int intValue;
    if (!this.isActive7()
        || !this.isActive9()
        || (intValue = this.getInt2()) <= 0
        || intValue > 10) {
      if (minecraftValue != null && !this.mcAA.MC_FIELDFA.MC_METHODwN()) {
        if (minecraftValue.MC_METHOD5C() == MC_CLASSuB.MC_FIELDyC) {
          this.mcAA.MC_FIELDnA.MC_METHODwD(
              this.mcAA.MC_FIELDFA, ((MC_CLASSiA) minecraftValue).MC_METHODuD());
        } else if (minecraftValue.MC_METHOD5C() == MC_CLASSuB.MC_FIELDtC) {
          MC_CLASSjA minecraftValue3;
          MC_CLASSkA pos = (minecraftValue3 = (MC_CLASSjA) minecraftValue).MC_METHODzA();
          if (!this.mcAA.MC_FIELDjA.MC_METHOD4A(pos).MC_METHODzM()) {
            this.mcAA.MC_FIELDnA.MC_METHODvM(pos, minecraftValue3.MC_METHODZB());
          }
        } else {
          this.mcAA.MC_FIELDFA.MC_METHODMH();
        }

        this.mcAA.MC_FIELDFA.MC_METHODVD(MC_CLASS3B.MC_FIELDnC);
      }
    }
  }

  private void clearState() {
    if (this.mcAA.MC_FIELDiA instanceof MC_CLASSiA) {
      MC_CLASSiA objectMouseOver = (MC_CLASSiA) this.mcAA.MC_FIELDiA;
      MC_CLASSMA eyePosition = this.mcAA.MC_FIELDFA.MC_METHODFK(1.0F);
      MC_CLASSMA hitVec = objectMouseOver.MC_METHODUE();
      double doubleValue = eyePosition.MC_METHODOD(hitVec);
      double doubleValue2 = this.getDouble(doubleValue);
      if (doubleValue != doubleValue2) {
        double difference = eyePosition.MC_FIELDSA - hitVec.MC_FIELDSA;
        double difference2 = eyePosition.MC_FIELDTA - hitVec.MC_FIELDTA;
        double difference3 = eyePosition.MC_FIELDUA - hitVec.MC_FIELDUA;
        difference = difference / doubleValue * doubleValue2;
        difference2 = difference2 / doubleValue * doubleValue2;
        difference3 = difference3 / doubleValue * doubleValue2;
        this.mcAA.MC_FIELDiA =
            new MC_CLASSiA(
                objectMouseOver.MC_METHODuD(),
                new MC_CLASSMA(
                    eyePosition.MC_FIELDSA + difference,
                    eyePosition.MC_FIELDTA + difference2,
                    eyePosition.MC_FIELDUA + difference3));
      }
    }
  }

  @Override
  public boolean matchesObject(Object entity, boolean flag) {
    this.active = false;
    this.visible = false;
    MC_CLASShA objectMouseOver = this.mcAA.MC_FIELDiA;
    if (flag) {
      if (!(this.mcAA.MC_FIELDiA instanceof MC_CLASSiA)
          || ((MC_CLASSiA) this.mcAA.MC_FIELDiA).MC_METHODuD() != entity) {
        this.mcAA.MC_FIELDiA = new MC_CLASSiA((MC_CLASSPA) entity);
      }

      this.clearState();
    } else {
      MC_CLASSMA hitVec = this.mcAA.MC_FIELDiA.MC_METHOD6C();
      MC_CLASSMA hitVec2 = this.mcAA.MC_FIELDFA.MC_METHODFK(1.0F);
      MC_CLASSDB facingFromVector =
          MC_CLASSDB.MC_METHOD7J(
              hitVec.MC_FIELDSA - hitVec2.MC_FIELDSA,
              hitVec.MC_FIELDTA - hitVec2.MC_FIELDTA,
              hitVec.MC_FIELDUA - hitVec2.MC_FIELDUA);
      hitVec2 = this.mcAA.MC_FIELDiA.MC_METHOD6C();
      this.mcAA.MC_FIELDiA =
          MC_CLASSjA.MC_METHOD8J(
              hitVec2,
              facingFromVector,
              new MC_CLASSkA(
                  MC_CLASSkB.MC_METHODVC(hitVec2.MC_FIELDSA),
                  MC_CLASSkB.MC_METHODVC(hitVec2.MC_FIELDTA),
                  MC_CLASSkB.MC_METHODVC(hitVec2.MC_FIELDUA)));
    }

    if (this.isActive7()) {
      this.execute6();
    } else {
      this.execute7();
    }

    ClickMouseListener.enabled = true;
    if (super.moduleManager.worldStateAdapter.methodInvoker10 != null) {
      super.moduleManager.worldStateAdapter.methodInvoker10.setObject(this.mcAA);
    }

    ClickMouseListener.enabled = false;
    this.mcAA.MC_FIELDiA = objectMouseOver;
    if (!this.active) {
      this.writeObject(entity, true);
    }

    return this.visible;
  }

  private void writeObject(Object entity, boolean flag) {
    int intValue;
    if (!this.isActive7()
        || !this.isActive9()
        || (intValue = this.getInt2()) <= 0
        || intValue > 10) {
      if (flag) {
        this.mcAA.MC_FIELDnA.MC_METHODwD(this.mcAA.MC_FIELDFA, (MC_CLASSPA) entity);
      } else {
        this.mcAA.MC_FIELDFA.MC_METHODMH();
      }

      this.mcAA.MC_FIELDFA.MC_METHODVD(MC_CLASS3B.MC_FIELDnC);
    }
  }

  @Override
  public void refresh() {
    if (this.methodInvoker == null) {
      try {
        DoomsDay doomsDay = super.moduleManager.doomsDay;
        MethodMappings_1_16_5 methodMappings_1_13 =
            super.moduleManager
                .doomsDay
                .bootstrapContext
                .getMappingRegistry5()
                .methodMappingTable
                .getMethodMappings_1_13();
        this.methodInvoker =
            ModuleSessionAdapter.createMethodInvoker(doomsDay, methodMappings_1_13.mappedMethod25);
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
        this.methodInvoker = MethodInvoker.METHOD_INVOKER;
      }
    }

    this.methodInvoker.createObject(this.mcAA.MC_FIELDnA);
  }

  @Override
  public int getInt() {
    return this.mcAA.MC_FIELDFA.MC_FIELDkA.MC_FIELDmA;
  }

  @Override
  public void setInt(int currentItem) {
    this.mcAA.MC_FIELDFA.MC_FIELDkA.MC_FIELDmA = currentItem;
  }

  @Override
  public float getFloat() {
    return this.mcAA.MC_METHODKF();
  }

  @Override
  public Object getObject5(Object blockPosition2) {
    net.minecraft.obf.MC_CLASSkA blockPosition = (net.minecraft.obf.MC_CLASSkA) blockPosition2;
    MC_CLASSYA shape;
    return (shape =
                this.mcAA
                    .MC_FIELDjA
                    .MC_METHOD4A(blockPosition)
                    .MC_METHODTD(this.mcAA.MC_FIELDjA, blockPosition))
            == MC_CLASSGB.MC_METHODQD()
        ? null
        : shape.MC_METHODGC();
  }

  @Override
  public int parseInt(Object livingEntity) {
    MC_CLASSwA livingEntity2;
    MC_CLASSpA activeItemStack = (livingEntity2 = (MC_CLASSwA) livingEntity).MC_METHODaP();
    return !this.matchesObject8(activeItemStack)
        ? activeItemStack.MC_METHOD_L() - livingEntity2.MC_METHODbP()
        : 0;
  }

  @Override
  public void applyString(String text) {
    this.mcAA.MC_FIELDFA.MC_METHODaA(new MC_CLASSSA(text), false);
  }

  @Override
  public float getFloat2() {
    return this.mcAA.MC_FIELDFA.MC_FIELDyA;
  }

  @Override
  public float getFloat3() {
    return this.mcAA.MC_FIELDFA.MC_FIELDXA;
  }

  @Override
  public void applyFloat(float rotationPitch) {
    this.mcAA.MC_FIELDFA.MC_FIELDyA = rotationPitch;
  }

  @Override
  public void setFloat(float rotationYaw) {
    this.mcAA.MC_FIELDFA.MC_FIELDXA = rotationYaw;
  }

  @Override
  public Object createObject(Object minecraftValue2) {
    MC_CLASSpA minecraftValue;
    if ((minecraftValue = (MC_CLASSpA) minecraftValue2).MC_METHODVB() == MC_CLASS5B.MC_FIELDdK) {
      String text = null;
      MC_CLASS1C tag;
      if ((tag = minecraftValue.MC_METHODkF()) == null) {
        return "player";
      } else {
        if (tag.MC_METHODMR("SkullOwner", 8)) {
          text = tag.MC_METHODnF("SkullOwner");
        } else if (tag.MC_METHODMR("SkullOwner", 10)) {
          if ((tag = tag.MC_METHODNR("SkullOwner")).MC_METHODMR("Name", 8)) {
            text = tag.MC_METHODnF("Name");
          } else if (tag.MC_METHODMR("Id", 11)) {
            int[] intArray = tag.MC_METHODLS("Id");
            StringBuilder builder = new StringBuilder();

            for (int index2 = 0; index2 < MathHelper.createInt(intArray.length, 6); index2++) {
              builder.append(index2);
            }

            return builder.toString();
          }
        }

        return text == null
            ? this.mcAA
                .MC_METHOD8D()
                .MC_METHODOF(minecraftValue, this.mcAA.MC_FIELDjA, this.mcAA.MC_FIELDFA)
            : text;
      }
    } else {
      return null;
    }
  }

  @Override
  public boolean matchesObject4(Object itemStack) {
    return MC_CLASSrD.MC_METHODQR((MC_CLASSpA) itemStack, MC_CLASS5B.MC_FIELDhK);
  }

  @Override
  public boolean supportsObject(Object abstractArrowEntity) {
    ((MC_CLASSYE) abstractArrowEntity).MC_METHODRR(this.mc1C);
    return this.mc1C.MC_METHODSR("inGround");
  }

  @Override
  public int createInt(Object itemStack2) {
    net.minecraft.obf.MC_CLASSpA itemStack = (net.minecraft.obf.MC_CLASSpA) itemStack2;
    if (itemStack.MC_METHODVB() != MC_CLASS5B.MC_FIELDVD) {
      return 0;
    } else {
      MC_CLASSWE potionFromItem;
      if ((potionFromItem = MC_CLASSEH.MC_METHODBS(itemStack)) == MC_CLASSFH.MC_FIELDCL) {
        return 0;
      } else {
        Iterator iterator = potionFromItem.MC_METHODCS().iterator();

        while (iterator.hasNext()) {
          MC_CLASSxA item;
          if ((item = (MC_CLASSxA) iterator.next()).MC_METHODaF() == MC_CLASSbB.MC_FIELDbG) {
            return item.MC_METHODDB() + 1;
          }
        }

        return 0;
      }
    }
  }

  @Override
  public Object getObject() {
    return null;
  }

  @Override
  public void setObject(Object object) {}

  @Override
  public void tick() {
    this.mcAA.MC_FIELDjA.MC_METHODvQ();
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
  public void applyObject(Object framebuffer, Object value) {
    if (framebuffer instanceof MC_CLASSjC) {
      ((MC_CLASSjC) framebuffer).MC_METHODcE(false);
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
  public void applyEntityVelocityCons(EntityVelocityConsumer entityVelocityConsumer, Object value) {
    MC_CLASScF scoreboard = this.mcAA.MC_FIELDjA.MC_METHODdO();
    MC_CLASS1E objectiveInDisplaySlot = null;
    MC_CLASS5F playersTeam;
    int colorIndex;
    if ((playersTeam = scoreboard.MC_METHODaS(this.mcAA.MC_FIELDFA.MC_METHODgS())) != null
        && (colorIndex = playersTeam.MC_METHODGR().MC_METHODzS()) >= 0) {
      objectiveInDisplaySlot = scoreboard.MC_METHOD5M(colorIndex + 3);
    }

    MC_CLASS1E scoreObjective;
    if ((scoreObjective =
            objectiveInDisplaySlot != null ? objectiveInDisplaySlot : scoreboard.MC_METHOD5M(1))
        != null) {
      for (MC_CLASSdF score : scoreboard.MC_METHOD1S(scoreObjective)) {
        playersTeam = scoreboard.MC_METHODaS(score.MC_METHOD2S());
        MC_CLASSSA stringTextComponent = new MC_CLASSSA(score.MC_METHOD2S());
        entityVelocityConsumer.applyObject(
            playersTeam, stringTextComponent, score.MC_METHOD2S(), value);
      }
    }
  }

  @Override
  public double getDouble() {
    return this.mcAA.MC_FIELDAA.MC_FIELDsK;
  }

  @Override
  public Object getObject10(Object cUseEntityPacket) {
    return ((MC_CLASSxB) cUseEntityPacket).MC_METHOD0C(this.mcAA.MC_FIELDjA);
  }

  @Override
  public int lookupInt(Object value) {
    if (value instanceof MC_CLASSxB) {
      return super.moduleManager.worldStateAdapter.memberAccessorBase81.readInt(value);
    } else {
      throw new ClientRuntimeException(StringTable.STR_NOT_ATTACK_PACKET);
    }
  }

  @Override
  public void updateObject(Object value, int intValue) {
    if (value instanceof MC_CLASSxB) {
      super.moduleManager.worldStateAdapter.memberAccessorBase81.writeObject(value, intValue);
    }

    throw new ClientRuntimeException(StringTable.STR_NOT_ATTACK_PACKET);
  }

  @Override
  public boolean matchesObject5(Object cUseEntityPacket) {
    if (cUseEntityPacket instanceof MC_CLASSxB) {
      return (((MC_CLASSxB) cUseEntityPacket).MC_METHODOK() == MC_CLASSvE.MC_FIELDzH);
    } else {
      return false;
    }
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    this.mcAA.MC_FIELDFA.MC_METHOD$S(MC_CLASSlH.MC_FIELDTL, floatValue, floatValue2);
  }

  @Override
  public int getInt3(Object sEntityStatusPacket) {
    MC_CLASSPA entity;
    MC_CLASSkE sEntityStatusPacket2;
    return sEntityStatusPacket instanceof MC_CLASSkE
            && (entity =
                    (sEntityStatusPacket2 = (MC_CLASSkE) sEntityStatusPacket)
                        .MC_METHOD$J(this.mcAA.MC_FIELDjA))
                != null
            && sEntityStatusPacket2.MC_METHODAK() == 2
        ? entity.MC_METHODXI()
        : -1;
  }

  @Override
  public boolean matchesObject6(Object sEntityStatusPacket) {
    MC_CLASSkE sEntityStatusPacket2;
    return (sEntityStatusPacket instanceof MC_CLASSkE
        && (sEntityStatusPacket2 = (MC_CLASSkE) sEntityStatusPacket)
                .MC_METHOD$J(this.mcAA.MC_FIELDjA)
            != null
        && sEntityStatusPacket2.MC_METHODAK() == 2);
  }

  @Override
  public boolean matchesObject3(Object cEntityActionPacket) {
    MC_CLASSyA cEntityActionPacket2;
    return (!(!(cEntityActionPacket instanceof MC_CLASSyA)
        || (cEntityActionPacket2 = (MC_CLASSyA) cEntityActionPacket).MC_METHODgB()
                != MC_CLASSzA.MC_FIELDsA
            && cEntityActionPacket2.MC_METHODgB() != MC_CLASSzA.MC_FIELDrA));
  }

  @Override
  public boolean matchesObject(Object minecraftValue2) {
    MC_CLASSyA minecraftValue;
    if (minecraftValue2 instanceof MC_CLASSyA) {
      if ((minecraftValue = (MC_CLASSyA) minecraftValue2).MC_METHODgB() == MC_CLASSzA.MC_FIELDsA) {
        return true;
      }

      if (minecraftValue.MC_METHODgB() == MC_CLASSzA.MC_FIELDrA) {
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
            super.moduleManager.worldStateAdapter.memberAccessorBase68.readInt(MC_CLASSAA.class);
      } catch (Throwable exception) {
        this.index = -1;
      }

      this.address = address2;
    }

    return this.index;
  }

  @Override
  public Object getObject2() {
    return this.mcpA;
  }

  @Override
  public Object getObject3() {
    return this.mcpA2;
  }

  @Override
  public Object getObject4() {
    return this.mcpA3;
  }

  @Override
  public Object getObject5() {
    return this.mcpA4;
  }

  @Override
  public Object getObject(Object playerEntity) {
    return ((MC_CLASSGA) playerEntity).MC_FIELDZD.MC_FIELDaD.MC_METHODDG(3);
  }

  @Override
  public Object findObject(Object playerEntity) {
    return ((MC_CLASSGA) playerEntity).MC_FIELDZD.MC_FIELDaD.MC_METHODDG(2);
  }

  @Override
  public Object fromObject(Object playerEntity) {
    return ((MC_CLASSGA) playerEntity).MC_FIELDZD.MC_FIELDaD.MC_METHODDG(1);
  }

  @Override
  public Object parseObject(Object playerEntity) {
    return ((MC_CLASSGA) playerEntity).MC_FIELDZD.MC_FIELDaD.MC_METHODDG(0);
  }
}
