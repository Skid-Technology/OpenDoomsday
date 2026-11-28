package com.doomsdayclient.mc.chat;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.command.chat.ChatScreen1_8;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.esp.ESPPredicate;
import com.doomsdayclient.render.font.FontGlyphColorHelper;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.math.MathHelper;
import com.google.common.base.Predicates;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.obf.MC_CLASS.B;
import net.minecraft.obf.MC_CLASS0B;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASS1D;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASS8B;
import net.minecraft.obf.MC_CLASS9B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAC;
import net.minecraft.obf.MC_CLASSBC;
import net.minecraft.obf.MC_CLASSEC;
import net.minecraft.obf.MC_CLASSIC;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSJE;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSXF;
import net.minecraft.obf.MC_CLASSYE;
import net.minecraft.obf.MC_CLASSZB;
import net.minecraft.obf.MC_CLASS_B;
import net.minecraft.obf.MC_CLASSaE;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSfD;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSiE;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSnC;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSxA;
import net.minecraft.obf.MC_CLASSyA;

public class LegacyChatScreen1_9 extends LegacyChatScreenAdapter {
  public MC_CLASSAA mcAA2 = MC_CLASSAA.MC_METHODAA();
  public FastHashMap fastHashMap = new FastHashMap();
  public Map map;
  public MC_CLASSJE mcJE;
  public FastHashMap fastHashMap2 = new FastHashMap();

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSEC;
  }

  @Override
  public boolean supportsObject(Object value) {
    if (value instanceof MC_CLASS7B) {
      return true;
    } else if (value instanceof MC_CLASS8B) {
      return true;
    } else if (value instanceof MC_CLASS9B) {
      return true;
    } else if (value instanceof MC_CLASS0B) {
      return true;
    } else if (value instanceof B) {
      return true;
    } else {
      return (value instanceof MC_CLASSXF);
    }
  }

  @Override
  public boolean containsObject(Object value) {
    if (value instanceof MC_CLASS1D) {
      return false;
    } else if (value instanceof MC_CLASS_B) {
      return true;
    } else if (value instanceof MC_CLASSAC) {
      return true;
    } else {
      return (value instanceof MC_CLASSBC);
    }
  }

  @Override
  public boolean checkObject(Object entityPlayer) {
    if (entityPlayer instanceof MC_CLASSNA) {
      MC_CLASSNA mcClassna = (MC_CLASSNA) entityPlayer;
      return super.moduleManager.friendManager.matchesString(mcClassna.MC_METHODWE());
    } else {
      return false;
    }
  }

  @Override
  public int findInt(Object entity) {
    if (entity instanceof MC_CLASSJA) {
      MC_CLASSaE team;
      return (team = ((MC_CLASSJA) entity).MC_METHODdL()) != null
          ? team.MC_METHODeL().MC_METHODbL()
          : 16777215;
    } else {
      return 16777215;
    }
  }

  private Integer createInteger(MC_CLASSLA item, MC_CLASSJA entity, Integer integer) {
    if (item.MC_METHODVE().equals(entity.MC_METHODOD())) {
      MC_CLASSiE color;
      if ((color = item.MC_METHODZL().MC_METHODaL()) != null) {
        integer = color.MC_METHODbL();
      }

      return integer;
    } else {
      Iterator iterator = item.MC_METHODcL().iterator();

      while (iterator.hasNext()) {
        MC_CLASSiE color2;
        if ((color2 = (item = (MC_CLASSLA) iterator.next()).MC_METHODZL().MC_METHODaL()) != null) {
          integer = color2.MC_METHODbL();
        }

        Integer integer2;
        if ((integer2 = this.createInteger(item, entity, integer)) != null) {
          return integer2;
        }
      }

      return null;
    }
  }

  @Override
  public int getInt(Object entity) {
    Integer integer;
    if ((integer =
            this.createInteger(((MC_CLASSJA) entity).MC_METHODYL(), (MC_CLASSJA) entity, null))
        != null) {
      return integer;
    } else {
      int index2 = 16777215;
      String unformattedText;
      int intValue =
          (unformattedText = ((MC_CLASSJA) entity).MC_METHODYL().MC_METHODwL())
              .indexOf(((MC_CLASSJA) entity).MC_METHODOD());
      int count2 = unformattedText.length();
      if (unformattedText != null) {
        for (int index3 = 0; index3 < count2; index3++) {
          if (unformattedText.charAt(index3) == 167 && index3 + 1 < count2) {
            int pACKED_COLOR_UTILSIndex;
            if ((pACKED_COLOR_UTILSIndex =
                    FontGlyphColorHelper.getInt(unformattedText.charAt(index3 + 1)))
                < 16) {
              index2 = PACKED_COLOR_UTILS[pACKED_COLOR_UTILSIndex].index;
            }

            if (pACKED_COLOR_UTILSIndex == 21) {
              index2 = 16777215;
            }

            return index2;
          }

          if (index3 == intValue) {
            break;
          }
        }
      }

      return 16777215;
    }
  }

  @Override
  public void applyObject(Object value, Object actionPacket2) {
    if (this.mcAA2.MC_FIELDDA != null && value == this.mcAA2.MC_FIELDDA.MC_FIELDjA.MC_METHOD3A()) {
      if (actionPacket2 instanceof MC_CLASScA) {
        ModuleFactory.motionZ = ModuleFactory.maxY;
        ModuleFactory.speed = ModuleFactory.maxZ;
        ModuleFactory.range = ModuleFactory.motionX;
        ModuleFactory.distance = ModuleFactory.motionY;
        ModuleFactory.maxY = ModuleFactory.minX;
        ModuleFactory.maxZ = ModuleFactory.minY;
        ModuleFactory.motionX = ModuleFactory.minZ;
        ModuleFactory.motionY = ModuleFactory.maxX;
      }

      if (actionPacket2 instanceof MC_CLASSVB) {
        ModuleFactory.x = ModuleFactory.z;
        ModuleFactory.y = ModuleFactory.width;
        ModuleFactory.width = ((MC_CLASSVB) actionPacket2).MC_METHODEM(0.0F);
        ModuleFactory.z = ((MC_CLASSVB) actionPacket2).MC_METHODFM(0.0F);
        ModuleFactory.minX = ((MC_CLASSVB) actionPacket2).MC_METHODGM(0.0);
        ModuleFactory.minZ =
            (ModuleFactory.minY = ((MC_CLASSVB) actionPacket2).MC_METHODHM(0.0))
                + this.mcAA2.MC_FIELDDA.MC_METHODsC();
        ModuleFactory.maxX = ((MC_CLASSVB) actionPacket2).MC_METHODIM(0.0);
      } else if (actionPacket2 instanceof MC_CLASSZB) {
        ModuleFactory.x = ModuleFactory.z;
        ModuleFactory.y = ModuleFactory.width;
        ModuleFactory.width = ((MC_CLASSZB) actionPacket2).MC_METHODJM(0.0F);
        ModuleFactory.z = ((MC_CLASSZB) actionPacket2).MC_METHODKM(0.0F);
      } else if (actionPacket2 instanceof MC_CLASSUB) {
        ModuleFactory.minX = ((MC_CLASSUB) actionPacket2).MC_METHODLM(0.0);
        ModuleFactory.minZ =
            (ModuleFactory.minY = ((MC_CLASSUB) actionPacket2).MC_METHODMM(0.0))
                + this.mcAA2.MC_FIELDDA.MC_METHODsC();
        ModuleFactory.maxX = ((MC_CLASSUB) actionPacket2).MC_METHODNM(0.0);
      } else {
        if (actionPacket2 instanceof MC_CLASSwA) {
          MC_CLASSwA actionPacket = (MC_CLASSwA) actionPacket2;
          if (actionPacket.MC_METHODIB() == MC_CLASSxA.MC_FIELD8A) {
            ModuleFactory.active = true;
            return;
          }

          if (actionPacket.MC_METHODIB() == MC_CLASSxA.MC_FIELD9A) {
            ModuleFactory.active = false;
            return;
          }
        } else if (actionPacket2 instanceof MC_CLASSnC) {
          if (((MC_CLASSnC) actionPacket2).MC_METHODGN() == 0) {
            ModuleFactory.enabled = true;
            return;
          }
        } else if (actionPacket2 instanceof MC_CLASSkA) {
          ModuleFactory.enabled = false;
        }
      }
    }
  }

  @Override
  public void setObject(Object object) {
    if (object instanceof MC_CLASSfD) {
      ModuleFactory.enabled = false;
    }

    if (object instanceof MC_CLASS1A) {
      long address2 = ((MC_CLASS1A) object).MC_METHODWO();
      long handle2 = DoomsDay.getLong();
      if (super.address == -1L) {
        super.address = address2;
        super.handle = handle2;
        return;
      }

      long difference = address2 - super.address;
      long difference2 = handle2 - super.handle;
      double quotient = MathHelper.getLong(difference / (difference2 / 1000.0) * 100.0) / 100.0;

      for (int doubleIndex = super.doubles.length - 1; doubleIndex > 0; doubleIndex += -1) {
        super.doubles[doubleIndex] = super.doubles[doubleIndex - 1];
      }

      super.doubles[0] = quotient;
      super.address = address2;
      super.handle = handle2;
    }
  }

  private final MC_CLASSyA createMcyA(float floatValue, float floatValue2) {
    return this.computeMcyA(floatValue, floatValue2);
  }

  private final MC_CLASSyA computeMcyA(float floatValue, float floatValue2) {
    floatValue *= (float) (Math.PI / 180.0);
    float floatValue3;
    float floatValue4 =
        MC_CLASSRA.MC_METHODFC(floatValue3 = -floatValue2 * (float) (Math.PI / 180.0));
    floatValue2 = MC_CLASSRA.MC_METHODEC(floatValue3);
    float floatValue5 = MC_CLASSRA.MC_METHODFC(floatValue);
    floatValue = MC_CLASSRA.MC_METHODEC(floatValue);
    return new MC_CLASSyA(floatValue2 * floatValue5, -floatValue, floatValue4 * floatValue5);
  }

  private MC_CLASSnA createMcnA(
      float floatValue, float floatValue2, double doubleValue, MC_CLASSyA vec3d) {
    MC_CLASSyA mcyA = this.createMcyA(floatValue, floatValue2);
    MC_CLASSyA vec3d2 =
        vec3d.MC_METHODmD(
            mcyA.MC_FIELDGC * doubleValue,
            mcyA.MC_FIELDHC * doubleValue,
            mcyA.MC_FIELDIC * doubleValue);
    return this.mcAA2.MC_FIELDlA.MC_METHOD0C(vec3d, vec3d2, false, false, true);
  }

  @Override
  public Object createObject(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      double doubleValue4,
      boolean flag) {
    MC_CLASSJA renderViewEntity = this.mcAA2.MC_METHODnC();
    MC_CLASSnA rayTraceResult = null;
    if (flag) {
      this.fastHashMap.execute();

      for (MC_CLASSJA entity : this.mcAA2.MC_FIELDlA.MC_FIELDmC) {
        if (renderViewEntity.MC_METHODSG(entity) < doubleValue4 * 2.5) {
          this.fastHashMap.createObject(entity, entity.MC_METHODnD());
          entity.MC_METHODID(entity.MC_FIELDnC, entity.MC_FIELDoC, entity.MC_FIELDpC);
        }
      }
    }

    if (renderViewEntity != null && this.mcAA2.MC_FIELDlA != null) {
      double product = doubleValue4 * 1.75;
      MC_CLASSyA vec3d = new MC_CLASSyA(doubleValue, doubleValue2, doubleValue3);
      rayTraceResult = this.createMcnA(floatValue2, floatValue, product, vec3d);
      double doubleValue5 = product;
      if (rayTraceResult != null) {
        doubleValue5 = rayTraceResult.MC_FIELDBC.MC_METHODkD(vec3d);
      }

      MC_CLASSyA mcyA = this.createMcyA(floatValue2, floatValue);
      MC_CLASSyA vec3d2 =
          vec3d.MC_METHODmD(
              mcyA.MC_FIELDGC * product, mcyA.MC_FIELDHC * product, mcyA.MC_FIELDIC * product);
      MC_CLASSyA hitVec = null;
      List entitiesInAABBexcluding =
          this.mcAA2.MC_FIELDlA.MC_METHODoD(
              renderViewEntity,
              renderViewEntity
                  .MC_METHODnD()
                  .MC_METHOD6B(
                      mcyA.MC_FIELDGC * product,
                      mcyA.MC_FIELDHC * product,
                      mcyA.MC_FIELDIC * product)
                  .MC_METHOD5B(1.0, 1.0, 1.0),
              Predicates.and(MC_CLASSIC.MC_FIELD0C, ESPPredicate.eSPPredicate));
      double doubleValue6 = doubleValue5;
      MC_CLASSJA entity2 = null;

      for (int entitiesInAABBexcludingIndex = 0;
          entitiesInAABBexcludingIndex < entitiesInAABBexcluding.size();
          entitiesInAABBexcludingIndex++) {
        MC_CLASSJA entity3;
        MC_CLASSWA axisAlignedBB;
        MC_CLASSnA intercept =
            (axisAlignedBB =
                    (entity3 =
                            (MC_CLASSJA) entitiesInAABBexcluding.get(entitiesInAABBexcludingIndex))
                        .MC_METHODnD().MC_METHODBI(entity3.MC_METHODpD()))
                .MC_METHODqD(vec3d, vec3d2);
        if (axisAlignedBB.MC_METHODrD(vec3d)) {
          if (doubleValue6 >= 0.0) {
            entity2 = entity3;
            hitVec = intercept == null ? vec3d : intercept.MC_FIELDBC;
            doubleValue6 = 0.0;
          }
        } else {
          double doubleValue7;
          if (intercept != null
              && ((doubleValue7 = vec3d.MC_METHODkD(intercept.MC_FIELDBC)) < doubleValue6
                  || doubleValue6 == 0.0)) {
            if (entity3.MC_METHODsD() == renderViewEntity.MC_METHODsD()) {
              if (doubleValue6 == 0.0) {
                entity2 = entity3;
                hitVec = intercept.MC_FIELDBC;
              }
            } else {
              entity2 = entity3;
              hitVec = intercept.MC_FIELDBC;
              doubleValue6 = doubleValue7;
            }
          }
        }
      }

      if (entity2 != null && vec3d.MC_METHODkD(hitVec) > doubleValue4) {
        entity2 = null;
        this.mcAA2.MC_FIELDzA =
            new MC_CLASSnA(MC_CLASSiB.MC_FIELDAC, hitVec, null, new MC_CLASSoA(hitVec));
      }

      if (entity2 != null && (doubleValue6 < doubleValue5 || rayTraceResult == null)) {
        rayTraceResult = new MC_CLASSnA(entity2, hitVec);
      }
    }

    if (flag) {
      Iterator iterator = this.fastHashMap.iterator();

      while (iterator.hasNext()) {
        CollectionPredicate item;
        ((MC_CLASSJA) (item = (CollectionPredicate) iterator.next()).object)
            .MC_METHODIA((MC_CLASSWA) item.object2);
      }
    }

    return rayTraceResult;
  }

  @Override
  public void update() {
    super.update();
    if (this.mcAA2.MC_FIELDlA != null) {
      if (this.mcJE != this.mcAA2.MC_FIELDlA.MC_METHOD9K()) {
        this.mcJE = this.mcAA2.MC_FIELDlA.MC_METHOD9K();
        this.map =
            (Map)
                super.moduleManager.combatStateAdapter.memberAccessorBase36.readObject(
                    this.mcAA2.MC_FIELDlA.MC_METHOD9K());
      }

      if (this.fastHashMap2.getInt() > 0) {
        ChatLineFilter chatLineFilter = this.fastHashMap2.getChatLineFilter();

        while (chatLineFilter.isActive()) {
          CollectionPredicate collectionPredicat;
          if (((ChatScreen1_8)
                      (collectionPredicat = chatLineFilter.getCollectionPredicat()).object2)
                  .getProtectedString()
              == null) {
            this.map.put(
                (String) collectionPredicat.object,
                (MC_CLASSYE) ((ChatScreen1_8) collectionPredicat.object2).getMcIE());
            chatLineFilter.execute();
          } else if ((MC_CLASSYE) this.map.get(collectionPredicat.object)
              != collectionPredicat.object2) {
            this.map.put(
                (String) collectionPredicat.object, (MC_CLASSYE) collectionPredicat.object2);
          }
        }
      }
    }
  }

  @Override
  public void execute() {
    ChatLineFilter chatLineFilter = this.fastHashMap2.getChatLineFilter();

    while (chatLineFilter.isActive()) {
      CollectionPredicate collectionPredicat = chatLineFilter.getCollectionPredicat();
      this.map.put(
          (String) collectionPredicat.object,
          (MC_CLASSYE) ((ChatScreen1_8) collectionPredicat.object2).getMcIE());
    }

    this.fastHashMap2.execute();
  }

  @Override
  public void applyObject(Object entityPlayer, ProtectedString text) {
    if (entityPlayer instanceof MC_CLASSNA) {
      MC_CLASSNA entityPlayer2;
      String name = (entityPlayer2 = (MC_CLASSNA) entityPlayer).MC_METHODWE();
      ChatScreen1_8 chatScreen1_8;
      if ((chatScreen1_8 = (ChatScreen1_8) this.fastHashMap2.getObject(name)) == null) {
        chatScreen1_8 = new ChatScreen1_8(text, entityPlayer2, super.moduleManager);
        this.fastHashMap2.createObject(name, chatScreen1_8);
        return;
      }

      chatScreen1_8.setProtectedString(text);
    }
  }
}
