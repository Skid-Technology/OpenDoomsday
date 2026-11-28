package com.doomsdayclient.mc.chat;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.esp.ESPPredicateHandler;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS5E;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASS8B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSDH;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSKC;
import net.minecraft.obf.MC_CLASSKG;
import net.minecraft.obf.MC_CLASSLC;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSMC;
import net.minecraft.obf.MC_CLASSNC;
import net.minecraft.obf.MC_CLASSOC;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSPC;
import net.minecraft.obf.MC_CLASSQC;
import net.minecraft.obf.MC_CLASSRC;
import net.minecraft.obf.MC_CLASSSC;
import net.minecraft.obf.MC_CLASSSD;
import net.minecraft.obf.MC_CLASSTC;
import net.minecraft.obf.MC_CLASSVC;
import net.minecraft.obf.MC_CLASSVD;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASSZB;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASScC;
import net.minecraft.obf.MC_CLASSeF;
import net.minecraft.obf.MC_CLASSfF;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASSyA;
import net.minecraft.obf.MC_CLASSzA;

public abstract class ModernChatScreenAdapter extends ChatScreenAdapter {
  private MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public int ticks;
  public int color;
  public long timestamp;
  public int width;
  public long startTime;
  public ChatInputBridge chatInputBridge;
  public FastHashMap fastHashMap = new FastHashMap();
  public float height = Float.NaN;
  public float yaw = Float.NaN;
  public float pitch = Float.NaN;
  public float scale = Float.NaN;
  private MC_CLASS5E mc5E;

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSVC;
  }

  @Override
  public boolean supportsObject(Object value) {
    if (value instanceof MC_CLASSKC) {
      return true;
    } else if (value instanceof MC_CLASSLC) {
      return true;
    } else if (value instanceof MC_CLASSMC) {
      return true;
    } else if (value instanceof MC_CLASSNC) {
      return true;
    } else if (value instanceof MC_CLASSOC) {
      return true;
    } else if (value instanceof MC_CLASSPC) {
      return true;
    } else {
      return (value instanceof MC_CLASSTC);
    }
  }

  @Override
  public boolean containsObject(Object value) {
    if (value instanceof MC_CLASSKG) {
      return false;
    } else if (value instanceof MC_CLASSQC) {
      return true;
    } else if (value instanceof MC_CLASSRC) {
      return true;
    } else {
      return (value instanceof MC_CLASSSC);
    }
  }

  @Override
  public boolean checkObject(Object playerEntity) {
    if (playerEntity instanceof MC_CLASSGA) {
      MC_CLASSGA mcClassga = (MC_CLASSGA) playerEntity;
      return super.moduleManager.friendManager.matchesString(mcClassga.MC_METHODUF().MC_METHODzD());
    } else {
      return false;
    }
  }

  @Override
  public int findInt(Object entity) {
    if (entity instanceof MC_CLASSPA) {
      MC_CLASSSD team;
      return (team = ((MC_CLASSPA) entity).MC_METHODxG()) != null
              && team.MC_METHODyG().MC_METHODDF() != null
          ? team.MC_METHODyG().MC_METHODDF()
          : 16777215;
    } else {
      return 16777215;
    }
  }

  @Override
  public void applyObject(Object value, Object actionPacket2) {
    if (this.mcAA.MC_FIELDFA != null && value == this.mcAA.MC_FIELDFA.MC_FIELDqA.MC_METHOD9A()) {
      if (actionPacket2 instanceof MC_CLASStA) {
        ModuleFactory.motionZ = ModuleFactory.maxY;
        ModuleFactory.speed = ModuleFactory.maxZ;
        ModuleFactory.range = ModuleFactory.motionX;
        ModuleFactory.distance = ModuleFactory.motionY;
        ModuleFactory.maxY = ModuleFactory.minX;
        ModuleFactory.maxZ = ModuleFactory.minY;
        ModuleFactory.motionX = ModuleFactory.minZ;
        ModuleFactory.motionY = ModuleFactory.maxX;
      }

      if (actionPacket2 instanceof MC_CLASSZB) {
        ModuleFactory.x = ModuleFactory.z;
        ModuleFactory.y = ModuleFactory.width;
        ModuleFactory.width = ((MC_CLASSZB) actionPacket2).MC_METHOD9P(0.0F);
        ModuleFactory.z = ((MC_CLASSZB) actionPacket2).MC_METHOD8P(0.0F);
        ModuleFactory.minX = ((MC_CLASSZB) actionPacket2).MC_METHOD5P(0.0);
        ModuleFactory.minZ =
            (ModuleFactory.minY = ((MC_CLASSZB) actionPacket2).MC_METHOD6P(0.0))
                + this.mcAA.MC_FIELDFA.MC_METHOD_C();
        ModuleFactory.maxX = ((MC_CLASSZB) actionPacket2).MC_METHOD7P(0.0);
      } else if (actionPacket2 instanceof MC_CLASSjB) {
        ModuleFactory.x = ModuleFactory.z;
        ModuleFactory.y = ModuleFactory.width;
        ModuleFactory.width = ((MC_CLASSjB) actionPacket2).MC_METHOD$P(0.0F);
        ModuleFactory.z = ((MC_CLASSjB) actionPacket2).MC_METHOD0P(0.0F);
      } else if (actionPacket2 instanceof MC_CLASSYB) {
        ModuleFactory.minX = ((MC_CLASSYB) actionPacket2).MC_METHOD2P(0.0);
        ModuleFactory.minZ =
            (ModuleFactory.minY = ((MC_CLASSYB) actionPacket2).MC_METHOD3P(0.0))
                + this.mcAA.MC_FIELDFA.MC_METHOD_C();
        ModuleFactory.maxX = ((MC_CLASSYB) actionPacket2).MC_METHOD4P(0.0);
      } else if (actionPacket2 instanceof MC_CLASSyA) {
        MC_CLASSyA actionPacket = (MC_CLASSyA) actionPacket2;
        if (actionPacket.MC_METHODgB() == MC_CLASSzA.MC_FIELDIB) {
          ModuleFactory.active = true;
        } else if (actionPacket.MC_METHODgB() == MC_CLASSzA.MC_FIELDJB) {
          ModuleFactory.active = false;
        }
      } else if (actionPacket2 instanceof MC_CLASSVD) {
        if (((MC_CLASSVD) actionPacket2).MC_METHOD7R() == 0) {
          ModuleFactory.enabled = true;
        }
      } else if (actionPacket2 instanceof MC_CLASSJB) {
        ModuleFactory.enabled = false;
      }

      if (super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject5(actionPacket2)) {
        int width2 =
            super.moduleManager.minecraftBridge.minecraftGameBridge.lookupInt(actionPacket2);
        this.width = width2;
        this.startTime = DoomsDay.getLong();
      }

      if (super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject3(actionPacket2)) {
        ModuleFactory.visible =
            super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject(actionPacket2);
      }

      byte ticks2 = 0;
      if (ModuleFactory.visible) {
        ticks2 = 2;
      }

      if (ModuleFactory.active) {
        ticks2 |= 8;
      }

      if (ticks2 != this.ticks) {
        long address2 = DoomsDay.getLong();
        this.ticks = ticks2;
        if (address2 - this.timestamp > this.color) {
          if (this.chatInputBridge != null && address2 - this.chatInputBridge.address > 1000L) {
            this.chatInputBridge = null;
          }

          ChatInputBridge pendingUpdate = null;
          if (this.chatInputBridge != null) {
            if (MathHelper.getLong(address2 - this.chatInputBridge.address) < 5L) {
              pendingUpdate = this.chatInputBridge;
              this.color = 100;
            } else {
              this.color = 500;
            }
          } else {
            pendingUpdate = new ChatInputBridge();
            this.chatInputBridge = pendingUpdate;
            this.color = 100;
          }

          if (pendingUpdate != null) {
            pendingUpdate.address = address2;
            pendingUpdate.index = 0;
            pendingUpdate.count = ticks2;
          }
        }

        this.timestamp = address2;
      }
    }
  }

  @Override
  public int getInt() {
    return this.mcAA.MC_METHODnK() == null ? -1 : super.delay;
  }

  @Override
  public void setObject(Object object) {
    if (object instanceof MC_CLASSDH) {
      ModuleFactory.enabled = false;
    }

    MC_CLASSeF sEntityMetadataPacket;
    if (object instanceof MC_CLASSeF
        && this.mcAA.MC_FIELDFA != null
        && (sEntityMetadataPacket = (MC_CLASSeF) object).MC_METHOD9M()
            == this.mcAA.MC_FIELDFA.MC_METHODhA()) {
      long longValue = DoomsDay.getLong();

      for (int dataManagerEntryIndex = 0;
          dataManagerEntryIndex < sEntityMetadataPacket.MC_METHOD0M().size();
          dataManagerEntryIndex++) {
        Object value;
        if ((value =
                ((MC_CLASSfF) sEntityMetadataPacket.MC_METHOD0M().get(dataManagerEntryIndex))
                    .MC_METHODAN())
            instanceof Number) {
          int intValue = ((Number) value).intValue();
          if (this.chatInputBridge != null && this.chatInputBridge.count == (intValue & 10)) {
            int delay2 = (int) (longValue - this.chatInputBridge.address);
            this.buildInt();

            for (int ints2Index = super.ints2.length - 1; ints2Index > 0; ints2Index += -1) {
              super.ints2[ints2Index] = super.ints2[ints2Index - 1];
            }

            super.ints2[0] = delay2;
            super.delay = delay2;
            super.capacity++;
            this.chatInputBridge = null;
          }
        }
      }
    }

    if (super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject6(object)
        && this.mcAA.MC_FIELDFA != null) {
      int intValue2 = super.moduleManager.minecraftBridge.minecraftGameBridge.getInt3(object);
      int intValue3 = super.moduleManager.minecraftBridge.minecraftGameBridge.getInt12(object);
      if (intValue2 == this.width
          && this.width != -1
          && (intValue3 == this.mcAA.MC_FIELDFA.MC_METHODhA() || intValue3 == -1)) {
        this.width = -1;
        int delay3 = (int) (DoomsDay.getLong() - this.startTime);

        for (int intIndex = super.ints.length - 1; intIndex > 0; intIndex += -1) {
          super.ints[intIndex] = super.ints[intIndex - 1];
        }

        super.ints[0] = delay3;
        super.delay = delay3;
        super.offset++;
      }
    }

    if (object instanceof MC_CLASS7A) {
      long address2 = ((MC_CLASS7A) object).MC_METHOD_S();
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

  public final MC_CLASSMA createMcMA(float floatValue, float floatValue2) {
    return this.computeMcMA(floatValue, floatValue2);
  }

  public final MC_CLASSMA computeMcMA(float floatValue, float floatValue2) {
    floatValue *= (float) (Math.PI / 180.0);
    float floatValue3;
    float floatValue4 =
        MC_CLASSkB.MC_METHODTC(floatValue3 = -floatValue2 * (float) (Math.PI / 180.0));
    floatValue2 = MC_CLASSkB.MC_METHODSC(floatValue3);
    float floatValue5 = MC_CLASSkB.MC_METHODTC(floatValue);
    floatValue = MC_CLASSkB.MC_METHODSC(floatValue);
    return new MC_CLASSMA(
        (double) (floatValue2 * floatValue5),
        (double) (-floatValue),
        (double) (floatValue4 * floatValue5));
  }

  public MC_CLASShA createMchA(
      float floatValue, float floatValue2, double doubleValue, MC_CLASSMA vector3d) {
    MC_CLASSMA mcMA = this.createMcMA(floatValue, floatValue2);
    MC_CLASSMA vector3d2 =
        vector3d.MC_METHODPE(
            mcMA.MC_FIELDSA * doubleValue,
            mcMA.MC_FIELDTA * doubleValue,
            mcMA.MC_FIELDUA * doubleValue);
    return this.mcAA.MC_FIELDjA.MC_METHODKD(
        new MC_CLASS6B(
            vector3d,
            vector3d2,
            MC_CLASS7B.MC_FIELDfC,
            MC_CLASS8B.MC_FIELDgC,
            this.mcAA.MC_FIELDFA));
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
    MC_CLASSPA renderViewEntity = this.mcAA.MC_METHOD9C();
    MC_CLASShA mchA = null;
    if (flag) {
      this.fastHashMap.execute();

      for (MC_CLASSPA entity : this.mcAA.MC_FIELDjA.MC_METHODlD()) {
        if (renderViewEntity.MC_METHODjI(entity) < doubleValue4 * 2.5) {
          this.fastHashMap.createObject(entity, entity.MC_METHODQE());
          MC_CLASSMA positionVec = entity.MC_METHODmD();
          entity.MC_METHODqD(
              positionVec.MC_FIELDSA, positionVec.MC_FIELDTA, positionVec.MC_FIELDUA);
        }
      }
    }

    if (renderViewEntity != null && this.mcAA.MC_FIELDjA != null) {
      double product = doubleValue4 * 1.75;
      MC_CLASSMA vector3d = new MC_CLASSMA(doubleValue, doubleValue2, doubleValue3);
      mchA = this.createMchA(floatValue2, floatValue, product, vector3d);
      double product2 = product * product;
      if (mchA != null) {
        product2 = mchA.MC_METHOD6C().MC_METHODNE(vector3d);
      }

      MC_CLASSMA mcMA = this.createMcMA(floatValue2, floatValue);
      MC_CLASSMA vector3d2 =
          vector3d.MC_METHODPE(
              mcMA.MC_FIELDSA * product, mcMA.MC_FIELDTA * product, mcMA.MC_FIELDUA * product);
      MC_CLASSaB axisAlignedBB =
          renderViewEntity
              .MC_METHODQE()
              .MC_METHODSE(mcMA.MC_METHODRE(product))
              .MC_METHOD$B(1.0, 1.0, 1.0);
      MC_CLASSiA entityRayTraceResult;
      if ((entityRayTraceResult =
              MC_CLASScC.MC_METHODTE(
                  renderViewEntity,
                  vector3d,
                  vector3d2,
                  axisAlignedBB,
                  ESPPredicateHandler.eSPPredicateHandler,
                  product2))
          != null) {
        MC_CLASSMA hitVec = entityRayTraceResult.MC_METHODUE();
        double doubleValue5;
        if ((doubleValue5 = vector3d.MC_METHODNE(hitVec)) > doubleValue4 * doubleValue4) {
          mchA =
              MC_CLASSjA.MC_METHOD8J(
                  hitVec,
                  MC_CLASSDB.MC_METHOD7J(mcMA.MC_FIELDSA, mcMA.MC_FIELDTA, mcMA.MC_FIELDUA),
                  new MC_CLASSkA(hitVec));
        } else if (doubleValue5 < product2 || mchA == null) {
          mchA = entityRayTraceResult;
        }
      }
    }

    if (flag) {
      Iterator iterator = this.fastHashMap.iterator();

      while (iterator.hasNext()) {
        CollectionPredicate item;
        ((MC_CLASSPA) (item = (CollectionPredicate) iterator.next()).object)
            .MC_METHODpD((MC_CLASSaB) item.object2);
      }
    }

    return mchA;
  }

  @Override
  public void setFastArrayList(FastArrayList fastArrayList) {
    if (this.mcAA.MC_FIELDFA != null && this.mcAA.MC_FIELDjA != null) {
      if (this.mcAA.MC_FIELDFA.MC_FIELDAC >= 3) {
        if (matchesFloat(this.height)) {
          this.height = this.mcAA.MC_FIELDFA.MC_FIELDXA;
          this.yaw = this.mcAA.MC_FIELDFA.MC_FIELDyA;
          this.pitch = this.mcAA.MC_FIELDFA.MC_FIELDhE;
          this.scale = this.mcAA.MC_FIELDFA.MC_FIELDiE;
        } else {
          float difference = this.mcAA.MC_FIELDFA.MC_FIELDXA - this.height;
          float difference2 = this.mcAA.MC_FIELDFA.MC_FIELDyA - this.yaw;
          float rotationYaw = this.mcAA.MC_FIELDFA.MC_FIELDXA;
          float rotationPitch = this.mcAA.MC_FIELDFA.MC_FIELDyA;
          float prevRotationYaw = this.mcAA.MC_FIELDFA.MC_FIELDhE;
          float prevRotationPitch = this.mcAA.MC_FIELDFA.MC_FIELDiE;
          this.mcAA.MC_FIELDFA.MC_FIELDXA = this.height;
          this.mcAA.MC_FIELDFA.MC_FIELDyA = this.yaw;
          this.mcAA.MC_FIELDFA.MC_FIELDhE = this.pitch;
          this.mcAA.MC_FIELDFA.MC_FIELDiE = this.scale;
          if (!this.matchesFastArrayList(fastArrayList, difference, difference2)) {
            this.mcAA.MC_FIELDFA.MC_FIELDXA = rotationYaw;
            this.mcAA.MC_FIELDFA.MC_FIELDyA = rotationPitch;
            this.mcAA.MC_FIELDFA.MC_FIELDhE = prevRotationYaw;
            this.mcAA.MC_FIELDFA.MC_FIELDiE = prevRotationPitch;
          }

          this.height = this.mcAA.MC_FIELDFA.MC_FIELDXA;
          this.yaw = this.mcAA.MC_FIELDFA.MC_FIELDyA;
          this.pitch = this.mcAA.MC_FIELDFA.MC_FIELDhE;
          this.scale = this.mcAA.MC_FIELDFA.MC_FIELDiE;
        }
      }
    }
  }

  @Override
  public void refresh() {
    if (this.mcAA.MC_FIELDFA != null) {
      this.height = this.mcAA.MC_FIELDFA.MC_FIELDXA;
      this.yaw = this.mcAA.MC_FIELDFA.MC_FIELDyA;
      this.pitch = this.mcAA.MC_FIELDFA.MC_FIELDhE;
      this.scale = this.mcAA.MC_FIELDFA.MC_FIELDiE;
    }
  }

  @Override
  public void update() {
    if (this.mc5E != this.mcAA.MC_METHODnK()) {
      this.clearState();
      this.mc5E = this.mcAA.MC_METHODnK();
    }

    if (this.mcAA.MC_FIELDFA != null) {
      this.height = this.mcAA.MC_FIELDFA.MC_FIELDXA;
      this.yaw = this.mcAA.MC_FIELDFA.MC_FIELDyA;
      this.pitch = this.mcAA.MC_FIELDFA.MC_FIELDhE;
      this.scale = this.mcAA.MC_FIELDFA.MC_FIELDiE;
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
}
