package com.doomsdayclient.mc.chat;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.command.chat.ChatScreen1_19;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.esp.ESPPredicateDelegate;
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
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSCC;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSDC;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSHD;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSRC;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSeB;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSrC;
import net.minecraft.obf.MC_CLASSsA;
import net.minecraft.obf.MC_CLASSsC;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASStC;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSuB;
import net.minecraft.obf.MC_CLASSuC;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSvB;
import net.minecraft.obf.MC_CLASSvC;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSwB;
import net.minecraft.obf.MC_CLASSxA;
import net.minecraft.obf.MC_CLASSyA;
import net.minecraft.obf.MC_CLASSzA;

public class LegacyChatScreen1_8_9 extends LegacyChatScreenAdapter {
  public MC_CLASSAA mcAA2 = MC_CLASSAA.MC_METHODAA();
  public FastHashMap fastHashMap = new FastHashMap();
  public Map map;
  public MC_CLASSwB mcwB;
  public FastHashMap fastHashMap2 = new FastHashMap();

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSrA;
  }

  @Override
  public boolean supportsObject(Object value) {
    if (value instanceof MC_CLASSsA) {
      return true;
    } else if (value instanceof MC_CLASStA) {
      return true;
    } else if (value instanceof MC_CLASSuA) {
      return true;
    } else if (value instanceof MC_CLASSvA) {
      return true;
    } else {
      return (value instanceof MC_CLASSwA);
    }
  }

  @Override
  public boolean containsObject(Object value) {
    if (value instanceof MC_CLASSDC) {
      return false;
    } else if (value instanceof MC_CLASSxA) {
      return true;
    } else if (value instanceof MC_CLASSyA) {
      return true;
    } else {
      return (value instanceof MC_CLASSzA);
    }
  }

  @Override
  public boolean checkObject(Object entityPlayer) {
    if (entityPlayer instanceof MC_CLASSLA) {
      MC_CLASSLA mcClassla = (MC_CLASSLA) entityPlayer;
      return super.moduleManager.friendManager.matchesString(mcClassla.MC_METHODNB());
    } else {
      return false;
    }
  }

  @Override
  public int findInt(Object entityPlayer) {
    if (entityPlayer instanceof MC_CLASSLA) {
      B team;
      return (team = (B) ((MC_CLASSLA) entityPlayer).MC_METHODxE()) != null
          ? team.MC_METHODBF().MC_METHOD$E()
          : 16777215;
    } else {
      return 16777215;
    }
  }

  private Integer createInteger(MC_CLASSFB item, MC_CLASSEA entity, Integer integer) {
    if (item.MC_METHODCF().contains(entity.MC_METHODAF())) {
      MC_CLASSCC color;
      if ((color = item.MC_METHOD9E().MC_METHOD0E()) != null) {
        integer = color.MC_METHOD$E();
      }

      return integer;
    } else {
      Iterator iterator = item.MC_METHOD_E().iterator();

      while (iterator.hasNext()) {
        MC_CLASSCC color2;
        if ((color2 = (item = (MC_CLASSFB) iterator.next()).MC_METHOD9E().MC_METHOD0E()) != null) {
          integer = color2.MC_METHOD$E();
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
            this.createInteger(((MC_CLASSEA) entity).MC_METHOD8E(), (MC_CLASSEA) entity, null))
        != null) {
      return integer;
    } else {
      int index2 = 16777215;
      String unformattedText;
      int intValue =
          (unformattedText = ((MC_CLASSEA) entity).MC_METHOD8E().MC_METHODCF())
              .indexOf(((MC_CLASSEA) entity).MC_METHODAF());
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
    if (this.mcAA2.MC_FIELDFA != null && value == this.mcAA2.MC_FIELDFA.MC_FIELDYA.MC_METHODvC()) {
      if (actionPacket2 instanceof MC_CLASS3A) {
        ModuleFactory.motionZ = ModuleFactory.maxY;
        ModuleFactory.speed = ModuleFactory.maxZ;
        ModuleFactory.range = ModuleFactory.motionX;
        ModuleFactory.distance = ModuleFactory.motionY;
        ModuleFactory.maxY = ModuleFactory.minX;
        ModuleFactory.maxZ = ModuleFactory.minY;
        ModuleFactory.motionX = ModuleFactory.minZ;
        ModuleFactory.motionY = ModuleFactory.maxX;
      }

      if (actionPacket2 instanceof MC_CLASSRC) {
        ModuleFactory.x = ModuleFactory.z;
        ModuleFactory.y = ModuleFactory.width;
        ModuleFactory.width = ((MC_CLASSRC) actionPacket2).MC_METHODdF();
        ModuleFactory.z = ((MC_CLASSRC) actionPacket2).MC_METHODeF();
        ModuleFactory.minX = ((MC_CLASSRC) actionPacket2).MC_METHODfF();
        ModuleFactory.minZ =
            (ModuleFactory.minY = ((MC_CLASSRC) actionPacket2).MC_METHODgF())
                + this.mcAA2.MC_FIELDFA.MC_METHODhF();
        ModuleFactory.maxX = ((MC_CLASSRC) actionPacket2).MC_METHODiF();
      } else if (actionPacket2 instanceof MC_CLASSeB) {
        ModuleFactory.x = ModuleFactory.z;
        ModuleFactory.y = ModuleFactory.width;
        ModuleFactory.width = ((MC_CLASSeB) actionPacket2).MC_METHODjF();
        ModuleFactory.z = ((MC_CLASSeB) actionPacket2).MC_METHODkF();
      } else if (actionPacket2 instanceof MC_CLASSgB) {
        ModuleFactory.minX = ((MC_CLASSgB) actionPacket2).MC_METHODlF();
        ModuleFactory.minZ =
            (ModuleFactory.minY = ((MC_CLASSgB) actionPacket2).MC_METHODmF())
                + this.mcAA2.MC_FIELDFA.MC_METHODhF();
        ModuleFactory.maxX = ((MC_CLASSgB) actionPacket2).MC_METHODnF();
      } else {
        if (actionPacket2 instanceof MC_CLASSuB) {
          MC_CLASSuB actionPacket = (MC_CLASSuB) actionPacket2;
          if (actionPacket.MC_METHODbF() == MC_CLASSvB.MC_FIELDlD) {
            ModuleFactory.active = true;
            return;
          }

          if (actionPacket.MC_METHODbF() == MC_CLASSvB.MC_FIELDlE) {
            ModuleFactory.active = false;
            return;
          }
        } else if (actionPacket2 instanceof MC_CLASSrC) {
          if (((MC_CLASSrC) actionPacket2).MC_METHODSG() == 0) {
            ModuleFactory.enabled = true;
            return;
          }
        } else {
          if (actionPacket2 instanceof MC_CLASSsC) {
            ModuleFactory.enabled = false;
            return;
          }

          if (actionPacket2 instanceof MC_CLASStC
              && ((MC_CLASStC) actionPacket2).MC_METHODWG() == MC_CLASSuC.MC_FIELD4E) {
            ModuleFactory.enabled = true;
          }
        }
      }
    }
  }

  @Override
  public void setObject(Object object) {
    if (object instanceof MC_CLASSvC) {
      ModuleFactory.enabled = false;
    }

    if (object instanceof MC_CLASSHD) {
      long address2 = ((MC_CLASSHD) object).MC_METHODaH();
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

  private final MC_CLASSkA createMckA(float floatValue, float floatValue2) {
    return this.computeMckA(floatValue, floatValue2);
  }

  private final MC_CLASSkA computeMckA(float floatValue, float floatValue2) {
    floatValue *= (float) (Math.PI / 180.0);
    float floatValue3;
    float floatValue4 =
        MC_CLASSUB.MC_METHOD2C(floatValue3 = -floatValue2 * (float) (Math.PI / 180.0));
    floatValue2 = MC_CLASSUB.MC_METHOD3C(floatValue3);
    float floatValue5 = MC_CLASSUB.MC_METHOD2C(floatValue);
    floatValue = MC_CLASSUB.MC_METHOD3C(floatValue);
    return new MC_CLASSkA(
        (double) (floatValue2 * floatValue5),
        (double) (-floatValue),
        (double) (floatValue4 * floatValue5));
  }

  private MC_CLASSDA createMcDA(
      float floatValue, float floatValue2, double doubleValue, MC_CLASSkA vec3) {
    MC_CLASSkA mckA = this.createMckA(floatValue, floatValue2);
    MC_CLASSkA vec32 =
        vec3.MC_METHODwA(
            mckA.MC_FIELDuA * doubleValue,
            mckA.MC_FIELDvA * doubleValue,
            mckA.MC_FIELDwA * doubleValue);
    return this.mcAA2.MC_FIELDEA.MC_METHODoF(vec3, vec32, false, false, true);
  }

  @Override
  public Object createObject(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float collisionBorderSize,
      double doubleValue4,
      boolean flag) {
    MC_CLASSEA renderViewEntity = this.mcAA2.MC_METHODrA();
    MC_CLASSDA movingObjectPosition = null;
    if (flag) {
      this.fastHashMap.execute();

      for (MC_CLASSEA entity : this.mcAA2.MC_FIELDEA.MC_FIELD0A) {
        if (renderViewEntity.MC_METHODmC(entity) < doubleValue4 * 2.5) {
          this.fastHashMap.createObject(entity, entity.MC_METHODxA());
          entity.MC_METHODzC(entity.MC_FIELDFB, entity.MC_FIELDGB, entity.MC_FIELDHB);
        }
      }
    }

    if (renderViewEntity != null && this.mcAA2.MC_FIELDEA != null) {
      double product = doubleValue4 * 1.75;
      MC_CLASSkA vec3 = new MC_CLASSkA(doubleValue, doubleValue2, doubleValue3);
      movingObjectPosition = this.createMcDA(collisionBorderSize, floatValue, product, vec3);
      double doubleValue5 = product;
      if (movingObjectPosition != null) {
        doubleValue5 = movingObjectPosition.MC_FIELDkA.MC_METHODuA(vec3);
      }

      MC_CLASSkA mckA = this.createMckA(collisionBorderSize, floatValue);
      MC_CLASSkA vec32 =
          vec3.MC_METHODwA(
              mckA.MC_FIELDuA * product, mckA.MC_FIELDvA * product, mckA.MC_FIELDwA * product);
      MC_CLASSkA hitVec = null;
      List entitiesInAABBexcluding =
          this.mcAA2.MC_FIELDEA.MC_METHOD1A(
              renderViewEntity,
              renderViewEntity
                  .MC_METHODxA()
                  .MC_METHODyA(
                      mckA.MC_FIELDuA * product,
                      mckA.MC_FIELDvA * product,
                      mckA.MC_FIELDwA * product)
                  .MC_METHODzA(1.0, 1.0, 1.0),
              Predicates.and(MC_CLASS4A.MC_FIELDxA, ESPPredicateDelegate.eSPPredicateDelegate));
      double doubleValue6 = doubleValue5;
      MC_CLASSEA entity2 = null;

      for (int entitiesInAABBexcludingIndex = 0;
          entitiesInAABBexcludingIndex < entitiesInAABBexcluding.size();
          entitiesInAABBexcludingIndex++) {
        MC_CLASSEA entity3;
        collisionBorderSize =
            (entity3 = (MC_CLASSEA) entitiesInAABBexcluding.get(entitiesInAABBexcludingIndex))
                .MC_METHOD2A();
        MC_CLASSjA axisAlignedBB;
        MC_CLASSDA intercept =
            (axisAlignedBB =
                    entity3.MC_METHODxA()
                        .MC_METHODzA(collisionBorderSize, collisionBorderSize, collisionBorderSize))
                .MC_METHOD3A(vec3, vec32);
        if (axisAlignedBB.MC_METHOD4A(vec3)) {
          if (doubleValue6 >= 0.0) {
            entity2 = entity3;
            hitVec = intercept == null ? vec3 : intercept.MC_FIELDkA;
            doubleValue6 = 0.0;
          }
        } else {
          double doubleValue7;
          if (intercept != null
              && ((doubleValue7 = vec3.MC_METHODuA(intercept.MC_FIELDkA)) < doubleValue6
                  || doubleValue6 == 0.0)) {
            if (entity3 == renderViewEntity.MC_FIELDyA) {
              if (doubleValue6 == 0.0) {
                entity2 = entity3;
                hitVec = intercept.MC_FIELDkA;
              }
            } else {
              entity2 = entity3;
              hitVec = intercept.MC_FIELDkA;
              doubleValue6 = doubleValue7;
            }
          }
        }
      }

      if (entity2 != null && vec3.MC_METHODuA(hitVec) > doubleValue4) {
        entity2 = null;
        this.mcAA2.MC_FIELDCA =
            new MC_CLASSDA(MC_CLASSpA.MC_FIELDKC, hitVec, null, new MC_CLASSFA(hitVec));
      }

      if (entity2 != null && (doubleValue6 < doubleValue5 || movingObjectPosition == null)) {
        movingObjectPosition = new MC_CLASSDA(entity2, hitVec);
      }
    }

    if (flag) {
      Iterator iterator = this.fastHashMap.iterator();

      while (iterator.hasNext()) {
        CollectionPredicate item;
        ((MC_CLASSEA) (item = (CollectionPredicate) iterator.next()).object)
            .MC_METHODpF((MC_CLASSjA) item.object2);
      }
    }

    return movingObjectPosition;
  }

  @Override
  public void update() {
    super.update();
    if (this.mcAA2.MC_FIELDEA != null) {
      if (this.mcwB != this.mcAA2.MC_FIELDEA.MC_METHODsE()) {
        this.mcwB = this.mcAA2.MC_FIELDEA.MC_METHODsE();
        this.map =
            (Map)
                super.moduleManager.combatStateAdapter.memberAccessorBase36.readObject(
                    this.mcAA2.MC_FIELDEA.MC_METHODsE());
      }

      if (this.fastHashMap2.getInt() > 0) {
        ChatLineFilter chatLineFilter = this.fastHashMap2.getChatLineFilter();

        while (chatLineFilter.isActive()) {
          CollectionPredicate collectionPredicat;
          if (((ChatScreen1_19)
                      (collectionPredicat = chatLineFilter.getCollectionPredicat()).object2)
                  .getProtectedString()
              == null) {
            this.map.put(
                (String) collectionPredicat.object,
                (B) ((ChatScreen1_19) collectionPredicat.object2).getMcIE());
            chatLineFilter.execute();
          } else if ((B) this.map.get(collectionPredicat.object) != collectionPredicat.object2) {
            this.map.put((String) collectionPredicat.object, (B) collectionPredicat.object2);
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
          (B) ((ChatScreen1_19) collectionPredicat.object2).getMcIE());
    }

    this.fastHashMap2.execute();
  }

  @Override
  public void applyObject(Object entityPlayer, ProtectedString text) {
    if (entityPlayer instanceof MC_CLASSLA) {
      MC_CLASSLA entityPlayer2;
      String name = (entityPlayer2 = (MC_CLASSLA) entityPlayer).MC_METHODNB();
      ChatScreen1_19 chatScreen1_19;
      if ((chatScreen1_19 = (ChatScreen1_19) this.fastHashMap2.getObject(name)) == null) {
        chatScreen1_19 = new ChatScreen1_19(text, entityPlayer2, super.moduleManager);
        this.fastHashMap2.createObject(name, chatScreen1_19);
        return;
      }

      chatScreen1_19.setProtectedString(text);
    }
  }
}
