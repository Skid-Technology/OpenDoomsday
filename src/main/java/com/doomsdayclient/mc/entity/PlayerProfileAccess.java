package com.doomsdayclient.mc.entity;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.command.chat.ChatScreen1_8;
import com.doomsdayclient.command.chat.ChatScreenProxy;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.versions.MethodMappings_1_12_2;
import com.doomsdayclient.mc.inventory.InventoryClickTransaction;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.ModuleSessionAdapter;
import com.doomsdayclient.reflect.MethodInvoker;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSEF;
import net.minecraft.obf.MC_CLASSFF;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSJE;
import net.minecraft.obf.MC_CLASSKE;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSUF;
import net.minecraft.obf.MC_CLASSVF;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSWF;
import net.minecraft.obf.MC_CLASSYC;
import net.minecraft.obf.MC_CLASSYE;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASScC;
import net.minecraft.obf.MC_CLASSeC;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlD;
import net.minecraft.obf.MC_CLASSnC;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSoC;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSyA;

public abstract class PlayerProfileAccess extends ContainerInventoryAccess {
  private MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MethodInvoker methodInvoker2;

  @Override
  public boolean isValid() {
    return (this.mcAA.MC_FIELDDA.MC_FIELDGG == -1);
  }

  @Override
  public boolean isReady() {
    return (this.mcAA.MC_FIELDDA.MC_FIELDGG == 0);
  }

  @Override
  public Object getObject14(Object cPacketPlayerTryUseItemOnBlock) {
    MC_CLASSkB cPacketPlayerTryUseItemOnBlock2 = (MC_CLASSkB) cPacketPlayerTryUseItemOnBlock;
    return this.mcAA.MC_FIELDDA.MC_METHODeJ(cPacketPlayerTryUseItemOnBlock2.MC_METHODCN());
  }

  @Override
  public Object getObject15(Object cPacketPlayerTryUseItemOnBlock) {
    MC_CLASSkB cPacketPlayerTryUseItemOnBlock2;
    var blockPosition =
        (cPacketPlayerTryUseItemOnBlock2 = (MC_CLASSkB) cPacketPlayerTryUseItemOnBlock)
            .MC_METHOD8L()
            .MC_METHODpB(cPacketPlayerTryUseItemOnBlock2.MC_METHOD7L());
    return new MC_CLASSyA(
        blockPosition.MC_METHOD6A() + 0.5,
        blockPosition.MC_METHOD7A() + 0.5,
        blockPosition.MC_METHOD8A() + 0.5);
  }

  @Override
  public void execute4() {
    this.mcAA.MC_FIELDDA.MC_METHODnF();
  }

