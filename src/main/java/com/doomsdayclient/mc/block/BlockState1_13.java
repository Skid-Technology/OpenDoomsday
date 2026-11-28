package com.doomsdayclient.mc.block;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.command.chat.ChatScreenProxy;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.NameProtect;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS1F;
import net.minecraft.obf.MC_CLASS8E;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSnC;
import net.minecraft.obf.MC_CLASSnF;

public class BlockState1_13 extends BlockStateAdapter {
  public final FastHashMap fastHashMap = new FastHashMap();
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public final FastArrayList fastArrayList = new FastArrayList();
  public final FastArrayList fastArrayList2 = new FastArrayList();
  public final FastArrayList fastArrayList3 = new FastArrayList();
  public final FastHashMap fastHashMap2 = new FastHashMap();
  public final FastHashMap fastHashMap3 = new FastHashMap();
  public final FastHashMap fastHashMap4 = new FastHashMap();
  private static int index = 65;

  private String getString(MC_CLASSnC networkPlayerInfo) {
    String text = networkPlayerInfo.MC_METHODJP().toString();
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

  public Object getObject(Object entityPlayer) {
    MC_CLASSKA entityPlayer2 = (MC_CLASSKA) entityPlayer;
    MC_CLASS8E playersTeam;
    return (playersTeam =
                this.mcAA.MC_FIELDjA.MC_METHODtL().MC_METHODNP(entityPlayer2.MC_METHODrN()))
            instanceof ChatScreenProxy
        ? MC_CLASS8E.MC_METHODSP(
            (MC_CLASS8E) ((ChatScreenProxy) playersTeam).getMcIE(), entityPlayer2.MC_METHODkE())
        : entityPlayer2.MC_METHODjE();
  }

  public Object getObject(MC_CLASSnC networkPlayerInfo) {
    synchronized (NameProtect.fastHashMap) {
      MC_CLASSTA displayName;
      if ((displayName = (MC_CLASSTA) NameProtect.fastHashMap.getObject(networkPlayerInfo))
          == null) {
        displayName = this.mcAA.MC_FIELDkJ.MC_METHOD7O().MC_METHODHP(networkPlayerInfo);
      }

      return displayName;
    }
  }

  @Override
  public void update() {
    if (this.mcAA.MC_FIELDAA != null && this.mcAA.MC_FIELDjA != null) {
      Iterator iterator = this.fastHashMap.iterator();

      while (iterator.hasNext()) {
        ((BlockRayResult) ((CollectionPredicate) iterator.next()).object2).enabled = false;
      }

      if (this.fastHashMap4.getInt() < 2048) {
        for (MC_CLASSnC networkPlayerInfo : this.mcAA.MC_FIELDAA.MC_FIELDqA.MC_METHOD_O()) {
          if (this.fastHashMap4.getObject(networkPlayerInfo.MC_METHODJP()) == null) {
            MC_CLASSTA object = (MC_CLASSTA) this.getObject(networkPlayerInfo);
            this.fastHashMap4.createObject(networkPlayerInfo.MC_METHODJP(), object);
            EffectColorQuery effectColorQuery;
            (effectColorQuery = new EffectColorQuery()).object = object;
            effectColorQuery.string = this.getString(networkPlayerInfo);
            this.fastArrayList2.matchesObject(effectColorQuery);
            if (!this.fastHashMap3.matchesObject(effectColorQuery)) {
              this.fastArrayList3.matchesObject(effectColorQuery);
              this.fastHashMap3.createObject(effectColorQuery, effectColorQuery);
            }
          }
        }
      }

      long handle = DoomsDay.getLong();
      Iterator iterator2 = this.mcAA.MC_FIELDjA.MC_FIELDnC.iterator();

      while (iterator2.hasNext()) {
        MC_CLASSHA item;
        if ((item = (MC_CLASSHA) iterator2.next()) instanceof MC_CLASSKA) {
          MC_CLASSKA entityPlayer = (MC_CLASSKA) item;
          BlockRayResult blockRayResult;
          if ((blockRayResult = (BlockRayResult) this.fastHashMap.getObject(entityPlayer))
              == null) {
            blockRayResult = new BlockRayResult(entityPlayer);
            this.fastHashMap.createObject(entityPlayer, blockRayResult);
            EffectColorQuery effectColorQuery2;
            (effectColorQuery2 = new EffectColorQuery()).object =
                (MC_CLASSTA) this.getObject(entityPlayer);
            effectColorQuery2.string = entityPlayer.MC_METHODrN();
            if (!this.fastHashMap2.matchesObject(effectColorQuery2)) {
              this.fastArrayList.matchesObject(effectColorQuery2);
              this.fastHashMap2.createObject(effectColorQuery2, effectColorQuery2);
            }

            if (!this.fastHashMap3.matchesObject(effectColorQuery2)) {
              this.fastArrayList3.matchesObject(effectColorQuery2);
              this.fastHashMap3.createObject(effectColorQuery2, effectColorQuery2);
            }
          }

          if (entityPlayer != blockRayResult.object) {
            this.fastHashMap.findObject(blockRayResult.object);
            blockRayResult = new BlockRayResult(entityPlayer);
            this.fastHashMap.createObject(entityPlayer, blockRayResult);
            EffectColorQuery effectColorQuery3;
            (effectColorQuery3 = new EffectColorQuery()).object =
                (MC_CLASSTA) this.getObject(entityPlayer);
            effectColorQuery3.string = entityPlayer.MC_METHODrN();
            if (!this.fastHashMap2.matchesObject(effectColorQuery3)) {
              this.fastArrayList.matchesObject(effectColorQuery3);
              this.fastHashMap2.createObject(effectColorQuery3, effectColorQuery3);
            }

            if (!this.fastHashMap3.matchesObject(effectColorQuery3)) {
              this.fastArrayList3.matchesObject(effectColorQuery3);
              this.fastHashMap3.createObject(effectColorQuery3, effectColorQuery3);
            }
          }

          MC_CLASSHA object2;
          if (blockRayResult.object3 != null
              && blockRayResult.object2 == null
              && (object2 =
                      this.mcAA.MC_FIELDjA.MC_METHODiI(
                          ((MC_CLASS1F) blockRayResult.object3).MC_METHODDO()))
                  instanceof MC_CLASSnF) {
            blockRayResult.object2 = object2;
          }

          if (blockRayResult.object2 != null && ((MC_CLASSHA) blockRayResult.object2).MC_FIELDwH) {
            blockRayResult.object2 = null;
            blockRayResult.object3 = null;
            blockRayResult.handle = handle;
          }

          blockRayResult.applyDouble(
              entityPlayer.MC_FIELDHD, entityPlayer.MC_FIELDID, entityPlayer.MC_FIELDJD);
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
  public BlockRayResult getBlockRayResult(Object value) {
    return (BlockRayResult) this.fastHashMap.getObject(value);
  }

  @Override
  public void setObject(Object sPacketSpawnObject) {
    if (this.mcAA.MC_FIELDAA != null && this.mcAA.MC_FIELDjA != null) {
      if (sPacketSpawnObject instanceof MC_CLASS1F) {
        MC_CLASS1F mcClass1f = (MC_CLASS1F) sPacketSpawnObject;
        double positiveInfinity = Double.POSITIVE_INFINITY;
        CollectionPredicate collectionPredicate = null;
        if (mcClass1f.MC_METHODCO() == index) {
          Iterator iterator = this.fastHashMap.iterator();

          while (iterator.hasNext()) {
            CollectionPredicate item;
            MC_CLASSKA object;
            double posX =
                (object = (MC_CLASSKA) (item = (CollectionPredicate) iterator.next()).object)
                    .MC_FIELDHD;
            double sum = object.MC_FIELDID + object.MC_METHODCH();
            double posZ = object.MC_FIELDJD;
            double doubleValue;
            if ((doubleValue =
                    ModuleFactory.computeDouble(
                        posX,
                        sum,
                        posZ,
                        mcClass1f.MC_METHODHO(),
                        mcClass1f.MC_METHODIO(),
                        mcClass1f.MC_METHODJO()))
                < positiveInfinity) {
              positiveInfinity = doubleValue;
              collectionPredicate = item;
            }
          }
        }

        if (collectionPredicate != null) {
          ((BlockRayResult) collectionPredicate.object2).object3 = mcClass1f;
          ((BlockRayResult) collectionPredicate.object2).address = DoomsDay.getLong();
          ((BlockRayResult) collectionPredicate.object2).targetBoundingHelper2 = null;
          ((BlockRayResult) collectionPredicate.object2).targetBoundingHelper = null;
        }
      }
    }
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
