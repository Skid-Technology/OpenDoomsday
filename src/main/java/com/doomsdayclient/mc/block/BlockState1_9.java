package com.doomsdayclient.mc.block;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.command.chat.ChatScreenProxy;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.NameProtect;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSGF;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSSF;
import net.minecraft.obf.MC_CLASSYE;
import net.minecraft.obf.MC_CLASSaC;

public class BlockState1_9 extends BlockStateAdapter {
  public final FastHashMap fastHashMap = new FastHashMap();
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public final FastArrayList fastArrayList = new FastArrayList();
  public final FastArrayList fastArrayList2 = new FastArrayList();
  public final FastArrayList fastArrayList3 = new FastArrayList();
  public final FastHashMap fastHashMap2 = new FastHashMap();
  public final FastHashMap fastHashMap3 = new FastHashMap();
  public final FastHashMap fastHashMap4 = new FastHashMap();
  private static int index = 65;

  private String getString(MC_CLASSaC networkPlayerInfo) {
    String text = networkPlayerInfo.MC_METHODsN().toString();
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

  public MC_CLASSLA getMcLA(Object entityPlayer) {
    MC_CLASSNA entityPlayer2 = (MC_CLASSNA) entityPlayer;
    MC_CLASSYE playersTeam;
    if ((playersTeam = this.mcAA.MC_FIELDlA.MC_METHOD9K().MC_METHODtN(entityPlayer2.MC_METHODWE()))
        instanceof ChatScreenProxy) {
      playersTeam = (MC_CLASSYE) ((ChatScreenProxy) playersTeam).getMcIE();
      return new MC_CLASSKA(MC_CLASSYE.MC_METHODuN(playersTeam, entityPlayer2.MC_METHODWE()));
    } else {
      return entityPlayer2.MC_METHODUE();
    }
  }

  public MC_CLASSLA getMcLA(MC_CLASSaC networkPlayerInfo) {
    synchronized (NameProtect.fastHashMap) {
      Object mcLA;
      if ((mcLA = (MC_CLASSLA) NameProtect.fastHashMap.getObject(networkPlayerInfo)) == null) {
        mcLA = new MC_CLASSKA(this.mcAA.MC_FIELDRJ.MC_METHODvN().MC_METHODwN(networkPlayerInfo));
      }

      return (MC_CLASSLA) mcLA;
    }
  }

  @Override
  public void update() {
    if (this.mcAA.MC_FIELDDA != null && this.mcAA.MC_FIELDlA != null) {
      Iterator iterator = this.fastHashMap.iterator();

      while (iterator.hasNext()) {
        ((BlockRayResult) ((CollectionPredicate) iterator.next()).object2).enabled = false;
      }

      if (this.fastHashMap4.getInt() < 2048) {
        for (MC_CLASSaC networkPlayerInfo : this.mcAA.MC_FIELDDA.MC_FIELDjA.MC_METHODxN()) {
          if (this.fastHashMap4.getObject(networkPlayerInfo.MC_METHODsN()) == null) {
            MC_CLASSLA object = this.getMcLA(networkPlayerInfo);
            this.fastHashMap4.createObject(networkPlayerInfo.MC_METHODsN(), object);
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
      Iterator iterator2 = this.mcAA.MC_FIELDlA.MC_FIELDmC.iterator();

      while (iterator2.hasNext()) {
        MC_CLASSJA item;
        if ((item = (MC_CLASSJA) iterator2.next()) instanceof MC_CLASSNA) {
          MC_CLASSNA entityPlayer = (MC_CLASSNA) item;
          BlockRayResult blockRayResult;
          if ((blockRayResult = (BlockRayResult) this.fastHashMap.getObject(entityPlayer))
              == null) {
            blockRayResult = new BlockRayResult(entityPlayer);
            this.fastHashMap.createObject(entityPlayer, blockRayResult);
            EffectColorQuery effectColorQuery2;
            (effectColorQuery2 = new EffectColorQuery()).object = this.getMcLA(entityPlayer);
            effectColorQuery2.string = entityPlayer.MC_METHODWE();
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
            (effectColorQuery3 = new EffectColorQuery()).object = this.getMcLA(entityPlayer);
            effectColorQuery3.string = entityPlayer.MC_METHODWE();
            if (!this.fastHashMap2.matchesObject(effectColorQuery3)) {
              this.fastArrayList.matchesObject(effectColorQuery3);
              this.fastHashMap2.createObject(effectColorQuery3, effectColorQuery3);
            }

            if (!this.fastHashMap3.matchesObject(effectColorQuery3)) {
              this.fastArrayList3.matchesObject(effectColorQuery3);
              this.fastHashMap3.createObject(effectColorQuery3, effectColorQuery3);
            }
          }

          MC_CLASSJA object2;
          if (blockRayResult.object3 != null
              && blockRayResult.object2 == null
              && (object2 =
                      this.mcAA.MC_FIELDlA.MC_METHODHI(
                          ((MC_CLASSSF) blockRayResult.object3).MC_METHOD5M()))
                  instanceof MC_CLASSGF) {
            blockRayResult.object2 = object2;
          }

          if (blockRayResult.object2 != null && ((MC_CLASSJA) blockRayResult.object2).MC_FIELDxC) {
            blockRayResult.object2 = null;
            blockRayResult.object3 = null;
            blockRayResult.handle = handle;
          }

          blockRayResult.applyDouble(
              entityPlayer.MC_FIELDFD, entityPlayer.MC_FIELDGD, entityPlayer.MC_FIELDHD);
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
    if (this.mcAA.MC_FIELDDA != null && this.mcAA.MC_FIELDlA != null) {
      if (sPacketSpawnObject instanceof MC_CLASSSF) {
        MC_CLASSSF mcClasssf = (MC_CLASSSF) sPacketSpawnObject;
        double positiveInfinity = Double.POSITIVE_INFINITY;
        CollectionPredicate collectionPredicate = null;
        if (mcClasssf.MC_METHOD4M() == index) {
          Iterator iterator = this.fastHashMap.iterator();

          while (iterator.hasNext()) {
            CollectionPredicate item;
            MC_CLASSNA object;
            double posX =
                (object = (MC_CLASSNA) (item = (CollectionPredicate) iterator.next()).object)
                    .MC_FIELDFD;
            double sum = object.MC_FIELDGD + object.MC_METHODpG();
            double posZ = object.MC_FIELDHD;
            double doubleValue;
            if ((doubleValue =
                    ModuleFactory.computeDouble(
                        posX,
                        sum,
                        posZ,
                        mcClasssf.MC_METHOD9M(),
                        mcClasssf.MC_METHOD0M(),
                        mcClasssf.MC_METHOD$M()))
                < positiveInfinity) {
              positiveInfinity = doubleValue;
              collectionPredicate = item;
            }
          }
        }

        if (collectionPredicate != null) {
          ((BlockRayResult) collectionPredicate.object2).object3 = mcClasssf;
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
