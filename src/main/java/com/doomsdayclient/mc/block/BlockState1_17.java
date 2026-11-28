package com.doomsdayclient.mc.block;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.command.chat.ChatScreenProxy;
import com.doomsdayclient.mc.entity.EquipmentSlotResolver;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.physics.BoundingBoxAccess;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.NameProtect;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;
import com.mojang.datafixers.util.Pair;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS.F;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDG;
import net.minecraft.obf.MC_CLASSFE;
import net.minecraft.obf.MC_CLASSIE;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSVF;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSmC;
import net.minecraft.obf.MC_CLASSoC;
import net.minecraft.obf.MC_CLASSvG;

public class BlockState1_17 extends BlockStateAdapter implements EquipmentSlotResolver {
  public final FastHashMap fastHashMap = new FastHashMap();
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public final FastArrayList fastArrayList = new FastArrayList();
  public final FastArrayList fastArrayList2 = new FastArrayList();
  public final FastArrayList fastArrayList3 = new FastArrayList();
  public final FastHashMap fastHashMap2 = new FastHashMap();
  public final FastHashMap fastHashMap3 = new FastHashMap();
  public final FastHashMap fastHashMap4 = new FastHashMap();

  private String getString(MC_CLASSoC playerInfo) {
    String text = playerInfo.MC_METHODKK().toString();
    String[] texts = new String[] {",name=", ", name="};
    String[] texts2 = new String[] {",properties=", ", properties="};

    for (int textIndex = 0; textIndex < 2; textIndex++) {
      int intValue;
      int intValue2;
      if ((intValue = text.indexOf(texts[textIndex])) >= 0
          && (intValue2 = text.indexOf(texts2[textIndex], intValue)) >= 0) {
        return text.substring(intValue + 6 + textIndex, intValue2);
      }
    }

    return text;
  }

  public Object getObject(MC_CLASSoC playerInfo) {
    synchronized (NameProtect.fastHashMap) {
      MC_CLASSQB nameForDisplay;
      if ((nameForDisplay = (MC_CLASSQB) NameProtect.fastHashMap.getObject(playerInfo)) == null) {
        nameForDisplay = ((MC_CLASSmC) Vec3dAccess.getObject15()).MC_METHODIK(playerInfo);
      }

      return nameForDisplay;
    }
  }

  public Object getObject(MC_CLASSkA player) {
    MC_CLASSIE playersTeam;
    return (playersTeam = this.mcAA.MC_FIELDiB.MC_METHODMJ().MC_METHODhM(player.MC_METHODZD()))
            instanceof ChatScreenProxy
        ? MC_CLASSIE.MC_METHODuF(
            (MC_CLASSIE) ((ChatScreenProxy) playersTeam).getMcIE(), player.MC_METHODXB())
        : player.MC_METHOD9J();
  }

