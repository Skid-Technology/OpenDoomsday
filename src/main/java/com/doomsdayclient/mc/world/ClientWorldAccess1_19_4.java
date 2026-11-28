package com.doomsdayclient.mc.world;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.entity.EntityVelocityConsumer;
import com.doomsdayclient.mc.entity.EquipmentSlotResolver;
import com.doomsdayclient.mc.inventory.InventoryClickTransaction;
import com.doomsdayclient.mc.registry.RegistryAccessor;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.math.MathHelper;
import com.google.common.collect.Multimap;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS2B;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASS4B;
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASS9A;
import net.minecraft.obf.MC_CLASS9B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAC;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSBC;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSCC;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSEC;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSFC;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSGC;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSHB;
import net.minecraft.obf.MC_CLASSHC;
import net.minecraft.obf.MC_CLASSIC;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSJC;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSKC;
import net.minecraft.obf.MC_CLASSLB;
import net.minecraft.obf.MC_CLASSLC;
import net.minecraft.obf.MC_CLASSMC;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSPB;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSXA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASS_B;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSeB;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSnB;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSqB;
import net.minecraft.obf.MC_CLASSrB;
import net.minecraft.obf.MC_CLASSsB;
import net.minecraft.obf.MC_CLASStB;
import net.minecraft.obf.MC_CLASSvB;
import net.minecraft.obf.MC_CLASSwB;
import net.minecraft.obf.MC_CLASSxB;
import net.minecraft.obf.MC_CLASSzB;
import org.joml.Matrix4f;

public class ClientWorldAccess1_19_4 extends ClientWorldAccess {
  public static MC_CLASS_A[] mc_As;
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public FastHashMap fastHashMap = new FastHashMap();
  public MC_CLASSDA mcDA = new MC_CLASSDA(MC_CLASS1A.MC_FIELD2A);
  public MC_CLASSDA mcDA2 = new MC_CLASSDA(MC_CLASS1A.MC_FIELD3A);
  public byte[] bytes = new byte[128];
  public MC_CLASSCB mcCB = new MC_CLASSCB();

  static {
    (mc_As = new MC_CLASS_A[64])[0] = MC_CLASSdB.MC_FIELDPB;
    mc_As[1] = MC_CLASSdB.MC_FIELDQB;
    mc_As[2] = MC_CLASSdB.MC_FIELDRB;
    mc_As[3] = MC_CLASSdB.MC_FIELDSB;
    mc_As[4] = MC_CLASSdB.MC_FIELDTB;
    mc_As[5] = MC_CLASSdB.MC_FIELDUB;
    mc_As[6] = MC_CLASSdB.MC_FIELDVB;
    mc_As[7] = MC_CLASSdB.MC_FIELDWB;
    mc_As[8] = MC_CLASSdB.MC_FIELDXB;
    mc_As[9] = MC_CLASSdB.MC_FIELDYB;
    mc_As[10] = MC_CLASSdB.MC_FIELDZB;
    mc_As[11] = MC_CLASSdB.MC_FIELDaB;
    mc_As[12] = MC_CLASSdB.MC_FIELDbB;
    mc_As[13] = MC_CLASSdB.MC_FIELDcB;
    mc_As[14] = MC_CLASSdB.MC_FIELDdB;
    mc_As[15] = MC_CLASSdB.MC_FIELDeB;
    mc_As[16] = MC_CLASSdB.MC_FIELDfB;
    mc_As[17] = MC_CLASSdB.MC_FIELDgB;
    mc_As[18] = MC_CLASSdB.MC_FIELDhB;
    mc_As[19] = MC_CLASSdB.MC_FIELDiB;
    mc_As[20] = MC_CLASSdB.MC_FIELDjB;
    mc_As[21] = MC_CLASSdB.MC_FIELDkB;
    mc_As[22] = MC_CLASSdB.MC_FIELDlB;
    mc_As[23] = MC_CLASSdB.MC_FIELDmB;
    mc_As[24] = MC_CLASSdB.MC_FIELDnB;
    mc_As[25] = MC_CLASSdB.MC_FIELDoB;
    mc_As[26] = MC_CLASSdB.MC_FIELDpB;
    mc_As[27] = MC_CLASSdB.MC_FIELDqB;
    mc_As[28] = MC_CLASSdB.MC_FIELDrB;
    mc_As[29] = MC_CLASSdB.MC_FIELDsB;
    mc_As[30] = MC_CLASSdB.MC_FIELDtB;
    mc_As[31] = MC_CLASSdB.MC_FIELDuB;
    mc_As[32] = MC_CLASSdB.MC_FIELDvB;
    mc_As[33] = MC_CLASSdB.MC_FIELDwB;
    mc_As[34] = MC_CLASSdB.MC_FIELDxB;
    mc_As[35] = MC_CLASSdB.MC_FIELDyB;
    mc_As[36] = MC_CLASSdB.MC_FIELDzB;
    mc_As[40] = MC_CLASSdB.MC_FIELD1B;
    mc_As[41] = MC_CLASSdB.MC_FIELD2B;
  }

