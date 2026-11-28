package com.doomsdayclient.mc.world;

import com.doomsdayclient.DoomsDay;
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
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS4B;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASS7B;
import net.minecraft.obf.MC_CLASS8B;
import net.minecraft.obf.MC_CLASS9B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAC;
import net.minecraft.obf.MC_CLASSCC;
import net.minecraft.obf.MC_CLASSDC;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSEC;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSGC;
import net.minecraft.obf.MC_CLASSHB;
import net.minecraft.obf.MC_CLASSHC;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSJC;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSKC;
import net.minecraft.obf.MC_CLASSLB;
import net.minecraft.obf.MC_CLASSLC;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSMC;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSNC;
import net.minecraft.obf.MC_CLASSPB;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSRB;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASS_B;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSnB;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSpB;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSvB;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSwB;
import net.minecraft.obf.MC_CLASSzA;

public class ClientWorldAccess1_18 extends ClientWorldAccess {
  public static MC_CLASSKB[] mcKBs;
  public MC_CLASSTA mcTA = MC_CLASSTA.MC_METHODGA();
  public FastHashMap fastHashMap = new FastHashMap();
  public MC_CLASShA mchA = new MC_CLASShA(MC_CLASSTB.MC_FIELDFB);
  public MC_CLASShA mchA2 = new MC_CLASShA(MC_CLASSTB.MC_FIELDGB);
  public byte[] bytes = new byte[128];
  public MC_CLASSMB mcMB = new MC_CLASSMB();
  public long address;
  public int index;

  static {
    (mcKBs = new MC_CLASSKB[64])[0] = MC_CLASShB.MC_FIELDbB;
    mcKBs[1] = MC_CLASShB.MC_FIELDcB;
    mcKBs[2] = MC_CLASShB.MC_FIELDdB;
    mcKBs[3] = MC_CLASShB.MC_FIELDeB;
    mcKBs[4] = MC_CLASShB.MC_FIELDfB;
    mcKBs[5] = MC_CLASShB.MC_FIELDgB;
    mcKBs[6] = MC_CLASShB.MC_FIELDhB;
    mcKBs[7] = MC_CLASShB.MC_FIELDiB;
    mcKBs[8] = MC_CLASShB.MC_FIELDjB;
    mcKBs[9] = MC_CLASShB.MC_FIELDkB;
    mcKBs[10] = MC_CLASShB.MC_FIELDlB;
    mcKBs[11] = MC_CLASShB.MC_FIELDmB;
    mcKBs[13] = MC_CLASShB.MC_FIELDnB;
    mcKBs[14] = MC_CLASShB.MC_FIELDoB;
    mcKBs[15] = MC_CLASShB.MC_FIELDpB;
    mcKBs[16] = MC_CLASShB.MC_FIELDqB;
    mcKBs[17] = MC_CLASShB.MC_FIELDrB;
    mcKBs[18] = MC_CLASShB.MC_FIELDsB;
    mcKBs[19] = MC_CLASShB.MC_FIELDtB;
    mcKBs[20] = MC_CLASShB.MC_FIELDuB;
    mcKBs[21] = MC_CLASShB.MC_FIELDvB;
    mcKBs[22] = MC_CLASShB.MC_FIELDwB;
    mcKBs[23] = MC_CLASShB.MC_FIELDxB;
    mcKBs[24] = MC_CLASShB.MC_FIELDyB;
    mcKBs[25] = MC_CLASShB.MC_FIELDzB;
    mcKBs[26] = MC_CLASShB.MC_FIELD1B;
    mcKBs[27] = MC_CLASShB.MC_FIELD2B;
    mcKBs[28] = MC_CLASShB.MC_FIELD3B;
    mcKBs[29] = MC_CLASShB.MC_FIELD4B;
    mcKBs[30] = MC_CLASShB.MC_FIELD5B;
    mcKBs[31] = MC_CLASShB.MC_FIELD6B;
    mcKBs[32] = MC_CLASShB.MC_FIELD7B;
    mcKBs[33] = MC_CLASShB.MC_FIELD8B;
    mcKBs[34] = MC_CLASShB.MC_FIELD9B;
    mcKBs[35] = MC_CLASShB.MC_FIELD0B;
    mcKBs[36] = MC_CLASShB.MC_FIELD$B;
    mcKBs[40] = MC_CLASShB.MC_FIELD_B;
    mcKBs[41] = MC_CLASShB.MC_FIELDAC;
  }