  @Override
  public void update() {
    if (this.mcAA.MC_FIELDWA != null && this.mcAA.MC_FIELDiB != null) {
      Iterator iterator = this.fastHashMap.iterator();

      while (iterator.hasNext()) {
        ((BlockRayResult) ((CollectionPredicate) iterator.next()).object2).enabled = false;
      }

      if (this.fastHashMap4.getInt() < 2048) {
        for (MC_CLASSoC playerInfo : this.mcAA.MC_FIELDWA.MC_FIELD4A.MC_METHODBK()) {
          if (this.fastHashMap4.getObject(playerInfo.MC_METHODKK()) == null) {
            MC_CLASSQB object = (MC_CLASSQB) this.getObject(playerInfo);
            this.fastHashMap4.createObject(playerInfo.MC_METHODKK(), object);
            EffectColorQuery effectColorQuery;
            (effectColorQuery = new EffectColorQuery()).object = object;
            effectColorQuery.string = this.getString(playerInfo);
            this.fastArrayList2.matchesObject(effectColorQuery);
            if (!this.fastHashMap3.matchesObject(effectColorQuery)) {
              this.fastArrayList3.matchesObject(effectColorQuery);
              this.fastHashMap3.createObject(effectColorQuery, effectColorQuery);
            }
          }
        }
      }

      long handle = DoomsDay.getLong();
      Iterator iterator2 = this.mcAA.MC_FIELDiB.MC_METHODtB().iterator();

      while (iterator2.hasNext()) {
        MC_CLASSVA item;
        if ((item = (MC_CLASSVA) iterator2.next()) instanceof MC_CLASSkA) {
          MC_CLASSkA player = (MC_CLASSkA) item;
          BlockRayResult blockRayResult;
          if ((blockRayResult = (BlockRayResult) this.fastHashMap.getObject(player)) == null) {
            blockRayResult = new BlockRayResult(player);
            this.fastHashMap.createObject(player, blockRayResult);
            EffectColorQuery effectColorQuery2;
            (effectColorQuery2 = new EffectColorQuery()).object =
                (MC_CLASSQB) this.getObject(player);
            effectColorQuery2.string = player.MC_METHODZD();
            if (!this.fastHashMap2.matchesObject(effectColorQuery2)) {
              this.fastArrayList.matchesObject(effectColorQuery2);
              this.fastHashMap2.createObject(effectColorQuery2, effectColorQuery2);
            }

            if (!this.fastHashMap3.matchesObject(effectColorQuery2)) {
              this.fastArrayList3.matchesObject(effectColorQuery2);
              this.fastHashMap3.createObject(effectColorQuery2, effectColorQuery2);
            }
          }

          if (player != blockRayResult.object) {
            this.fastHashMap.findObject(blockRayResult.object);
            blockRayResult = new BlockRayResult(player);
            this.fastHashMap.createObject(player, blockRayResult);
            EffectColorQuery effectColorQuery3;
            (effectColorQuery3 = new EffectColorQuery()).object =
                (MC_CLASSQB) this.getObject(player);
            effectColorQuery3.string = player.MC_METHODZD();
            if (!this.fastHashMap2.matchesObject(effectColorQuery3)) {
              this.fastArrayList.matchesObject(effectColorQuery3);
              this.fastHashMap2.createObject(effectColorQuery3, effectColorQuery3);
            }

            if (!this.fastHashMap3.matchesObject(effectColorQuery3)) {
              this.fastArrayList3.matchesObject(effectColorQuery3);
              this.fastHashMap3.createObject(effectColorQuery3, effectColorQuery3);
            }
          }

          MC_CLASSVA object2;
          if (blockRayResult.object3 != null
              && blockRayResult.object2 == null
              && (object2 =
                      this.mcAA.MC_FIELDiB.MC_METHODSE(
                          ((MC_CLASSFE) blockRayResult.object3).MC_METHODyK()))
                  instanceof F) {
            blockRayResult.object2 = object2;
          }

          if (blockRayResult.object2 != null
              && ((MC_CLASSVA) blockRayResult.object2).MC_METHOD5B()) {
            blockRayResult.object2 = null;
            blockRayResult.object3 = null;
            blockRayResult.handle = handle;
          }

          blockRayResult.applyDouble(
              player.MC_METHOD6J(), player.MC_METHOD7J(), player.MC_METHOD8J());
          blockRayResult.enabled = true;
        }
      }

      Iterator iterator3 = this.fastHashMap.iterator();

      while (iterator3.hasNext()) {
        CollectionPredicate item2;
        if (!((BlockRayResult) (item2 = (CollectionPredicate) iterator3.next()).object2).enabled
            || item2.object != ((BlockRayResult) item2.object2).object) {
          iterator3.remove();
        }
      }
    } else {
      this.fastArrayList2.update();
      this.fastArrayList.update();
      this.fastArrayList3.update();
      this.fastHashMap4.execute();
      this.fastHashMap2.execute();
      this.fastHashMap3.execute();
    }
  }

  @Override
  public void setObject(Object object) {
    if (this.mcAA.MC_FIELDWA != null && this.mcAA.MC_FIELDiB != null) {
      MinecraftGameBridge.computeObject(object, (EquipmentSlotResolver) this);
    }
  }