  @Override
  public int getInt(Object abstractTexture) {
    return ((MC_CLASSvB) abstractTexture).MC_METHODGD();
  }

  @Override
  public boolean matchesObject15(Object value) {
    return (value == MC_CLASS1A.MC_FIELDQA);
  }

  @Override
  public int getInt() {
    return this.mcAA.MC_FIELDOA.MC_METHODHD().MC_FIELD0B;
  }

  @Override
  public void execute() {
    this.mcAA.MC_METHODFA().MC_METHODxD(this.mcAA.MC_METHODFA().MC_METHODGA());
  }

  @Override
  public void setInt(int selected) {
    this.mcAA.MC_FIELDOA.MC_METHODHD().MC_FIELD0B = selected;
  }

  @Override
  public float createFloat(Object value, Object value2, Object value3) {
    return 0.0F;
  }

  @Override
  public void updateObject(Object uniform, Object matrix4f) {
    ((MC_CLASSqA) uniform).MC_METHODFB((Matrix4f) matrix4f);
  }

  @Override
  public float buildFloat() {
    return MC_CLASSSB.MC_METHOD6C(this.mcAA.MC_FIELDOA);
  }

  @Override
  public void setString(String string) {
    if (string.length() > 0) {
      if (string.charAt(0) == '/') {
        string = string.substring(1);
      }

      this.mcAA.MC_FIELDOA.MC_FIELDPA.MC_METHOD2C(string);
    }
  }

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object serverboundContainerClickPacket) {
    MC_CLASSxB serverboundContainerClickPacket2 = (MC_CLASSxB) serverboundContainerClickPacket;
    return new InventoryClickTransaction(
        serverboundContainerClickPacket2.MC_METHODKD(),
        serverboundContainerClickPacket2.MC_METHODLD(),
        serverboundContainerClickPacket2.MC_METHODMD(),
        serverboundContainerClickPacket2.MC_METHODND().ordinal(),
        this.mcAA.MC_FIELDOA);
  }

  @Override
  public boolean isActive() {
    return this.mcAA.MC_FIELDEA.MC_FIELDFA;
  }

  @Override
  public void applyInt(int intValue, Object abstractClientPlayer) {
    if (abstractClientPlayer instanceof MC_CLASSPA) {
      this.mcAA.MC_FIELDGA.MC_METHODhA(intValue, (MC_CLASSPA) abstractClientPlayer);
    } else {
      this.mcAA.MC_FIELDGA.MC_METHODiA(intValue, (MC_CLASSRA) abstractClientPlayer);
    }
  }

  @Override
  public float getFloat(Object entity) {
    return ((MC_CLASSRA) entity).MC_METHODjA();
  }

  @Override
  public void applyObject(Object entity, float floatValue) {
    ((MC_CLASSRA) entity).MC_METHODkA(floatValue);
  }

  @Override
  public boolean matchesObject13(Object entity) {
    return ((MC_CLASSRA) entity).MC_FIELDHA;
  }

  @Override
  public void updateObject(Object entity, boolean minorHorizontalCollision) {
    ((MC_CLASSRA) entity).MC_FIELDHA = minorHorizontalCollision;
  }

  @Override
  public Object getObject6(Object entity) {
    return ((MC_CLASSRA) entity).MC_METHODlA();
  }

  @Override
  public boolean matchesObject21(Object entity) {
    return ((MC_CLASSRA) entity).MC_METHODmA();
  }

  @Override
  public boolean isActive6() {
    return true;
  }

  @Override
  public boolean matchesObject(Object playerRideableJumping, Object value) {
    return ((MC_CLASSSA) playerRideableJumping).MC_METHODnA();
  }

  @Override
  public int getInt11(Object playerRideableJumping) {
    return ((MC_CLASSSA) playerRideableJumping).MC_METHODoA();
  }

  @Override
  public double getDouble() {
    return (Double) this.mcAA.MC_FIELDEA.MC_METHOD$C().MC_METHOD7A();
  }

  @Override
  public boolean isActive4() {
    return (Boolean) this.mcAA.MC_FIELDEA.MC_METHOD_C().MC_METHOD7A();
  }

  @Override
  public boolean supportsObject(Object entity, Object itemStack2) {
    MC_CLASSRA entity2 = (MC_CLASSRA) entity;
    MC_CLASSVA itemStack = (MC_CLASSVA) itemStack2;
    MC_CLASSWA boundingBox = entity2.MC_METHODpA();
    MC_CLASSWA aabb =
        new MC_CLASSWA(
                itemStack.MC_METHODqA(),
                boundingBox.MC_FIELDIA,
                itemStack.MC_METHODrA(),
                itemStack.MC_METHODqA() + 1.0,
                boundingBox.MC_FIELDJA,
                itemStack.MC_METHODrA() + 1.0)
            .MC_METHODsA(1.0E-7);
    return this.mcAA.MC_FIELDGA.MC_METHODtA(entity2, aabb);
  }

  @Override
  public boolean matchesObject11(Object clientboundSoundPacket) {
    return (((MC_CLASSXA) clientboundSoundPacket)
        .MC_METHODuA().MC_METHODwA(MC_CLASSaA.MC_FIELDKA.MC_METHODvA()));
  }

  @Override
  public void applyObject(
      Object entity,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      int intValue) {
    ((MC_CLASSRA) entity)
        .MC_METHODxA(
            doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, intValue, false);
  }

  @Override
  public int createInt(Object itemStack2, int intValue) {
    MC_CLASScA itemStack;
    try {
      MC_CLASSdA scoreboard;
      MC_CLASSeA displayObjective;
      if ((scoreboard = (itemStack = (MC_CLASScA) itemStack2).MC_METHODyA()) != null
          && (displayObjective = scoreboard.MC_METHODzA(intValue)) != null) {
        String text = itemStack.MC_METHOD1A().MC_METHOD2A();
        MC_CLASSfA orCreatePlayerScore;
        if (scoreboard.MC_METHOD3A(text, displayObjective)
            && (orCreatePlayerScore = scoreboard.MC_METHOD4A(text, displayObjective)) != null) {
          return orCreatePlayerScore.MC_METHOD5A();
        }
      }
    } catch (Exception exception) {
    }

    return -1;
  }

  @Override
  public int buildInt() {
    return (Integer) this.mcAA.MC_FIELDEA.MC_METHOD6A().MC_METHOD7A();
  }

  @Override
  public int createInt() {
    return super.moduleManager.clientSessionStateAdapter.memberAccessorBase37.readInt(
        this.mcAA.MC_METHOD8A());
  }

  @Override
  public Object lookupObject(Object entity) {
    return ((MC_CLASSRA) entity).MC_METHODWB();
  }

  @Override
  public boolean isActive2() {
    return (Boolean) this.mcAA.MC_FIELDEA.MC_METHODXB().MC_METHOD7A();
  }

  @Override
  public boolean isActive3() {
    return (Boolean) this.mcAA.MC_FIELDEA.MC_METHODZD().MC_METHOD7A();
  }

  @Override
  public float createFloat() {
    return ((Double) this.mcAA.MC_FIELDEA.MC_METHODaD().MC_METHOD7A()).floatValue();
  }

  @Override
  public float readFloat() {
    return this.mcAA.MC_FIELDxA.MC_METHODeB();
  }

  @Override
  public void dispatch() {
    MC_CLASSJA.MC_METHODHB().MC_METHODJB();
  }

  @Override
  public void onUpdate() {
    MC_CLASSJA.MC_METHODHB().MC_METHODIB();
  }

  @Override
  public void execute2() {
    MC_CLASSJA.MC_METHODHB().MC_METHODKB().MC_METHODLB().set(MC_CLASSJA.MC_METHODGB());
  }

  @Override
  public int getInt2(Object itemStack2) {
    MC_CLASSDA itemStack;
    int color = -1;
    if ((itemStack = (MC_CLASSDA) itemStack2).MC_METHODfB() instanceof MC_CLASS8A) {
      int intValue =
          (color = ((MC_CLASS8A) itemStack.MC_METHODfB()).MC_METHODgB(itemStack)) >> 16 & 0xFF;
      int intValue2 = color >> 8 & 0xFF;
      color = (color & 0xFF) << 16 | intValue2 << 8 | intValue | 0xFF000000;
    }

    return color;
  }

  @Override
  public Object createObject(
      Object clientboundBundlePacket, EquipmentSlotResolver equipmentSlotResolver) {
    if (clientboundBundlePacket instanceof MC_CLASSqB) {
      MC_CLASSqB clientboundBundlePacket2;
      Iterator iterator =
          (clientboundBundlePacket2 = (MC_CLASSqB) clientboundBundlePacket)
              .MC_METHODAD()
              .iterator();

      while (iterator.hasNext()) {
        Object item = iterator.next();
        if (equipmentSlotResolver.getObject(item) == null) {
          try {
            iterator.remove();
          } catch (Throwable exception) {
            ClientLog.applyThrowable(exception);
          }
        }
      }

      return clientboundBundlePacket2;
    } else {
      return equipmentSlotResolver.getObject(clientboundBundlePacket);
    }
  }

  @Override
  public void applyObject(Object itemStack2, int intValue) {
    MC_CLASSDA itemStack;
    if ((itemStack = (MC_CLASSDA) itemStack2).MC_METHODfB() instanceof MC_CLASS8A) {
      ((MC_CLASS8A) itemStack.MC_METHODfB()).MC_METHODhB(itemStack, -1);
    }
  }

  @Override
  public void writeObject(Object friendlyByteBuf, Object packet) {
    ((MC_CLASSlA) packet).MC_METHODiB((MC_CLASSiA) friendlyByteBuf);
  }

  @Override
  public Object computeObject(Object value, Object value2) {
    this.writeObject(value, value2);
    return value;
  }

  @Override
  public Object findObject(Object entityDataSerializer, Object friendlyByteBuf) {
    return ((MC_CLASS9A) entityDataSerializer).MC_METHODjB((MC_CLASSiA) friendlyByteBuf);
  }

  @Override
  public double getDouble(Object item) {
    if (item instanceof MC_CLASSDA) {
      item = ((MC_CLASSDA) item).MC_METHODfB();
    }

    return ((MC_CLASS0A) item).MC_METHODkB();
  }

  @Override
  public boolean checkObject(Object item) {
    if (item instanceof MC_CLASSDA) {
      item = ((MC_CLASSDA) item).MC_METHODfB();
    }

    return item instanceof MC_CLASSHB;
  }

  @Override
  public double createDouble(float floatValue, Object value, float floatValue2, float floatValue3) {
    return A.MC_METHODlB(floatValue, floatValue2, floatValue3);
  }

  public MC_CLASS_A getMc_A(String text) {
    MC_CLASS_A mc_A;
    if ((mc_A = (MC_CLASS_A) this.fastHashMap.getObject(text)) == null) {
      mc_A = (MC_CLASS_A) MC_CLASSBB.MC_FIELDyA.MC_METHODmB(new MC_CLASSbA(text));
      this.fastHashMap.createObject(text, mc_A);
    }

    return mc_A;
  }

  @Override
  public void applyObject(Object itemStack, FastHashMap fastHashMap2) {
    MC_CLASSCB tag = ((MC_CLASSDA) itemStack).MC_METHODnB();
    if (tag != null) {
      MC_CLASSDB enchantments = tag.MC_METHODoB("Enchantments", 10);
      if (enchantments != null) {
        for (int index = 0; index < enchantments.MC_METHODsB(); index++) {
          MC_CLASSCB compound = enchantments.MC_METHODpB(index);
          MC_CLASS_A mc_A = this.getMc_A(compound.MC_METHODqB("id"));
          short shortValue = compound.MC_METHODrB("lvl");
          fastHashMap2.createObject(mc_A, shortValue);
        }
      }
    }
  }

  @Override
  public double parseDouble(Object livingEntity) {
    MC_CLASSkB attributes;
    if ((attributes = ((MC_CLASS5A) livingEntity).MC_METHODtC())
        .MC_METHODuC(MC_CLASSFB.MC_FIELDzA)) {
      MC_CLASSlB attribute = attributes.MC_METHODvC(MC_CLASSFB.MC_FIELDzA);
      double baseValue = attribute.MC_METHODwC();
      attribute.MC_METHODxC(baseValue + 1.0);
      attribute.MC_METHODxC(baseValue);
      return attribute.MC_METHODyC();
    } else {
      return ((MC_CLASS5A) livingEntity).MC_METHODsC(MC_CLASSFB.MC_FIELDzA);
    }
  }

  @Override
  public double createDouble(Object livingEntity) {
    return ((MC_CLASS5A) livingEntity).MC_METHODsC(MC_CLASSFB.MC_FIELDzA);
  }

  @Override
  public Object getObject(Map entries) {
    return entries.get(MC_CLASSFB.MC_FIELDzA);
  }

  @Override
  public double findDouble(Object itemStack2) {
    MC_CLASSDA itemStack = (MC_CLASSDA) itemStack2;
    double total = this.mcAA.MC_FIELDOA.MC_METHODtB(MC_CLASSFB.MC_FIELDzA);
    Multimap defaultAttributeModifiers;
    Collection items;
    Iterator iterator;
    if ((defaultAttributeModifiers = itemStack.MC_METHODfB().MC_METHODuB(MC_CLASSpA.MC_FIELD1A))
            != null
        && (items = defaultAttributeModifiers.get(MC_CLASSFB.MC_FIELDzA)) != null
        && (iterator = items.iterator()).hasNext()) {
      MC_CLASSGB item = (MC_CLASSGB) iterator.next();
      total += item.MC_METHODvB();
    }

    return total;
  }

  @Override
  public Object getObject2(Object itemStack) {
    return ((MC_CLASSDA) itemStack).MC_METHODnB();
  }

  @Override
  public double lookupDouble(Object itemStack2) {
    MC_CLASSDA itemStack = (MC_CLASSDA) itemStack2;
    float floatValue = 1.0F;
    if (itemStack.MC_METHODfB() instanceof MC_CLASS0A) {
      MC_CLASS0A item = (MC_CLASS0A) itemStack.MC_METHODfB();
      floatValue = 1.0F + item.MC_METHODkB();
    } else if (itemStack.MC_METHODfB() instanceof MC_CLASSHB) {
      MC_CLASSHB item2 = (MC_CLASSHB) itemStack.MC_METHODfB();
      floatValue = 1.0F + item2.MC_METHODwB();
    }

    return floatValue;
  }

  @Override
  public int findInt(Object itemStack2) {
    MC_CLASSDA itemStack;
    if ((itemStack = (MC_CLASSDA) itemStack2).MC_METHODfB() instanceof MC_CLASSnA) {
      MC_CLASSnA item;
      if ((item = (MC_CLASSnA) itemStack.MC_METHODfB()).MC_METHODxB() == MC_CLASSKB.MC_FIELD4A) {
        return 5;
      }

      if (item.MC_METHODxB() == MC_CLASSKB.MC_FIELD5A
          || item.MC_METHODxB() == MC_CLASSKB.MC_FIELD6A) {
        return 4;
      }

      if (item.MC_METHODxB() == MC_CLASSKB.MC_FIELD7A) {
        return 3;
      }

      if (item.MC_METHODxB() == MC_CLASSKB.MC_FIELD8A) {
        return 2;
      }

      if (item.MC_METHODxB() == MC_CLASSKB.MC_FIELD9A) {
        return 6;
      }
    } else {
      if (itemStack.MC_METHODfB() instanceof MC_CLASS0A) {
        return (int)
            super.moduleManager.minecraftBridge.minecraftGameBridge.getDouble(
                itemStack.MC_METHODfB());
      }

      if (itemStack.MC_METHODfB() instanceof MC_CLASSLB) {
        if (((MC_CLASSLB) itemStack.MC_METHODfB())
                .MC_METHODzB(itemStack, MC_CLASSNB.MC_FIELD0A.MC_METHODyB())
            > this.mcDA.MC_METHODfB().MC_METHOD1B(this.mcDA, MC_CLASSNB.MC_FIELD0A.MC_METHODyB())) {
          return 6;
        }

        if (itemStack.MC_METHODfB() == MC_CLASS1A.MC_FIELD2A) {
          return 5;
        }

        if (itemStack.MC_METHODfB() == MC_CLASS1A.MC_FIELD$A) {
          return 4;
        }

        if (itemStack.MC_METHODfB() == MC_CLASS1A.MC_FIELD_A) {
          return 2;
        }

        return 1;
      }

      if (itemStack.MC_METHODfB() instanceof MC_CLASSPB) {
        if (((MC_CLASSPB) itemStack.MC_METHODfB())
                .MC_METHOD2B(itemStack, MC_CLASSNB.MC_FIELDAB.MC_METHODyB())
            > this.mcDA2
                .MC_METHODfB()
                .MC_METHOD1B(this.mcDA2, MC_CLASSNB.MC_FIELDAB.MC_METHODyB())) {
          return 6;
        }

        if (itemStack.MC_METHODfB() == MC_CLASS1A.MC_FIELD3A) {
          return 5;
        }

        if (itemStack.MC_METHODfB() == MC_CLASS1A.MC_FIELDBB) {
          return 4;
        }

        if (itemStack.MC_METHODfB() == MC_CLASS1A.MC_FIELDCB) {
          return 2;
        }

        return 1;
      }
    }

    return 0;
  }

  @Override
  public int getInt5(Object value) {
    ByteBuf byteBuf;
    (byteBuf = Unpooled.copiedBuffer(this.bytes)).resetWriterIndex();
    byteBuf.resetReaderIndex();
    MC_CLASSiA friendlyByteBuf = new MC_CLASSiA(byteBuf);
    super.moduleManager.minecraftBridge.minecraftGameBridge.writeObject(friendlyByteBuf, value);
    friendlyByteBuf.MC_METHOD3B();
    return friendlyByteBuf.MC_METHOD3B();
  }

  @Override
  public int parseInt(Object livingEntity) {
    MC_CLASSDA useItem;
    MC_CLASS5A livingEntity2;
    return !(useItem = (livingEntity2 = (MC_CLASS5A) livingEntity).MC_METHOD7B()).MC_METHOD8B()
        ? useItem.MC_METHOD9B() - livingEntity2.MC_METHOD0B()
        : 0;
  }

  @Override
  public float getFloat() {
    return this.mcAA.MC_METHOD$B();
  }

  @Override
  public int createInt(int index, Object itemStack) {
    MC_CLASSDA itemStack2 = (MC_CLASSDA) itemStack;
    return MC_CLASSSB.MC_METHODbC(mc_As[index], itemStack2);
  }

  @Override
  public int createInt(Object items, Object damageSource) {
    MC_CLASSeB damageSource2 = (MC_CLASSeB) damageSource;
    return MC_CLASSSB.MC_METHODcC((Iterable) items, damageSource2);
  }

  @Override
  public boolean matchesObject(Object value, int index) {
    return (value == mc_As[index]);
  }

  @Override
  public void applyString(String text) {
    this.mcAA.MC_FIELDOA.MC_METHODfC(MC_CLASSHA.MC_METHODdC().MC_METHODeC(text));
  }

  @Override
  public void update() {
    MC_CLASSJA.MC_METHOD7C();
  }

  @Override
  public Object createObject(Object itemStack2) {
    MC_CLASSDA itemStack;
    if ((itemStack = (MC_CLASSDA) itemStack2).MC_METHODfB() == MC_CLASS1A.MC_FIELD5B) {
      String text = null;
      MC_CLASSCB tag;
      if ((tag = itemStack.MC_METHODnB()) == null) {
        return "player";
      } else {
        if (tag.MC_METHOD8C("SkullOwner", 8)) {
          text = tag.MC_METHODqB("SkullOwner");
        } else if (tag.MC_METHOD8C("SkullOwner", 10)) {
          if ((tag = tag.MC_METHOD9C("SkullOwner")).MC_METHOD8C("Name", 8)) {
            text = tag.MC_METHODqB("Name");
          } else if (tag.MC_METHOD8C("Id", 11)) {
            int[] intArray = tag.MC_METHODbD("Id");
            StringBuilder builder = new StringBuilder();

            for (int index = 0; index < MathHelper.createInt(intArray.length, 6); index++) {
              builder.append(index);
            }

            return builder.toString();
          }
        }

        return text == null
            ? BlockPosAccess.computeObject(super.moduleManager.clientSessionStateAdapter, itemStack)
            : text;
      }
    } else {
      return null;
    }
  }

  @Override
  public boolean matchesObject26(Object value) {
    return value instanceof MC_CLASSnB;
  }

  @Override
  public boolean matchesObject4(Object itemStack) {
    return MC_CLASSoB.MC_METHOD0C((MC_CLASSDA) itemStack, MC_CLASS1A.MC_FIELD6B);
  }

  @Override
  public int createInt(Object itemStack2) {
    MC_CLASSDA itemStack = (MC_CLASSDA) itemStack2;
    if (itemStack.MC_METHODfB() != MC_CLASS1A.MC_FIELD9B) {
      return 0;
    } else {
      MC_CLASSrB potion;
      if ((potion = MC_CLASSsB.MC_METHODBD(itemStack)) == MC_CLASStB.MC_FIELD8B) {
        return 0;
      } else {
        for (MC_CLASS2A mobEffectInstance : potion.MC_METHODCD()) {
          if (RegistryAccessor.supportsInt(6, mobEffectInstance.MC_METHODYB())) {
            return mobEffectInstance.MC_METHODDD() + 1;
          }
        }

        return 0;
      }
    }
  }

  @Override
  public boolean containsObject(Object item) {
    if (item instanceof MC_CLASSDA) {
      item = ((MC_CLASSDA) item).MC_METHODfB();
    }

    return item instanceof MC_CLASS0A;
  }

  @Override
  public boolean matchesObject2(Object item) {
    if (item instanceof MC_CLASSDA) {
      item = ((MC_CLASSDA) item).MC_METHODfB();
    }

    return item instanceof MC_CLASSPB;
  }

  @Override
  public boolean isValidObject(Object item) {
    if (item instanceof MC_CLASSDA) {
      item = ((MC_CLASSDA) item).MC_METHODfB();
    }

    return item instanceof MC_CLASSnA;
  }

  @Override
  public Object getObject(Object player) {
    return ((MC_CLASScA) player).MC_METHODED().MC_METHODFD(3);
  }

  @Override
  public Object findObject(Object player) {
    return ((MC_CLASScA) player).MC_METHODED().MC_METHODFD(2);
  }

  @Override
  public Object fromObject(Object player) {
    return ((MC_CLASScA) player).MC_METHODED().MC_METHODFD(1);
  }

  @Override
  public Object parseObject(Object player) {
    return ((MC_CLASScA) player).MC_METHODED().MC_METHODFD(0);
  }

  @Override
  public final boolean supportsObject(Object abstractArrow) {
    ((MC_CLASSwB) abstractArrow).MC_METHODID(this.mcCB);
    return this.mcCB.MC_METHODJD("inGround");
  }

  @Override
  public Object getObject() {
    return null;
  }

  @Override
  public void applyObject(
      Object value, double doubleValue, double doubleValue2, double doubleValue3) {}

  @Override
  public void setObject(Object object) {}

  @Override
  public void writeObject(Object value) {}

  @Override
  public void onObject(Object value) {}

  @Override
  public void applyObject(Object value, float floatValue, float floatValue2, float floatValue3) {}

  @Override
  public void tick() {
    this.mcAA.MC_FIELDGA.MC_METHODPD();
  }

  @Override
  public boolean matchesObject7(Object value) {
    return value instanceof MC_CLASSzB;
  }

  @Override
  public void applyObject(Object poseStack) {
    MC_CLASSCA poseStack2 = (MC_CLASSCA) poseStack;
    MC_CLASS2B mainCamera = MC_CLASSAA.MC_METHODAA().MC_FIELD_B.MC_METHODRD();
    poseStack2.MC_METHODUD(MC_CLASS3B.MC_FIELDAC.MC_METHODTD(mainCamera.MC_METHODSD()));
    poseStack2.MC_METHODUD(MC_CLASS3B.MC_FIELDBC.MC_METHODTD(mainCamera.MC_METHODVD() + 180.0F));
  }

  @Override
  public void applyObject(Object framebufferTarget, Object value) {
    int frameBufferId = this.mcAA.MC_METHODXD().MC_FIELDCC;
    if (framebufferTarget instanceof FramebufferTarget) {
      this.mcAA.MC_METHODXD().MC_FIELDCC = ((FramebufferTarget) framebufferTarget).getInt();
    } else if (framebufferTarget instanceof MC_CLASS4B) {
      this.mcAA.MC_METHODXD().MC_FIELDCC = ((MC_CLASS4B) framebufferTarget).MC_FIELDCC;
    }

    if (value instanceof Object[] framebufferState) {
      int[] intValues;
      if (framebufferState[0] != null && framebufferState[0] instanceof int[]) {
        intValues = (int[]) framebufferState[0];
      } else {
        intValues = new int[1];
        framebufferState[0] = intValues;
      }

      intValues[0] = frameBufferId;
    }

    if (framebufferTarget instanceof MC_CLASS4B) {
      ((MC_CLASS4B) framebufferTarget).MC_METHODYD(true);
    } else {
      if (framebufferTarget instanceof FramebufferAdapter) {
        ((FramebufferAdapter) framebufferTarget).applyBoolean(false);
      }
    }
  }

  @Override
  public void updateObject(Object value) {
    if (value instanceof Object[] framebufferState) {
      int[] intValues;
      if (framebufferState[0] != null && framebufferState[0] instanceof int[]) {
        intValues = (int[]) framebufferState[0];
      } else {
        intValues = new int[1];
        framebufferState[0] = intValues;
      }

      this.mcAA.MC_METHODXD().MC_FIELDCC = intValues[0];
      FramebufferAdapter.onBoolean(true);
    }
  }

  @Override
  public boolean matchesObject9(Object value) {
    return (!(!(value instanceof MC_CLASS5B) && !(value instanceof MC_CLASSBC)));
  }

  @Override
  public Object getObject4(Object guiMessage) {
    return ((MC_CLASS6B) guiMessage).MC_METHODjD();
  }

  @Override
  public void applyEntityVelocityCons(EntityVelocityConsumer entityVelocityConsumer, Object value) {
    MC_CLASSdA scoreboard = this.mcAA.MC_FIELDGA.MC_METHODnD();
    MC_CLASSeA displayObjective = null;
    MC_CLASS9B playersTeam;
    int id;
    if ((playersTeam = scoreboard.MC_METHODpD(this.mcAA.MC_FIELDOA.MC_METHODoD())) != null
        && (id = playersTeam.MC_METHODqD().MC_METHODrD()) >= 0) {
      displayObjective = scoreboard.MC_METHODzA(id + 3);
    }

    MC_CLASSeA objective;
    if ((objective = displayObjective != null ? displayObjective : scoreboard.MC_METHODzA(1))
        != null) {
      for (MC_CLASSfA score : scoreboard.MC_METHODsD(objective)) {
        playersTeam = scoreboard.MC_METHODpD(score.MC_METHODtD());
        MC_CLASSfB mutableComponent = MC_CLASSHA.MC_METHODuD(score.MC_METHODtD());
        entityVelocityConsumer.applyObject(
            playersTeam, mutableComponent, score.MC_METHODtD(), value);
      }
    }
  }

  @Override
  public Object createObject(Object guiMessage, Object component) {
    MC_CLASS6B guiMessage2 = (MC_CLASS6B) guiMessage;
    MC_CLASSHA component2 = (MC_CLASSHA) component;
    return new MC_CLASS6B(
        guiMessage2.MC_METHODkD(),
        component2,
        guiMessage2.MC_METHODlD(),
        guiMessage2.MC_METHODmD());
  }

  @Override
  public Object readObject() {
    return MC_CLASS_B.MC_METHODvD();
  }

  @Override
  public boolean matchesObject12(Object value) {
    return value instanceof MC_CLASSAC;
  }

  @Override
  public int lookupInt(Object value) {
    if (value instanceof MC_CLASSCC) {
      return super.moduleManager.clientSessionStateAdapter.memberAccessorBase22.readInt(value);
    } else {
      throw new ClientRuntimeException(StringTable.STR_NOT_ATTACK_PACKET);
    }
  }

  @Override
  public boolean matchesObject5(Object value) {
    if (value instanceof MC_CLASSCC) {
      return (this.getInt5(value) == 1);
    } else {
      return false;
    }
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    this.mcAA.MC_FIELDOA.MC_METHODzD(
        (MC_CLASSZA) MC_CLASSaA.MC_FIELDEC.MC_METHODyD(), floatValue, floatValue2);
  }

  @Override
  public int getInt3(Object clientboundDamageEventPacket) {
    return ((MC_CLASSEC) clientboundDamageEventPacket).MC_METHOD1D();
  }

  @Override
  public int getInt12(Object clientboundDamageEventPacket) {
    return ((MC_CLASSEC) clientboundDamageEventPacket).MC_METHOD2D();
  }

  @Override
  public boolean matchesObject6(Object value) {
    return value instanceof MC_CLASSEC;
  }

  @Override
  public int getInt7(Object clientboundBlockChangedAckPacket) {
    return ((MC_CLASSFC) clientboundBlockChangedAckPacket).MC_METHOD3D();
  }

  @Override
  public boolean matchesObject18(Object value) {
    return value instanceof MC_CLASSFC;
  }

  @Override
  public int getInt6(Object serverboundPlayerActionPacket) {
    if (serverboundPlayerActionPacket instanceof MC_CLASSGC) {
      return ((MC_CLASSGC) serverboundPlayerActionPacket).MC_METHOD4D();
    } else if (serverboundPlayerActionPacket instanceof MC_CLASSHC) {
      return ((MC_CLASSHC) serverboundPlayerActionPacket).MC_METHOD5D();
    } else {
      return serverboundPlayerActionPacket instanceof MC_CLASSIC
          ? ((MC_CLASSIC) serverboundPlayerActionPacket).MC_METHOD6D()
          : 0;
    }
  }

  @Override
  public boolean matchesObject17(Object value) {
    if (value instanceof MC_CLASSGC) {
      return true;
    } else if (value instanceof MC_CLASSHC) {
      return true;
    } else {
      return (value instanceof MC_CLASSIC);
    }
  }

  @Override
  public boolean matchesObject(Object itemStack2) {
    MC_CLASSJC itemStack;
    if (itemStack2 instanceof MC_CLASSJC) {
      return ((itemStack = (MC_CLASSJC) itemStack2).MC_METHOD7D() == MC_CLASSKC.MC_FIELDFC);
    } else {
      return ((MC_CLASSLC) itemStack2).MC_METHOD8D();
    }
  }

  @Override
  public boolean matchesObject3(Object serverboundPlayerCommandPacket) {
    if (serverboundPlayerCommandPacket instanceof MC_CLASSJC) {
      MC_CLASSJC serverboundPlayerCommandPacket2;
      return (!((serverboundPlayerCommandPacket2 = (MC_CLASSJC) serverboundPlayerCommandPacket)
                  .MC_METHOD7D()
              != MC_CLASSKC.MC_FIELDFC
          && serverboundPlayerCommandPacket2.MC_METHOD7D() != MC_CLASSKC.MC_FIELDGC));
    } else {
      return super.matchesObject3(serverboundPlayerCommandPacket);
    }
  }

  @Override
  public int readInt() {
    return MC_CLASSAA.MC_METHODAA().MC_METHOD9D();
  }

  @Override
  public void setObject2(Object object2) {
    ((MC_CLASSMC) object2).MC_METHOD_D(0, false);
  }
}
