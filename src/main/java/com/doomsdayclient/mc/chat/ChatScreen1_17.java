package com.doomsdayclient.mc.chat;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.command.chat.ChatScreen1_21;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.render.esp.ESPPredicateProvider;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.math.MathHelper;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASS.E;
import net.minecraft.obf.MC_CLASS0C;
import net.minecraft.obf.MC_CLASS0E;
import net.minecraft.obf.MC_CLASS2B;
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASS6D;
import net.minecraft.obf.MC_CLASS7D;
import net.minecraft.obf.MC_CLASS8C;
import net.minecraft.obf.MC_CLASS8E;
import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAD;
import net.minecraft.obf.MC_CLASSAE;
import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSBF;
import net.minecraft.obf.MC_CLASSCD;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSDD;
import net.minecraft.obf.MC_CLASSED;
import net.minecraft.obf.MC_CLASSGE;
import net.minecraft.obf.MC_CLASSIE;
import net.minecraft.obf.MC_CLASSLE;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSME;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSUD;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASS_E;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSaE;
import net.minecraft.obf.MC_CLASSbE;
import net.minecraft.obf.MC_CLASSjE;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkE;
import net.minecraft.obf.MC_CLASSlC;
import net.minecraft.obf.MC_CLASSmB;
import net.minecraft.obf.MC_CLASSmE;
import net.minecraft.obf.MC_CLASSqG;
import net.minecraft.obf.MC_CLASSrG;
import net.minecraft.obf.MC_CLASSsB;
import net.minecraft.obf.MC_CLASSsG;
import net.minecraft.obf.MC_CLASStG;
import net.minecraft.obf.MC_CLASSyA;

public class ChatScreen1_17 extends ChatScreenAdapter {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public FastArrayList fastArrayList = new FastArrayList();
  public int ticks;
  public long timestamp;
  public ChatInputBridge chatInputBridge;
  public int color;
  public int width;
  public long startTime;
  public FastHashMap fastHashMap = new FastHashMap();
  public MC_CLASSmB mcmB = new MC_CLASSmB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
  public boolean enabled;
  private float height;
  private float yaw;
  private float pitch;
  private float scale;
  public Map map;
  public MC_CLASS2B mc2B;
  private MC_CLASSYB mcYB;
  public FastHashMap fastHashMap2 = new FastHashMap();

  @Override
  public boolean matchesObject(Object value) {
    return value instanceof MC_CLASSED;
  }

  @Override
  public boolean supportsObject(Object value) {
    if (value instanceof MC_CLASS8E) {
      return true;
    } else if (value instanceof MC_CLASSqG) {
      return true;
    } else if (value instanceof MC_CLASS0E) {
      return true;
    } else if (value instanceof MC_CLASS6D) {
      return true;
    } else if (value instanceof E) {
      return true;
    } else if (value instanceof MC_CLASS_E) {
      return true;
    } else {
      return (value instanceof MC_CLASS7D);
    }
  }

  @Override
  public boolean containsObject(Object value) {
    if (value instanceof MC_CLASSDD) {
      return false;
    } else if (value instanceof MC_CLASSrG) {
      return true;
    } else if (value instanceof MC_CLASSsG) {
      return true;
    } else {
      return (value instanceof MC_CLASSBF);
    }
  }

  @Override
  public boolean checkObject(Object player) {
    if (player instanceof MC_CLASSkA) {
      MC_CLASSkA mC_CLASSkA = (MC_CLASSkA) player;
      return super.moduleManager.friendManager.matchesString(
          mC_CLASSkA.MC_METHODXB().MC_METHODYB());
    } else {
      return false;
    }
  }

  @Override
  public int findInt(Object entity) {
    return entity instanceof MC_CLASSVA ? ((MC_CLASSVA) entity).MC_METHODtF() : 16777215;
  }

  private MC_CLASSGE createMcGE(MC_CLASSQB item, MC_CLASSVA entity, MC_CLASSGE mcGE) {
    if (item.MC_METHODYB().equals(entity.MC_METHODsF().MC_METHODYB())) {
      if (item.MC_METHODpF().MC_METHODqF() != null) {
        mcGE = item.MC_METHODpF().MC_METHODqF();
      }

      return mcGE;
    } else {
      Iterator iterator = item.MC_METHODrF().iterator();

      while (iterator.hasNext()) {
        if ((item = (MC_CLASSQB) iterator.next()).MC_METHODpF().MC_METHODqF() != null) {
          mcGE = item.MC_METHODpF().MC_METHODqF();
        }

        MC_CLASSGE mcGE2;
        if ((mcGE2 = this.createMcGE(item, entity, mcGE)) != null) {
          return mcGE2;
        }
      }

      return null;
    }
  }