  @Override
  public float createFloat(Object value, Object value2, Object value3) {
    return 0.0F;
  }

  @Override
  public int getInt(Object abstractTexture) {
    return ((MC_CLASS7B) abstractTexture).MC_METHOD5D();
  }

  @Override
  public void execute() {
    this.mcTA.MC_METHODdE().MC_METHODfE(this.mcTA.MC_METHODdE().MC_METHODeE());
  }

  @Override
  public boolean isActive() {
    return this.mcTA.MC_FIELDAA.MC_FIELDYA;
  }

  @Override
  public void applyInt(int intValue, Object abstractClientPlayer) {
    if (abstractClientPlayer instanceof MC_CLASSpA) {
      this.mcTA.MC_FIELDQA.MC_METHOD1A(intValue, (MC_CLASSpA) abstractClientPlayer);
    } else {
      this.mcTA.MC_FIELDQA.MC_METHOD2A(intValue, (MC_CLASSAA) abstractClientPlayer);
    }
  }

  @Override
  public void updateObject(Object uniform, Object matrix4f) {
    ((MC_CLASS7A) uniform).MC_METHODqB((MC_CLASS6A) matrix4f);
  }

  @Override
  public float getFloat(Object entity) {
    return ((MC_CLASSAA) entity).MC_FIELDZA;
  }

  @Override
  public void applyObject(Object entity, float maxUpStep) {
    ((MC_CLASSAA) entity).MC_FIELDZA = maxUpStep;
  }