  @Override
  public boolean isSupported() {
    return (this.mcAA.MC_FIELDDA.MC_FIELDGG == 1);
  }

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object cPacketClickWindow) {
    MC_CLASSnC cPacketClickWindow2 = (MC_CLASSnC) cPacketClickWindow;
    int windowId = cPacketClickWindow2.MC_METHODGN();
    int slotId = cPacketClickWindow2.MC_METHODHN();
    int usedButton = cPacketClickWindow2.MC_METHODIN();
    int ordinal = cPacketClickWindow2.MC_METHODJN().ordinal();
    MC_CLASSDA player = this.mcAA.MC_FIELDDA;
    return new InventoryClickTransaction(windowId, slotId, usedButton, ordinal, player);
  }

  @Override
  public void applyObject(Object value, InventoryClickTransaction inventoryClickTransaction) {
    this.mcAA.MC_FIELDkA.MC_METHODkF(
        inventoryClickTransaction.index,
        inventoryClickTransaction.count,
        inventoryClickTransaction.size,
        MC_CLASSoC.MC_METHODjF()[inventoryClickTransaction.length],
        this.mcAA.MC_FIELDDA);
  }

  @Override
  public Object getObject16(Object iBlockState) {
    return ((MC_CLASSqA) iBlockState).MC_METHODhH();
  }

  @Override
  public boolean canRun() {
    return this.mcAA.MC_FIELDDA.MC_FIELD3A;
  }

  @Override
  public Object getObject8(Object entityPlayer) {
    return ((MC_CLASSNA) entityPlayer).MC_METHOD4E();
  }

  @Override
  public Object getObject7(Object entityPlayer) {
    return ((MC_CLASSNA) entityPlayer).MC_METHOD3E();
  }

  @Override
  public void applyObject(Object entity, float floatValue, boolean flag) {
    this.mcAA.MC_METHOD4C().MC_METHODCI((MC_CLASSJA) entity, floatValue, flag);
  }

  @Override
  public Object getObject9(Object entity) {
    return ((MC_CLASSJA) entity).MC_METHODOM();
  }

  @Override
  public float createFloat(Object minecraftValue2, Object iBlockState) {
    MC_CLASSaA minecraftValue = (MC_CLASSaA) minecraftValue2;
    MC_CLASSqA iBlockState2 = (MC_CLASSqA) iBlockState;
    return minecraftValue.MC_METHODDD(iBlockState2);
  }

  @Override
  public void refresh() {
    if (this.methodInvoker2 == null) {
      try {
        DoomsDay doomsDay = super.moduleManager.doomsDay;
        MethodMappings_1_12_2 methodMappings_1_1 =
            super.moduleManager
                .doomsDay
                .bootstrapContext
                .computeMappingRegistry()
                .methodMappingTable
                .buildMethodMappings_1_1();
        this.methodInvoker2 =
            ModuleSessionAdapter.createMethodInvoker(doomsDay, methodMappings_1_1.mappedMethod30);
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
        this.methodInvoker2 = MethodInvoker.METHOD_INVOKER;
      }
    }

    this.methodInvoker2.createObject(this.mcAA.MC_FIELDkA);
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
  public int parseInt(Object entityLivingBase) {
    MC_CLASSZA entityLivingBase2;
    MC_CLASSaA activeItemStack = (entityLivingBase2 = (MC_CLASSZA) entityLivingBase).MC_METHODqL();
    return !this.matchesObject8(activeItemStack)
        ? activeItemStack.MC_METHODEJ() - entityLivingBase2.MC_METHODrL()
        : 0;
  }

  @Override
  public Object createObject(Object minecraftValue2) {
    MC_CLASSaA minecraftValue;
    if ((minecraftValue = (MC_CLASSaA) minecraftValue2).MC_METHODvA() != MC_CLASSYC.MC_FIELDUJ) {
      return null;
    } else {
      if (minecraftValue.MC_METHODXD() == 3 && minecraftValue.MC_METHODqM()) {
        if (minecraftValue.MC_METHODtE().MC_METHODrM("SkullOwner", 8)) {
          return MC_CLASSeC.MC_METHODtM(
              "item.skull.player.name",
              new Object[] {minecraftValue.MC_METHODtE().MC_METHODsM("SkullOwner")});
        }

        if (minecraftValue.MC_METHODtE().MC_METHODrM("SkullOwner", 10)) {
          MC_CLASScC compoundTag;
          if ((compoundTag = minecraftValue.MC_METHODtE().MC_METHODuM("SkullOwner"))
              .MC_METHODrM("Name", 8)) {
            return MC_CLASSeC.MC_METHODtM(
                "item.skull.player.name", new Object[] {compoundTag.MC_METHODsM("Name")});
          }

          if (compoundTag.MC_METHODrM("Id", 11)) {
            int[] intArray = compoundTag.MC_METHODTN("Id");
            StringBuilder builder = new StringBuilder();

            for (int index2 = 0; index2 < MathHelper.createInt(intArray.length, 6); index2++) {
              builder.append(index2);
            }

            return builder.toString();
          }
        }
      }

      return "player";
    }
  }

  @Override
  public boolean matchesObject27(Object item) {
    if (item instanceof MC_CLASSaA) {
      item = ((MC_CLASSaA) item).MC_METHODvA();
    }

    return item instanceof MC_CLASSEF;
  }

  @Override
  public boolean matchesObject28(Object item) {
    if (item instanceof MC_CLASSaA) {
      item = ((MC_CLASSaA) item).MC_METHODvA();
    }

    return (!(!(item instanceof MC_CLASSEF) && !(item instanceof MC_CLASSFF)));
  }

  @Override
  public int createInt(Object itemStack2) {
    net.minecraft.obf.MC_CLASSaA itemStack = (net.minecraft.obf.MC_CLASSaA) itemStack2;
    if (itemStack.MC_METHODvA() != MC_CLASSYC.MC_FIELDPD) {
      return 0;
    } else {
      MC_CLASSUF potionFromItem;
      if ((potionFromItem = MC_CLASSVF.MC_METHODMN(itemStack)) == MC_CLASSWF.MC_FIELDtJ) {
        return 0;
      } else {
        Iterator iterator = potionFromItem.MC_METHODNN().iterator();

        while (iterator.hasNext()) {
          MC_CLASSvA item;
          if ((item = (MC_CLASSvA) iterator.next()).MC_METHODbE() == MC_CLASSWB.MC_FIELDfD) {
            return item.MC_METHODHB() + 1;
          }
        }

        return 0;
      }
    }
  }

  @Override
  public boolean matchesObject24(Object entity) {
    return ((MC_CLASSJA) entity).MC_METHODPN();
  }

  @Override
  public ChatScreenProxy createChatScreenProxy(
      Object value, Object entityPlayer, ModuleManager moduleManager2) {
    return new ChatScreen1_8(value, (MC_CLASSNA) entityPlayer, moduleManager2);
  }

  @Override
  public ChatScreenProxy createChatScreenProxy(
      Object value, String text, Object value2, Object value3, ModuleManager moduleManager2) {
    return new ChatScreen1_8(value, text, value2, value3, moduleManager2);
  }

  @Override
  public ChatScreenProxy createChatScreenProxy(
      ProtectedString text, Object entityPlayer, ModuleManager moduleManager2) {
    return new ChatScreen1_8(text, (MC_CLASSNA) entityPlayer, moduleManager2);
  }

  @Override
  public void applyEntityVelocityCons(EntityVelocityConsumer entityVelocityConsumer, Object value) {
    MC_CLASSJE scoreboard = this.mcAA.MC_FIELDlA.MC_METHOD9K();
    MC_CLASSlD objectiveInDisplaySlot = null;
    MC_CLASSYE playersTeam;
    int colorIndex;
    if ((playersTeam = scoreboard.MC_METHODtN(this.mcAA.MC_FIELDDA.MC_METHODyL())) != null
        && (colorIndex = playersTeam.MC_METHODlM().MC_METHODbL()) >= 0) {
      objectiveInDisplaySlot = scoreboard.MC_METHODyJ(colorIndex + 3);
    }

    MC_CLASSlD scoreObjective;
    if ((scoreObjective =
            objectiveInDisplaySlot != null ? objectiveInDisplaySlot : scoreboard.MC_METHODyJ(1))
        != null) {
      for (MC_CLASSKE score : scoreboard.MC_METHODKO(scoreObjective)) {
        playersTeam = scoreboard.MC_METHODtN(score.MC_METHODLO());
        entityVelocityConsumer.applyObject(
            playersTeam, score.MC_METHODLO(), score.MC_METHODLO(), value);
      }
    }
  }

  @Override
  public void execute3() {
    while (this.mcAA.MC_FIELDAA.MC_FIELD9J.MC_METHODqH()) {
      if (!this.mcAA.MC_FIELDDA.MC_METHODjI()) {
        this.mcAA
            .MC_METHOD3N()
            .MC_METHODwA(
                new MC_CLASS0A(A.MC_FIELD6F, MC_CLASSoA.MC_FIELD7F, MC_CLASS_A.MC_FIELDdC));
      }
    }

    while (this.mcAA.MC_FIELDAA.MC_FIELD0J.MC_METHODqH()) {
      if (!this.mcAA.MC_FIELDDA.MC_METHODjI()) {
        this.mcAA.MC_FIELDDA.MC_METHODOO(MC_CLASSOA.MC_METHODtA());
      }
    }

    if (this.mcAA.MC_FIELDDA.MC_METHODgA() && !this.mcAA.MC_FIELDAA.MC_FIELDIG.MC_METHODLA()) {
      this.mcAA.MC_FIELDkA.MC_METHODBN(this.mcAA.MC_FIELDDA);
    }
  }
}
