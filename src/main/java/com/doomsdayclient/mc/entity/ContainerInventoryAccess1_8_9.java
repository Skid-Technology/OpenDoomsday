package com.doomsdayclient.mc.entity;

import com.doomsdayclient.command.chat.ChatScreen1_19;
import com.doomsdayclient.command.chat.ChatScreenProxy;
import com.doomsdayclient.event.listener.ClickMouseListener;
import com.doomsdayclient.mc.inventory.InventoryClickTransaction;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.ProtectedString;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS.B;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSrC;
import net.minecraft.obf.MC_CLASSwB;
import net.minecraft.obf.MC_CLASSxB;
import net.minecraft.obf.MC_CLASSyB;

public class ContainerInventoryAccess1_8_9 extends ContainerInventoryAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public boolean initialized;
  public PlayerSkinAccess playerSkinAccess;

  @Override
  public float createFloat(Object iBlockState, Object world, Object blockPos) {
    return ((MC_CLASSJA) iBlockState)
        .MC_METHODIA()
        .MC_METHOD6C((MC_CLASSIA) world, (MC_CLASSFA) blockPos);
  }

  @Override
  public boolean matchesObject8(Object value) {
    return (value == null);
  }

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object c0EPacketClickWindow) {
    MC_CLASSrC c0EPacketClickWindow2 = (MC_CLASSrC) c0EPacketClickWindow;
    int windowId = c0EPacketClickWindow2.MC_METHODSG();
    int slotId = c0EPacketClickWindow2.MC_METHODTG();
    int usedButton = c0EPacketClickWindow2.MC_METHODUG();
    int mode = c0EPacketClickWindow2.MC_METHODVG();
    MC_CLASSKA thePlayer = this.mcAA.MC_FIELDFA;
    return new InventoryClickTransaction(windowId, slotId, usedButton, mode, thePlayer);
  }

  @Override
  public void applyObject(Object value, InventoryClickTransaction inventoryClickTransaction) {
    this.mcAA.MC_FIELDKA.MC_METHOD1B(
        inventoryClickTransaction.index,
        inventoryClickTransaction.count,
        inventoryClickTransaction.size,
        inventoryClickTransaction.length,
        this.mcAA.MC_FIELDFA);
  }

  @Override
  public Object getObject14(Object c08PacketPlayerBlockPlacement) {
    return ((MC_CLASScA) c08PacketPlayerBlockPlacement).MC_METHODRG();
  }

  @Override
  public Object getObject15(Object c08PacketPlayerBlockPlacement) {
    MC_CLASScA c08PacketPlayerBlockPlacement2;
    var blockPosition =
        (c08PacketPlayerBlockPlacement2 = (MC_CLASScA) c08PacketPlayerBlockPlacement)
            .MC_METHOD4E()
            .MC_METHOD5E(MC_CLASSaA.MC_METHODYG()[c08PacketPlayerBlockPlacement2.MC_METHODRF()]);
    return new MC_CLASSkA(
        blockPosition.MC_METHODDA() + 0.5,
        blockPosition.MC_METHODEA() + 0.5,
        blockPosition.MC_METHODFA() + 0.5);
  }

  @Override
  public void execute4() {}

  @Override
  public int parseInt(Object entityPlayer) {
    return ((MC_CLASSLA) entityPlayer).MC_METHODHG();
  }

  @Override
  public Object getObject16(Object iBlockState) {
    return ((MC_CLASSJA) iBlockState).MC_METHODIA().MC_METHODNE();
  }

  @Override
  public boolean matchesObject14(Object value) {
    return false;
  }

  @Override
  public int getInt4(Object itemStack) {
    return ((MC_CLASSNA) itemStack).MC_FIELDTB;
  }

  @Override
  public void applyObject(Object entity, float floatValue, boolean flag) {
    this.mcAA.MC_METHOD8A().MC_METHODoC((MC_CLASSEA) entity, floatValue, flag);
  }

  @Override
  public Object buildObject() {
    return null;
  }

  @Override
  public float createFloat(Object itemStack, Object iBlockState) {
    MC_CLASSNA itemStack2 = (MC_CLASSNA) itemStack;
    MC_CLASSJA iBlockState2 = (MC_CLASSJA) iBlockState;
    return itemStack2.MC_METHODJA(iBlockState2.MC_METHODIA());
  }

  @Override
  public Object createObject() {
    return this.mcAA.MC_FIELDFA.MC_METHODXA();
  }

  @Override
  public Object getObject7(Object entityPlayer) {
    return ((MC_CLASSLA) entityPlayer).MC_METHODwB();
  }

  @Override
  public Object getObject8(Object value) {
    return null;
  }

  @Override
  public Object getObject9(Object entity) {
    return ((MC_CLASSEA) entity).MC_FIELDyA;
  }

  @Override
  public Object computeObject() {
    return null;
  }

  @Override
  public void setObject3(Object object3) {
    MC_CLASSDA objectMouseOver = (MC_CLASSDA) object3;
    super.active = false;
    if (this.isActive7()) {
      if (this.mcAA.MC_FIELDCA != null && this.mcAA.MC_FIELDCA.MC_FIELDDA != null) {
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

    MC_CLASSDA objectMouseOver2 = this.mcAA.MC_FIELDCA;
    this.mcAA.MC_FIELDCA = objectMouseOver;
    if (this.mcAA.MC_FIELDCA != null && this.mcAA.MC_FIELDCA.MC_FIELDDA != null) {
      this.setMcDA(this.mcAA.MC_FIELDCA);
    }

    ClickMouseListener.enabled = true;
    if (this.mcAA.MC_FIELDCA != null
        && super.moduleManager.combatStateAdapter.methodInvoker3 != null) {
      super.moduleManager.combatStateAdapter.methodInvoker3.setObject(this.mcAA);
    }

    ClickMouseListener.enabled = false;
    this.mcAA.MC_FIELDCA = objectMouseOver2;
    if (!super.active) {
      this.setObject9(object3);
    }
  }

  public void setObject9(Object object9) {
    int intValue;
    if (!this.isActive7()
        || !this.isActive9()
        || (intValue = this.getInt2()) <= 0
        || intValue > 10) {
      MC_CLASSDA movingObjectPosition = (MC_CLASSDA) object9;
      this.mcAA.MC_FIELDFA.MC_METHODbA();
      if (movingObjectPosition != null) {
        if (movingObjectPosition.MC_FIELDnA == MC_CLASSpA.MC_FIELDoA) {
          this.mcAA.MC_FIELDKA.MC_METHODlA(this.mcAA.MC_FIELDFA, movingObjectPosition.MC_FIELDDA);
          return;
        }

        if (movingObjectPosition.MC_FIELDnA == MC_CLASSpA.MC_FIELDwD) {
          var blockPosition = movingObjectPosition.MC_METHODCA();
          if (this.mcAA.MC_FIELDEA.MC_METHODGA(blockPosition).MC_METHODIA().MC_METHODNE()
              != MC_CLASS1B.MC_FIELDoD) {
            this.mcAA.MC_FIELDKA.MC_METHODoE(blockPosition, movingObjectPosition.MC_FIELDjA);
          }
        }
      }
    }
  }

  private void setMcDA(MC_CLASSDA mcDA) {
    MC_CLASSkA positionEyes = this.mcAA.MC_FIELDFA.MC_METHODlE(1.0F);
    MC_CLASSkA hitVec = mcDA.MC_FIELDkA;
    double doubleValue = positionEyes.MC_METHODuA(hitVec);
    double doubleValue2 = this.getDouble(doubleValue);
    if (doubleValue != doubleValue2) {
      double difference = positionEyes.MC_FIELDuA - hitVec.MC_FIELDuA;
      double difference2 = positionEyes.MC_FIELDvA - hitVec.MC_FIELDvA;
      double difference3 = positionEyes.MC_FIELDwA - hitVec.MC_FIELDwA;
      difference = difference / doubleValue * doubleValue2;
      difference2 = difference2 / doubleValue * doubleValue2;
      difference3 = difference3 / doubleValue * doubleValue2;
      mcDA.MC_FIELDkA =
          new MC_CLASSkA(
              positionEyes.MC_FIELDuA + difference,
              positionEyes.MC_FIELDvA + difference2,
              positionEyes.MC_FIELDwA + difference3);
    }
  }

  @Override
  public boolean matchesObject(Object entity, boolean flag) {
    super.active = false;
    this.initialized = false;
    MC_CLASSDA objectMouseOver = this.mcAA.MC_FIELDCA;
    if (flag) {
      if (this.mcAA.MC_FIELDCA == null || this.mcAA.MC_FIELDCA.MC_FIELDDA != entity) {
        this.mcAA.MC_FIELDCA = new MC_CLASSDA((MC_CLASSEA) entity);
      }

      this.setMcDA(this.mcAA.MC_FIELDCA);
    } else {
      MC_CLASSkA vec3;
      if (this.mcAA.MC_FIELDCA != null) {
        vec3 = this.mcAA.MC_FIELDCA.MC_FIELDkA;
      } else {
        vec3 = new MC_CLASSkA(0.0, 0.0, 0.0);
      }

      this.mcAA.MC_FIELDCA =
          new MC_CLASSDA(
              MC_CLASSpA.MC_FIELDKC,
              vec3,
              MC_CLASSaA.MC_FIELDHC,
              new MC_CLASSFA(
                  MC_CLASSUB.MC_METHODcC(vec3.MC_FIELDuA),
                  MC_CLASSUB.MC_METHODcC(vec3.MC_FIELDvA),
                  MC_CLASSUB.MC_METHODcC(vec3.MC_FIELDwA)));
    }

    if (this.isActive7()) {
      this.execute6();
    } else {
      this.execute7();
    }

    ClickMouseListener.enabled = true;
    if (super.moduleManager.combatStateAdapter.methodInvoker3 != null) {
      super.moduleManager.combatStateAdapter.methodInvoker3.setObject(this.mcAA);
    }

    ClickMouseListener.enabled = false;
    this.mcAA.MC_FIELDCA = objectMouseOver;
    if (!super.active) {
      this.writeObject(entity, true);
    }

    return this.initialized;
  }

  private void writeObject(Object entity, boolean flag) {
    int intValue;
    if (!this.isActive7()
        || !this.isActive9()
        || (intValue = this.getInt2()) <= 0
        || intValue > 10) {
      this.mcAA.MC_FIELDFA.MC_METHODbA();
      if (flag) {
        this.mcAA.MC_FIELDKA.MC_METHODlA(this.mcAA.MC_FIELDFA, (MC_CLASSEA) entity);
      }
    }
  }

  @Override
  public boolean isActive() {
    return this.mcAA.MC_FIELDAA.MC_FIELDhC;
  }

  @Override
  public void applyInt(int intValue, Object entity) {
    this.mcAA.MC_FIELDEA.MC_METHOD7C(intValue, (MC_CLASSEA) entity);
  }

  @Override
  public float getFloat(Object entity) {
    return ((MC_CLASSEA) entity).MC_FIELDbD;
  }

  @Override
  public void applyObject(Object entity, float stepHeight) {
    ((MC_CLASSEA) entity).MC_FIELDbD = stepHeight;
  }

  @Override
  public void execute5() {
    this.mcAA.MC_FIELDFA.MC_METHODbA();
  }

  @Override
  public int computeInt(Object block, int intValue) {
    MC_CLASSOA block2 = (MC_CLASSOA) block;
    return intValue > 0
        ? block2.MC_METHODFE(block2.MC_METHODGE(intValue)).MC_FIELDnD | 0xFF000000
        : block2.MC_METHODFE(block2.MC_METHODEE()).MC_FIELDnD | 0xFF000000;
  }

  @Override
  public String getString(Object entity) {
    return ((MC_CLASSEA) entity).MC_METHODpE().toString();
  }

  @Override
  public float getFloat() {
    if (this.playerSkinAccess == null) {
      this.playerSkinAccess = super.moduleManager.minecraftBridge.playerSkinAccess;
    }

    return ((MC_CLASSoA) this.playerSkinAccess.getObject()).MC_FIELDAB;
  }

  @Override
  public Object getObject5(Object blockPosition2) {
    net.minecraft.obf.MC_CLASSFA blockPosition = (net.minecraft.obf.MC_CLASSFA) blockPosition2;
    MC_CLASSOA block = this.mcAA.MC_FIELDEA.MC_METHODGA(blockPosition).MC_METHODIA();
    return new MC_CLASSjA(
        block.MC_METHODfA(),
        block.MC_METHODhA(),
        block.MC_METHODjA(),
        block.MC_METHODeA(),
        block.MC_METHODgA(),
        block.MC_METHODiA());
  }

  @Override
  public Object createObject(Object minecraftValue2) {
    MC_CLASSNA minecraftValue;
    if ((minecraftValue = (MC_CLASSNA) minecraftValue2).MC_METHODVA() == A.MC_FIELDrE) {
      if (minecraftValue.MC_METHOD0A() == 3 && minecraftValue.MC_METHOD_F()) {
        if (minecraftValue.MC_METHODmB().MC_METHODAG("SkullOwner", 8)) {
          return MC_CLASSKB.MC_METHODCG(
              "item.skull.player.name",
              new Object[] {minecraftValue.MC_METHODmB().MC_METHODBG("SkullOwner")});
        }

        MC_CLASSIB compoundTag;
        if (minecraftValue.MC_METHODmB().MC_METHODAG("SkullOwner", 10)
            && (compoundTag = minecraftValue.MC_METHODmB().MC_METHODDG("SkullOwner"))
                .MC_METHODAG("Name", 8)) {
          return MC_CLASSKB.MC_METHODCG(
              "item.skull.player.name", new Object[] {compoundTag.MC_METHODBG("Name")});
        }
      }

      return "player";
    } else {
      return null;
    }
  }

  @Override
  public boolean matchesObject27(Object itemStack) {
    return (MC_CLASS_A.MC_METHODyB(((MC_CLASSNA) itemStack).MC_METHOD0A()));
  }

  @Override
  public boolean matchesObject28(Object itemStack) {
    return (MC_CLASS_A.MC_METHODyB(((MC_CLASSNA) itemStack).MC_METHOD0A()));
  }

  @Override
  public int createInt(Object minecraftValue2) {
    MC_CLASSNA minecraftValue;
    if (!MC_CLASS_A.MC_METHODyB((minecraftValue = (MC_CLASSNA) minecraftValue2).MC_METHOD0A())) {
      return 0;
    } else {
      Iterator iterator =
          ((MC_CLASS_A) minecraftValue.MC_METHODVA()).MC_METHODXG(minecraftValue).iterator();

      while (iterator.hasNext()) {
        MC_CLASSVA item;
        if ((item = (MC_CLASSVA) iterator.next()).MC_METHODTB()
            == MC_CLASSTA.MC_FIELDQB.MC_FIELDRC) {
          return item.MC_METHODRA() + 1;
        }
      }

      return 0;
    }
  }

  @Override
  public boolean matchesObject24(Object value) {
    return false;
  }

  @Override
  public ChatScreenProxy createChatScreenProxy(
      Object value, Object entityPlayer, ModuleManager moduleManager2) {
    return new ChatScreen1_19(value, (MC_CLASSLA) entityPlayer, moduleManager2);
  }

  @Override
  public ChatScreenProxy createChatScreenProxy(
      Object value, String text, Object value2, Object value3, ModuleManager moduleManager2) {
    return new ChatScreen1_19(value, text, value2, value3, moduleManager2);
  }

  @Override
  public ChatScreenProxy createChatScreenProxy(
      ProtectedString text, Object entityPlayer, ModuleManager moduleManager2) {
    return new ChatScreen1_19(text, (MC_CLASSLA) entityPlayer, moduleManager2);
  }

  @Override
  public void applyEntityVelocityCons(EntityVelocityConsumer entityVelocityConsumer, Object value) {
    MC_CLASSwB scoreboard = this.mcAA.MC_FIELDEA.MC_METHODsE();
    MC_CLASSxB objectiveInDisplaySlot = null;
    B playersTeam;
    int colorIndex;
    if ((playersTeam = scoreboard.MC_METHODyG(this.mcAA.MC_FIELDFA.MC_METHODAH())) != null
        && (colorIndex = playersTeam.MC_METHODBF().MC_METHOD$E()) >= 0) {
      objectiveInDisplaySlot = scoreboard.MC_METHOD_D(colorIndex + 3);
    }

    MC_CLASSxB scoreObjective;
    if ((scoreObjective =
            objectiveInDisplaySlot != null ? objectiveInDisplaySlot : scoreboard.MC_METHOD_D(1))
        != null) {
      for (MC_CLASSyB score : scoreboard.MC_METHODTH(scoreObjective)) {
        playersTeam = scoreboard.MC_METHODyG(score.MC_METHODUH());
        entityVelocityConsumer.applyObject(
            playersTeam, score.MC_METHODUH(), score.MC_METHODUH(), value);
      }
    }
  }

  @Override
  public void execute3() {
    while (this.mcAA.MC_FIELDAA.MC_FIELD_E.MC_METHODrF()) {
      if (!this.mcAA.MC_FIELDFA.MC_METHODDD()) {
        this.mcAA.MC_FIELDFA.MC_METHODXH(MC_CLASSWB.MC_METHODWH());
      }
    }

    if (this.mcAA.MC_FIELDFA.MC_METHODnA() && !this.mcAA.MC_FIELDAA.MC_FIELDEE.MC_METHODBA()) {
      this.mcAA.MC_FIELDKA.MC_METHODYH(this.mcAA.MC_FIELDFA);
    }
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {}

  @Override
  public Object getObject(Object entityPlayer) {
    return ((MC_CLASSLA) entityPlayer).MC_FIELDVB.MC_FIELDWB[3];
  }

  @Override
  public Object findObject(Object entityPlayer) {
    return ((MC_CLASSLA) entityPlayer).MC_FIELDVB.MC_FIELDWB[2];
  }

  @Override
  public Object fromObject(Object entityPlayer) {
    return ((MC_CLASSLA) entityPlayer).MC_FIELDVB.MC_FIELDWB[1];
  }

  @Override
  public Object parseObject(Object entityPlayer) {
    return ((MC_CLASSLA) entityPlayer).MC_FIELDVB.MC_FIELDWB[0];
  }
}
