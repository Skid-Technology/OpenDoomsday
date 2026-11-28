package com.doomsdayclient.mc.world;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.entity.EntityAttributeBiPredicate;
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
import net.minecraft.obf.MC_CLASS4B;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASS9A;
import net.minecraft.obf.MC_CLASSAC;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSMC;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSNC;
import net.minecraft.obf.MC_CLASSOC;
import net.minecraft.obf.MC_CLASSPB;
import net.minecraft.obf.MC_CLASSPC;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSQC;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSRC;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSSC;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSVC;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASSYC;
import net.minecraft.obf.MC_CLASSZB;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASS_B;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSaC;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASScC;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSdC;
import net.minecraft.obf.MC_CLASSeB;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSfC;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASSgC;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASShC;
import net.minecraft.obf.MC_CLASSiC;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSjC;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSmB;
import net.minecraft.obf.MC_CLASSnB;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSuB;
import net.minecraft.obf.MC_CLASSvB;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSwB;
import net.minecraft.obf.MC_CLASSxA;
import net.minecraft.obf.MC_CLASSyA;

public class ClientWorldAccess1_17 extends ClientWorldAccess {
  public static MC_CLASSYB[] mcYBs;
  public MC_CLASSBA mcBA = MC_CLASSBA.MC_METHODAA();
  public FastHashMap fastHashMap = new FastHashMap();
  public MC_CLASSjA mcjA = new MC_CLASSjA(MC_CLASShB.MC_FIELDKB);
  public MC_CLASSjA mcjA2 = new MC_CLASSjA(MC_CLASShB.MC_FIELDLB);
  public byte[] bytes = new byte[128];
  public MC_CLASSaB mcaB = new MC_CLASSaB();
  public long address;
  public int index;

  static {
    (mcYBs = new MC_CLASSYB[64])[0] = MC_CLASSuB.MC_FIELDgB;
    mcYBs[1] = MC_CLASSuB.MC_FIELDhB;
    mcYBs[2] = MC_CLASSuB.MC_FIELDiB;
    mcYBs[3] = MC_CLASSuB.MC_FIELDjB;
    mcYBs[4] = MC_CLASSuB.MC_FIELDkB;
    mcYBs[5] = MC_CLASSuB.MC_FIELDlB;
    mcYBs[6] = MC_CLASSuB.MC_FIELDmB;
    mcYBs[7] = MC_CLASSuB.MC_FIELDnB;
    mcYBs[8] = MC_CLASSuB.MC_FIELDoB;
    mcYBs[9] = MC_CLASSuB.MC_FIELDpB;
    mcYBs[10] = MC_CLASSuB.MC_FIELDqB;
    mcYBs[11] = MC_CLASSuB.MC_FIELDrB;
    mcYBs[13] = MC_CLASSuB.MC_FIELDsB;
    mcYBs[14] = MC_CLASSuB.MC_FIELDtB;
    mcYBs[15] = MC_CLASSuB.MC_FIELDuB;
    mcYBs[16] = MC_CLASSuB.MC_FIELDvB;
    mcYBs[17] = MC_CLASSuB.MC_FIELDwB;
    mcYBs[18] = MC_CLASSuB.MC_FIELDxB;
    mcYBs[19] = MC_CLASSuB.MC_FIELDyB;
    mcYBs[20] = MC_CLASSuB.MC_FIELDzB;
    mcYBs[21] = MC_CLASSuB.MC_FIELD1B;
    mcYBs[22] = MC_CLASSuB.MC_FIELD2B;
    mcYBs[23] = MC_CLASSuB.MC_FIELD3B;
    mcYBs[24] = MC_CLASSuB.MC_FIELD4B;
    mcYBs[25] = MC_CLASSuB.MC_FIELD5B;
    mcYBs[26] = MC_CLASSuB.MC_FIELD6B;
    mcYBs[27] = MC_CLASSuB.MC_FIELD7B;
    mcYBs[28] = MC_CLASSuB.MC_FIELD8B;
    mcYBs[29] = MC_CLASSuB.MC_FIELD9B;
    mcYBs[30] = MC_CLASSuB.MC_FIELD0B;
    mcYBs[31] = MC_CLASSuB.MC_FIELD$B;
    mcYBs[32] = MC_CLASSuB.MC_FIELD_B;
    mcYBs[33] = MC_CLASSuB.MC_FIELDAC;
    mcYBs[34] = MC_CLASSuB.MC_FIELDBC;
    mcYBs[35] = MC_CLASSuB.MC_FIELDCC;
    mcYBs[36] = MC_CLASSuB.MC_FIELDDC;
    mcYBs[40] = MC_CLASSuB.MC_FIELDEC;
    mcYBs[41] = MC_CLASSuB.MC_FIELDFC;
  }

