package com.doomsdayclient.mc.world;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.entity.EntityVelocityConsumer;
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
import net.minecraft.obf.MC_CLASS.B;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS0B;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASS2B;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASS9B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSBC;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSDC;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSEC;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSFC;
import net.minecraft.obf.MC_CLASSGC;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSHB;
import net.minecraft.obf.MC_CLASSHC;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSIC;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSJC;
import net.minecraft.obf.MC_CLASSKC;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSPB;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSRB;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASS_B;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSeB;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSnB;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSpB;
import net.minecraft.obf.MC_CLASSqB;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSsB;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASStB;
import net.minecraft.obf.MC_CLASSuB;
import net.minecraft.obf.MC_CLASSwB;
import net.minecraft.obf.MC_CLASSyB;
import net.minecraft.obf.MC_CLASSzB;
import org.joml.Matrix4f;

public class ClientWorldAccess1_19_3 extends ClientWorldAccess {
  public static MC_CLASSBB[] mcBBs;
  public MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODEA();
  public FastHashMap fastHashMap = new FastHashMap();
  public MC_CLASSJA mcJA = new MC_CLASSJA(MC_CLASS4A.MC_FIELD8A);
  public MC_CLASSJA mcJA2 = new MC_CLASSJA(MC_CLASS4A.MC_FIELD9A);
  public byte[] bytes = new byte[128];
  public MC_CLASSEB mcEB = new MC_CLASSEB();

  static {
    (mcBBs = new MC_CLASSBB[64])[0] = MC_CLASSeB.MC_FIELDVB;
    mcBBs[1] = MC_CLASSeB.MC_FIELDWB;
    mcBBs[2] = MC_CLASSeB.MC_FIELDXB;
    mcBBs[3] = MC_CLASSeB.MC_FIELDYB;
    mcBBs[4] = MC_CLASSeB.MC_FIELDZB;
    mcBBs[5] = MC_CLASSeB.MC_FIELDaB;
    mcBBs[6] = MC_CLASSeB.MC_FIELDbB;
    mcBBs[7] = MC_CLASSeB.MC_FIELDcB;
    mcBBs[8] = MC_CLASSeB.MC_FIELDdB;
    mcBBs[9] = MC_CLASSeB.MC_FIELDeB;
    mcBBs[10] = MC_CLASSeB.MC_FIELDfB;
    mcBBs[11] = MC_CLASSeB.MC_FIELDgB;
    mcBBs[12] = MC_CLASSeB.MC_FIELDhB;
    mcBBs[13] = MC_CLASSeB.MC_FIELDiB;
    mcBBs[14] = MC_CLASSeB.MC_FIELDjB;
    mcBBs[15] = MC_CLASSeB.MC_FIELDkB;
    mcBBs[16] = MC_CLASSeB.MC_FIELDlB;
    mcBBs[17] = MC_CLASSeB.MC_FIELDmB;
    mcBBs[18] = MC_CLASSeB.MC_FIELDnB;
    mcBBs[19] = MC_CLASSeB.MC_FIELDoB;
    mcBBs[20] = MC_CLASSeB.MC_FIELDpB;
    mcBBs[21] = MC_CLASSeB.MC_FIELDqB;
    mcBBs[22] = MC_CLASSeB.MC_FIELDrB;
    mcBBs[23] = MC_CLASSeB.MC_FIELDsB;
    mcBBs[24] = MC_CLASSeB.MC_FIELDtB;
    mcBBs[25] = MC_CLASSeB.MC_FIELDuB;
    mcBBs[26] = MC_CLASSeB.MC_FIELDvB;
    mcBBs[27] = MC_CLASSeB.MC_FIELDwB;
    mcBBs[28] = MC_CLASSeB.MC_FIELDxB;
    mcBBs[29] = MC_CLASSeB.MC_FIELDyB;
    mcBBs[30] = MC_CLASSeB.MC_FIELDzB;
    mcBBs[31] = MC_CLASSeB.MC_FIELD1B;
    mcBBs[32] = MC_CLASSeB.MC_FIELD2B;
    mcBBs[33] = MC_CLASSeB.MC_FIELD3B;
    mcBBs[34] = MC_CLASSeB.MC_FIELD4B;
    mcBBs[35] = MC_CLASSeB.MC_FIELD5B;
    mcBBs[36] = MC_CLASSeB.MC_FIELD6B;
    mcBBs[40] = MC_CLASSeB.MC_FIELD7B;
    mcBBs[41] = MC_CLASSeB.MC_FIELD8B;
  }

