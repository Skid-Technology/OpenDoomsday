package com.doomsdayclient.mc.block;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.NameProtect;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS3C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAH;
import net.minecraft.obf.MC_CLASSFE;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSxG;

public abstract class BlockPropertyAdapter extends BlockStateAdapter {
  public final FastHashMap fastHashMap = new FastHashMap();
  private MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public final FastArrayList fastArrayList = new FastArrayList();
  public final FastArrayList fastArrayList2 = new FastArrayList();
  public final FastArrayList fastArrayList3 = new FastArrayList();
  public final FastHashMap fastHashMap2 = new FastHashMap();
  public final FastHashMap fastHashMap3 = new FastHashMap();
  public final FastHashMap fastHashMap4 = new FastHashMap();

  private String getString(MC_CLASS3C networkPlayerInfo) {
    String text = networkPlayerInfo.MC_METHODcS().toString();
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

  public Object getObject(MC_CLASS3C networkPlayerInfo) {
    synchronized (NameProtect.fastHashMap) {
      MC_CLASSTA displayName;
      if ((displayName = (MC_CLASSTA) NameProtect.fastHashMap.getObject(networkPlayerInfo))
          == null) {
        displayName = this.mcAA.MC_FIELDsI.MC_METHODdS().MC_METHODeS(networkPlayerInfo);
      }

      return displayName;
    }
  }

  public abstract Object getObject(Object value);

  @Override
  public void update() {
    if (this.mcAA.MC_FIELDFA != null && this.mcAA.MC_FIELDjA != null) {
      Iterator iterator = this.fastHashMap.iterator();

      while (iterator.hasNext()) {
        ((BlockRayResult) ((CollectionPredicate) iterator.next()).object2).enabled = false;
      }

      if (this.fastHashMap4.getInt() < 2048) {
        for (MC_CLASS3C networkPlayerInfo : this.mcAA.MC_FIELDFA.MC_FIELDqA.MC_METHODfS()) {
          if (this.fastHashMap4.getObject(networkPlayerInfo.MC_METHODcS()) == null) {
            MC_CLASSTA object = (MC_CLASSTA) this.getObject(networkPlayerInfo);
            this.fastHashMap4.createObject(networkPlayerInfo.MC_METHODcS(), object);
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
      Iterator iterator2 = this.mcAA.MC_FIELDjA.MC_METHODlD().iterator();

      while (iterator2.hasNext()) {
        MC_CLASSPA item;
        if ((item = (MC_CLASSPA) iterator2.next()) instanceof MC_CLASSGA) {
          MC_CLASSGA playerEntity = (MC_CLASSGA) item;
          BlockRayResult blockRayResult;
          if ((blockRayResult = (BlockRayResult) this.fastHashMap.getObject(playerEntity))
              == null) {
            blockRayResult = new BlockRayResult(playerEntity);
            this.fastHashMap.createObject(playerEntity, blockRayResult);
            EffectColorQuery effectColorQuery2;
            (effectColorQuery2 = new EffectColorQuery()).object =
                (MC_CLASSTA) this.getObject(playerEntity);
            effectColorQuery2.string = playerEntity.MC_METHODER();
            if (!this.fastHashMap2.matchesObject(effectColorQuery2)) {
              this.fastArrayList.matchesObject(effectColorQuery2);
              this.fastHashMap2.createObject(effectColorQuery2, effectColorQuery2);
            }

            if (!this.fastHashMap3.matchesObject(effectColorQuery2)) {
              this.fastArrayList3.matchesObject(effectColorQuery2);
              this.fastHashMap3.createObject(effectColorQuery2, effectColorQuery2);
            }
          }

          if (playerEntity != blockRayResult.object) {
            this.fastHashMap.findObject(blockRayResult.object);
            blockRayResult = new BlockRayResult(playerEntity);
            this.fastHashMap.createObject(playerEntity, blockRayResult);
            EffectColorQuery effectColorQuery3;
            (effectColorQuery3 = new EffectColorQuery()).object =
                (MC_CLASSTA) this.getObject(playerEntity);
            effectColorQuery3.string = playerEntity.MC_METHODER();
            if (!this.fastHashMap2.matchesObject(effectColorQuery3)) {
              this.fastArrayList.matchesObject(effectColorQuery3);
              this.fastHashMap2.createObject(effectColorQuery3, effectColorQuery3);
            }

            if (!this.fastHashMap3.matchesObject(effectColorQuery3)) {
              this.fastArrayList3.matchesObject(effectColorQuery3);
              this.fastHashMap3.createObject(effectColorQuery3, effectColorQuery3);
            }
          }

          MC_CLASSPA object2;
          if (blockRayResult.object3 != null
              && blockRayResult.object2 == null
              && (object2 =
                      this.mcAA.MC_FIELDjA.MC_METHODgK(
                          ((MC_CLASSAH) blockRayResult.object3).MC_METHODoR()))
                  instanceof MC_CLASSxG) {
            blockRayResult.object2 = object2;
          }

          if (blockRayResult.object2 != null && ((MC_CLASSPA) blockRayResult.object2).MC_FIELDoI) {
            blockRayResult.object2 = null;
            blockRayResult.object3 = null;
            blockRayResult.handle = handle;
          }

          MC_CLASSMA positionVec = playerEntity.MC_METHODyE();
          blockRayResult.applyDouble(
              positionVec.MC_FIELDSA, positionVec.MC_FIELDTA, positionVec.MC_FIELDUA);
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
  public void setObject(Object sSpawnObjectPacket) {
    if (this.mcAA.MC_FIELDFA != null && this.mcAA.MC_FIELDjA != null) {
      if (sSpawnObjectPacket instanceof MC_CLASSAH) {
        MC_CLASSAH mcClassah = (MC_CLASSAH) sSpawnObjectPacket;
        double positiveInfinity = Double.POSITIVE_INFINITY;
        CollectionPredicate collectionPredicate = null;
        if (mcClassah.MC_METHODnR() == MC_CLASSFE.MC_FIELDoK) {
          Iterator iterator = this.fastHashMap.iterator();

          while (iterator.hasNext()) {
            CollectionPredicate item;
            MC_CLASSGA object;
            MC_CLASSMA positionVec;
            double x =
                (positionVec =
                        (object =
                                (MC_CLASSGA) (item = (CollectionPredicate) iterator.next()).object)
                            .MC_METHODyE())
                    .MC_METHODJC();
            double sum = positionVec.MC_METHODIC() + object.MC_METHOD6I();
            double z = positionVec.MC_METHODKC();
            double doubleValue;
            if ((doubleValue =
                    ModuleFactory.computeDouble(
                        x,
                        sum,
                        z,
                        mcClassah.MC_METHODsR(),
                        mcClassah.MC_METHODtR(),
                        mcClassah.MC_METHODuR()))
                < positiveInfinity) {
              positiveInfinity = doubleValue;
              collectionPredicate = item;
            }
          }
        }

        if (collectionPredicate != null) {
          ((BlockRayResult) collectionPredicate.object2).object3 = mcClassah;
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
