package com.doomsdayclient.mc.block;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.command.chat.ChatScreenProxy;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.NameProtect;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS.B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSnC;
import net.minecraft.obf.MC_CLASSqC;
import net.minecraft.obf.MC_CLASSxC;

public class BlockState1_8_9 extends BlockStateAdapter {
  public final FastHashMap fastHashMap = new FastHashMap();
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public final FastArrayList fastArrayList = new FastArrayList();
  public final FastArrayList fastArrayList2 = new FastArrayList();
  public final FastArrayList fastArrayList3 = new FastArrayList();
  public final FastHashMap fastHashMap2 = new FastHashMap();
  public final FastHashMap fastHashMap3 = new FastHashMap();
  public final FastHashMap fastHashMap4 = new FastHashMap();
  private static int index = 65;

  private String getString(MC_CLASSBB networkPlayerInfo) {
    String text = networkPlayerInfo.MC_METHODxG().toString();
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

  public MC_CLASSFB getMcFB(Object entityPlayer) {
    MC_CLASSLA entityPlayer2 = (MC_CLASSLA) entityPlayer;
    B playersTeam;
    if ((playersTeam = this.mcAA.MC_FIELDEA.MC_METHODsE().MC_METHODyG(entityPlayer2.MC_METHODNB()))
        instanceof ChatScreenProxy) {
      playersTeam = (B) ((ChatScreenProxy) playersTeam).getMcIE();
      return new MC_CLASSxC(B.MC_METHODzG(playersTeam, entityPlayer2.MC_METHODNB()));
    } else {
      return entityPlayer2.MC_METHODLB();
    }
  }

  public MC_CLASSFB getMcFB(MC_CLASSBB networkPlayerInfo) {
    synchronized (NameProtect.fastHashMap) {
      Object mcFB;
      if ((mcFB = (MC_CLASSFB) NameProtect.fastHashMap.getObject(networkPlayerInfo)) == null) {
        mcFB = new MC_CLASSxC(this.mcAA.MC_FIELD6E.MC_METHOD1G().MC_METHOD2G(networkPlayerInfo));
      }

      return (MC_CLASSFB) mcFB;
    }
  }

  @Override
  public void update() {
    if (this.mcAA.MC_FIELDFA != null && this.mcAA.MC_FIELDEA != null) {
      Iterator iterator = this.fastHashMap.iterator();

      while (iterator.hasNext()) {
        ((BlockRayResult) ((CollectionPredicate) iterator.next()).object2).enabled = false;
      }

      if (this.fastHashMap4.getInt() < 2048) {
        for (MC_CLASSBB networkPlayerInfo : this.mcAA.MC_FIELDFA.MC_FIELDYA.MC_METHOD3G()) {
          if (this.fastHashMap4.getObject(networkPlayerInfo.MC_METHODxG()) == null) {
            MC_CLASSFB object = this.getMcFB(networkPlayerInfo);
            this.fastHashMap4.createObject(networkPlayerInfo.MC_METHODxG(), object);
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
      Iterator iterator2 = this.mcAA.MC_FIELDEA.MC_FIELD0A.iterator();

      while (iterator2.hasNext()) {
        MC_CLASSEA item;
        if ((item = (MC_CLASSEA) iterator2.next()) instanceof MC_CLASSLA) {
          MC_CLASSLA entityPlayer = (MC_CLASSLA) item;
          BlockRayResult blockRayResult;
          if ((blockRayResult = (BlockRayResult) this.fastHashMap.getObject(entityPlayer))
              == null) {
            blockRayResult = new BlockRayResult(entityPlayer);
            this.fastHashMap.createObject(entityPlayer, blockRayResult);
            EffectColorQuery effectColorQuery2;
            (effectColorQuery2 = new EffectColorQuery()).object = this.getMcFB(entityPlayer);
            effectColorQuery2.string = entityPlayer.MC_METHODNB();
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
            (effectColorQuery3 = new EffectColorQuery()).object = this.getMcFB(entityPlayer);
            effectColorQuery3.string = entityPlayer.MC_METHODNB();
            if (!this.fastHashMap2.matchesObject(effectColorQuery3)) {
              this.fastArrayList.matchesObject(effectColorQuery3);
              this.fastHashMap2.createObject(effectColorQuery3, effectColorQuery3);
            }

            if (!this.fastHashMap3.matchesObject(effectColorQuery3)) {
              this.fastArrayList3.matchesObject(effectColorQuery3);
              this.fastHashMap3.createObject(effectColorQuery3, effectColorQuery3);
            }
          }

          MC_CLASSEA object2;
          if (blockRayResult.object3 != null
              && blockRayResult.object2 == null
              && (object2 =
                      this.mcAA.MC_FIELDEA.MC_METHODwD(
                          ((MC_CLASSqC) blockRayResult.object3).MC_METHODJG()))
                  instanceof MC_CLASSnC) {
            blockRayResult.object2 = object2;
          }

          if (blockRayResult.object2 != null && ((MC_CLASSEA) blockRayResult.object2).MC_FIELDqA) {
            blockRayResult.object2 = null;
            blockRayResult.object3 = null;
            blockRayResult.handle = handle;
          }

          blockRayResult.applyDouble(
              entityPlayer.MC_FIELD1A, entityPlayer.MC_FIELD3A, entityPlayer.MC_FIELD5A);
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
  public void setObject(Object s0EPacketSpawnObject) {
    if (this.mcAA.MC_FIELDFA != null && this.mcAA.MC_FIELDEA != null) {
      if (s0EPacketSpawnObject instanceof MC_CLASSqC) {
        MC_CLASSqC mC_CLASSqC = (MC_CLASSqC) s0EPacketSpawnObject;
        double positiveInfinity = Double.POSITIVE_INFINITY;
        CollectionPredicate collectionPredicate = null;
        if (mC_CLASSqC.MC_METHODIG() == index) {
          Iterator iterator = this.fastHashMap.iterator();

          while (iterator.hasNext()) {
            CollectionPredicate item;
            MC_CLASSLA object;
            double posX =
                (object = (MC_CLASSLA) (item = (CollectionPredicate) iterator.next()).object)
                    .MC_FIELD1A;
            double sum = object.MC_FIELD3A + object.MC_METHODQG();
            double posZ = object.MC_FIELD5A;
            double doubleValue;
            if ((doubleValue =
                    ModuleFactory.computeDouble(
                        posX,
                        sum,
                        posZ,
                        mC_CLASSqC.MC_METHODNG() / 32.0,
                        mC_CLASSqC.MC_METHODOG() / 32.0,
                        mC_CLASSqC.MC_METHODPG() / 32.0))
                < positiveInfinity) {
              positiveInfinity = doubleValue;
              collectionPredicate = item;
            }
          }
        }

        if (collectionPredicate != null) {
          ((BlockRayResult) collectionPredicate.object2).object3 = mC_CLASSqC;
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
    return null;
  }

  @Override
  public FastArrayList getFastArrayList2() {
    return null;
  }

  @Override
  public FastArrayList getFastArrayList3() {
    return null;
  }
}
