package com.doomsdayclient.mc.entity;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.command.chat.ChatScreen1_12;
import com.doomsdayclient.command.chat.ChatScreenProxy;
import com.doomsdayclient.event.listener.ClickMouseListener;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.versions.MethodMappings_1_13_2;
import com.doomsdayclient.mc.inventory.InventoryClickTransaction;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.ModuleSessionAdapter;
import com.doomsdayclient.reflect.MethodInvoker;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS.D;
import net.minecraft.obf.MC_CLASS3E;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS4B;
import net.minecraft.obf.MC_CLASS4C;
import net.minecraft.obf.MC_CLASS4F;
import net.minecraft.obf.MC_CLASS5F;
import net.minecraft.obf.MC_CLASS6F;
import net.minecraft.obf.MC_CLASS8E;
import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSCE;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSRG;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSaC;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASShE;
import net.minecraft.obf.MC_CLASSiE;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSnD;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSoC;
import net.minecraft.obf.MC_CLASSrB;
import net.minecraft.obf.MC_CLASStD;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSxA;
import net.minecraft.obf.MC_CLASSyB;
import net.minecraft.obf.MC_CLASSyD;
import net.minecraft.obf.MC_CLASSzA;

public class EntityDataAccess1_13 extends MinecraftGameBridge {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public boolean active;
  public boolean visible;
  public MethodInvoker methodInvoker;
  public MC_CLASSoC mcoC = new MC_CLASSoC();
  public static final MC_CLASSUB MC_UB =
      new MC_CLASSUB(StringTable.STR_TEXTURES_GUI_CONTAINER_INVENTORY_P.readString());
  public long address;
  public int index;
  public MC_CLASSmA mcmA = new MC_CLASSmA(MC_CLASSyB.MC_FIELDRE);
  public MC_CLASSmA mcmA2 = new MC_CLASSmA(MC_CLASSyB.MC_FIELDYE);
  public MC_CLASSmA mcmA3 = new MC_CLASSmA(MC_CLASSyB.MC_FIELDeE);
  public MC_CLASSmA mcmA4 = new MC_CLASSmA(MC_CLASSyB.MC_FIELDkE);

  @Override
  public boolean matchesObject19(Object value) {
    return value instanceof MC_CLASStD;
  }

  @Override
  public float createFloat(Object iBlockState, Object world, Object blockPos) {
    return ((MC_CLASSkA) iBlockState)
        .MC_METHODuB()
            .MC_METHOD3I((MC_CLASSkA) iBlockState, (MC_CLASSjA) world, (MC_CLASSgA) blockPos);
  }

  @Override
  public void execute4() {
    this.mcAA.MC_FIELDAA.MC_METHODHG();
  }

  @Override
  public boolean matchesObject8(Object itemStack) {
    return ((MC_CLASSmA) itemStack).MC_METHODpE();
  }

  @Override
  public Object getObject9(Object entity) {
    return ((MC_CLASSHA) entity).MC_METHODmG();
  }

  @Override
  public Object getObject8(Object entityPlayer) {
    return ((MC_CLASSKA) entityPlayer).MC_METHODJF();
  }