  @Override
  public int getInt(Object entity) {
    MC_CLASSGE mcGE;
    return (mcGE = this.createMcGE(((MC_CLASSVA) entity).MC_METHODvF(), (MC_CLASSVA) entity, null))
            != null
        ? mcGE.MC_METHODnF()
        : 16777215;
  }

  @Override
  public void applyObject(Object value, Object actionPacket2) {
    if (this.mcAA.MC_FIELDWA != null && value == this.mcAA.MC_FIELDWA.MC_FIELD4A.MC_METHODUB()) {
      if (actionPacket2 instanceof MC_CLASSyA) {
        ModuleFactory.motionZ = ModuleFactory.maxY;
        ModuleFactory.speed = ModuleFactory.maxZ;
        ModuleFactory.range = ModuleFactory.motionX;
        ModuleFactory.distance = ModuleFactory.motionY;
        ModuleFactory.maxY = ModuleFactory.minX;
        ModuleFactory.maxZ = ModuleFactory.minY;
        ModuleFactory.motionX = ModuleFactory.minZ;
        ModuleFactory.motionY = ModuleFactory.maxX;
      }

      if (actionPacket2 instanceof MC_CLASSkE) {
        ModuleFactory.x = ModuleFactory.z;
        ModuleFactory.y = ModuleFactory.width;
        ModuleFactory.width = ((MC_CLASSkE) actionPacket2).MC_METHODlH(0.0F);
        ModuleFactory.z = ((MC_CLASSkE) actionPacket2).MC_METHODkH(0.0F);
        ModuleFactory.minX = ((MC_CLASSkE) actionPacket2).MC_METHODhH(0.0);
        ModuleFactory.minZ =
            (ModuleFactory.minY = ((MC_CLASSkE) actionPacket2).MC_METHODiH(0.0))
                + this.mcAA.MC_FIELDWA.MC_METHODrB();
        ModuleFactory.maxX = ((MC_CLASSkE) actionPacket2).MC_METHODjH(0.0);
      } else if (actionPacket2 instanceof MC_CLASSmE) {
        ModuleFactory.x = ModuleFactory.z;
        ModuleFactory.y = ModuleFactory.width;
        ModuleFactory.width = ((MC_CLASSmE) actionPacket2).MC_METHODnH(0.0F);
        ModuleFactory.z = ((MC_CLASSmE) actionPacket2).MC_METHODmH(0.0F);
      } else if (actionPacket2 instanceof MC_CLASSjE) {
        ModuleFactory.minX = ((MC_CLASSjE) actionPacket2).MC_METHODeH(0.0);
        ModuleFactory.minZ =
            (ModuleFactory.minY = ((MC_CLASSjE) actionPacket2).MC_METHODfH(0.0))
                + this.mcAA.MC_FIELDWA.MC_METHODrB();
        ModuleFactory.maxX = ((MC_CLASSjE) actionPacket2).MC_METHODgH(0.0);
      } else if (actionPacket2 instanceof MC_CLASSLE) {
        MC_CLASSLE actionPacket = (MC_CLASSLE) actionPacket2;
        if (actionPacket.MC_METHODwF() == MC_CLASSME.MC_FIELD5C) {
          ModuleFactory.active = true;
        } else if (actionPacket.MC_METHODwF() == MC_CLASSME.MC_FIELD6C) {
          ModuleFactory.active = false;
        }
      } else if (actionPacket2 instanceof MC_CLASSlC) {
        if (((MC_CLASSlC) actionPacket2).MC_METHODVM() == 0) {
          ModuleFactory.enabled = true;
        }
      } else if (actionPacket2 instanceof MC_CLASSbE) {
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

      int count2;
      if (super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject17(actionPacket2)
          && (count2 =
                  super.moduleManager.minecraftBridge.minecraftGameBridge.getInt6(actionPacket2))
              != 0) {
        ChatInputBridge chatInputBridge2;
        (chatInputBridge2 = new ChatInputBridge()).address = DoomsDay.getLong();
        chatInputBridge2.count = count2;
        this.fastArrayList.matchesObject(chatInputBridge2);
      }

      byte color2 = 0;
      if (ModuleFactory.visible) {
        color2 = 2;
      }

      if (ModuleFactory.active) {
        color2 |= 8;
      }

      if (color2 != this.color) {
        long address2 = DoomsDay.getLong();
        this.color = color2;
        if (address2 - this.timestamp > this.ticks) {
          if (this.chatInputBridge != null && address2 - this.chatInputBridge.address > 1000L) {
            this.chatInputBridge = null;
          }

          ChatInputBridge pendingUpdate = null;
          if (this.chatInputBridge != null) {
            if (MathHelper.getLong(address2 - this.chatInputBridge.address) < 5L) {
              pendingUpdate = this.chatInputBridge;
              this.ticks = 100;
            } else {
              this.ticks = 500;
            }
          } else {
            pendingUpdate = new ChatInputBridge();
            this.chatInputBridge = pendingUpdate;
            this.ticks = 100;
          }

          if (pendingUpdate != null) {
            pendingUpdate.address = address2;
            pendingUpdate.index = 0;
            pendingUpdate.count = color2;
          }
        }

        this.timestamp = address2;
      }
    }
  }

  @Override
  public int getInt() {
    return this.mcAA.MC_METHODTB() == null ? -1 : super.delay;
  }

  @Override
  public void setObject(Object object) {
    if (object instanceof MC_CLASSaE) {
      ModuleFactory.enabled = false;
    }

    if (super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject18(object)) {
      long longValue = DoomsDay.getLong();

      for (int index2 = 0; index2 < this.fastArrayList.getIndex(); index2++) {
        if (((ChatInputBridge) this.fastArrayList.getObject(index2)).count
            == super.moduleManager.minecraftBridge.minecraftGameBridge.getInt7(object)) {
          ChatInputBridge chatInputBridge2 =
              (ChatInputBridge) this.fastArrayList.findObject(index2);
          int delay2 = (int) (longValue - chatInputBridge2.address);

          for (int ints3Index = super.ints3.length - 1; ints3Index > 0; ints3Index += -1) {
            super.ints3[ints3Index] = super.ints3[ints3Index - 1];
          }

          super.ints3[0] = delay2;
          super.delay = delay2;
          super.length++;
          break;
        }
      }
    }

    MC_CLASSsB clientboundSetEntityDataPacket;
    if (object instanceof MC_CLASSsB
        && this.mcAA.MC_FIELDWA != null
        && (clientboundSetEntityDataPacket = (MC_CLASSsB) object).MC_METHODWM()
            == this.mcAA.MC_FIELDWA.MC_METHODCC()) {
      long longValue2 = DoomsDay.getLong();

      for (int index3 = 0; index3 < clientboundSetEntityDataPacket.MC_METHODXM().size(); index3++) {
        Object number;
        if ((number =
                ((MC_CLASStG) clientboundSetEntityDataPacket.MC_METHODXM().get(index3))
                    .MC_METHODYM())
            instanceof Number) {
          int intValue = ((Number) number).intValue();
          if (this.chatInputBridge != null && this.chatInputBridge.count == (intValue & 10)) {
            int delay3 = (int) (longValue2 - this.chatInputBridge.address);
            this.buildInt();

            for (int ints2Index = super.ints2.length - 1; ints2Index > 0; ints2Index += -1) {
              super.ints2[ints2Index] = super.ints2[ints2Index - 1];
            }

            super.ints2[0] = delay3;
            super.delay = delay3;
            super.capacity++;
            this.chatInputBridge = null;
          }
        }
      }
    }

    if (super.moduleManager.minecraftBridge.minecraftGameBridge.matchesObject6(object)
        && this.mcAA.MC_FIELDWA != null) {
      int intValue2 = super.moduleManager.minecraftBridge.minecraftGameBridge.getInt3(object);
      int intValue3 = super.moduleManager.minecraftBridge.minecraftGameBridge.getInt12(object);
      if (intValue2 == this.width
          && this.width != -1
          && (intValue3 == this.mcAA.MC_FIELDWA.MC_METHODCC() || intValue3 == -1)) {
        this.width = -1;
        int delay4 = (int) (DoomsDay.getLong() - this.startTime);

        for (int intIndex = super.ints.length - 1; intIndex > 0; intIndex += -1) {
          super.ints[intIndex] = super.ints[intIndex - 1];
        }

        super.ints[0] = delay4;
        super.delay = delay4;
        super.offset++;
      }
    }

    if (object instanceof MC_CLASS5A) {
      long address2 = ((MC_CLASS5A) object).MC_METHODZM();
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

  private final MC_CLASSDA createMcDA(float floatValue, float floatValue2) {
    return this.computeMcDA(floatValue, floatValue2);
  }

  private final MC_CLASSDA computeMcDA(float floatValue, float floatValue2) {
    floatValue *= (float) (Math.PI / 180.0);
    float floatValue3;
    float floatValue4 =
        (float) MathHelper.getDouble14(floatValue3 = -floatValue2 * (float) (Math.PI / 180.0));
    floatValue2 = (float) MathHelper.getDouble13(floatValue3);
    float floatValue5 = (float) MathHelper.getDouble14(floatValue);
    floatValue = (float) MathHelper.getDouble13(floatValue);
    return new MC_CLASSDA(floatValue2 * floatValue5, -floatValue, floatValue4 * floatValue5);
  }

  private MC_CLASSAD createMcAD(
      float floatValue, float floatValue2, double doubleValue, MC_CLASSDA vec3) {
    MC_CLASSDA mcDA = this.createMcDA(floatValue, floatValue2);
    MC_CLASSDA vec32 =
        vec3.MC_METHODwB(
            mcDA.MC_FIELDlA * doubleValue,
            mcDA.MC_FIELDmA * doubleValue,
            mcDA.MC_FIELDnA * doubleValue);
    return this.mcAA.MC_FIELDiB.MC_METHODnB(
        new MC_CLASS8C(
            vec3, vec32, MC_CLASS9C.MC_FIELDGC, MC_CLASS0C.MC_FIELDkB, this.mcAA.MC_FIELDWA));
  }

  public Object createObject(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      double doubleValue4,
      Object value) {
    MC_CLASSVA cameraEntity = this.mcAA.MC_METHOD7B();
    this.fastHashMap.execute();
    Iterator iterator = this.mcAA.MC_FIELDiB.MC_METHODtB().iterator();

    while (iterator.hasNext()) {
      MC_CLASSVA item;
      if ((item = (MC_CLASSVA) iterator.next()) != value
          && item != cameraEntity
          && cameraEntity.MC_METHODuB(item) < doubleValue4 * 2.5) {
        this.fastHashMap.createObject(item, item.MC_METHODmB());
        item.MC_METHODAC(this.mcmB);
      }
    }

    MC_CLASSAD hitResult =
        (MC_CLASSAD)
            this.computeObject(
                doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, doubleValue4);
    iterator = this.fastHashMap.iterator();

    while (iterator.hasNext()) {
      CollectionPredicate item2;
      ((MC_CLASSVA) (item2 = (CollectionPredicate) iterator.next()).object)
          .MC_METHODAC((MC_CLASSmB) item2.object2);
    }

    return hitResult;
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
    MC_CLASSVA cameraEntity = this.mcAA.MC_METHOD7B();
    if (flag) {
      this.fastHashMap.execute();
      if (cameraEntity != null) {
        for (MC_CLASSVA entity : this.mcAA.MC_FIELDiB.MC_METHODtB()) {
          if (cameraEntity.MC_METHODuB(entity) < doubleValue4 * 2.5) {
            this.fastHashMap.createObject(entity, entity.MC_METHODmB());
            entity.MC_METHOD_B(entity.MC_METHODjB());
          }
        }
      }
    }

    MC_CLASSAD hitResult =
        (MC_CLASSAD)
            this.computeObject(
                doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, doubleValue4);
    if (flag) {
      Iterator iterator = this.fastHashMap.iterator();

      while (iterator.hasNext()) {
        CollectionPredicate item;
        ((MC_CLASSVA) (item = (CollectionPredicate) iterator.next()).object)
            .MC_METHODAC((MC_CLASSmB) item.object2);
      }
    }

    return hitResult;
  }

  private Object computeObject(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      double doubleValue4) {
    MC_CLASSAD mcAD = null;
    MC_CLASSVA cameraEntity;
    if ((cameraEntity = this.mcAA.MC_METHOD7B()) != null && this.mcAA.MC_FIELDiB != null) {
      double product = doubleValue4 * 1.75;
      MC_CLASSDA vec3 = new MC_CLASSDA(doubleValue, doubleValue2, doubleValue3);
      mcAD = this.createMcAD(floatValue2, floatValue, product, vec3);
      double product2 = product * product;
      if (mcAD != null) {
        product2 = mcAD.MC_METHODTE().MC_METHODyE(vec3);
      }

      MC_CLASSDA mcDA = this.createMcDA(floatValue2, floatValue);
      MC_CLASSDA vec32 =
          vec3.MC_METHODwB(
              mcDA.MC_FIELDlA * product, mcDA.MC_FIELDmA * product, mcDA.MC_FIELDnA * product);
      MC_CLASSmB aabb =
          cameraEntity
              .MC_METHODmB()
              .MC_METHODVF(mcDA.MC_METHODUF(product))
              .MC_METHODbE(1.0, 1.0, 1.0);
      MC_CLASSCD entityHitResult;
      if ((entityHitResult =
              MC_CLASSAE.MC_METHODWF(
                  cameraEntity,
                  vec3,
                  vec32,
                  aabb,
                  ESPPredicateProvider.eSPPredicateProvider,
                  product2))
          != null) {
        MC_CLASSDA location = entityHitResult.MC_METHODVE();
        double doubleValue5;
        if ((doubleValue5 = vec3.MC_METHODyE(location)) > doubleValue4 * doubleValue4) {
          mcAD =
              C.MC_METHODUE(
                  location,
                  MC_CLASSaA.MC_METHODXF(mcDA.MC_FIELDlA, mcDA.MC_FIELDmA, mcDA.MC_FIELDnA),
                  getMcMA(location));
        } else if (doubleValue5 < product2 || mcAD == null) {
          mcAD = entityHitResult;
        }
      }
    }

    return mcAD;
  }

  public static MC_CLASSMA createMcMA(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASSMA(
        MC_CLASSBD.MC_METHODXC(doubleValue),
        MC_CLASSBD.MC_METHODXC(doubleValue2),
        MC_CLASSBD.MC_METHODXC(doubleValue3));
  }

  public static MC_CLASSMA getMcMA(MC_CLASSUD position) {
    return createMcMA(position.MC_METHODYC(), position.MC_METHODZC(), position.MC_METHODaC());
  }

  @Override
  public void setFastArrayList(FastArrayList fastArrayList2) {
    if (this.mcAA.MC_FIELDWA != null && this.mcAA.MC_FIELDiB != null) {
      if (this.mcAA.MC_FIELDWA.MC_FIELDZC >= 3) {
        if (!this.enabled) {
          this.height = this.mcAA.MC_FIELDWA.MC_METHODfB();
          this.yaw = this.mcAA.MC_FIELDWA.MC_METHODgB();
          this.pitch = this.mcAA.MC_FIELDWA.MC_FIELDcB;
          this.scale = this.mcAA.MC_FIELDWA.MC_FIELDdB;
          this.enabled = true;
        } else {
          float difference = this.mcAA.MC_FIELDWA.MC_METHODfB() - this.height;
          float difference2 = this.mcAA.MC_FIELDWA.MC_METHODgB() - this.yaw;
          float yRot = this.mcAA.MC_FIELDWA.MC_METHODfB();
          float xRot = this.mcAA.MC_FIELDWA.MC_METHODgB();
          float yRotO = this.mcAA.MC_FIELDWA.MC_FIELDcB;
          float xRotO = this.mcAA.MC_FIELDWA.MC_FIELDdB;
          this.mcAA.MC_FIELDWA.MC_METHODpB(this.height);
          this.mcAA.MC_FIELDWA.MC_METHODqB(this.yaw);
          this.mcAA.MC_FIELDWA.MC_FIELDcB = this.pitch;
          this.mcAA.MC_FIELDWA.MC_FIELDdB = this.scale;
          if (!this.matchesFastArrayList(fastArrayList2, difference, difference2)) {
            this.mcAA.MC_FIELDWA.MC_METHODpB(yRot);
            this.mcAA.MC_FIELDWA.MC_METHODqB(xRot);
            this.mcAA.MC_FIELDWA.MC_FIELDcB = yRotO;
            this.mcAA.MC_FIELDWA.MC_FIELDdB = xRotO;
          }

          this.height = this.mcAA.MC_FIELDWA.MC_METHODfB();
          this.yaw = this.mcAA.MC_FIELDWA.MC_METHODgB();
          this.pitch = this.mcAA.MC_FIELDWA.MC_FIELDcB;
          this.scale = this.mcAA.MC_FIELDWA.MC_FIELDdB;
        }
      }
    }
  }

  @Override
  public void refresh() {
    if (this.mcAA.MC_FIELDWA != null) {
      this.height = this.mcAA.MC_FIELDWA.MC_METHODfB();
      this.yaw = this.mcAA.MC_FIELDWA.MC_METHODgB();
      this.pitch = this.mcAA.MC_FIELDWA.MC_FIELDcB;
      this.scale = this.mcAA.MC_FIELDWA.MC_FIELDdB;
      this.enabled = true;
    }
  }

  @Override
  public void update() {
    if (this.mcYB != this.mcAA.MC_METHODTB()) {
      this.clearState();
      this.mcYB = this.mcAA.MC_METHODTB();
    }

    if (this.mcAA.MC_FIELDWA != null) {
      this.height = this.mcAA.MC_FIELDWA.MC_METHODfB();
      this.yaw = this.mcAA.MC_FIELDWA.MC_METHODgB();
      this.pitch = this.mcAA.MC_FIELDWA.MC_FIELDcB;
      this.scale = this.mcAA.MC_FIELDWA.MC_FIELDdB;
      this.enabled = true;
      if (this.mcAA.MC_FIELDiB != null) {
        if (this.mc2B != this.mcAA.MC_FIELDiB.MC_METHODMJ()) {
          this.mc2B = this.mcAA.MC_FIELDiB.MC_METHODMJ();
          this.map =
              (Map)
                  super.moduleManager.clientSessionStateAdapter.memberAccessorBase47.readObject(
                      this.mcAA.MC_FIELDiB.MC_METHODMJ());
        }

        if (this.fastHashMap2.getInt() > 0) {
          ChatLineFilter chatLineFilter = this.fastHashMap2.getChatLineFilter();

          while (chatLineFilter.isActive()) {
            CollectionPredicate collectionPredicat;
            if (((ChatScreen1_21)
                        (collectionPredicat = chatLineFilter.getCollectionPredicat()).object2)
                    .getProtectedString()
                == null) {
              this.map.put(
                  (String) collectionPredicat.object,
                  (MC_CLASSIE) ((ChatScreen1_21) collectionPredicat.object2).getMcIE());
              chatLineFilter.execute();
            } else if ((MC_CLASSIE) this.map.get(collectionPredicat.object)
                != collectionPredicat.object2) {
              this.map.put(
                  (String) collectionPredicat.object, (MC_CLASSIE) collectionPredicat.object2);
            }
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
          (MC_CLASSIE) ((ChatScreen1_21) collectionPredicat.object2).getMcIE());
    }

    this.fastHashMap2.execute();
  }

  @Override
  public void applyObject(Object player, ProtectedString text) {
    if (player instanceof MC_CLASSkA) {
      MC_CLASSkA player2;
      String scoreboardName = (player2 = (MC_CLASSkA) player).MC_METHODZD();
      ChatScreen1_21 chatScreen1_21;
      if ((chatScreen1_21 = (ChatScreen1_21) this.fastHashMap2.getObject(scoreboardName)) == null) {
        chatScreen1_21 = new ChatScreen1_21(text, player2, super.moduleManager);
        this.fastHashMap2.createObject(scoreboardName, chatScreen1_21);
        return;
      }

      chatScreen1_21.setProtectedString(text);
    }
  }

  private boolean matchesFastArrayList(
      FastArrayList fastArrayList2, float floatValue, float floatValue2) {
    int count2 = 0;

    for (int index2 = fastArrayList2.getIndex(); count2 < index2; count2++) {
      ClientModule clientModule;
      if ((clientModule = (ClientModule) fastArrayList2.getObject(count2)).initialized) {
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