  @Override
  public Object getObject(Object clientboundSetEquipmentPacket) {
    if (clientboundSetEquipmentPacket instanceof MC_CLASSvG) {
      MC_CLASSvG clientboundSetEquipmentPacket2 = (MC_CLASSvG) clientboundSetEquipmentPacket;
      MC_CLASSVA entity;
      BlockRayResult blockRayResult;
      if ((entity = this.mcAA.MC_FIELDiB.MC_METHODSE(clientboundSetEquipmentPacket2.MC_METHODiM()))
              instanceof MC_CLASSkA
          && (blockRayResult = (BlockRayResult) this.fastHashMap.getObject(entity)) != null) {
        Iterator iterator = clientboundSetEquipmentPacket2.MC_METHODjM().iterator();

        while (iterator.hasNext()) {
          Pair item;
          if ((item = (Pair) iterator.next()).getFirst() == MC_CLASSVF.MC_FIELDAE) {
            Object second = item.getSecond();
            blockRayResult.propertyEntryIterator.setBlockStateProperty(
                new BlockStatePropertyPair(second));
          }
        }
      }
    }

    int intValue;
    if ((intValue = BoundingBoxAccess.getInt2(clientboundSetEquipmentPacket)) == 1) {
      MC_CLASSVA entity2;
      BlockRayResult blockRayResult2;
      if ((entity2 =
                  this.mcAA.MC_FIELDiB.MC_METHODSE(
                      BoundingBoxAccess.getInt3(clientboundSetEquipmentPacket)))
              instanceof MC_CLASSkA
          && (blockRayResult2 = (BlockRayResult) this.fastHashMap.getObject(entity2)) != null) {
        blockRayResult2.propertyKeyIterator.setLong(DoomsDay.getLong());
      }
    } else {
      MC_CLASSVA entity3;
      BlockRayResult blockRayResult3;
      if (intValue == 2
          && (entity3 =
                  this.mcAA.MC_FIELDiB.MC_METHODSE(
                      BoundingBoxAccess.getInt3(clientboundSetEquipmentPacket)))
              instanceof MC_CLASSkA
          && (blockRayResult3 = (BlockRayResult) this.fastHashMap.getObject(entity3)) != null) {
        blockRayResult3.propertyKeyIterator2.setLong(DoomsDay.getLong());
      }
    }

    if (clientboundSetEquipmentPacket instanceof MC_CLASSFE) {
      MC_CLASSFE object3 = (MC_CLASSFE) clientboundSetEquipmentPacket;
      double positiveInfinity = Double.POSITIVE_INFINITY;
      CollectionPredicate collectionPredicate = null;
      if (object3.MC_METHODxK() == MC_CLASSDG.MC_FIELD5E) {
        Iterator iterator2 = this.fastHashMap.iterator();

        while (iterator2.hasNext()) {
          CollectionPredicate item2;
          MC_CLASSkA object;
          double x =
              (object = (MC_CLASSkA) (item2 = (CollectionPredicate) iterator2.next()).object)
                  .MC_METHOD6J();
          double eyeY = object.MC_METHODkM();
          double z = object.MC_METHOD8J();
          double doubleValue;
          if ((doubleValue =
                  ModuleFactory.computeDouble(
                      x,
                      eyeY,
                      z,
                      object3.MC_METHODiF(),
                      object3.MC_METHODjF(),
                      object3.MC_METHODkF()))
              < positiveInfinity) {
            positiveInfinity = doubleValue;
            collectionPredicate = item2;
          }
        }
      }

      if (collectionPredicate != null) {
        ((BlockRayResult) collectionPredicate.object2).object3 = object3;
        ((BlockRayResult) collectionPredicate.object2).address = DoomsDay.getLong();
        ((BlockRayResult) collectionPredicate.object2).targetBoundingHelper2 = null;
        ((BlockRayResult) collectionPredicate.object2).targetBoundingHelper = null;
      }
    }

    return clientboundSetEquipmentPacket;
  }

  @Override
  public BlockRayResult getBlockRayResult(Object value) {
    return (BlockRayResult) this.fastHashMap.getObject(value);
  }

  @Override
  public FastHashMap getFastHashMap() {
    return this.fastHashMap;
  }

  @Override
  public FastArrayList getFastArrayList() {
    return this.fastArrayList;
  }

  @Override
  public FastArrayList getFastArrayList2() {
    return this.fastArrayList2;
  }

  @Override
  public FastArrayList getFastArrayList3() {
    return this.fastArrayList3;
  }
}