  @Override
  public void setBoolean(boolean onGround) {
    this.mcAA.MC_FIELDAA.MC_FIELDrA = onGround;
  }

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object cPacketClickWindow) {
    MC_CLASS4C cPacketClickWindow2 = (MC_CLASS4C) cPacketClickWindow;
    int windowId = cPacketClickWindow2.MC_METHODQO();
    int slotId = cPacketClickWindow2.MC_METHODRO();
    int usedButton = cPacketClickWindow2.MC_METHODSO();
    int ordinal = cPacketClickWindow2.MC_METHODTO().ordinal();
    MC_CLASSBA player = this.mcAA.MC_FIELDAA;
    return new InventoryClickTransaction(windowId, slotId, usedButton, ordinal, player);
  }

  @Override
  public Object getObject13(Object keyBinding) {
    return MC_CLASSGA.MC_METHODbO(((MC_CLASSEA) keyBinding).MC_METHODaO());
  }

  @Override
  public int getInt9(Object itemStack) {
    return ((MC_CLASSmA) itemStack).MC_METHOD$E();
  }

  @Override
  public int getInt10(Object itemStack) {
    return ((MC_CLASSmA) itemStack).MC_METHOD7A();
  }

  @Override
  public void applyObject(Object value, InventoryClickTransaction inventoryClickTransaction) {
    this.mcAA.MC_FIELDnA.MC_METHODEG(
        inventoryClickTransaction.index,
        inventoryClickTransaction.count,
        inventoryClickTransaction.size,
        MC_CLASS9C.MC_METHODwH()[inventoryClickTransaction.length],
        this.mcAA.MC_FIELDAA);
  }

  @Override
  public Object getObject7(Object entityPlayer) {
    return ((MC_CLASSKA) entityPlayer).MC_METHODHF();
  }

  @Override
  public void applyObject(Object keyBinding, boolean flag) {
    MC_CLASSEA.MC_METHODTI(((MC_CLASSEA) keyBinding).MC_METHODBA(), flag);
  }

  @Override
  public int getInt4(Object itemStack) {
    return ((MC_CLASSmA) itemStack).MC_METHODyE();
  }

  @Override
  public void execute7() {
    super.moduleManager.movementStateAdapter.memberAccessorBase36.writeObject(this.mcAA, 0);
  }

  @Override
  public void execute6() {
    if (super.moduleManager.movementStateAdapter.memberAccessorBase36 != null && this.isActive8()) {
      this.execute7();
    }
  }

  @Override
  public int getInt2() {
    return super.moduleManager.movementStateAdapter.memberAccessorBase36 != null
        ? super.moduleManager.movementStateAdapter.memberAccessorBase36.readInt(this.mcAA)
        : 0;
  }

  @Override
  public Object buildObject() {
    return MC_CLASSmA.MC_FIELDjD;
  }

  @Override
  public Object createObject() {
    return this.mcAA.MC_FIELDAA.MC_METHODdB();
  }

  @Override
  public Object computeObject() {
    return this.mcAA.MC_FIELDAA.MC_METHODcB();
  }

  @Override
  public boolean isActive() {
    return this.mcAA.MC_FIELDEA.MC_FIELDNC;
  }

  @Override
  public void applyInt(int intValue, Object entity) {
    this.mcAA.MC_FIELDjA.MC_METHODJB(intValue, (MC_CLASSHA) entity);
  }

  @Override
  public float getFloat(Object entity) {
    return ((MC_CLASSHA) entity).MC_FIELDMF;
  }

  @Override
  public void execute() {}

  @Override
  public void applyObject(Object entity, float stepHeight) {
    ((MC_CLASSHA) entity).MC_FIELDMF = stepHeight;
  }

  @Override
  public void setObject4(Object object4) {
    if (object4 instanceof MC_CLASSrB) {
      this.active = true;
      if (((MC_CLASSrB) object4).MC_METHODUI() == D.MC_FIELDvG) {
        this.visible = true;
      }
    }

    if (object4 instanceof MC_CLASSzA) {
      this.active = true;
    }
  }

  @Override
  public void setObject3(Object object3) {
    MC_CLASSfA objectMouseOver = (MC_CLASSfA) object3;
    this.active = false;
    if (this.isActive7()) {
      if (this.mcAA.MC_FIELDhA != null && this.mcAA.MC_FIELDhA.MC_FIELDiA != null) {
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

    MC_CLASSfA objectMouseOver2 = this.mcAA.MC_FIELDhA;
    this.mcAA.MC_FIELDhA = objectMouseOver;
    if (this.mcAA.MC_FIELDhA != null && this.mcAA.MC_FIELDhA.MC_FIELDiA != null) {
      this.setMcfA(this.mcAA.MC_FIELDhA);
    }

    ClickMouseListener.enabled = true;
    if (this.mcAA.MC_FIELDhA != null
        && super.moduleManager.movementStateAdapter.methodInvoker3 != null) {
      super.moduleManager.movementStateAdapter.methodInvoker3.setObject(this.mcAA);
    }

    ClickMouseListener.enabled = false;
    this.mcAA.MC_FIELDhA = objectMouseOver2;
    if (!this.active) {
      this.setObject9(object3);
    }
  }

  public void setObject9(Object object9) {
    int intValue;
    if (!this.isActive7()
        || !this.isActive9()
        || (intValue = this.getInt2()) <= 0
        || intValue > 10) {
      MC_CLASSfA rayTraceResult;
      if ((rayTraceResult = (MC_CLASSfA) object9) != null && !this.mcAA.MC_FIELDAA.MC_METHODKL()) {
        if (rayTraceResult.MC_FIELD8B == MC_CLASSoB.MC_FIELDwC) {
          this.mcAA.MC_FIELDnA.MC_METHODbD(this.mcAA.MC_FIELDAA, rayTraceResult.MC_FIELDiA);
        } else if (rayTraceResult.MC_FIELD8B == MC_CLASSoB.MC_FIELDmC) {
          var blockPosition = rayTraceResult.MC_METHODzA();
          if (!this.mcAA.MC_FIELDjA.MC_METHOD4A(blockPosition).MC_METHODTK()) {
            this.mcAA.MC_FIELDnA.MC_METHODQK(blockPosition, rayTraceResult.MC_FIELDEB);
          }
        } else {
          this.mcAA.MC_FIELDAA.MC_METHODHG();
        }

        this.mcAA.MC_FIELDAA.MC_METHODJD(MC_CLASS4B.MC_FIELDgC);
      }
    }
  }

  private void setMcfA(MC_CLASSfA mcfA) {
    MC_CLASS4A eyePosition = this.mcAA.MC_FIELDAA.MC_METHODKI(1.0F);
    MC_CLASS4A hitVec = mcfA.MC_FIELD0B;
    double doubleValue = eyePosition.MC_METHODPD(hitVec);
    double doubleValue2 = this.getDouble(doubleValue);
    if (doubleValue != doubleValue2) {
      double difference = eyePosition.MC_FIELDDC - hitVec.MC_FIELDDC;
      double difference2 = eyePosition.MC_FIELDEC - hitVec.MC_FIELDEC;
      double difference3 = eyePosition.MC_FIELDFC - hitVec.MC_FIELDFC;
      difference = difference / doubleValue * doubleValue2;
      difference2 = difference2 / doubleValue * doubleValue2;
      difference3 = difference3 / doubleValue * doubleValue2;
      mcfA.MC_FIELD0B =
          new MC_CLASS4A(
              eyePosition.MC_FIELDDC + difference,
              eyePosition.MC_FIELDEC + difference2,
              eyePosition.MC_FIELDFC + difference3);
    }
  }

  @Override
  public boolean matchesObject(Object entity, boolean flag) {
    this.active = false;
    this.visible = false;
    MC_CLASSfA objectMouseOver = this.mcAA.MC_FIELDhA;
    if (flag) {
      if (this.mcAA.MC_FIELDhA == null || this.mcAA.MC_FIELDhA.MC_FIELDiA != entity) {
        this.mcAA.MC_FIELDhA = new MC_CLASSfA((MC_CLASSHA) entity);
      }

      this.setMcfA(this.mcAA.MC_FIELDhA);
    } else {
      MC_CLASS4A vec3d;
      if (this.mcAA.MC_FIELDhA != null) {
        vec3d = this.mcAA.MC_FIELDhA.MC_FIELD0B;
      } else {
        vec3d = new MC_CLASS4A(0.0, 0.0, 0.0);
      }

      this.mcAA.MC_FIELDhA =
          new MC_CLASSfA(
              MC_CLASSoB.MC_FIELD9B,
              vec3d,
              MC_CLASSBB.MC_FIELDZC,
              new MC_CLASSgA(
                  MC_CLASSgB.MC_METHODMC(vec3d.MC_FIELDDC),
                  MC_CLASSgB.MC_METHODMC(vec3d.MC_FIELDEC),
                  MC_CLASSgB.MC_METHODMC(vec3d.MC_FIELDFC)));
    }

    if (this.isActive7()) {
      this.execute6();
    } else {
      this.execute7();
    }

    ClickMouseListener.enabled = true;
    if (super.moduleManager.movementStateAdapter.methodInvoker3 != null) {
      super.moduleManager.movementStateAdapter.methodInvoker3.setObject(this.mcAA);
    }

    ClickMouseListener.enabled = false;
    this.mcAA.MC_FIELDhA = objectMouseOver;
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
        this.mcAA.MC_FIELDnA.MC_METHODbD(this.mcAA.MC_FIELDAA, (MC_CLASSHA) entity);
      } else {
        this.mcAA.MC_FIELDAA.MC_METHODHG();
      }

      this.mcAA.MC_FIELDAA.MC_METHODJD(MC_CLASS4B.MC_FIELDgC);
    }
  }

  @Override
  public boolean isValid() {
    return false;
  }

  @Override
  public boolean isReady() {
    return false;
  }

  @Override
  public boolean isSupported() {
    return false;
  }

  @Override
  public boolean canRun() {
    return this.mcAA.MC_FIELDAA.MC_FIELDrA;
  }

  @Override
  public boolean matchesObject10(Object entity) {
    return ((MC_CLASSHA) entity).MC_FIELDyC;
  }

  @Override
  public void refresh() {
    if (this.methodInvoker == null) {
      try {
        DoomsDay doomsDay = super.moduleManager.doomsDay;
        MethodMappings_1_13_2 methodMappings_1_1 =
            super.moduleManager
                .doomsDay
                .bootstrapContext
                .getMappingRegistry2()
                .methodMappingTable
                .createMethodMappings_1_1();
        this.methodInvoker =
            ModuleSessionAdapter.createMethodInvoker(doomsDay, methodMappings_1_1.mappedMethod30);
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
        this.methodInvoker = MethodInvoker.METHOD_INVOKER;
      }
    }

    this.methodInvoker.createObject(this.mcAA.MC_FIELDnA);
  }

  @Override
  public int getInt() {
    return this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_FIELDmA;
  }

  @Override
  public void setInt(int currentItem) {
    this.mcAA.MC_FIELDAA.MC_FIELDkA.MC_FIELDmA = currentItem;
  }

  @Override
  public float getFloat() {
    return this.mcAA.MC_METHODeE();
  }

  @Override
  public Object getObject5(Object blockPos) {
    MC_CLASSgA blockPos2 = (MC_CLASSgA) blockPos;
    return this.mcAA
        .MC_FIELDjA
        .MC_METHOD4A(blockPos2)
        .MC_METHODOD(this.mcAA.MC_FIELDjA, blockPos2)
        .MC_METHODIC();
  }

  @Override
  public int parseInt(Object entityLivingBase) {
    MC_CLASSuA entityLivingBase2;
    MC_CLASSmA activeItemStack = (entityLivingBase2 = (MC_CLASSuA) entityLivingBase).MC_METHODlM();
    return !this.matchesObject8(activeItemStack)
        ? activeItemStack.MC_METHOD2J() - entityLivingBase2.MC_METHODmM()
        : 0;
  }

  @Override
  public void applyString(String text) {
    this.mcAA.MC_FIELDAA.MC_METHODeA(new MC_CLASSSA(text), false);
  }

  @Override
  public float getFloat2() {
    return this.mcAA.MC_FIELDAA.MC_FIELD5A;
  }

  @Override
  public float getFloat3() {
    return this.mcAA.MC_FIELDAA.MC_FIELDVA;
  }

  @Override
  public void applyFloat(float rotationPitch) {
    this.mcAA.MC_FIELDAA.MC_FIELD5A = rotationPitch;
  }

  @Override
  public void setFloat(float rotationYaw) {
    this.mcAA.MC_FIELDAA.MC_FIELDVA = rotationYaw;
  }

  @Override
  public Object createObject(Object minecraftValue2) {
    MC_CLASSmA minecraftValue;
    if ((minecraftValue = (MC_CLASSmA) minecraftValue2).MC_METHODXB() == MC_CLASSyB.MC_FIELDpJ) {
      String text = null;
      MC_CLASSoC tag;
      if ((tag = minecraftValue.MC_METHODzE()) == null) {
        return "player";
      } else {
        if (tag.MC_METHODyN("SkullOwner", 8)) {
          text = tag.MC_METHODSF("SkullOwner");
        } else if (tag.MC_METHODyN("SkullOwner", 10)) {
          if ((tag = tag.MC_METHODzN("SkullOwner")).MC_METHODyN("Name", 8)) {
            text = tag.MC_METHODSF("Name");
          } else if (tag.MC_METHODyN("Id", 11)) {
            int[] intArray = tag.MC_METHODeO("Id");
            StringBuilder builder = new StringBuilder();

            for (int index2 = 0; index2 < MathHelper.createInt(intArray.length, 6); index2++) {
              builder.append(index2);
            }

            return builder.toString();
          }
        }

        return text == null
            ? this.mcAA
                .MC_METHODpD()
                .MC_METHODbE(minecraftValue, this.mcAA.MC_FIELDjA, this.mcAA.MC_FIELDAA)
            : text;
      }
    } else {
      return null;
    }
  }

  @Override
  public boolean matchesObject4(Object value) {
    return false;
  }

  @Override
  public final boolean supportsObject(Object entityArrow) {
    ((MC_CLASSnD) entityArrow).MC_METHOD2N(this.mcoC);
    return (this.mcoC.MC_METHOD3N("inGround") == 1);
  }

  @Override
  public int createInt(Object itemStack2) {
    net.minecraft.obf.MC_CLASSmA itemStack = (net.minecraft.obf.MC_CLASSmA) itemStack2;
    if (itemStack.MC_METHODXB() != MC_CLASSyB.MC_FIELDND) {
      return 0;
    } else {
      MC_CLASS4F potionFromItem;
      if ((potionFromItem = MC_CLASS5F.MC_METHODXO(itemStack)) == MC_CLASS6F.MC_FIELDRK) {
        return 0;
      } else {
        Iterator iterator = potionFromItem.MC_METHODYO().iterator();

        while (iterator.hasNext()) {
          MC_CLASSvA item;
          if ((item = (MC_CLASSvA) iterator.next()).MC_METHODqE() == MC_CLASSYB.MC_FIELDdD) {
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
    this.mcAA.MC_FIELDjA.MC_METHODhN();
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
    MC_CLASS3E texture;
    if ((texture = this.mcAA.MC_METHODME().MC_METHODrL(MC_UB)) == null) {
      this.mcAA.MC_METHODME().MC_METHODNE(MC_UB);
      texture = this.mcAA.MC_METHODME().MC_METHODrL(MC_UB);
      MC_CLASSPA.MC_METHODVA(0);
    }

    return texture != null ? texture.MC_METHODsL() : -1;
  }

  @Override
  public void applyObject(Object framebuffer, Object value) {
    if (framebuffer instanceof MC_CLASSaC) {
      ((MC_CLASSaC) framebuffer).MC_METHODEE(false);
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
  public ChatScreenProxy createChatScreenProxy(
      Object value, Object entityPlayer, ModuleManager moduleManager2) {
    return new ChatScreen1_12(value, (MC_CLASSKA) entityPlayer, moduleManager2);
  }

  @Override
  public ChatScreenProxy createChatScreenProxy(
      Object value, String text, Object value2, Object value3, ModuleManager moduleManager2) {
    return new ChatScreen1_12(value, text, value2, value3, moduleManager2);
  }

  @Override
  public ChatScreenProxy createChatScreenProxy(
      ProtectedString text, Object entityPlayer, ModuleManager moduleManager2) {
    return new ChatScreen1_12(text, (MC_CLASSKA) entityPlayer, moduleManager2);
  }

  @Override
  public void applyEntityVelocityCons(EntityVelocityConsumer entityVelocityConsumer, Object value) {
    MC_CLASShE scoreboard = this.mcAA.MC_FIELDjA.MC_METHODtL();
    MC_CLASSCE objectiveInDisplaySlot = null;
    MC_CLASS8E playersTeam;
    int colorIndex;
    if ((playersTeam = scoreboard.MC_METHODNP(this.mcAA.MC_FIELDAA.MC_METHOD9O())) != null
        && (colorIndex = playersTeam.MC_METHODtN().MC_METHOD1N()) >= 0) {
      objectiveInDisplaySlot = scoreboard.MC_METHODfK(colorIndex + 3);
    }

    MC_CLASSCE scoreObjective;
    if ((scoreObjective =
            objectiveInDisplaySlot != null ? objectiveInDisplaySlot : scoreboard.MC_METHODfK(1))
        != null) {
      for (MC_CLASSiE score : scoreboard.MC_METHODUP(scoreObjective)) {
        playersTeam = scoreboard.MC_METHODNP(score.MC_METHODVP());
        MC_CLASSSA textComponentString = new MC_CLASSSA(score.MC_METHODVP());
        entityVelocityConsumer.applyObject(
            playersTeam, textComponentString, score.MC_METHODVP(), value);
      }
    }
  }

  @Override
  public double getDouble() {
    return this.mcAA.MC_FIELDEA.MC_FIELD9J;
  }

  @Override
  public Object getObject10(Object cPacketUseEntity) {
    return ((MC_CLASSrB) cPacketUseEntity).MC_METHODzC(this.mcAA.MC_FIELDjA);
  }

  @Override
  public void updateObject(Object value, int intValue) {
    if (value instanceof MC_CLASSrB) {
      super.moduleManager.movementStateAdapter.memberAccessorBase39.writeObject(value, intValue);
    }

    throw new ClientRuntimeException(StringTable.STR_NOT_ATTACK_PACKET);
  }

  @Override
  public int lookupInt(Object value) {
    if (value instanceof MC_CLASSrB) {
      return super.moduleManager.movementStateAdapter.memberAccessorBase39.readInt(value);
    } else {
      throw new ClientRuntimeException(StringTable.STR_NOT_ATTACK_PACKET);
    }
  }

  @Override
  public boolean matchesObject5(Object cPacketUseEntity) {
    if (cPacketUseEntity instanceof MC_CLASSrB) {
      return (((MC_CLASSrB) cPacketUseEntity).MC_METHODUI() == D.MC_FIELDvG);
    } else {
      return false;
    }
  }

  @Override
  public void execute3() {
    while (this.mcAA.MC_FIELDEA.MC_FIELDiK.MC_METHODUN()) {
      if (!this.mcAA.MC_FIELDAA.MC_METHODFJ()) {
        this.mcAA
            .MC_METHODCP()
            .MC_METHODEB(
                new MC_CLASS_A(
                    MC_CLASSAB.MC_FIELDlG, MC_CLASSgA.MC_FIELDmG, MC_CLASSBB.MC_FIELDeC));
      }
    }

    while (this.mcAA.MC_FIELDEA.MC_FIELDjK.MC_METHODUN()) {
      if (!this.mcAA.MC_FIELDAA.MC_METHODFJ()) {
        this.mcAA.MC_FIELDAA.MC_METHODiP(MC_CLASSaA.MC_METHODiD());
      }
    }

    if (this.mcAA.MC_FIELDAA.MC_METHODaA() && !this.mcAA.MC_FIELDEA.MC_FIELDpG.MC_METHODhA()) {
      this.mcAA.MC_FIELDnA.MC_METHODOO(this.mcAA.MC_FIELDAA);
    }
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    this.mcAA.MC_FIELDAA.MC_METHODlP(MC_CLASSRG.MC_FIELDkK, floatValue, floatValue2);
  }

  @Override
  public int getInt3(Object sPacketEntityStatus) {
    MC_CLASSHA entity;
    MC_CLASSyD sPacketEntityStatus2;
    return sPacketEntityStatus instanceof MC_CLASSyD
            && (entity =
                    (sPacketEntityStatus2 = (MC_CLASSyD) sPacketEntityStatus)
                        .MC_METHODEI(this.mcAA.MC_FIELDjA))
                != null
            && sPacketEntityStatus2.MC_METHODGI() == 2
        ? entity.MC_METHODoG()
        : -1;
  }

  @Override
  public boolean matchesObject6(Object sPacketEntityStatus) {
    MC_CLASSyD sPacketEntityStatus2;
    return (sPacketEntityStatus instanceof MC_CLASSyD
        && (sPacketEntityStatus2 = (MC_CLASSyD) sPacketEntityStatus)
                .MC_METHODEI(this.mcAA.MC_FIELDjA)
            != null
        && sPacketEntityStatus2.MC_METHODGI() == 2);
  }

  @Override
  public boolean matchesObject3(Object cPacketEntityAction) {
    MC_CLASSwA cPacketEntityAction2;
    return (!(!(cPacketEntityAction instanceof MC_CLASSwA)
        || (cPacketEntityAction2 = (MC_CLASSwA) cPacketEntityAction).MC_METHODLB()
                != MC_CLASSxA.MC_FIELDvA
            && cPacketEntityAction2.MC_METHODLB() != MC_CLASSxA.MC_FIELDuA));
  }

  @Override
  public boolean matchesObject(Object minecraftValue2) {
    MC_CLASSwA minecraftValue;
    if (minecraftValue2 instanceof MC_CLASSwA) {
      if ((minecraftValue = (MC_CLASSwA) minecraftValue2).MC_METHODLB() == MC_CLASSxA.MC_FIELDvA) {
        return true;
      }

      if (minecraftValue.MC_METHODLB() == MC_CLASSxA.MC_FIELDuA) {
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
            super.moduleManager.movementStateAdapter.memberAccessorBase27.readInt(MC_CLASSAA.class);
      } catch (Throwable exception) {
        this.index = -1;
      }

      this.address = address2;
    }

    return this.index;
  }

  @Override
  public Object getObject2() {
    return this.mcmA;
  }

  @Override
  public Object getObject3() {
    return this.mcmA2;
  }

  @Override
  public Object getObject4() {
    return this.mcmA3;
  }

  @Override
  public Object getObject5() {
    return this.mcmA4;
  }

  @Override
  public Object getObject(Object entityPlayer) {
    return ((MC_CLASSKA) entityPlayer).MC_FIELDhD.MC_FIELDiD.MC_METHODIF(3);
  }

  @Override
  public Object findObject(Object entityPlayer) {
    return ((MC_CLASSKA) entityPlayer).MC_FIELDhD.MC_FIELDiD.MC_METHODIF(2);
  }

  @Override
  public Object fromObject(Object entityPlayer) {
    return ((MC_CLASSKA) entityPlayer).MC_FIELDhD.MC_FIELDiD.MC_METHODIF(1);
  }

  @Override
  public Object parseObject(Object entityPlayer) {
    return ((MC_CLASSKA) entityPlayer).MC_FIELDhD.MC_FIELDiD.MC_METHODIF(0);
  }
}