  @Override
  public int getInt(Object abstractTexture) {
    return ((MC_CLASSsB) abstractTexture).MC_METHODFD();
  }

  @Override
  public boolean matchesObject15(Object value) {
    return (value == MC_CLASS4A.MC_FIELDWA);
  }

  @Override
  public float createFloat(Object value, Object value2, Object value3) {
    return 0.0F;
  }

  @Override
  public void updateObject(Object uniform, Object matrix4f) {
    ((MC_CLASStA) uniform).MC_METHODFB((Matrix4f) matrix4f);
  }

  @Override
  public boolean isActive() {
    return this.mcHA.MC_FIELDKA.MC_FIELDLA;
  }

  @Override
  public float buildFloat() {
    return MC_CLASSUB.MC_METHOD5C(this.mcHA.MC_FIELDUA);
  }

  @Override
  public void applyInt(int intValue, Object abstractClientPlayer) {
    if (abstractClientPlayer instanceof MC_CLASSWA) {
      this.mcHA.MC_FIELDMA.MC_METHODlA(intValue, (MC_CLASSWA) abstractClientPlayer);
    } else {
      this.mcHA.MC_FIELDMA.MC_METHODmA(intValue, (MC_CLASSEA) abstractClientPlayer);
    }
  }

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object serverboundContainerClickPacket) {
    MC_CLASSuB serverboundContainerClickPacket2 = (MC_CLASSuB) serverboundContainerClickPacket;
    return new InventoryClickTransaction(
        serverboundContainerClickPacket2.MC_METHODJD(),
        serverboundContainerClickPacket2.MC_METHODKD(),
        serverboundContainerClickPacket2.MC_METHODLD(),
        serverboundContainerClickPacket2.MC_METHODMD().ordinal(),
        this.mcHA.MC_FIELDUA);
  }

  @Override
  public float getFloat(Object entity) {
    return ((MC_CLASSEA) entity).MC_FIELDCA;
  }

  @Override
  public void applyObject(Object entity, float maxUpStep) {
    ((MC_CLASSEA) entity).MC_FIELDCA = maxUpStep;
  }

  @Override
  public boolean matchesObject13(Object entity) {
    return ((MC_CLASSEA) entity).MC_FIELDNA;
  }

  @Override
  public void updateObject(Object entity, boolean minorHorizontalCollision) {
    ((MC_CLASSEA) entity).MC_FIELDNA = minorHorizontalCollision;
  }

  @Override
  public Object getObject6(Object entity) {
    return ((MC_CLASSEA) entity).MC_METHODnA();
  }

  @Override
  public void setString(String string) {
    if (string.length() > 0) {
      if (string.charAt(0) == '/') {
        string = string.substring(1);
      }

      this.mcHA.MC_FIELDUA.MC_FIELDVA.MC_METHOD1C(string);
    }
  }

  @Override
  public boolean matchesObject(Object playerRideableJumping, Object player) {
    return ((MC_CLASSYA) playerRideableJumping).MC_METHODoA((MC_CLASSZA) player);
  }

  @Override
  public double getDouble() {
    return (Double) this.mcHA.MC_FIELDKA.MC_METHOD$C().MC_METHOD8A();
  }

  @Override
  public boolean isActive4() {
    return (Boolean) this.mcHA.MC_FIELDKA.MC_METHOD_C().MC_METHOD8A();
  }

  @Override
  public int getInt11(Object playerRideableJumping) {
    return ((MC_CLASSYA) playerRideableJumping).MC_METHODpA();
  }

  @Override
  public boolean supportsObject(Object entity, Object itemStack2) {
    MC_CLASSEA entity2 = (MC_CLASSEA) entity;
    MC_CLASScA itemStack = (MC_CLASScA) itemStack2;
    MC_CLASSdA boundingBox = entity2.MC_METHODqA();
    MC_CLASSdA aabb =
        new MC_CLASSdA(
                itemStack.MC_METHODrA(),
                boundingBox.MC_FIELDOA,
                itemStack.MC_METHODsA(),
                itemStack.MC_METHODrA() + 1.0,
                boundingBox.MC_FIELDPA,
                itemStack.MC_METHODsA() + 1.0)
            .MC_METHODtA(1.0E-7);
    return this.mcHA.MC_FIELDMA.MC_METHODuA(entity2, aabb);
  }

  @Override
  public boolean matchesObject11(Object clientboundSoundPacket) {
    return (((MC_CLASSeA) clientboundSoundPacket)
        .MC_METHODvA().MC_METHODxA(MC_CLASShA.MC_FIELDQA.MC_METHODwA()));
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
    ((MC_CLASSEA) entity)
        .MC_METHODyA(
            doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, intValue, false);
  }

  @Override
  public int createInt(Object itemStack2, int intValue) {
    MC_CLASSZA itemStack;
    try {
      MC_CLASSjA scoreboard;
      MC_CLASSkA displayObjective;
      if ((scoreboard = (itemStack = (MC_CLASSZA) itemStack2).MC_METHODzA()) != null
          && (displayObjective = scoreboard.MC_METHOD1A(intValue)) != null) {
        String text = itemStack.MC_METHOD2A().MC_METHOD3A();
        MC_CLASSlA orCreatePlayerScore;
        if (scoreboard.MC_METHOD4A(text, displayObjective)
            && (orCreatePlayerScore = scoreboard.MC_METHOD5A(text, displayObjective)) != null) {
          return orCreatePlayerScore.MC_METHOD6A();
        }
      }
    } catch (Exception exception) {
    }

    return -1;
  }

  @Override
  public int buildInt() {
    return (Integer) this.mcHA.MC_FIELDKA.MC_METHOD7A().MC_METHOD8A();
  }

  @Override
  public int createInt() {
    return super.moduleManager.clientSessionStateAdapter.memberAccessorBase37.readInt(
        this.mcHA.MC_METHOD9A());
  }

  @Override
  public int getInt() {
    return this.mcHA.MC_FIELDUA.MC_METHODGD().MC_FIELDDC;
  }

  @Override
  public void setInt(int selected) {
    this.mcHA.MC_FIELDUA.MC_METHODGD().MC_FIELDDC = selected;
  }

  @Override
  public Object lookupObject(Object entity) {
    return ((MC_CLASSEA) entity).MC_METHODVB();
  }

  @Override
  public boolean isActive2() {
    return (Boolean) this.mcHA.MC_FIELDKA.MC_METHODWB().MC_METHOD8A();
  }

  @Override
  public boolean isActive3() {
    return (Boolean) this.mcHA.MC_FIELDKA.MC_METHODYD().MC_METHOD8A();
  }

  @Override
  public float createFloat() {
    return ((Double) this.mcHA.MC_FIELDKA.MC_METHODZD().MC_METHOD8A()).floatValue();
  }

  @Override
  public void execute() {
    this.mcHA.MC_METHODJA().MC_METHODwD(this.mcHA.MC_METHODJA().MC_METHODKA());
  }

  @Override
  public float readFloat() {
    return this.mcHA.MC_FIELD4A.MC_METHODdB();
  }

  @Override
  public void dispatch() {
    MC_CLASSQA.MC_METHODEB().MC_METHODIB();
  }

  @Override
  public void onUpdate() {
    MC_CLASSQA.MC_METHODEB().MC_METHODHB();
  }

  @Override
  public void execute2() {
    MC_CLASSQA.MC_METHODEB().MC_METHODJB().MC_METHODKB().set(MC_CLASSQA.MC_METHODGB());
  }

  @Override
  public int getInt2(Object itemStack2) {
    MC_CLASSJA itemStack;
    int color = -1;
    if ((itemStack = (MC_CLASSJA) itemStack2).MC_METHODeB() instanceof MC_CLASS0A) {
      int intValue =
          (color = ((MC_CLASS0A) itemStack.MC_METHODeB()).MC_METHODfB(itemStack)) >> 16 & 0xFF;
      int intValue2 = color >> 8 & 0xFF;
      color = (color & 0xFF) << 16 | intValue2 << 8 | intValue | 0xFF000000;
    }

    return color;
  }

  @Override
  public void applyObject(Object itemStack2, int intValue) {
    MC_CLASSJA itemStack;
    if ((itemStack = (MC_CLASSJA) itemStack2).MC_METHODeB() instanceof MC_CLASS0A) {
      ((MC_CLASS0A) itemStack.MC_METHODeB()).MC_METHODgB(itemStack, -1);
    }
  }

  @Override
  public void writeObject(Object friendlyByteBuf, Object packet) {
    ((MC_CLASSrA) packet).MC_METHODhB((MC_CLASSoA) friendlyByteBuf);
  }

  @Override
  public Object computeObject(Object value, Object value2) {
    this.writeObject(value, value2);
    return value;
  }

  @Override
  public Object findObject(Object a, Object friendlyByteBuf) {
    return ((A) a).MC_METHODiB((MC_CLASSoA) friendlyByteBuf);
  }

  @Override
  public double getDouble(Object item) {
    if (item instanceof MC_CLASSJA) {
      item = ((MC_CLASSJA) item).MC_METHODeB();
    }

    return ((MC_CLASS_A) item).MC_METHODjB();
  }

  @Override
  public boolean checkObject(Object item) {
    if (item instanceof MC_CLASSJA) {
      item = ((MC_CLASSJA) item).MC_METHODeB();
    }

    return item instanceof MC_CLASSJB;
  }

  @Override
  public double createDouble(float floatValue, Object value, float floatValue2, float floatValue3) {
    return MC_CLASSAB.MC_METHODkB(floatValue, floatValue2, floatValue3);
  }

  public MC_CLASSBB getMcBB(String text) {
    MC_CLASSBB mcBB;
    if ((mcBB = (MC_CLASSBB) this.fastHashMap.getObject(text)) == null) {
      mcBB = (MC_CLASSBB) MC_CLASSDB.MC_FIELD5A.MC_METHODlB(new MC_CLASSiA(text));
      this.fastHashMap.createObject(text, mcBB);
    }

    return mcBB;
  }

  @Override
  public void applyObject(Object itemStack, FastHashMap fastHashMap2) {
    MC_CLASSEB tag = ((MC_CLASSJA) itemStack).MC_METHODmB();
    if (tag != null) {
      MC_CLASSFB enchantments = tag.MC_METHODnB("Enchantments", 10);
      if (enchantments != null) {
        for (int index = 0; index < enchantments.MC_METHODrB(); index++) {
          MC_CLASSEB compound = enchantments.MC_METHODoB(index);
          MC_CLASSBB mcBB = this.getMcBB(compound.MC_METHODpB("id"));
          short shortValue = compound.MC_METHODqB("lvl");
          fastHashMap2.createObject(mcBB, shortValue);
        }
      }
    }
  }

  @Override
  public double parseDouble(Object livingEntity) {
    MC_CLASSkB attributes;
    if ((attributes = ((MC_CLASSFA) livingEntity).MC_METHODsC())
        .MC_METHODtC(MC_CLASSHB.MC_FIELD6A)) {
      MC_CLASSlB attribute = attributes.MC_METHODuC(MC_CLASSHB.MC_FIELD6A);
      double baseValue = attribute.MC_METHODvC();
      attribute.MC_METHODwC(baseValue + 1.0);
      attribute.MC_METHODwC(baseValue);
      return attribute.MC_METHODxC();
    } else {
      return ((MC_CLASSFA) livingEntity).MC_METHODrC(MC_CLASSHB.MC_FIELD6A);
    }
  }

  @Override
  public double createDouble(Object livingEntity) {
    return ((MC_CLASSFA) livingEntity).MC_METHODrC(MC_CLASSHB.MC_FIELD6A);
  }

  @Override
  public Object getObject(Map entries) {
    return entries.get(MC_CLASSHB.MC_FIELD6A);
  }

  @Override
  public double findDouble(Object itemStack2) {
    MC_CLASSJA itemStack = (MC_CLASSJA) itemStack2;
    double total = this.mcHA.MC_FIELDUA.MC_METHODsB(MC_CLASSHB.MC_FIELD6A);
    Multimap defaultAttributeModifiers;
    Collection items;
    Iterator iterator;
    if ((defaultAttributeModifiers = itemStack.MC_METHODeB().MC_METHODtB(MC_CLASSBA.MC_FIELD7A))
            != null
        && (items = defaultAttributeModifiers.get(MC_CLASSHB.MC_FIELD6A)) != null
        && (iterator = items.iterator()).hasNext()) {
      MC_CLASSIB item = (MC_CLASSIB) iterator.next();
      total += item.MC_METHODuB();
    }

    return total;
  }

  @Override
  public Object getObject2(Object itemStack) {
    return ((MC_CLASSJA) itemStack).MC_METHODmB();
  }

  @Override
  public double lookupDouble(Object itemStack2) {
    MC_CLASSJA itemStack = (MC_CLASSJA) itemStack2;
    float floatValue = 1.0F;
    if (itemStack.MC_METHODeB() instanceof MC_CLASS_A) {
      MC_CLASS_A item = (MC_CLASS_A) itemStack.MC_METHODeB();
      floatValue = 1.0F + item.MC_METHODjB();
    } else if (itemStack.MC_METHODeB() instanceof MC_CLASSJB) {
      MC_CLASSJB item2 = (MC_CLASSJB) itemStack.MC_METHODeB();
      floatValue = 1.0F + item2.MC_METHODvB();
    }

    return floatValue;
  }

  @Override
  public int findInt(Object itemStack2) {
    MC_CLASSJA itemStack;
    if ((itemStack = (MC_CLASSJA) itemStack2).MC_METHODeB() instanceof MC_CLASSAA) {
      MC_CLASSAA item;
      if ((item = (MC_CLASSAA) itemStack.MC_METHODeB()).MC_METHODwB() == MC_CLASSMB.MC_FIELD0A) {
        return 5;
      }

      if (item.MC_METHODwB() == MC_CLASSMB.MC_FIELD$A
          || item.MC_METHODwB() == MC_CLASSMB.MC_FIELD_A) {
        return 4;
      }

      if (item.MC_METHODwB() == MC_CLASSMB.MC_FIELDAB) {
        return 3;
      }

      if (item.MC_METHODwB() == MC_CLASSMB.MC_FIELDBB) {
        return 2;
      }

      if (item.MC_METHODwB() == MC_CLASSMB.MC_FIELDCB) {
        return 6;
      }
    } else {
      if (itemStack.MC_METHODeB() instanceof MC_CLASS_A) {
        return (int)
            super.moduleManager.minecraftBridge.minecraftGameBridge.getDouble(
                itemStack.MC_METHODeB());
      }

      if (itemStack.MC_METHODeB() instanceof MC_CLASSNB) {
        if (((MC_CLASSNB) itemStack.MC_METHODeB())
                .MC_METHODyB(itemStack, MC_CLASSPB.MC_FIELDDB.MC_METHODxB())
            > this.mcJA.MC_METHODeB().MC_METHODzB(this.mcJA, MC_CLASSPB.MC_FIELDDB.MC_METHODxB())) {
          return 6;
        }

        if (itemStack.MC_METHODeB() == MC_CLASS4A.MC_FIELD8A) {
          return 5;
        }

        if (itemStack.MC_METHODeB() == MC_CLASS4A.MC_FIELDEB) {
          return 4;
        }

        if (itemStack.MC_METHODeB() == MC_CLASS4A.MC_FIELDFB) {
          return 2;
        }

        return 1;
      }

      if (itemStack.MC_METHODeB() instanceof MC_CLASSRB) {
        if (((MC_CLASSRB) itemStack.MC_METHODeB())
                .MC_METHOD1B(itemStack, MC_CLASSPB.MC_FIELDGB.MC_METHODxB())
            > this.mcJA2
                .MC_METHODeB()
                .MC_METHODzB(this.mcJA2, MC_CLASSPB.MC_FIELDGB.MC_METHODxB())) {
          return 6;
        }

        if (itemStack.MC_METHODeB() == MC_CLASS4A.MC_FIELD9A) {
          return 5;
        }

        if (itemStack.MC_METHODeB() == MC_CLASS4A.MC_FIELDHB) {
          return 4;
        }

        if (itemStack.MC_METHODeB() == MC_CLASS4A.MC_FIELDIB) {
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
    MC_CLASSoA friendlyByteBuf = new MC_CLASSoA(byteBuf);
    super.moduleManager.minecraftBridge.minecraftGameBridge.writeObject(friendlyByteBuf, value);
    friendlyByteBuf.MC_METHOD2B();
    return friendlyByteBuf.MC_METHOD2B();
  }

  @Override
  public int parseInt(Object livingEntity) {
    MC_CLASSJA useItem;
    MC_CLASSFA livingEntity2;
    return !(useItem = (livingEntity2 = (MC_CLASSFA) livingEntity).MC_METHOD6B()).MC_METHOD7B()
        ? useItem.MC_METHOD8B() - livingEntity2.MC_METHOD9B()
        : 0;
  }

  @Override
  public float getFloat() {
    return this.mcHA.MC_METHOD0B();
  }

  @Override
  public int createInt(int mcBBIndex, Object itemStack) {
    MC_CLASSJA itemStack2 = (MC_CLASSJA) itemStack;
    return MC_CLASSUB.MC_METHODaC(mcBBs[mcBBIndex], itemStack2);
  }

  @Override
  public int createInt(Object items, Object damageSource) {
    MC_CLASSCA damageSource2 = (MC_CLASSCA) damageSource;
    return MC_CLASSUB.MC_METHODbC((Iterable) items, damageSource2);
  }

  @Override
  public boolean matchesObject(Object value, int mcBBIndex) {
    return (value == mcBBs[mcBBIndex]);
  }

  @Override
  public void applyString(String text) {
    this.mcHA.MC_FIELDUA.MC_METHODeC(MC_CLASSNA.MC_METHODcC().MC_METHODdC(text));
  }

  @Override
  public void update() {
    MC_CLASSQA.MC_METHOD6C();
  }

  @Override
  public Object createObject(Object itemStack2) {
    MC_CLASSJA itemStack;
    if ((itemStack = (MC_CLASSJA) itemStack2).MC_METHODeB() == MC_CLASS4A.MC_FIELD$B) {
      String text = null;
      MC_CLASSEB tag;
      if ((tag = itemStack.MC_METHODmB()) == null) {
        return "player";
      } else {
        if (tag.MC_METHOD8C("SkullOwner", 8)) {
          text = tag.MC_METHODpB("SkullOwner");
        } else if (tag.MC_METHOD8C("SkullOwner", 10)) {
          if ((tag = tag.MC_METHOD9C("SkullOwner")).MC_METHOD8C("Name", 8)) {
            text = tag.MC_METHODpB("Name");
          } else if (tag.MC_METHOD8C("Id", 11)) {
            int[] intArray = tag.MC_METHODaD("Id");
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
  public boolean matchesObject4(Object itemStack) {
    return MC_CLASSnB.MC_METHOD0C((MC_CLASSJA) itemStack, MC_CLASS4A.MC_FIELD_B);
  }

  @Override
  public int createInt(Object itemStack2) {
    MC_CLASSJA itemStack = (MC_CLASSJA) itemStack2;
    if (itemStack.MC_METHODeB() != MC_CLASS4A.MC_FIELDCC) {
      return 0;
    } else {
      MC_CLASSoB potion;
      if ((potion = MC_CLASSpB.MC_METHODAD(itemStack)) == MC_CLASSqB.MC_FIELDBC) {
        return 0;
      } else {
        for (MC_CLASS5A mobEffectInstance : potion.MC_METHODBD()) {
          if (RegistryAccessor.supportsInt(6, mobEffectInstance.MC_METHODXB())) {
            return mobEffectInstance.MC_METHODCD() + 1;
          }
        }

        return 0;
      }
    }
  }

  @Override
  public boolean containsObject(Object item) {
    if (item instanceof MC_CLASSJA) {
      item = ((MC_CLASSJA) item).MC_METHODeB();
    }

    return item instanceof MC_CLASS_A;
  }

  @Override
  public boolean matchesObject2(Object item) {
    if (item instanceof MC_CLASSJA) {
      item = ((MC_CLASSJA) item).MC_METHODeB();
    }

    return item instanceof MC_CLASSRB;
  }

  @Override
  public boolean isValidObject(Object item) {
    if (item instanceof MC_CLASSJA) {
      item = ((MC_CLASSJA) item).MC_METHODeB();
    }

    return item instanceof MC_CLASSAA;
  }

  @Override
  public Object getObject(Object player) {
    return ((MC_CLASSZA) player).MC_METHODDD().MC_METHODED(3);
  }

  @Override
  public Object findObject(Object player) {
    return ((MC_CLASSZA) player).MC_METHODDD().MC_METHODED(2);
  }

  @Override
  public Object fromObject(Object player) {
    return ((MC_CLASSZA) player).MC_METHODDD().MC_METHODED(1);
  }

  @Override
  public Object parseObject(Object player) {
    return ((MC_CLASSZA) player).MC_METHODDD().MC_METHODED(0);
  }

  @Override
  public final boolean supportsObject(Object abstractArrow) {
    ((MC_CLASStB) abstractArrow).MC_METHODHD(this.mcEB);
    return this.mcEB.MC_METHODID("inGround");
  }

  @Override
  public Object getObject() {
    return null;
  }

  @Override
  public void setObject(Object object) {}

  @Override
  public void writeObject(Object value) {}

  @Override
  public void onObject(Object value) {}

  @Override
  public void applyObject(Object value, float floatValue, float floatValue2, float floatValue3) {}

  @Override
  public void applyObject(
      Object value, double doubleValue, double doubleValue2, double doubleValue3) {}

  @Override
  public void tick() {
    this.mcHA.MC_FIELDMA.MC_METHODOD();
  }

  @Override
  public boolean matchesObject7(Object value) {
    return value instanceof MC_CLASSwB;
  }

  @Override
  public void applyObject(Object poseStack) {
    MC_CLASSPA poseStack2 = (MC_CLASSPA) poseStack;
    MC_CLASSyB mainCamera = MC_CLASSHA.MC_METHODEA().MC_FIELDFC.MC_METHODQD();
    poseStack2.MC_METHODTD(MC_CLASSzB.MC_FIELDGC.MC_METHODSD(mainCamera.MC_METHODRD()));
    poseStack2.MC_METHODTD(MC_CLASSzB.MC_FIELDHC.MC_METHODSD(mainCamera.MC_METHODUD() + 180.0F));
  }

  @Override
  public void applyObject(Object framebufferTarget, Object value) {
    int frameBufferId = this.mcHA.MC_METHODWD().MC_FIELDIC;
    if (framebufferTarget instanceof FramebufferTarget) {
      this.mcHA.MC_METHODWD().MC_FIELDIC = ((FramebufferTarget) framebufferTarget).getInt();
    } else if (framebufferTarget instanceof MC_CLASS1B) {
      this.mcHA.MC_METHODWD().MC_FIELDIC = ((MC_CLASS1B) framebufferTarget).MC_FIELDIC;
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

    if (framebufferTarget instanceof MC_CLASS1B) {
      ((MC_CLASS1B) framebufferTarget).MC_METHODXD(true);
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

      this.mcHA.MC_METHODWD().MC_FIELDIC = intValues[0];
      FramebufferAdapter.onBoolean(true);
    }
  }

  @Override
  public void applyEntityVelocityCons(EntityVelocityConsumer entityVelocityConsumer, Object value) {
    MC_CLASSjA scoreboard = this.mcHA.MC_FIELDMA.MC_METHODmD();
    MC_CLASSkA displayObjective = null;
    MC_CLASS6B playersTeam;
    int id;
    if ((playersTeam = scoreboard.MC_METHODoD(this.mcHA.MC_FIELDUA.MC_METHODnD())) != null
        && (id = playersTeam.MC_METHODpD().MC_METHODqD()) >= 0) {
      displayObjective = scoreboard.MC_METHOD1A(id + 3);
    }

    MC_CLASSkA objective;
    if ((objective = displayObjective != null ? displayObjective : scoreboard.MC_METHOD1A(1))
        != null) {
      for (MC_CLASSlA score : scoreboard.MC_METHODrD(objective)) {
        playersTeam = scoreboard.MC_METHODoD(score.MC_METHODsD());
        MC_CLASSfB mutableComponent = MC_CLASSNA.MC_METHODtD(score.MC_METHODsD());
        entityVelocityConsumer.applyObject(
            playersTeam, mutableComponent, score.MC_METHODsD(), value);
      }
    }
  }

  @Override
  public boolean matchesObject9(Object value) {
    return (!(!(value instanceof MC_CLASS2B) && !(value instanceof B)));
  }

  @Override
  public Object getObject4(Object guiMessage) {
    return ((MC_CLASS3B) guiMessage).MC_METHODiD();
  }

  @Override
  public Object createObject(Object guiMessage, Object component) {
    MC_CLASS3B guiMessage2 = (MC_CLASS3B) guiMessage;
    MC_CLASSNA component2 = (MC_CLASSNA) component;
    return new MC_CLASS3B(
        guiMessage2.MC_METHODjD(),
        component2,
        guiMessage2.MC_METHODkD(),
        guiMessage2.MC_METHODlD());
  }

  @Override
  public Object readObject() {
    return MC_CLASS9B.MC_METHODuD();
  }

  @Override
  public boolean matchesObject12(Object value) {
    return value instanceof MC_CLASS0B;
  }

  @Override
  public int lookupInt(Object value) {
    if (value instanceof MC_CLASS_B) {
      return super.moduleManager.clientSessionStateAdapter.memberAccessorBase22.readInt(value);
    } else {
      throw new ClientRuntimeException(StringTable.STR_NOT_ATTACK_PACKET);
    }
  }

  @Override
  public boolean matchesObject5(Object value) {
    if (value instanceof MC_CLASS_B) {
      return (this.getInt5(value) == 1);
    } else {
      return false;
    }
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    this.mcHA.MC_FIELDUA.MC_METHODyD(
        (MC_CLASSgA) MC_CLASShA.MC_FIELDKC.MC_METHODxD(), floatValue, floatValue2);
  }

  @Override
  public int getInt3(Object clientboundEntityEventPacket) {
    MC_CLASSEA entity;
    MC_CLASSBC clientboundEntityEventPacket2;
    return clientboundEntityEventPacket instanceof MC_CLASSBC
            && (entity =
                    (clientboundEntityEventPacket2 = (MC_CLASSBC) clientboundEntityEventPacket)
                        .MC_METHODzD(this.mcHA.MC_FIELDMA))
                != null
            && clientboundEntityEventPacket2.MC_METHOD1D() == 2
        ? entity.MC_METHOD2D()
        : -1;
  }

  @Override
  public boolean matchesObject6(Object clientboundEntityEventPacket) {
    MC_CLASSBC clientboundEntityEventPacket2;
    return (clientboundEntityEventPacket instanceof MC_CLASSBC
        && (clientboundEntityEventPacket2 = (MC_CLASSBC) clientboundEntityEventPacket)
                .MC_METHODzD(this.mcHA.MC_FIELDMA)
            != null
        && clientboundEntityEventPacket2.MC_METHOD1D() == 2);
  }

  @Override
  public int getInt7(Object clientboundBlockChangedAckPacket) {
    return ((MC_CLASSDC) clientboundBlockChangedAckPacket).MC_METHOD3D();
  }

  @Override
  public boolean matchesObject18(Object value) {
    return value instanceof MC_CLASSDC;
  }

  @Override
  public int getInt6(Object serverboundPlayerActionPacket) {
    if (serverboundPlayerActionPacket instanceof MC_CLASSEC) {
      return ((MC_CLASSEC) serverboundPlayerActionPacket).MC_METHOD4D();
    } else if (serverboundPlayerActionPacket instanceof MC_CLASSFC) {
      return ((MC_CLASSFC) serverboundPlayerActionPacket).MC_METHOD5D();
    } else {
      return serverboundPlayerActionPacket instanceof MC_CLASSGC
          ? ((MC_CLASSGC) serverboundPlayerActionPacket).MC_METHOD6D()
          : 0;
    }
  }

  @Override
  public boolean matchesObject17(Object value) {
    if (value instanceof MC_CLASSEC) {
      return true;
    } else if (value instanceof MC_CLASSFC) {
      return true;
    } else {
      return (value instanceof MC_CLASSGC);
    }
  }

  @Override
  public boolean matchesObject(Object itemStack2) {
    MC_CLASSHC itemStack;
    if (itemStack2 instanceof MC_CLASSHC) {
      return ((itemStack = (MC_CLASSHC) itemStack2).MC_METHOD7D() == MC_CLASSIC.MC_FIELDLC);
    } else {
      return ((MC_CLASSJC) itemStack2).MC_METHOD8D();
    }
  }

  @Override
  public boolean matchesObject3(Object serverboundPlayerCommandPacket) {
    if (serverboundPlayerCommandPacket instanceof MC_CLASSHC) {
      MC_CLASSHC serverboundPlayerCommandPacket2;
      return (!((serverboundPlayerCommandPacket2 = (MC_CLASSHC) serverboundPlayerCommandPacket)
                  .MC_METHOD7D()
              != MC_CLASSIC.MC_FIELDLC
          && serverboundPlayerCommandPacket2.MC_METHOD7D() != MC_CLASSIC.MC_FIELDMC));
    } else {
      return super.matchesObject3(serverboundPlayerCommandPacket);
    }
  }

  @Override
  public int readInt() {
    return MC_CLASSHA.MC_METHODEA().MC_METHOD9D();
  }

  @Override
  public void setObject2(Object object2) {
    ((MC_CLASSKC) object2).MC_METHOD$D(0, false);
  }
}