  @Override
  public float createFloat(Object value, Object value2, Object value3) {
    return 0.0F;
  }

  @Override
  public boolean isActive() {
    return this.mcBA.MC_FIELDBA.MC_FIELDYA;
  }

  @Override
  public void applyInt(int intValue, Object abstractClientPlayer) {
    if (abstractClientPlayer instanceof MC_CLASStA) {
      this.mcBA.MC_FIELDAA.MC_METHOD4A(intValue, (MC_CLASStA) abstractClientPlayer);
    } else {
      this.mcBA.MC_FIELDAA.MC_METHOD5A(intValue, (MC_CLASSCA) abstractClientPlayer);
    }
  }

  @Override
  public void updateObject(Object uniform, Object matrix4f) {
    ((MC_CLASSJB) uniform).MC_METHOD0B((MC_CLASSGB) matrix4f);
  }

  @Override
  public float getFloat(Object entity) {
    return ((MC_CLASSCA) entity).MC_FIELDZA;
  }

  @Override
  public void applyObject(Object entity, float maxUpStep) {
    ((MC_CLASSCA) entity).MC_FIELDZA = maxUpStep;
  }

  @Override
  public Object getObject6(Object entity) {
    return ((MC_CLASSCA) entity).MC_METHOD6A();
  }

  @Override
  public boolean matchesObject(Object playerRideableJumping, Object value) {
    return ((MC_CLASSuA) playerRideableJumping).MC_METHOD7A();
  }

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object serverboundContainerClickPacket) {
    MC_CLASSSC serverboundContainerClickPacket2 = (MC_CLASSSC) serverboundContainerClickPacket;
    return new InventoryClickTransaction(
        serverboundContainerClickPacket2.MC_METHODUE(),
        serverboundContainerClickPacket2.MC_METHODVE(),
        serverboundContainerClickPacket2.MC_METHODWE(),
        serverboundContainerClickPacket2.MC_METHODXE().ordinal(),
        this.mcBA.MC_FIELDQA);
  }

  @Override
  public boolean supportsObject(Object entity, Object minecraftValue2) {
    MC_CLASSCA entity2 = (MC_CLASSCA) entity;
    MC_CLASSNA minecraftValue = (MC_CLASSNA) minecraftValue2;
    MC_CLASSDA boundingBox = entity2.MC_METHOD8A();
    MC_CLASSDA aabb =
        new MC_CLASSDA(
                minecraftValue.MC_METHOD9A(),
                boundingBox.MC_FIELDaA,
                minecraftValue.MC_METHOD0A(),
                minecraftValue.MC_METHOD9A() + 1.0,
                boundingBox.MC_FIELDbA,
                minecraftValue.MC_METHOD0A() + 1.0)
            .MC_METHOD$A(1.0E-7);
    return this.mcBA.MC_FIELDAA.MC_METHOD_A(
        entity2, aabb, EntityAttributeBiPredicate.entityAttributeBiPredicate);
  }

  @Override
  public boolean matchesObject11(Object clientboundSoundPacket) {
    MC_CLASSxA soundEvent = ((MC_CLASSwA) clientboundSoundPacket).MC_METHODAB();
    return (StringTable.STR_ENTITY_FISHING_BOBBER_SPLASH.matchesString(
        soundEvent.MC_METHODBB().MC_METHODCB()));
  }

  @Override
  public int getInt(Object abstractTexture) {
    return ((MC_CLASSQC) abstractTexture).MC_METHODRE();
  }

  @Override
  public int createInt(Object minecraftValue2, int intValue) {
    MC_CLASSQA minecraftValue;
    try {
      MC_CLASS7A scoreboard;
      MC_CLASS8A displayObjective;
      if ((scoreboard = (minecraftValue = (MC_CLASSQA) minecraftValue2).MC_METHODpB()) != null
          && (displayObjective = scoreboard.MC_METHODqB(intValue)) != null) {
        String text = minecraftValue.MC_METHODrB().MC_METHODsB();
        MC_CLASS9A orCreatePlayerScore;
        if (scoreboard.MC_METHODtB(text, displayObjective)
            && (orCreatePlayerScore = scoreboard.MC_METHODuB(text, displayObjective)) != null) {
          return orCreatePlayerScore.MC_METHODvB();
        }
      }
    } catch (Exception exception) {
    }

    return -1;
  }

  @Override
  public void setString(String string) {
    if (string.length() > 0) {
      if (string.charAt(0) != '/') {
        string = "/".concat(String.valueOf(string));
      }

      this.mcBA.MC_FIELDQA.MC_METHODxA(string);
    }
  }

  @Override
  public int buildInt() {
    return this.mcBA.MC_FIELDBA.MC_FIELDHA;
  }

  @Override
  public int createInt() {
    return super.moduleManager.clientSessionStateAdapter.memberAccessorBase37.readInt(
        this.mcBA.MC_METHODxB());
  }

  @Override
  public Object lookupObject(Object entity) {
    return ((MC_CLASSCA) entity).MC_METHODAC();
  }

  @Override
  public boolean isActive2() {
    return this.mcBA.MC_FIELDBA.MC_FIELDmA;
  }

  @Override
  public boolean isActive3() {
    return this.mcBA.MC_FIELDBA.MC_FIELDqC;
  }

  @Override
  public float createFloat() {
    return (float) this.mcBA.MC_FIELDBA.MC_FIELDrC;
  }

  @Override
  public void execute() {
    this.mcBA.MC_METHOD3E().MC_METHOD5E(this.mcBA.MC_METHOD3E().MC_METHOD4E());
  }

  @Override
  public double getDouble() {
    return this.mcBA.MC_FIELDBA.MC_FIELDiC;
  }

  @Override
  public boolean isActive4() {
    return this.mcBA.MC_FIELDBA.MC_FIELDjC;
  }

  @Override
  public float readFloat() {
    return this.mcBA.MC_FIELDPA.MC_METHODHC();
  }

  @Override
  public void dispatch() {
    MC_CLASSPB.MC_METHODIC().MC_METHODJC();
  }

  @Override
  public void onUpdate() {
    MC_CLASSPB.MC_METHODIC().MC_METHODKC();
  }

  @Override
  public void execute2() {
    MC_CLASSPB.MC_METHODIC().MC_METHOD6B().MC_METHOD7B().MC_METHODMC(MC_CLASSPB.MC_METHODLC());
  }

  @Override
  public int getInt2(Object minecraftValue2) {
    MC_CLASSjA minecraftValue;
    int color = -1;
    if ((minecraftValue = (MC_CLASSjA) minecraftValue2).MC_METHODNC() instanceof MC_CLASSSB) {
      int intValue =
          (color = ((MC_CLASSSB) minecraftValue.MC_METHODNC()).MC_METHODOC(minecraftValue)) >> 16
              & 0xFF;
      int intValue2 = color >> 8 & 0xFF;
      color = (color & 0xFF) << 16 | intValue2 << 8 | intValue | 0xFF000000;
    }

    return color;
  }

  @Override
  public void applyObject(Object minecraftValue2, int intValue) {
    MC_CLASSjA minecraftValue;
    if ((minecraftValue = (MC_CLASSjA) minecraftValue2).MC_METHODNC() instanceof MC_CLASSSB) {
      ((MC_CLASSSB) minecraftValue.MC_METHODNC()).MC_METHODPC(minecraftValue, -1);
    }
  }

  @Override
  public float buildFloat() {
    return MC_CLASSvB.MC_METHODHE(this.mcBA.MC_FIELDQA);
  }

  @Override
  public void writeObject(Object friendlyByteBuf, Object packet) {
    ((MC_CLASSTB) packet).MC_METHODQC((MC_CLASSUB) friendlyByteBuf);
  }

  @Override
  public Object computeObject(Object value, Object value2) {
    this.writeObject(value, value2);
    return value;
  }

  @Override
  public Object findObject(Object entityDataSerializer, Object friendlyByteBuf) {
    return ((MC_CLASSVB) entityDataSerializer).MC_METHODRC((MC_CLASSUB) friendlyByteBuf);
  }

  @Override
  public double getDouble(Object item) {
    if (item instanceof MC_CLASSjA) {
      item = ((MC_CLASSjA) item).MC_METHODNC();
    }

    return ((MC_CLASSWB) item).MC_METHODSC();
  }

  @Override
  public double createDouble(float floatValue, Object value, float floatValue2, float floatValue3) {
    return MC_CLASSXB.MC_METHODTC(floatValue, floatValue2, floatValue3);
  }

  public MC_CLASSYB getMcYB(String text) {
    MC_CLASSYB mcYB;
    if ((mcYB = (MC_CLASSYB) this.fastHashMap.getObject(text)) == null) {
      mcYB = (MC_CLASSYB) MC_CLASSZB.MC_FIELDHB.MC_METHODUC(new MC_CLASSyA(text));
      this.fastHashMap.createObject(text, mcYB);
    }

    return mcYB;
  }

  @Override
  public void applyObject(Object itemStack, FastHashMap fastHashMap2) {
    MC_CLASSaB tag = ((MC_CLASSjA) itemStack).MC_METHODVC();
    if (tag != null) {
      MC_CLASSbB enchantments = tag.MC_METHODWC("Enchantments", 10);
      if (enchantments != null) {
        for (int index2 = 0; index2 < enchantments.MC_METHODaC(); index2++) {
          MC_CLASSaB compound = enchantments.MC_METHODXC(index2);
          MC_CLASSYB mcYB = this.getMcYB(compound.MC_METHODYC("id"));
          short shortValue = compound.MC_METHODZC("lvl");
          fastHashMap2.createObject(mcYB, shortValue);
        }
      }
    }
  }

  @Override
  public double parseDouble(Object livingEntity) {
    MC_CLASS_B attributes;
    if ((attributes = ((MC_CLASSRA) livingEntity).MC_METHODoD())
        .MC_METHODpD(MC_CLASSdB.MC_FIELDIB)) {
      MC_CLASSAC attribute = attributes.MC_METHODqD(MC_CLASSdB.MC_FIELDIB);
      double baseValue = attribute.MC_METHODrD();
      attribute.MC_METHODsD(baseValue + 1.0);
      attribute.MC_METHODsD(baseValue);
      return attribute.MC_METHODtD();
    } else {
      return ((MC_CLASSRA) livingEntity).MC_METHODnD(MC_CLASSdB.MC_FIELDIB);
    }
  }

  @Override
  public double createDouble(Object livingEntity) {
    return ((MC_CLASSRA) livingEntity).MC_METHODnD(MC_CLASSdB.MC_FIELDIB);
  }

  @Override
  public Object getObject(Map entries) {
    return entries.get(MC_CLASSdB.MC_FIELDIB);
  }

  @Override
  public double findDouble(Object minecraftValue2) {
    MC_CLASSjA minecraftValue = (MC_CLASSjA) minecraftValue2;
    double total = this.mcBA.MC_FIELDQA.MC_METHODbC(MC_CLASSdB.MC_FIELDIB);
    Multimap defaultAttributeModifiers;
    Collection items;
    Iterator iterator;
    if ((defaultAttributeModifiers =
                minecraftValue.MC_METHODNC().MC_METHODcC(MC_CLASSeB.MC_FIELDJB))
            != null
        && (items = defaultAttributeModifiers.get(MC_CLASSdB.MC_FIELDIB)) != null
        && (iterator = items.iterator()).hasNext()) {
      MC_CLASSfB item = (MC_CLASSfB) iterator.next();
      total += item.MC_METHODdC();
    }

    return total;
  }

  @Override
  public Object getObject2(Object itemStack) {
    return ((MC_CLASSjA) itemStack).MC_METHODVC();
  }

  @Override
  public double lookupDouble(Object minecraftValue2) {
    MC_CLASSjA minecraftValue = (MC_CLASSjA) minecraftValue2;
    float floatValue = 1.0F;
    if (minecraftValue.MC_METHODNC() instanceof MC_CLASSWB) {
      MC_CLASSWB item = (MC_CLASSWB) minecraftValue.MC_METHODNC();
      floatValue = 1.0F + item.MC_METHODSC();
    } else if (minecraftValue.MC_METHODNC() instanceof MC_CLASSgB) {
      MC_CLASSgB item2 = (MC_CLASSgB) minecraftValue.MC_METHODNC();
      floatValue = 1.0F + item2.MC_METHODeC();
    }

    return floatValue;
  }

  @Override
  public int findInt(Object minecraftValue2) {
    MC_CLASSjA minecraftValue;
    if ((minecraftValue = (MC_CLASSjA) minecraftValue2).MC_METHODNC() instanceof MC_CLASSjB) {
      MC_CLASSjB item;
      if ((item = (MC_CLASSjB) minecraftValue.MC_METHODNC()).MC_METHODfC()
          == MC_CLASSlB.MC_FIELDMB) {
        return 5;
      }

      if (item.MC_METHODfC() == MC_CLASSlB.MC_FIELDNB
          || item.MC_METHODfC() == MC_CLASSlB.MC_FIELDOB) {
        return 4;
      }

      if (item.MC_METHODfC() == MC_CLASSlB.MC_FIELDPB) {
        return 3;
      }

      if (item.MC_METHODfC() == MC_CLASSlB.MC_FIELDQB) {
        return 2;
      }

      if (item.MC_METHODfC() == MC_CLASSlB.MC_FIELDRB) {
        return 6;
      }
    } else {
      if (minecraftValue.MC_METHODNC() instanceof MC_CLASSWB) {
        return (int)
            super.moduleManager.minecraftBridge.minecraftGameBridge.getDouble(
                minecraftValue.MC_METHODNC());
      }

      if (minecraftValue.MC_METHODNC() instanceof MC_CLASSmB) {
        if (((MC_CLASSmB) minecraftValue.MC_METHODNC())
                .MC_METHODgC(minecraftValue, MC_CLASSIB.MC_FIELDSB.MC_METHOD9B())
            > this.mcjA.MC_METHODNC().MC_METHODhC(this.mcjA, MC_CLASSIB.MC_FIELDSB.MC_METHOD9B())) {
          return 6;
        }

        if (minecraftValue.MC_METHODNC() == MC_CLASShB.MC_FIELDKB) {
          return 5;
        }

        if (minecraftValue.MC_METHODNC() == MC_CLASShB.MC_FIELDTB) {
          return 4;
        }

        if (minecraftValue.MC_METHODNC() == MC_CLASShB.MC_FIELDUB) {
          return 2;
        }

        return 1;
      }

      if (minecraftValue.MC_METHODNC() instanceof MC_CLASSnB) {
        if (((MC_CLASSnB) minecraftValue.MC_METHODNC())
                .MC_METHODiC(minecraftValue, MC_CLASSIB.MC_FIELDVB.MC_METHOD9B())
            > this.mcjA2
                .MC_METHODNC()
                .MC_METHODhC(this.mcjA2, MC_CLASSIB.MC_FIELDVB.MC_METHOD9B())) {
          return 6;
        }

        if (minecraftValue.MC_METHODNC() == MC_CLASShB.MC_FIELDLB) {
          return 5;
        }

        if (minecraftValue.MC_METHODNC() == MC_CLASShB.MC_FIELDWB) {
          return 4;
        }

        if (minecraftValue.MC_METHODNC() == MC_CLASShB.MC_FIELDXB) {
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
    MC_CLASSUB friendlyByteBuf = new MC_CLASSUB(byteBuf);
    super.moduleManager.minecraftBridge.minecraftGameBridge.writeObject(friendlyByteBuf, value);
    friendlyByteBuf.MC_METHODmC();
    return friendlyByteBuf.MC_METHODmC();
  }

  @Override
  public int parseInt(Object livingEntity) {
    MC_CLASSjA useItem;
    MC_CLASSRA livingEntity2;
    return !(useItem = (livingEntity2 = (MC_CLASSRA) livingEntity).MC_METHODnC()).MC_METHODoC()
        ? useItem.MC_METHODpC() - livingEntity2.MC_METHODqC()
        : 0;
  }

  @Override
  public float getFloat() {
    return this.mcBA.MC_METHODrC();
  }

  @Override
  public int createInt(int mcYBIndex, Object itemStack) {
    MC_CLASSjA itemStack2 = (MC_CLASSjA) itemStack;
    return MC_CLASSvB.MC_METHOD9C(mcYBs[mcYBIndex], itemStack2);
  }

  @Override
  public int createInt(Object items, Object damageSource) {
    MC_CLASSwB damageSource2 = (MC_CLASSwB) damageSource;
    return MC_CLASSvB.MC_METHOD0C((Iterable) items, damageSource2);
  }

  @Override
  public boolean matchesObject(Object value, int mcYBIndex) {
    return (value == mcYBs[mcYBIndex]);
  }

  @Override
  public void applyString(String text) {
    this.mcBA.MC_FIELDQA.MC_METHODvA(new MC_CLASSmA(text), null);
  }

  @Override
  public void update() {
    MC_CLASSPB.MC_METHODIE();
  }

  @Override
  public Object createObject(Object minecraftValue2) {
    MC_CLASSjA minecraftValue;
    if ((minecraftValue = (MC_CLASSjA) minecraftValue2).MC_METHODNC() == MC_CLASShB.MC_FIELDgC) {
      String text = null;
      MC_CLASSaB tag;
      if ((tag = minecraftValue.MC_METHODVC()) == null) {
        return "player";
      } else {
        if (tag.MC_METHODKE("SkullOwner", 8)) {
          text = tag.MC_METHODYC("SkullOwner");
        } else if (tag.MC_METHODKE("SkullOwner", 10)) {
          if ((tag = tag.MC_METHODLE("SkullOwner")).MC_METHODKE("Name", 8)) {
            text = tag.MC_METHODYC("Name");
          } else if (tag.MC_METHODKE("Id", 11)) {
            int[] intArray = tag.MC_METHODiE("Id");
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
    return MC_CLASSMC.MC_METHODME((MC_CLASSjA) itemStack, MC_CLASShB.MC_FIELDhC);
  }

  @Override
  public int createInt(Object itemStack2) {
    MC_CLASSjA itemStack = (MC_CLASSjA) itemStack2;
    if (itemStack.MC_METHODNC() != MC_CLASShB.MC_FIELDlC) {
      return 0;
    } else {
      MC_CLASSNC potion;
      if ((potion = MC_CLASSOC.MC_METHODNE(itemStack)) == MC_CLASSPC.MC_FIELDkC) {
        return 0;
      } else {
        for (MC_CLASSMB mobEffectInstance : potion.MC_METHODOE()) {
          if (RegistryAccessor.supportsInt(6, mobEffectInstance.MC_METHODBC())) {
            return mobEffectInstance.MC_METHODPE() + 1;
          }
        }

        return 0;
      }
    }
  }

  @Override
  public boolean containsObject(Object item) {
    if (item instanceof MC_CLASSjA) {
      item = ((MC_CLASSjA) item).MC_METHODNC();
    }

    return item instanceof MC_CLASSWB;
  }

  @Override
  public boolean checkObject(Object item) {
    if (item instanceof MC_CLASSjA) {
      item = ((MC_CLASSjA) item).MC_METHODNC();
    }

    return item instanceof MC_CLASSgB;
  }

  @Override
  public boolean isValidObject(Object item) {
    if (item instanceof MC_CLASSjA) {
      item = ((MC_CLASSjA) item).MC_METHODNC();
    }

    return item instanceof MC_CLASSjB;
  }

  @Override
  public int getInt() {
    return this.mcBA.MC_FIELDQA.MC_METHODRA().MC_FIELDVA;
  }

  @Override
  public void setInt(int selected) {
    this.mcBA.MC_FIELDQA.MC_METHODRA().MC_FIELDVA = selected;
  }

  @Override
  public boolean matchesObject2(Object item) {
    if (item instanceof MC_CLASSjA) {
      item = ((MC_CLASSjA) item).MC_METHODNC();
    }

    return item instanceof MC_CLASSnB;
  }

  @Override
  public Object getObject(Object player) {
    return ((MC_CLASSQA) player).MC_METHODID().MC_METHODQE(3);
  }

  @Override
  public Object findObject(Object player) {
    return ((MC_CLASSQA) player).MC_METHODID().MC_METHODQE(2);
  }

  @Override
  public Object fromObject(Object player) {
    return ((MC_CLASSQA) player).MC_METHODID().MC_METHODQE(1);
  }

  @Override
  public Object parseObject(Object player) {
    return ((MC_CLASSQA) player).MC_METHODID().MC_METHODQE(0);
  }

  @Override
  public final boolean supportsObject(Object abstractArrow) {
    ((MC_CLASSRC) abstractArrow).MC_METHODSE(this.mcaB);
    return this.mcaB.MC_METHODTE("inGround");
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
    this.mcBA.MC_FIELDAA.MC_METHODYE();
  }

  @Override
  public boolean matchesObject7(Object value) {
    return false;
  }

  @Override
  public void applyObject(Object poseStack) {
    MC_CLASSEB poseStack2 = (MC_CLASSEB) poseStack;
    MC_CLASSVC mainCamera = MC_CLASSBA.MC_METHODAA().MC_FIELDmC.MC_METHODZE();
    poseStack2.MC_METHODcE(MC_CLASSWC.MC_FIELDnC.MC_METHODbE(mainCamera.MC_METHODaE()));
    poseStack2.MC_METHODcE(MC_CLASSWC.MC_FIELDoC.MC_METHODbE(mainCamera.MC_METHODdE() + 180.0F));
  }

  @Override
  public void applyObject(Object framebufferTarget, Object value) {
    int frameBufferId = this.mcBA.MC_METHODfE().MC_FIELDpC;
    if (framebufferTarget instanceof FramebufferTarget) {
      this.mcBA.MC_METHODfE().MC_FIELDpC = ((FramebufferTarget) framebufferTarget).getInt();
    } else if (framebufferTarget instanceof MC_CLASSYC) {
      this.mcBA.MC_METHODfE().MC_FIELDpC = ((MC_CLASSYC) framebufferTarget).MC_FIELDpC;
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

    if (framebufferTarget instanceof MC_CLASSYC) {
      ((MC_CLASSYC) framebufferTarget).MC_METHODgE(true);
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

      this.mcBA.MC_METHODfE().MC_FIELDpC = intValues[0];
      FramebufferAdapter.onBoolean(true);
    }
  }

  @Override
  public void applyEntityVelocityCons(EntityVelocityConsumer entityVelocityConsumer, Object value) {
    MC_CLASS7A scoreboard = this.mcBA.MC_FIELDAA.MC_METHODtE();
    MC_CLASS8A displayObjective = null;
    MC_CLASSaC playersTeam;
    int id;
    if ((playersTeam = scoreboard.MC_METHODvE(this.mcBA.MC_FIELDQA.MC_METHODuE())) != null
        && (id = playersTeam.MC_METHODwE().MC_METHODxE()) >= 0) {
      displayObjective = scoreboard.MC_METHODqB(id + 3);
    }

    MC_CLASS8A objective;
    if ((objective = displayObjective != null ? displayObjective : scoreboard.MC_METHODqB(1))
        != null) {
      for (MC_CLASS9A score : scoreboard.MC_METHODyE(objective)) {
        playersTeam = scoreboard.MC_METHODvE(score.MC_METHODzE());
        MC_CLASSmA textComponent = new MC_CLASSmA(score.MC_METHODzE());
        entityVelocityConsumer.applyObject(playersTeam, textComponent, score.MC_METHODzE(), value);
      }
    }
  }

  @Override
  public Object getObject4(Object guiMessage) {
    return ((MC_CLASSZC) guiMessage).MC_METHODqE();
  }

  @Override
  public Object createObject(Object guiMessage, Object component) {
    MC_CLASSZC guiMessage2 = (MC_CLASSZC) guiMessage;
    MC_CLASSdA component2 = (MC_CLASSdA) component;
    return new MC_CLASSZC(guiMessage2.MC_METHODrE(), component2, guiMessage2.MC_METHODsE());
  }

  @Override
  public Object readObject() {
    return MC_CLASScC.MC_METHOD1E();
  }

  @Override
  public boolean matchesObject12(Object value) {
    return value instanceof MC_CLASSdC;
  }

  @Override
  public int lookupInt(Object value) {
    if (value instanceof MC_CLASS4B) {
      return super.moduleManager.clientSessionStateAdapter.memberAccessorBase22.readInt(value);
    } else {
      throw new ClientRuntimeException(StringTable.STR_NOT_ATTACK_PACKET);
    }
  }

  @Override
  public boolean matchesObject5(Object value) {
    if (value instanceof MC_CLASS4B) {
      return (this.getInt5(value) == 1);
    } else {
      return false;
    }
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    this.mcBA.MC_FIELDQA.MC_METHOD6E(MC_CLASSfC.MC_FIELDtC, floatValue, floatValue2);
  }

  @Override
  public int getInt3(Object clientboundEntityEventPacket) {
    MC_CLASSCA entity;
    MC_CLASS6B clientboundEntityEventPacket2;
    return clientboundEntityEventPacket instanceof MC_CLASS6B
            && (entity =
                    (clientboundEntityEventPacket2 = (MC_CLASS6B) clientboundEntityEventPacket)
                        .MC_METHOD7E(this.mcBA.MC_FIELDAA))
                != null
            && clientboundEntityEventPacket2.MC_METHOD8E() == 2
        ? entity.MC_METHODGD()
        : -1;
  }

  @Override
  public boolean matchesObject6(Object clientboundEntityEventPacket) {
    MC_CLASS6B clientboundEntityEventPacket2;
    return (clientboundEntityEventPacket instanceof MC_CLASS6B
        && (clientboundEntityEventPacket2 = (MC_CLASS6B) clientboundEntityEventPacket)
                .MC_METHOD7E(this.mcBA.MC_FIELDAA)
            != null
        && clientboundEntityEventPacket2.MC_METHOD8E() == 2);
  }

  @Override
  public boolean matchesObject(Object minecraftValue2) {
    MC_CLASSgC minecraftValue;
    if (minecraftValue2 instanceof MC_CLASSgC) {
      return ((minecraftValue = (MC_CLASSgC) minecraftValue2).MC_METHOD9E()
          == MC_CLASShC.MC_FIELDuC);
    } else {
      return ((MC_CLASSiC) minecraftValue2).MC_METHOD0E();
    }
  }

  @Override
  public boolean matchesObject3(Object serverboundPlayerCommandPacket) {
    if (serverboundPlayerCommandPacket instanceof MC_CLASSgC) {
      MC_CLASSgC serverboundPlayerCommandPacket2;
      return (!((serverboundPlayerCommandPacket2 = (MC_CLASSgC) serverboundPlayerCommandPacket)
                  .MC_METHOD9E()
              != MC_CLASShC.MC_FIELDuC
          && serverboundPlayerCommandPacket2.MC_METHOD9E() != MC_CLASShC.MC_FIELDvC));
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
                MC_CLASSBA.class);
      } catch (Throwable exception) {
        this.index = -1;
      }

      this.address = address2;
    }

    return this.index;
  }

  @Override
  public void setObject2(Object object2) {
    ((MC_CLASSjC) object2).MC_METHOD$E(0, false);
  }
}
