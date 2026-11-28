package com.doomsdayclient.mc.chat;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.command.chat.ChatScreen1_12;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.esp.ESPPredicateAdapter;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.obf.MC_CLASS0D;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS4C;
import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASS7E;
import net.minecraft.obf.MC_CLASS7F;
import net.minecraft.obf.MC_CLASS8E;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSCC;
import net.minecraft.obf.MC_CLASSDC;
import net.minecraft.obf.MC_CLASSDF;
import net.minecraft.obf.MC_CLASSEC;
import net.minecraft.obf.MC_CLASSEF;
import net.minecraft.obf.MC_CLASSFC;
import net.minecraft.obf.MC_CLASSFE;
import net.minecraft.obf.MC_CLASSGC;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSIC;
import net.minecraft.obf.MC_CLASSJC;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSKC;
import net.minecraft.obf.MC_CLASSPC;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSTC;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASShE;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSxA;

public class ChatScreen1_13 extends ChatScreenAdapter {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public FastHashMap fastHashMap = new FastHashMap();
  public float width = Float.NaN;
  public float height = Float.NaN;
  public float yaw = Float.NaN;
  public float pitch = Float.NaN;
  private MC_CLASSFE mcFE;
  public Map map;
  public MC_CLASShE mchE;
  public FastHashMap fastHashMap2 = new FastHashMap();

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSPC;
  }

  @Override
  public boolean supportsObject(Object value) {
    if (value instanceof MC_CLASSCC) {
      return true;
    } else if (value instanceof MC_CLASSDC) {
      return true;
    } else if (value instanceof MC_CLASSEC) {
      return true;
    } else if (value instanceof MC_CLASSFC) {
      return true;
    } else if (value instanceof MC_CLASSGC) {
      return true;
    } else {
      return (value instanceof MC_CLASS7F);
    }
  }

  @Override
  public boolean containsObject(Object value) {
    if (value instanceof MC_CLASSEF) {
      return false;
    } else if (value instanceof MC_CLASSIC) {
      return true;
    } else if (value instanceof MC_CLASSJC) {
      return true;
    } else {
      return (value instanceof MC_CLASSKC);
    }
  }

  @Override
  public boolean checkObject(Object entityPlayer) {
    if (entityPlayer instanceof MC_CLASSKA) {
      MC_CLASSKA mcClasska = (MC_CLASSKA) entityPlayer;
      return super.moduleManager.friendManager.matchesString(mcClasska.MC_METHODkE().MC_METHODvD());
    } else {
      return false;
    }
  }

  @Override
  public int findInt(Object entity) {
    if (entity instanceof MC_CLASSHA) {
      MC_CLASS7E team;
      return (team = ((MC_CLASSHA) entity).MC_METHODZM()) != null
              && team.MC_METHODaM().MC_METHODXM() != null
          ? team.MC_METHODaM().MC_METHODXM()
          : 16777215;
    } else {
      return 16777215;
    }
  }

  private Integer createInteger(MC_CLASSTA item, MC_CLASSHA entity, Integer integer) {
    if (item.MC_METHODvD().equals(entity.MC_METHODdD().MC_METHODvD())) {
      MC_CLASSDF color;
      if ((color = item.MC_METHODVM().MC_METHODWM()) != null) {
        integer = color.MC_METHODXM();
      }

      return integer;
    } else {
      Iterator iterator = item.MC_METHODYM().iterator();

      while (iterator.hasNext()) {
        MC_CLASSDF color2;
        if ((color2 = (item = (MC_CLASSTA) iterator.next()).MC_METHODVM().MC_METHODWM()) != null) {
          integer = color2.MC_METHODXM();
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
    return (integer =
                this.createInteger(((MC_CLASSHA) entity).MC_METHODUM(), (MC_CLASSHA) entity, null))
            != null
        ? integer
        : 16777215;
  }

  @Override
  public void applyObject(Object value, Object actionPacket2) {
    if (this.mcAA.MC_FIELDAA != null && value == this.mcAA.MC_FIELDAA.MC_FIELDqA.MC_METHOD9A()) {
      if (actionPacket2 instanceof MC_CLASSrA) {
        ModuleFactory.motionZ = ModuleFactory.maxY;
        ModuleFactory.speed = ModuleFactory.maxZ;
        ModuleFactory.range = ModuleFactory.motionX;
        ModuleFactory.distance = ModuleFactory.motionY;
        ModuleFactory.maxY = ModuleFactory.minX;
        ModuleFactory.maxZ = ModuleFactory.minY;
        ModuleFactory.motionX = ModuleFactory.minZ;
        ModuleFactory.motionY = ModuleFactory.maxX;
      }

      if (actionPacket2 instanceof MC_CLASSWB) {
        ModuleFactory.x = ModuleFactory.z;
        ModuleFactory.y = ModuleFactory.width;
        ModuleFactory.width = ((MC_CLASSWB) actionPacket2).MC_METHOD$M(0.0F);
        ModuleFactory.z = ((MC_CLASSWB) actionPacket2).MC_METHOD0M(0.0F);
        ModuleFactory.minX = ((MC_CLASSWB) actionPacket2).MC_METHOD7M(0.0);
        ModuleFactory.minZ =
            (ModuleFactory.minY = ((MC_CLASSWB) actionPacket2).MC_METHOD8M(0.0))
                + this.mcAA.MC_FIELDAA.MC_METHOD2C();
        ModuleFactory.maxX = ((MC_CLASSWB) actionPacket2).MC_METHOD9M(0.0);
      } else if (actionPacket2 instanceof MC_CLASSfB) {
        ModuleFactory.x = ModuleFactory.z;
        ModuleFactory.y = ModuleFactory.width;
        ModuleFactory.width = ((MC_CLASSfB) actionPacket2).MC_METHODAN(0.0F);
        ModuleFactory.z = ((MC_CLASSfB) actionPacket2).MC_METHOD_M(0.0F);
      } else if (actionPacket2 instanceof MC_CLASSVB) {
        ModuleFactory.minX = ((MC_CLASSVB) actionPacket2).MC_METHOD4M(0.0);
        ModuleFactory.minZ =
            (ModuleFactory.minY = ((MC_CLASSVB) actionPacket2).MC_METHOD5M(0.0))
                + this.mcAA.MC_FIELDAA.MC_METHOD2C();
        ModuleFactory.maxX = ((MC_CLASSVB) actionPacket2).MC_METHOD6M(0.0);
      } else {
        if (actionPacket2 instanceof MC_CLASSwA) {
          MC_CLASSwA actionPacket = (MC_CLASSwA) actionPacket2;
          if (actionPacket.MC_METHODLB() == MC_CLASSxA.MC_FIELD7A) {
            ModuleFactory.active = true;
            return;
          }

          if (actionPacket.MC_METHODLB() == MC_CLASSxA.MC_FIELD8A) {
            ModuleFactory.active = false;
            return;
          }
        } else if (actionPacket2 instanceof MC_CLASS4C) {
          if (((MC_CLASS4C) actionPacket2).MC_METHODQO() == 0) {
            ModuleFactory.enabled = true;
            return;
          }
        } else if (actionPacket2 instanceof MC_CLASSIB) {
          ModuleFactory.enabled = false;
        }
      }
    }
  }

  @Override
  public void setObject(Object object) {
    if (object instanceof MC_CLASS0D) {
      ModuleFactory.enabled = false;
    }

    if (object instanceof MC_CLASS6A) {
      long address2 = ((MC_CLASS6A) object).MC_METHODmP();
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

  private final MC_CLASS4A createMc4A(float floatValue, float floatValue2) {
    return this.computeMc4A(floatValue, floatValue2);
  }

  private final MC_CLASS4A computeMc4A(float floatValue, float floatValue2) {
    floatValue *= (float) (Math.PI / 180.0);
    float floatValue3;
    float floatValue4 =
        MC_CLASSgB.MC_METHODLC(floatValue3 = -floatValue2 * (float) (Math.PI / 180.0));
    floatValue2 = MC_CLASSgB.MC_METHODKC(floatValue3);
    float floatValue5 = MC_CLASSgB.MC_METHODLC(floatValue);
    floatValue = MC_CLASSgB.MC_METHODKC(floatValue);
    return new MC_CLASS4A(floatValue2 * floatValue5, -floatValue, floatValue4 * floatValue5);
  }

  private MC_CLASSfA createMcfA(
      float floatValue, float floatValue2, double doubleValue, MC_CLASS4A vec3d) {
    MC_CLASS4A mc4A = this.createMc4A(floatValue, floatValue2);
    MC_CLASS4A vec3d2 =
        vec3d.MC_METHOD1D(
            mc4A.MC_FIELDDC * doubleValue,
            mc4A.MC_FIELDEC * doubleValue,
            mc4A.MC_FIELDFC * doubleValue);
    return this.mcAA.MC_FIELDjA.MC_METHODFD(vec3d, vec3d2, MC_CLASS1B.MC_FIELDfC, false, true);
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
    MC_CLASSHA renderViewEntity = this.mcAA.MC_METHODvC();
    MC_CLASSfA rayTraceResult = null;
    if (flag) {
      this.fastHashMap.execute();

      for (MC_CLASSHA entity : this.mcAA.MC_FIELDjA.MC_FIELDnC) {
        if (renderViewEntity.MC_METHODrG(entity) < doubleValue4 * 2.5) {
          this.fastHashMap.createObject(entity, entity.MC_METHOD2D());
          entity.MC_METHODWD(entity.MC_FIELDoC, entity.MC_FIELDpC, entity.MC_FIELDqC);
        }
      }
    }

    if (renderViewEntity != null && this.mcAA.MC_FIELDjA != null) {
      double product = doubleValue4 * 1.75;
      MC_CLASS4A vec3d = new MC_CLASS4A(doubleValue, doubleValue2, doubleValue3);
      rayTraceResult = this.createMcfA(floatValue2, floatValue, product, vec3d);
      double doubleValue5 = product;
      if (rayTraceResult != null) {
        doubleValue5 = rayTraceResult.MC_FIELD0B.MC_METHODPD(vec3d);
      }

      MC_CLASS4A mc4A = this.createMc4A(floatValue2, floatValue);
      MC_CLASS4A vec3d2 =
          vec3d.MC_METHOD1D(
              mc4A.MC_FIELDDC * product, mc4A.MC_FIELDEC * product, mc4A.MC_FIELDFC * product);
      MC_CLASS4A hitVec = null;
      List entitiesInAABBexcluding =
          this.mcAA.MC_FIELDjA.MC_METHOD3D(
              renderViewEntity,
              renderViewEntity
                  .MC_METHOD2D()
                  .MC_METHODAC(
                      mc4A.MC_FIELDDC * product,
                      mc4A.MC_FIELDEC * product,
                      mc4A.MC_FIELDFC * product)
                  .MC_METHOD_B(1.0, 1.0, 1.0),
              MC_CLASSTC.MC_FIELD$C.and(ESPPredicateAdapter.eSPPredicateAdapter));
      double doubleValue6 = doubleValue5;
      MC_CLASSHA entity2 = null;

      for (int entitiesInAABBexcludingIndex = 0;
          entitiesInAABBexcludingIndex < entitiesInAABBexcluding.size();
          entitiesInAABBexcludingIndex++) {
        MC_CLASSHA entity3;
        MC_CLASSXB axisAlignedBB;
        MC_CLASSfA intercept =
            (axisAlignedBB =
                    (entity3 =
                            (MC_CLASSHA) entitiesInAABBexcluding.get(entitiesInAABBexcludingIndex))
                        .MC_METHOD2D()
                        .MC_METHOD5D(entity3.MC_METHOD4D()))
                .MC_METHOD6D(vec3d, vec3d2);
        if (axisAlignedBB.MC_METHOD7D(vec3d)) {
          if (doubleValue6 >= 0.0) {
            entity2 = entity3;
            hitVec = intercept == null ? vec3d : intercept.MC_FIELD0B;
            doubleValue6 = 0.0;
          }
        } else {
          double doubleValue7;
          if (intercept != null
              && ((doubleValue7 = vec3d.MC_METHODPD(intercept.MC_FIELD0B)) < doubleValue6
                  || doubleValue6 == 0.0)) {
            if (entity3.MC_METHOD8D() == renderViewEntity.MC_METHOD8D()) {
              if (doubleValue6 == 0.0) {
                entity2 = entity3;
                hitVec = intercept.MC_FIELD0B;
              }
            } else {
              entity2 = entity3;
              hitVec = intercept.MC_FIELD0B;
              doubleValue6 = doubleValue7;
            }
          }
        }
      }

      if (entity2 != null && vec3d.MC_METHODPD(hitVec) > doubleValue4) {
        entity2 = null;
        this.mcAA.MC_FIELDhA =
            new MC_CLASSfA(MC_CLASSoB.MC_FIELD9B, hitVec, null, new MC_CLASSgA(hitVec));
      }

      if (entity2 != null && (doubleValue6 < doubleValue5 || rayTraceResult == null)) {
        rayTraceResult = new MC_CLASSfA(entity2, hitVec);
      }
    }

    if (flag) {
      Iterator iterator = this.fastHashMap.iterator();

      while (iterator.hasNext()) {
        CollectionPredicate item;
        ((MC_CLASSHA) (item = (CollectionPredicate) iterator.next()).object)
            .MC_METHODPA((MC_CLASSXB) item.object2);
      }
    }

    return rayTraceResult;
  }

  @Override
  public void setFastArrayList(FastArrayList fastArrayList) {
    if (this.mcAA.MC_FIELDAA != null && this.mcAA.MC_FIELDjA != null) {
      if (this.mcAA.MC_FIELDAA.MC_FIELD6B >= 3) {
        if (matchesFloat(this.width)) {
          this.width = this.mcAA.MC_FIELDAA.MC_FIELDVA;
          this.height = this.mcAA.MC_FIELDAA.MC_FIELD5A;
          this.yaw = this.mcAA.MC_FIELDAA.MC_FIELDHE;
          this.pitch = this.mcAA.MC_FIELDAA.MC_FIELDLC;
        } else {
          float difference = this.mcAA.MC_FIELDAA.MC_FIELDVA - this.width;
          float difference2 = this.mcAA.MC_FIELDAA.MC_FIELD5A - this.height;
          float rotationYaw = this.mcAA.MC_FIELDAA.MC_FIELDVA;
          float rotationPitch = this.mcAA.MC_FIELDAA.MC_FIELD5A;
          float prevRotationYaw = this.mcAA.MC_FIELDAA.MC_FIELDHE;
          float prevRotationPitch = this.mcAA.MC_FIELDAA.MC_FIELDLC;
          this.mcAA.MC_FIELDAA.MC_FIELDVA = this.width;
          this.mcAA.MC_FIELDAA.MC_FIELD5A = this.height;
          this.mcAA.MC_FIELDAA.MC_FIELDHE = this.yaw;
          this.mcAA.MC_FIELDAA.MC_FIELDLC = this.pitch;
          if (!this.matchesFastArrayList(fastArrayList, difference, difference2)) {
            this.mcAA.MC_FIELDAA.MC_FIELDVA = rotationYaw;
            this.mcAA.MC_FIELDAA.MC_FIELD5A = rotationPitch;
            this.mcAA.MC_FIELDAA.MC_FIELDHE = prevRotationYaw;
            this.mcAA.MC_FIELDAA.MC_FIELDLC = prevRotationPitch;
          }

          this.width = this.mcAA.MC_FIELDAA.MC_FIELDVA;
          this.height = this.mcAA.MC_FIELDAA.MC_FIELD5A;
          this.yaw = this.mcAA.MC_FIELDAA.MC_FIELDHE;
          this.pitch = this.mcAA.MC_FIELDAA.MC_FIELDLC;
        }
      }
    }
  }

  @Override
  public int getInt() {
    return this.mcAA.MC_METHODpI() == null ? -1 : super.delay;
  }

  @Override
  public void refresh() {
    if (this.mcAA.MC_FIELDAA != null) {
      this.width = this.mcAA.MC_FIELDAA.MC_FIELDVA;
      this.height = this.mcAA.MC_FIELDAA.MC_FIELD5A;
      this.yaw = this.mcAA.MC_FIELDAA.MC_FIELDHE;
      this.pitch = this.mcAA.MC_FIELDAA.MC_FIELDLC;
    }
  }

  @Override
  public void update() {
    if (this.mcFE != this.mcAA.MC_METHODpI()) {
      this.clearState();
      this.mcFE = this.mcAA.MC_METHODpI();
    }

    if (this.mcAA.MC_FIELDAA != null) {
      this.width = this.mcAA.MC_FIELDAA.MC_FIELDVA;
      this.height = this.mcAA.MC_FIELDAA.MC_FIELD5A;
      this.yaw = this.mcAA.MC_FIELDAA.MC_FIELDHE;
      this.pitch = this.mcAA.MC_FIELDAA.MC_FIELDLC;
      if (this.mcAA.MC_FIELDjA != null) {
        if (this.mchE != this.mcAA.MC_FIELDjA.MC_METHODtL()) {
          this.mchE = this.mcAA.MC_FIELDjA.MC_METHODtL();
          this.map =
              (Map)
                  super.moduleManager.movementStateAdapter.memberAccessorBase31.readObject(
                      this.mcAA.MC_FIELDjA.MC_METHODtL());
        }

        if (this.fastHashMap2.getInt() > 0) {
          ChatLineFilter chatLineFilter = this.fastHashMap2.getChatLineFilter();

          while (chatLineFilter.isActive()) {
            CollectionPredicate collectionPredicat;
            if (((ChatScreen1_12)
                        (collectionPredicat = chatLineFilter.getCollectionPredicat()).object2)
                    .getProtectedString()
                == null) {
              this.map.put(
                  (String) collectionPredicat.object,
                  (MC_CLASS8E) ((ChatScreen1_12) collectionPredicat.object2).getMcIE());
              chatLineFilter.execute();
            } else if ((MC_CLASS8E) this.map.get(collectionPredicat.object)
                != collectionPredicat.object2) {
              this.map.put(
                  (String) collectionPredicat.object, (MC_CLASS8E) collectionPredicat.object2);
            }
          }
        }
      }
    }
  }

  private boolean matchesFastArrayList(
      FastArrayList fastArrayList, float floatValue, float floatValue2) {
    int count2 = 0;

    for (int index2 = fastArrayList.getIndex(); count2 < index2; count2++) {
      ClientModule clientModule;
      if ((clientModule = (ClientModule) fastArrayList.getObject(count2)).initialized) {
        try {
          if (clientModule.matchesFloat(floatValue, floatValue2)) {
            return true;
          }
        } catch (Throwable exception) {
          super.moduleManager.doomsDay.eventDispatchGuard.applyModuleFactory(
              clientModule, exception);
        }
      }
    }

    return false;
  }

  @Override
  public void execute() {
    ChatLineFilter chatLineFilter = this.fastHashMap2.getChatLineFilter();

    while (chatLineFilter.isActive()) {
      CollectionPredicate collectionPredicat = chatLineFilter.getCollectionPredicat();
      this.map.put(
          (String) collectionPredicat.object,
          (MC_CLASS8E) ((ChatScreen1_12) collectionPredicat.object2).getMcIE());
    }

    this.fastHashMap2.execute();
  }

  @Override
  public void applyObject(Object entityPlayer, ProtectedString text) {
    if (entityPlayer instanceof MC_CLASSKA) {
      MC_CLASSKA entityPlayer2;
      String scoreboardName = (entityPlayer2 = (MC_CLASSKA) entityPlayer).MC_METHODrN();
      ChatScreen1_12 chatScreen1_12;
      if ((chatScreen1_12 = (ChatScreen1_12) this.fastHashMap2.getObject(scoreboardName)) == null) {
        chatScreen1_12 = new ChatScreen1_12(text, entityPlayer2, super.moduleManager);
        this.fastHashMap2.createObject(scoreboardName, chatScreen1_12);
        return;
      }

      chatScreen1_12.setProtectedString(text);
    }
  }
}