  @Override
  public boolean matchesObject13(Object entity) {
    return ((MC_CLASSAA) entity).MC_FIELDaA;
  }

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object serverboundContainerClickPacket) {
    MC_CLASS9B serverboundContainerClickPacket2 = (MC_CLASS9B) serverboundContainerClickPacket;
    return new InventoryClickTransaction(
        serverboundContainerClickPacket2.MC_METHOD8D(),
        serverboundContainerClickPacket2.MC_METHOD9D(),
        serverboundContainerClickPacket2.MC_METHOD0D(),
        serverboundContainerClickPacket2.MC_METHOD$D().ordinal(),
        this.mcTA.MC_FIELDPA);
  }

  @Override
  public void updateObject(Object entity, boolean minorHorizontalCollision) {
    ((MC_CLASSAA) entity).MC_FIELDaA = minorHorizontalCollision;
  }

  @Override
  public Object getObject6(Object entity) {
    return ((MC_CLASSAA) entity).MC_METHOD3A();
  }

  @Override
  public boolean matchesObject(Object playerRideableJumping, Object value) {
    return ((MC_CLASSqA) playerRideableJumping).MC_METHOD4A();
  }

  @Override
  public boolean supportsObject(Object entity, Object minecraftValue2) {
    MC_CLASSAA entity2 = (MC_CLASSAA) entity;
    MC_CLASSIA minecraftValue = (MC_CLASSIA) minecraftValue2;
    MC_CLASStA boundingBox = entity2.MC_METHOD5A();
    MC_CLASStA aabb =
        new MC_CLASStA(
                minecraftValue.MC_METHOD6A(),
                boundingBox.MC_FIELDbA,
                minecraftValue.MC_METHOD7A(),
                minecraftValue.MC_METHOD6A() + 1.0,
                boundingBox.MC_FIELDcA,
                minecraftValue.MC_METHOD7A() + 1.0)
            .MC_METHOD8A(1.0E-7);
    return this.mcTA.MC_FIELDQA.MC_METHOD9A(entity2, aabb);
  }

  @Override
  public boolean matchesObject11(Object clientboundSoundPacket) {
    MC_CLASSvA soundEvent = ((MC_CLASSuA) clientboundSoundPacket).MC_METHOD0A();
    return (StringTable.STR_ENTITY_FISHING_BOBBER_SPLASH.matchesString(
        soundEvent.MC_METHOD$A().MC_METHOD_A()));
  }

  @Override
  public void setString(String string) {
    if (string.length() > 0) {
      if (string.charAt(0) != '/') {
        string = "/".concat(String.valueOf(string));
      }

      this.mcTA.MC_FIELDPA.MC_METHODvA(string);
    }
  }

  @Override
  public int createInt(Object minecraftValue2, int intValue) {
    MC_CLASSMA minecraftValue;
    try {
      MC_CLASSzA scoreboard;
      MC_CLASS1A displayObjective;
      if ((scoreboard = (minecraftValue = (MC_CLASSMA) minecraftValue2).MC_METHODdB()) != null
          && (displayObjective = scoreboard.MC_METHODeB(intValue)) != null) {
        String text = minecraftValue.MC_METHODfB().MC_METHODgB();
        MC_CLASS2A orCreatePlayerScore;
        if (scoreboard.MC_METHODhB(text, displayObjective)
            && (orCreatePlayerScore = scoreboard.MC_METHODiB(text, displayObjective)) != null) {
          return orCreatePlayerScore.MC_METHODjB();
        }
      }
    } catch (Exception exception) {
    }

    return -1;
  }

  @Override
  public int buildInt() {
    return this.mcTA.MC_FIELDAA.MC_FIELDGA;
  }

  @Override
  public int createInt() {
    return super.moduleManager.clientSessionStateAdapter.memberAccessorBase37.readInt(
        this.mcTA.MC_METHODkB());
  }

  @Override
  public Object lookupObject(Object entity) {
    return ((MC_CLASSAA) entity).MC_METHODsB();
  }

  @Override
  public boolean isActive2() {
    return this.mcTA.MC_FIELDAA.MC_FIELDhA;
  }

  @Override
  public boolean isActive3() {
    return this.mcTA.MC_FIELDAA.MC_FIELDgC;
  }

  @Override
  public float createFloat() {
    return (float) this.mcTA.MC_FIELDAA.MC_FIELDhC;
  }

  @Override
  public float buildFloat() {
    return MC_CLASSiB.MC_METHODuD(this.mcTA.MC_FIELDPA);
  }

  @Override
  public double getDouble() {
    return this.mcTA.MC_FIELDAA.MC_FIELDYC;
  }

  @Override
  public boolean isActive4() {
    return this.mcTA.MC_FIELDAA.MC_FIELDZC;
  }

  @Override
  public float readFloat() {
    return this.mcTA.MC_FIELDOA.MC_METHOD3B();
  }

  @Override
  public void dispatch() {
    MC_CLASS0A.MC_METHOD4B().MC_METHOD5B();
  }

  @Override
  public void onUpdate() {
    MC_CLASS0A.MC_METHOD4B().MC_METHOD6B();
  }

  @Override
  public void execute2() {
    MC_CLASS0A.MC_METHOD4B().MC_METHODmB().MC_METHODnB().MC_METHOD8B(MC_CLASS0A.MC_METHOD7B());
  }

  @Override
  public int getInt2(Object minecraftValue2) {
    MC_CLASShA minecraftValue;
    int color = -1;
    if ((minecraftValue = (MC_CLASShA) minecraftValue2).MC_METHOD9B() instanceof MC_CLASSEB) {
      int intValue =
          (color = ((MC_CLASSEB) minecraftValue.MC_METHOD9B()).MC_METHOD0B(minecraftValue)) >> 16
              & 0xFF;
      int intValue2 = color >> 8 & 0xFF;
      color = (color & 0xFF) << 16 | intValue2 << 8 | intValue | 0xFF000000;
    }

    return color;
  }

  @Override
  public void applyObject(Object minecraftValue2, int intValue) {
    MC_CLASShA minecraftValue;
    if ((minecraftValue = (MC_CLASShA) minecraftValue2).MC_METHOD9B() instanceof MC_CLASSEB) {
      ((MC_CLASSEB) minecraftValue.MC_METHOD9B()).MC_METHOD$B(minecraftValue, -1);
    }
  }

  @Override
  public int getInt() {
    return this.mcTA.MC_FIELDPA.MC_METHODQA().MC_FIELDVA;
  }

  @Override
  public void setInt(int selected) {
    this.mcTA.MC_FIELDPA.MC_METHODQA().MC_FIELDVA = selected;
  }

  @Override
  public void writeObject(Object friendlyByteBuf, Object packet) {
    ((MC_CLASSFB) packet).MC_METHOD_B((MC_CLASSGB) friendlyByteBuf);
  }

  @Override
  public Object computeObject(Object value, Object value2) {
    this.writeObject(value, value2);
    return value;
  }

  @Override
  public Object findObject(Object entityDataSerializer, Object friendlyByteBuf) {
    return ((MC_CLASSHB) entityDataSerializer).MC_METHODAC((MC_CLASSGB) friendlyByteBuf);
  }

  @Override
  public double getDouble(Object item) {
    if (item instanceof MC_CLASShA) {
      item = ((MC_CLASShA) item).MC_METHOD9B();
    }

    return ((MC_CLASSIB) item).MC_METHODBC();
  }

  @Override
  public boolean checkObject(Object item) {
    if (item instanceof MC_CLASShA) {
      item = ((MC_CLASShA) item).MC_METHOD9B();
    }

    return item instanceof MC_CLASSSB;
  }

  @Override
  public double createDouble(float floatValue, Object value, float floatValue2, float floatValue3) {
    return MC_CLASSJB.MC_METHODCC(floatValue, floatValue2, floatValue3);
  }

  public MC_CLASSKB getMcKB(String text) {
    MC_CLASSKB mcKB;
    if ((mcKB = (MC_CLASSKB) this.fastHashMap.getObject(text)) == null) {
      mcKB = (MC_CLASSKB) MC_CLASSLB.MC_FIELDCB.MC_METHODDC(new MC_CLASSwA(text));
      this.fastHashMap.createObject(text, mcKB);
    }

    return mcKB;
  }

  @Override
  public void applyObject(Object itemStack, FastHashMap fastHashMap2) {
    MC_CLASSMB tag = ((MC_CLASShA) itemStack).MC_METHODEC();
    if (tag != null) {
      MC_CLASSNB enchantments = tag.MC_METHODFC("Enchantments", 10);
      if (enchantments != null) {
        for (int index2 = 0; index2 < enchantments.MC_METHODJC(); index2++) {
          MC_CLASSMB compound = enchantments.MC_METHODGC(index2);
          MC_CLASSKB mcKB = this.getMcKB(compound.MC_METHODHC("id"));
          short shortValue = compound.MC_METHODIC("lvl");
          fastHashMap2.createObject(mcKB, shortValue);
        }
      }
    }
  }

  @Override
  public double parseDouble(Object livingEntity) {
    MC_CLASSvB attributes;
    if ((attributes = ((MC_CLASSNA) livingEntity).MC_METHODTD())
        .MC_METHODUD(MC_CLASSPB.MC_FIELDDB)) {
      MC_CLASSwB attribute = attributes.MC_METHODVD(MC_CLASSPB.MC_FIELDDB);
      double baseValue = attribute.MC_METHODWD();
      attribute.MC_METHODXD(baseValue + 1.0);
      attribute.MC_METHODXD(baseValue);
      return attribute.MC_METHODYD();
    } else {
      return ((MC_CLASSNA) livingEntity).MC_METHODSD(MC_CLASSPB.MC_FIELDDB);
    }
  }

  @Override
  public double createDouble(Object livingEntity) {
    return ((MC_CLASSNA) livingEntity).MC_METHODSD(MC_CLASSPB.MC_FIELDDB);
  }

  @Override
  public Object getObject(Map entries) {
    return entries.get(MC_CLASSPB.MC_FIELDDB);
  }

  @Override
  public double findDouble(Object minecraftValue2) {
    MC_CLASShA minecraftValue = (MC_CLASShA) minecraftValue2;
    double total = this.mcTA.MC_FIELDPA.MC_METHODKC(MC_CLASSPB.MC_FIELDDB);
    Multimap defaultAttributeModifiers;
    Collection items;
    Iterator iterator;
    if ((defaultAttributeModifiers =
                minecraftValue.MC_METHOD9B().MC_METHODLC(MC_CLASSQB.MC_FIELDEB))
            != null
        && (items = defaultAttributeModifiers.get(MC_CLASSPB.MC_FIELDDB)) != null
        && (iterator = items.iterator()).hasNext()) {
      MC_CLASSRB item = (MC_CLASSRB) iterator.next();
      total += item.MC_METHODMC();
    }

    return total;
  }

  @Override
  public Object getObject2(Object itemStack) {
    return ((MC_CLASShA) itemStack).MC_METHODEC();
  }

  @Override
  public double lookupDouble(Object minecraftValue2) {
    MC_CLASShA minecraftValue = (MC_CLASShA) minecraftValue2;
    float floatValue = 1.0F;
    if (minecraftValue.MC_METHOD9B() instanceof MC_CLASSIB) {
      MC_CLASSIB item = (MC_CLASSIB) minecraftValue.MC_METHOD9B();
      floatValue = 1.0F + item.MC_METHODBC();
    } else if (minecraftValue.MC_METHOD9B() instanceof MC_CLASSSB) {
      MC_CLASSSB item2 = (MC_CLASSSB) minecraftValue.MC_METHOD9B();
      floatValue = 1.0F + item2.MC_METHODNC();
    }

    return floatValue;
  }

  @Override
  public int findInt(Object minecraftValue2) {
    MC_CLASShA minecraftValue;
    if ((minecraftValue = (MC_CLASShA) minecraftValue2).MC_METHOD9B() instanceof MC_CLASSVB) {
      MC_CLASSVB item;
      if ((item = (MC_CLASSVB) minecraftValue.MC_METHOD9B()).MC_METHODOC()
          == MC_CLASSXB.MC_FIELDHB) {
        return 5;
      }

      if (item.MC_METHODOC() == MC_CLASSXB.MC_FIELDIB
          || item.MC_METHODOC() == MC_CLASSXB.MC_FIELDJB) {
        return 4;
      }

      if (item.MC_METHODOC() == MC_CLASSXB.MC_FIELDKB) {
        return 3;
      }

      if (item.MC_METHODOC() == MC_CLASSXB.MC_FIELDLB) {
        return 2;
      }

      if (item.MC_METHODOC() == MC_CLASSXB.MC_FIELDMB) {
        return 6;
      }
    } else {
      if (minecraftValue.MC_METHOD9B() instanceof MC_CLASSIB) {
        return (int)
            super.moduleManager.minecraftBridge.minecraftGameBridge.getDouble(
                minecraftValue.MC_METHOD9B());
      }

      if (minecraftValue.MC_METHOD9B() instanceof MC_CLASSYB) {
        if (((MC_CLASSYB) minecraftValue.MC_METHOD9B())
                .MC_METHODQC(minecraftValue, MC_CLASSaB.MC_FIELDNB.MC_METHODPC())
            > this.mchA.MC_METHOD9B().MC_METHODRC(this.mchA, MC_CLASSaB.MC_FIELDNB.MC_METHODPC())) {
          return 6;
        }

        if (minecraftValue.MC_METHOD9B() == MC_CLASSTB.MC_FIELDFB) {
          return 5;
        }

        if (minecraftValue.MC_METHOD9B() == MC_CLASSTB.MC_FIELDOB) {
          return 4;
        }

        if (minecraftValue.MC_METHOD9B() == MC_CLASSTB.MC_FIELDPB) {
          return 2;
        }

        return 1;
      }

      if (minecraftValue.MC_METHOD9B() instanceof MC_CLASSbB) {
        if (((MC_CLASSbB) minecraftValue.MC_METHOD9B())
                .MC_METHODSC(minecraftValue, MC_CLASSaB.MC_FIELDQB.MC_METHODPC())
            > this.mchA2
                .MC_METHOD9B()
                .MC_METHODRC(this.mchA2, MC_CLASSaB.MC_FIELDQB.MC_METHODPC())) {
          return 6;
        }

        if (minecraftValue.MC_METHOD9B() == MC_CLASSTB.MC_FIELDGB) {
          return 5;
        }

        if (minecraftValue.MC_METHOD9B() == MC_CLASSTB.MC_FIELDRB) {
          return 4;
        }

        if (minecraftValue.MC_METHOD9B() == MC_CLASSTB.MC_FIELDSB) {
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
    MC_CLASSGB friendlyByteBuf = new MC_CLASSGB(byteBuf);
    super.moduleManager.minecraftBridge.minecraftGameBridge.writeObject(friendlyByteBuf, value);
    friendlyByteBuf.MC_METHODTC();
    return friendlyByteBuf.MC_METHODTC();
  }

  @Override
  public int parseInt(Object livingEntity) {
    MC_CLASShA useItem;
    MC_CLASSNA livingEntity2;
    return !(useItem = (livingEntity2 = (MC_CLASSNA) livingEntity).MC_METHODUC()).MC_METHODVC()
        ? useItem.MC_METHODWC() - livingEntity2.MC_METHODXC()
        : 0;
  }

  @Override
  public float getFloat() {
    return this.mcTA.MC_METHODYC();
  }

  @Override
  public int createInt(int mcKBIndex, Object itemStack) {
    MC_CLASShA itemStack2 = (MC_CLASShA) itemStack;
    return MC_CLASSiB.MC_METHODpC(mcKBs[mcKBIndex], itemStack2);
  }

  @Override
  public int createInt(Object items, Object damageSource) {
    MC_CLASSjB damageSource2 = (MC_CLASSjB) damageSource;
    return MC_CLASSiB.MC_METHODqC((Iterable) items, damageSource2);
  }

  @Override
  public boolean matchesObject(Object value, int mcKBIndex) {
    return (value == mcKBs[mcKBIndex]);
  }

  @Override
  public void applyString(String text) {
    this.mcTA.MC_FIELDPA.MC_METHODuA(new MC_CLASSkA(text), null);
  }

  @Override
  public void update() {
    MC_CLASS0A.MC_METHODvD();
  }

  @Override
  public Object createObject(Object minecraftValue2) {
    MC_CLASShA minecraftValue;
    if ((minecraftValue = (MC_CLASShA) minecraftValue2).MC_METHOD9B() == MC_CLASSTB.MC_FIELDWC) {
      String text = null;
      MC_CLASSMB tag;
      if ((tag = minecraftValue.MC_METHODEC()) == null) {
        return "player";
      } else {
        if (tag.MC_METHODxD("SkullOwner", 8)) {
          text = tag.MC_METHODHC("SkullOwner");
        } else if (tag.MC_METHODxD("SkullOwner", 10)) {
          if ((tag = tag.MC_METHODyD("SkullOwner")).MC_METHODxD("Name", 8)) {
            text = tag.MC_METHODHC("Name");
          } else if (tag.MC_METHODxD("Id", 11)) {
            int[] intArray = tag.MC_METHODJE("Id");
            StringBuilder builder = new StringBuilder();

            for (int index2 = 0; index2 < MathHelper.createInt(intArray.length, 6); index2++) {
              builder.append(index2);
            }

            return builder.toString();
          }
        }

        return text == null
            ? BlockPosAccess.computeObject(
                super.moduleManager.clientSessionStateAdapter, minecraftValue)
            : text;
      }
    } else {
      return null;
    }
  }

  @Override
  public boolean matchesObject4(Object itemStack) {
    return MC_CLASS3B.MC_METHODzD((MC_CLASShA) itemStack, MC_CLASSTB.MC_FIELDXC);
  }

  @Override
  public int createInt(Object itemStack2) {
    MC_CLASShA itemStack = (MC_CLASShA) itemStack2;
    if (itemStack.MC_METHOD9B() != MC_CLASSTB.MC_FIELDbC) {
      return 0;
    } else {
      MC_CLASS4B potion;
      if ((potion = MC_CLASS5B.MC_METHOD1D(itemStack)) == MC_CLASS6B.MC_FIELDaC) {
        return 0;
      } else {
        for (MC_CLASS_A mobEffectInstance : potion.MC_METHOD2D()) {
          if (RegistryAccessor.supportsInt(6, mobEffectInstance.MC_METHODwB())) {
            return mobEffectInstance.MC_METHOD3D() + 1;
          }
        }

        return 0;
      }
    }
  }

  @Override
  public boolean containsObject(Object item) {
    if (item instanceof MC_CLASShA) {
      item = ((MC_CLASShA) item).MC_METHOD9B();
    }

    return item instanceof MC_CLASSIB;
  }

  @Override
  public boolean matchesObject2(Object item) {
    if (item instanceof MC_CLASShA) {
      item = ((MC_CLASShA) item).MC_METHOD9B();
    }

    return item instanceof MC_CLASSbB;
  }

  @Override
  public boolean isValidObject(Object item) {
    if (item instanceof MC_CLASShA) {
      item = ((MC_CLASShA) item).MC_METHOD9B();
    }

    return item instanceof MC_CLASSVB;
  }

  @Override
  public Object getObject(Object player) {
    return ((MC_CLASSMA) player).MC_METHODzC().MC_METHOD4D(3);
  }

  @Override
  public Object findObject(Object player) {
    return ((MC_CLASSMA) player).MC_METHODzC().MC_METHOD4D(2);
  }

  @Override
  public Object fromObject(Object player) {
    return ((MC_CLASSMA) player).MC_METHODzC().MC_METHOD4D(1);
  }

  @Override
  public Object parseObject(Object player) {
    return ((MC_CLASSMA) player).MC_METHODzC().MC_METHOD4D(0);
  }

  @Override
  public final boolean supportsObject(Object abstractArrow) {
    ((MC_CLASS8B) abstractArrow).MC_METHOD6D(this.mcMB);
    return this.mcMB.MC_METHOD7D("inGround");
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
    this.mcTA.MC_FIELDQA.MC_METHOD_D();
  }

  @Override
  public boolean matchesObject7(Object value) {
    return false;
  }

  @Override
  public void applyObject(Object poseStack) {
    MC_CLASS4A poseStack2 = (MC_CLASS4A) poseStack;
    MC_CLASS_B mainCamera = MC_CLASSTA.MC_METHODGA().MC_FIELDcC.MC_METHODAE();
    poseStack2.MC_METHODDE(MC_CLASSAC.MC_FIELDdC.MC_METHODCE(mainCamera.MC_METHODBE()));
    poseStack2.MC_METHODDE(MC_CLASSAC.MC_FIELDeC.MC_METHODCE(mainCamera.MC_METHODEE() + 180.0F));
  }

  @Override
  public void applyObject(Object framebufferTarget, Object value) {
    int frameBufferId = this.mcTA.MC_METHODGE().MC_FIELDfC;
    if (framebufferTarget instanceof FramebufferTarget) {
      this.mcTA.MC_METHODGE().MC_FIELDfC = ((FramebufferTarget) framebufferTarget).getInt();
    } else if (framebufferTarget instanceof MC_CLASSCC) {
      this.mcTA.MC_METHODGE().MC_FIELDfC = ((MC_CLASSCC) framebufferTarget).MC_FIELDfC;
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

    if (framebufferTarget instanceof MC_CLASSCC) {
      ((MC_CLASSCC) framebufferTarget).MC_METHODHE(true);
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

      this.mcTA.MC_METHODGE().MC_FIELDfC = intValues[0];
      FramebufferAdapter.onBoolean(true);
    }
  }

  @Override
  public void applyEntityVelocityCons(EntityVelocityConsumer entityVelocityConsumer, Object value) {
    MC_CLASSzA scoreboard = this.mcTA.MC_FIELDQA.MC_METHODUE();
    MC_CLASS1A displayObjective = null;
    MC_CLASSEC playersTeam;
    int id;
    if ((playersTeam = scoreboard.MC_METHODWE(this.mcTA.MC_FIELDPA.MC_METHODVE())) != null
        && (id = playersTeam.MC_METHODXE().MC_METHODYE()) >= 0) {
      displayObjective = scoreboard.MC_METHODeB(id + 3);
    }

    MC_CLASS1A objective;
    if ((objective = displayObjective != null ? displayObjective : scoreboard.MC_METHODeB(1))
        != null) {
      for (MC_CLASS2A score : scoreboard.MC_METHODZE(objective)) {
        playersTeam = scoreboard.MC_METHODWE(score.MC_METHODaE());
        MC_CLASSkA textComponent = new MC_CLASSkA(score.MC_METHODaE());
        entityVelocityConsumer.applyObject(playersTeam, textComponent, score.MC_METHODaE(), value);
      }
    }
  }

  @Override
  public Object getObject4(Object guiMessage) {
    return ((MC_CLASSDC) guiMessage).MC_METHODRE();
  }

  @Override
  public Object createObject(Object guiMessage, Object component) {
    MC_CLASSDC guiMessage2 = (MC_CLASSDC) guiMessage;
    MC_CLASSbA component2 = (MC_CLASSbA) component;
    return new MC_CLASSDC(guiMessage2.MC_METHODSE(), component2, guiMessage2.MC_METHODTE());
  }

  @Override
  public Object readObject() {
    return MC_CLASSGC.MC_METHODbE();
  }

  @Override
  public boolean matchesObject12(Object value) {
    return value instanceof MC_CLASSHC;
  }

  @Override
  public int lookupInt(Object value) {
    if (value instanceof MC_CLASSnB) {
      return super.moduleManager.clientSessionStateAdapter.memberAccessorBase22.readInt(value);
    } else {
      throw new ClientRuntimeException(StringTable.STR_NOT_ATTACK_PACKET);
    }
  }

  @Override
  public boolean matchesObject5(Object value) {
    if (value instanceof MC_CLASSnB) {
      return (this.getInt5(value) == 1);
    } else {
      return false;
    }
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    this.mcTA.MC_FIELDPA.MC_METHODgE(MC_CLASSJC.MC_FIELDjC, floatValue, floatValue2);
  }

  @Override
  public int getInt3(Object clientboundEntityEventPacket) {
    MC_CLASSAA entity;
    MC_CLASSpB clientboundEntityEventPacket2;
    return clientboundEntityEventPacket instanceof MC_CLASSpB
            && (entity =
                    (clientboundEntityEventPacket2 = (MC_CLASSpB) clientboundEntityEventPacket)
                        .MC_METHODhE(this.mcTA.MC_FIELDQA))
                != null
            && clientboundEntityEventPacket2.MC_METHODiE() == 2
        ? entity.MC_METHODxC()
        : -1;
  }

  @Override
  public boolean matchesObject6(Object clientboundEntityEventPacket) {
    MC_CLASSpB clientboundEntityEventPacket2;
    return (clientboundEntityEventPacket instanceof MC_CLASSpB
        && (clientboundEntityEventPacket2 = (MC_CLASSpB) clientboundEntityEventPacket)
                .MC_METHODhE(this.mcTA.MC_FIELDQA)
            != null
        && clientboundEntityEventPacket2.MC_METHODiE() == 2);
  }

  @Override
  public boolean matchesObject(Object minecraftValue2) {
    MC_CLASSKC minecraftValue;
    if (minecraftValue2 instanceof MC_CLASSKC) {
      return ((minecraftValue = (MC_CLASSKC) minecraftValue2).MC_METHODjE()
          == MC_CLASSLC.MC_FIELDkC);
    } else {
      return ((MC_CLASSMC) minecraftValue2).MC_METHODkE();
    }
  }

  @Override
  public boolean matchesObject3(Object serverboundPlayerCommandPacket) {
    if (serverboundPlayerCommandPacket instanceof MC_CLASSKC) {
      MC_CLASSKC serverboundPlayerCommandPacket2;
      return (!((serverboundPlayerCommandPacket2 = (MC_CLASSKC) serverboundPlayerCommandPacket)
                  .MC_METHODjE()
              != MC_CLASSLC.MC_FIELDkC
          && serverboundPlayerCommandPacket2.MC_METHODjE() != MC_CLASSLC.MC_FIELDlC));
    } else {
      return super.matchesObject3(serverboundPlayerCommandPacket);
    }
  }

  @Override
  public int readInt() {
    long address2;
    if ((address2 = DoomsDay.getLong()) - this.address > 250L) {
      try {
        this.index =
            super.moduleManager.clientSessionStateAdapter.memberAccessorBase41.readInt(
                MC_CLASSTA.class);
      } catch (Throwable exception) {
        this.index = -1;
      }

      this.address = address2;
    }

    return this.index;
  }

  @Override
  public void setObject2(Object object2) {
    ((MC_CLASSNC) object2).MC_METHODlE(0, false);
  }
}
