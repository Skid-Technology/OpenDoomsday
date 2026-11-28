package com.doomsdayclient.mc.packet;

import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.entity.EntityVelocityConsumer;
import com.doomsdayclient.mc.inventory.InventoryClickTransaction;
import com.doomsdayclient.mc.registry.RegistryAccessor;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.math.MathHelper;
import com.google.common.collect.Multimap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS2B;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS5A;
import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSRB;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSZB;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASScB;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSmB;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSnB;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSqB;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSsB;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASStB;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSuB;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSvB;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSxA;
import net.minecraft.obf.MC_CLASSyA;
import net.minecraft.obf.MC_CLASSyB;
import net.minecraft.obf.MC_CLASSzA;
import net.minecraft.obf.MC_CLASSzB;
import org.joml.Matrix4f;

public class AttackPacketAccess1_20 extends AttackPacketAccess {
  public MC_CLASSAA mcAA2 = MC_CLASSAA.MC_METHODAA();
  public static MC_CLASSxA[] mcxAs;
  public FastHashMap fastHashMap = new FastHashMap();
  public MC_CLASSrA mcrA = new MC_CLASSrA(MC_CLASS6A.MC_FIELDwA);
  public MC_CLASSrA mcrA2 = new MC_CLASSrA(MC_CLASS6A.MC_FIELDxA);
  public MC_CLASSyA mcyA = new MC_CLASSyA();

  static {
    (mcxAs = new MC_CLASSxA[64])[0] = MC_CLASSQB.MC_FIELDJB;
    mcxAs[1] = MC_CLASSQB.MC_FIELDKB;
    mcxAs[2] = MC_CLASSQB.MC_FIELDLB;
    mcxAs[3] = MC_CLASSQB.MC_FIELDMB;
    mcxAs[4] = MC_CLASSQB.MC_FIELDNB;
    mcxAs[5] = MC_CLASSQB.MC_FIELDOB;
    mcxAs[6] = MC_CLASSQB.MC_FIELDPB;
    mcxAs[7] = MC_CLASSQB.MC_FIELDQB;
    mcxAs[8] = MC_CLASSQB.MC_FIELDRB;
    mcxAs[9] = MC_CLASSQB.MC_FIELDSB;
    mcxAs[10] = MC_CLASSQB.MC_FIELDTB;
    mcxAs[11] = MC_CLASSQB.MC_FIELDUB;
    mcxAs[12] = MC_CLASSQB.MC_FIELDVB;
    mcxAs[13] = MC_CLASSQB.MC_FIELDWB;
    mcxAs[14] = MC_CLASSQB.MC_FIELDXB;
    mcxAs[15] = MC_CLASSQB.MC_FIELDYB;
    mcxAs[16] = MC_CLASSQB.MC_FIELDZB;
    mcxAs[17] = MC_CLASSQB.MC_FIELDaB;
    mcxAs[18] = MC_CLASSQB.MC_FIELDbB;
    mcxAs[19] = MC_CLASSQB.MC_FIELDcB;
    mcxAs[20] = MC_CLASSQB.MC_FIELDdB;
    mcxAs[21] = MC_CLASSQB.MC_FIELDeB;
    mcxAs[22] = MC_CLASSQB.MC_FIELDfB;
    mcxAs[23] = MC_CLASSQB.MC_FIELDgB;
    mcxAs[24] = MC_CLASSQB.MC_FIELDhB;
    mcxAs[25] = MC_CLASSQB.MC_FIELDiB;
    mcxAs[26] = MC_CLASSQB.MC_FIELDjB;
    mcxAs[27] = MC_CLASSQB.MC_FIELDkB;
    mcxAs[28] = MC_CLASSQB.MC_FIELDlB;
    mcxAs[29] = MC_CLASSQB.MC_FIELDmB;
    mcxAs[30] = MC_CLASSQB.MC_FIELDnB;
    mcxAs[31] = MC_CLASSQB.MC_FIELDoB;
    mcxAs[32] = MC_CLASSQB.MC_FIELDpB;
    mcxAs[33] = MC_CLASSQB.MC_FIELDqB;
    mcxAs[34] = MC_CLASSQB.MC_FIELDrB;
    mcxAs[35] = MC_CLASSQB.MC_FIELDsB;
    mcxAs[36] = MC_CLASSQB.MC_FIELDtB;
    mcxAs[40] = MC_CLASSQB.MC_FIELDuB;
    mcxAs[41] = MC_CLASSQB.MC_FIELDvB;
  }

  @Override
  public int getInt(Object abstractTexture) {
    return ((MC_CLASSfB) abstractTexture).MC_METHODbC();
  }

  @Override
  public boolean isActive() {
    return this.mcAA2.MC_FIELDAA.MC_FIELDBA;
  }

  @Override
  public void applyObject(Object entity, float floatValue) {
    ((MC_CLASSEA) entity).MC_METHODvA(floatValue);
  }

  @Override
  public void applyInt(int intValue, Object abstractClientPlayer) {
    if (abstractClientPlayer instanceof MC_CLASSCA) {
      this.mcAA2.MC_FIELDCA.MC_METHODBA(intValue, (MC_CLASSCA) abstractClientPlayer);
    } else {
      this.mcAA2.MC_FIELDCA.MC_METHODCA(intValue, (MC_CLASSEA) abstractClientPlayer);
    }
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
        .MC_METHODDA(
            doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, intValue, false);
  }

  @Override
  public float createFloat(Object value, Object value2, Object value3) {
    return 0.0F;
  }

  @Override
  public int createInt(Object itemStack2, int intValue) {
    MC_CLASSFA itemStack;
    try {
      MC_CLASSGA scoreboard;
      MC_CLASSHA displayObjective;
      if ((scoreboard = (itemStack = (MC_CLASSFA) itemStack2).MC_METHODEA()) != null
          && (displayObjective = scoreboard.MC_METHODFA(intValue)) != null) {
        String text = itemStack.MC_METHODGA().MC_METHODHA();
        MC_CLASSJA orCreatePlayerScore;
        if (scoreboard.MC_METHODIA(text, displayObjective)
            && (orCreatePlayerScore = scoreboard.MC_METHODJA(text, displayObjective)) != null) {
          return orCreatePlayerScore.MC_METHODKA();
        }
      }
    } catch (Exception exception) {
    }

    return -1;
  }

  @Override
  public Object lookupObject(Object entity) {
    return ((MC_CLASSEA) entity).MC_METHODsA();
  }

  @Override
  public void execute() {
    this.mcAA2.MC_METHODcA().MC_METHODGD(this.mcAA2.MC_METHODcA().MC_METHODFD());
  }

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object serverboundContainerClickPacket) {
    MC_CLASSiB serverboundContainerClickPacket2 = (MC_CLASSiB) serverboundContainerClickPacket;
    return new InventoryClickTransaction(
        serverboundContainerClickPacket2.MC_METHODgC(),
        serverboundContainerClickPacket2.MC_METHODhC(),
        serverboundContainerClickPacket2.MC_METHODiC(),
        serverboundContainerClickPacket2.MC_METHODjC().ordinal(),
        this.mcAA2.MC_FIELDGA);
  }

  @Override
  public int getInt() {
    return this.mcAA2.MC_FIELDGA.MC_METHODcC().MC_FIELD4B;
  }

  @Override
  public void setInt(int selected) {
    this.mcAA2.MC_FIELDGA.MC_METHODcC().MC_FIELD4B = selected;
  }

  @Override
  public float buildFloat() {
    return MC_CLASSFB.MC_METHODRC(this.mcAA2.MC_FIELDGA);
  }

  @Override
  public void setString(String string) {
    if (string.length() > 0) {
      if (string.charAt(0) == '/') {
        string = string.substring(1);
      }

      this.mcAA2.MC_FIELDGA.MC_FIELDHA.MC_METHODNC(string);
    }
  }

  @Override
  public float readFloat() {
    return this.mcAA2.MC_FIELDsA.MC_METHOD2A();
  }

  @Override
  public void dispatch() {
    MC_CLASSoA.MC_METHOD3A().MC_METHOD4A();
  }

  @Override
  public void onUpdate() {
    MC_CLASSoA.MC_METHOD3A().MC_METHOD5A();
  }

  @Override
  public void execute2() {
    MC_CLASSoA.MC_METHOD3A().MC_METHOD6A().MC_METHOD7A().set(MC_CLASSoA.MC_METHOD8A());
  }

  @Override
  public int getInt2(Object itemStack2) {
    MC_CLASSrA itemStack;
    int color = -1;
    if ((itemStack = (MC_CLASSrA) itemStack2).MC_METHOD9A() instanceof MC_CLASStA) {
      int intValue =
          (color = ((MC_CLASStA) itemStack.MC_METHOD9A()).MC_METHOD0A(itemStack)) >> 16 & 0xFF;
      int intValue2 = color >> 8 & 0xFF;
      color = (color & 0xFF) << 16 | intValue2 << 8 | intValue | 0xFF000000;
    }

    return color;
  }

  @Override
  public void applyObject(Object itemStack2, int intValue) {
    MC_CLASSrA itemStack;
    if ((itemStack = (MC_CLASSrA) itemStack2).MC_METHOD9A() instanceof MC_CLASStA) {
      ((MC_CLASStA) itemStack.MC_METHOD9A()).MC_METHOD$A(itemStack, -1);
    }
  }

  @Override
  public void writeObject(Object friendlyByteBuf, Object packet) {
    ((MC_CLASSNA) packet).MC_METHOD_A((MC_CLASSKA) friendlyByteBuf);
  }

  @Override
  public Object computeObject(Object value, Object value2) {
    this.writeObject(value, value2);
    return value;
  }

  @Override
  public Object findObject(Object entityDataSerializer, Object friendlyByteBuf) {
    return ((MC_CLASSuA) entityDataSerializer).MC_METHODAB((MC_CLASSKA) friendlyByteBuf);
  }

  @Override
  public double getDouble(Object item) {
    if (item instanceof MC_CLASSrA) {
      item = ((MC_CLASSrA) item).MC_METHOD9A();
    }

    return ((MC_CLASSvA) item).MC_METHODBB();
  }

  @Override
  public boolean checkObject(Object item) {
    if (item instanceof MC_CLASSrA) {
      item = ((MC_CLASSrA) item).MC_METHOD9A();
    }

    return item instanceof MC_CLASS5A;
  }

  @Override
  public double createDouble(float floatValue, Object value, float floatValue2, float floatValue3) {
    return MC_CLASSwA.MC_METHODCB(floatValue, floatValue2, floatValue3);
  }

  public MC_CLASSxA getMcxA(String text) {
    MC_CLASSxA mcxA;
    if ((mcxA = (MC_CLASSxA) this.fastHashMap.getObject(text)) == null) {
      mcxA = (MC_CLASSxA) MC_CLASShA.MC_FIELDtA.MC_METHODDB(new MC_CLASSOA(text));
      this.fastHashMap.createObject(text, mcxA);
    }

    return mcxA;
  }

  @Override
  public void applyObject(Object itemStack, FastHashMap fastHashMap2) {
    MC_CLASSyA tag = ((MC_CLASSrA) itemStack).MC_METHODEB();
    if (tag != null) {
      MC_CLASSzA enchantments = tag.MC_METHODFB("Enchantments", 10);
      if (enchantments != null) {
        for (int index = 0; index < enchantments.MC_METHODJB(); index++) {
          MC_CLASSyA compound = enchantments.MC_METHODGB(index);
          MC_CLASSxA mcxA = this.getMcxA(compound.MC_METHODHB("id"));
          short shortValue = compound.MC_METHODIB("lvl");
          fastHashMap2.createObject(mcxA, shortValue);
        }
      }
    }
  }

  @Override
  public double parseDouble(Object livingEntity) {
    MC_CLASSWB attributes;
    if ((attributes = ((MC_CLASSjA) livingEntity).MC_METHODFC())
        .MC_METHODGC(MC_CLASS2A.MC_FIELDuA)) {
      MC_CLASSXB attribute = attributes.MC_METHODHC(MC_CLASS2A.MC_FIELDuA);
      double baseValue = attribute.MC_METHODIC();
      attribute.MC_METHODJC(baseValue + 1.0);
      attribute.MC_METHODJC(baseValue);
      return attribute.MC_METHODKC();
    } else {
      return ((MC_CLASSjA) livingEntity).MC_METHODEC(MC_CLASS2A.MC_FIELDuA);
    }
  }

  @Override
  public double createDouble(Object livingEntity) {
    return ((MC_CLASSjA) livingEntity).MC_METHODEC(MC_CLASS2A.MC_FIELDuA);
  }

  @Override
  public Object getObject(Map entries) {
    return entries.get(MC_CLASS2A.MC_FIELDuA);
  }

  @Override
  public double findDouble(Object itemStack2) {
    MC_CLASSrA itemStack = (MC_CLASSrA) itemStack2;
    double total = this.mcAA2.MC_FIELDGA.MC_METHODKB(MC_CLASS2A.MC_FIELDuA);
    Multimap defaultAttributeModifiers;
    Collection items;
    Iterator iterator;
    if ((defaultAttributeModifiers = itemStack.MC_METHOD9A().MC_METHODLB(MC_CLASS3A.MC_FIELDvA))
            != null
        && (items = defaultAttributeModifiers.get(MC_CLASS2A.MC_FIELDuA)) != null
        && (iterator = items.iterator()).hasNext()) {
      MC_CLASS4A item = (MC_CLASS4A) iterator.next();
      total += item.MC_METHODMB();
    }

    return total;
  }

  @Override
  public Object getObject2(Object itemStack) {
    return ((MC_CLASSrA) itemStack).MC_METHODEB();
  }

  @Override
  public double lookupDouble(Object itemStack2) {
    MC_CLASSrA itemStack = (MC_CLASSrA) itemStack2;
    float floatValue = 1.0F;
    if (itemStack.MC_METHOD9A() instanceof MC_CLASSvA) {
      MC_CLASSvA item = (MC_CLASSvA) itemStack.MC_METHOD9A();
      floatValue = 1.0F + item.MC_METHODBB();
    } else if (itemStack.MC_METHOD9A() instanceof MC_CLASS5A) {
      MC_CLASS5A item2 = (MC_CLASS5A) itemStack.MC_METHOD9A();
      floatValue = 1.0F + item2.MC_METHODNB();
    }

    return floatValue;
  }

  @Override
  public int findInt(Object itemStack2) {
    MC_CLASSrA itemStack;
    if ((itemStack = (MC_CLASSrA) itemStack2).MC_METHOD9A() instanceof MC_CLASS8A) {
      MC_CLASS8A item;
      if ((item = (MC_CLASS8A) itemStack.MC_METHOD9A()).MC_METHODOB() == MC_CLASS0A.MC_FIELDyA) {
        return 5;
      }

      if (item.MC_METHODOB() == MC_CLASS0A.MC_FIELDzA
          || item.MC_METHODOB() == MC_CLASS0A.MC_FIELD1A) {
        return 4;
      }

      if (item.MC_METHODOB() == MC_CLASS0A.MC_FIELD2A) {
        return 3;
      }

      if (item.MC_METHODOB() == MC_CLASS0A.MC_FIELD3A) {
        return 2;
      }

      if (item.MC_METHODOB() == MC_CLASS0A.MC_FIELD4A) {
        return 6;
      }
    } else {
      if (itemStack.MC_METHOD9A() instanceof MC_CLASSvA) {
        return (int)
            super.moduleManager.minecraftBridge.minecraftGameBridge.getDouble(
                itemStack.MC_METHOD9A());
      }

      if (itemStack.MC_METHOD9A() instanceof A) {
        if (((A) itemStack.MC_METHOD9A())
                .MC_METHODQB(itemStack, MC_CLASSAB.MC_FIELD5A.MC_METHODPB())
            > this.mcrA.MC_METHOD9A().MC_METHODRB(this.mcrA, MC_CLASSAB.MC_FIELD5A.MC_METHODPB())) {
          return 6;
        }

        if (itemStack.MC_METHOD9A() == MC_CLASS6A.MC_FIELDwA) {
          return 5;
        }

        if (itemStack.MC_METHOD9A() == MC_CLASS6A.MC_FIELD6A) {
          return 4;
        }

        if (itemStack.MC_METHOD9A() == MC_CLASS6A.MC_FIELD7A) {
          return 2;
        }

        return 1;
      }

      if (itemStack.MC_METHOD9A() instanceof MC_CLASSCB) {
        if (((MC_CLASSCB) itemStack.MC_METHOD9A())
                .MC_METHODSB(itemStack, MC_CLASSAB.MC_FIELD8A.MC_METHODPB())
            > this.mcrA2
                .MC_METHOD9A()
                .MC_METHODRB(this.mcrA2, MC_CLASSAB.MC_FIELD8A.MC_METHODPB())) {
          return 6;
        }

        if (itemStack.MC_METHOD9A() == MC_CLASS6A.MC_FIELDxA) {
          return 5;
        }

        if (itemStack.MC_METHOD9A() == MC_CLASS6A.MC_FIELD9A) {
          return 4;
        }

        if (itemStack.MC_METHOD9A() == MC_CLASS6A.MC_FIELD0A) {
          return 2;
        }

        return 1;
      }
    }

    return 0;
  }

  @Override
  public int parseInt(Object livingEntity) {
    MC_CLASSrA useItem;
    MC_CLASSjA livingEntity2;
    return !(useItem = (livingEntity2 = (MC_CLASSjA) livingEntity).MC_METHODUB()).MC_METHODVB()
        ? useItem.MC_METHODWB() - livingEntity2.MC_METHODXB()
        : 0;
  }

  @Override
  public float getFloat() {
    return this.mcAA2.MC_METHODYB();
  }

  @Override
  public int createInt(int mcxAIndex, Object itemStack) {
    MC_CLASSrA itemStack2 = (MC_CLASSrA) itemStack;
    return MC_CLASSFB.MC_METHOD3B(mcxAs[mcxAIndex], itemStack2);
  }

  @Override
  public int createInt(Object items, Object damageSource) {
    MC_CLASSRB damageSource2 = (MC_CLASSRB) damageSource;
    return MC_CLASSFB.MC_METHOD4B((Iterable) items, damageSource2);
  }

  @Override
  public boolean matchesObject(Object value, int mcxAIndex) {
    return (value == mcxAs[mcxAIndex]);
  }

  @Override
  public void update() {
    MC_CLASSoA.MC_METHODSC();
  }

  @Override
  public Object createObject(Object itemStack2) {
    MC_CLASSrA itemStack;
    if ((itemStack = (MC_CLASSrA) itemStack2).MC_METHOD9A() == MC_CLASS6A.MC_FIELDyB) {
      String text = null;
      MC_CLASSyA tag;
      if ((tag = itemStack.MC_METHODEB()) == null) {
        return "player";
      } else {
        if (tag.MC_METHODTC("SkullOwner", 8)) {
          text = tag.MC_METHODHB("SkullOwner");
        } else if (tag.MC_METHODTC("SkullOwner", 10)) {
          if ((tag = tag.MC_METHODUC("SkullOwner")).MC_METHODTC("Name", 8)) {
            text = tag.MC_METHODHB("Name");
          } else if (tag.MC_METHODTC("Id", 11)) {
            int[] intArray = tag.MC_METHODwC("Id");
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
    return MC_CLASSaB.MC_METHODVC((MC_CLASSrA) itemStack, MC_CLASS6A.MC_FIELDzB);
  }

  @Override
  public int createInt(Object itemStack2) {
    MC_CLASSrA itemStack = (MC_CLASSrA) itemStack2;
    if (itemStack.MC_METHOD9A() != MC_CLASS6A.MC_FIELD3B) {
      return 0;
    } else {
      MC_CLASSbB potion;
      if ((potion = MC_CLASScB.MC_METHODWC(itemStack)) == MC_CLASSdB.MC_FIELD2B) {
        return 0;
      } else {
        for (MC_CLASSiA mobEffectInstance : potion.MC_METHODXC()) {
          if (RegistryAccessor.supportsInt(6, mobEffectInstance.MC_METHODtA())) {
            return mobEffectInstance.MC_METHODYC() + 1;
          }
        }

        return 0;
      }
    }
  }

  @Override
  public boolean containsObject(Object item) {
    if (item instanceof MC_CLASSrA) {
      item = ((MC_CLASSrA) item).MC_METHOD9A();
    }

    return item instanceof MC_CLASSvA;
  }

  @Override
  public boolean matchesObject2(Object item) {
    if (item instanceof MC_CLASSrA) {
      item = ((MC_CLASSrA) item).MC_METHOD9A();
    }

    return item instanceof MC_CLASSCB;
  }

  @Override
  public boolean isValidObject(Object item) {
    if (item instanceof MC_CLASSrA) {
      item = ((MC_CLASSrA) item).MC_METHOD9A();
    }

    return item instanceof MC_CLASS8A;
  }

  @Override
  public Object getObject(Object player) {
    return ((MC_CLASSFA) player).MC_METHODZC().MC_METHODaC(3);
  }

  @Override
  public Object findObject(Object player) {
    return ((MC_CLASSFA) player).MC_METHODZC().MC_METHODaC(2);
  }

  @Override
  public Object fromObject(Object player) {
    return ((MC_CLASSFA) player).MC_METHODZC().MC_METHODaC(1);
  }

  @Override
  public Object parseObject(Object player) {
    return ((MC_CLASSFA) player).MC_METHODZC().MC_METHODaC(0);
  }

  @Override
  public final boolean supportsObject(Object abstractArrow) {
    ((MC_CLASSgB) abstractArrow).MC_METHODdC(this.mcyA);
    return this.mcyA.MC_METHODeC("inGround");
  }

  @Override
  public void updateObject(Object uniform, Object matrix4f) {
    ((MC_CLASShB) uniform).MC_METHODfC((Matrix4f) matrix4f);
  }

  @Override
  public Object getObject() {
    return new MC_CLASSTA(this.mcAA2, this.mcAA2.MC_METHODkA().MC_METHODlA());
  }

  @Override
  public void setObject(Object object) {
    ((MC_CLASSTA) object).MC_METHODnA();
  }

  @Override
  public void tick() {
    this.mcAA2.MC_FIELDCA.MC_METHODkC();
  }

  @Override
  public void writeObject(Object guiGraphics) {
    ((MC_CLASSTA) guiGraphics).MC_METHODlC().MC_METHOD4A();
  }

  @Override
  public void onObject(Object guiGraphics) {
    ((MC_CLASSTA) guiGraphics).MC_METHODlC().MC_METHOD5A();
  }

  @Override
  public void applyObject(
      Object guiGraphics, float floatValue, float floatValue2, float floatValue3) {
    ((MC_CLASSTA) guiGraphics).MC_METHODlC().MC_METHODmC(floatValue, floatValue2, floatValue3);
  }

  @Override
  public void applyObject(Object guiGraphics, double x, double y, double z) {
    ((MC_CLASSTA) guiGraphics).MC_METHODlC().MC_METHODnC(x, y, z);
  }

  @Override
  public void applyObject(Object poseStack) {
    MC_CLASSnA poseStack2 = (MC_CLASSnA) poseStack;
    MC_CLASSlB mainCamera = MC_CLASSAA.MC_METHODAA().MC_FIELD5B.MC_METHODoC();
    poseStack2.MC_METHODrC(MC_CLASSmB.MC_FIELD6B.MC_METHODqC(mainCamera.MC_METHODpC()));
    poseStack2.MC_METHODrC(MC_CLASSmB.MC_FIELD7B.MC_METHODqC(mainCamera.MC_METHODsC() + 180.0F));
  }

  @Override
  public void applyObject(Object framebufferTarget, Object value) {
    int frameBufferId = this.mcAA2.MC_METHODuC().MC_FIELD8B;
    if (framebufferTarget instanceof FramebufferTarget) {
      this.mcAA2.MC_METHODuC().MC_FIELD8B = ((FramebufferTarget) framebufferTarget).getInt();
    } else if (framebufferTarget instanceof MC_CLASSnB) {
      this.mcAA2.MC_METHODuC().MC_FIELD8B = ((MC_CLASSnB) framebufferTarget).MC_FIELD8B;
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

    if (framebufferTarget instanceof MC_CLASSnB) {
      ((MC_CLASSnB) framebufferTarget).MC_METHODvC(true);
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

      this.mcAA2.MC_METHODuC().MC_FIELD8B = intValues[0];
      FramebufferAdapter.onBoolean(true);
    }
  }

  @Override
  public void applyEntityVelocityCons(EntityVelocityConsumer entityVelocityConsumer, Object value) {
    MC_CLASSGA scoreboard = this.mcAA2.MC_FIELDCA.MC_METHOD5C();
    MC_CLASSHA displayObjective = null;
    MC_CLASSoB playersTeam;
    int id;
    if ((playersTeam = scoreboard.MC_METHOD7C(this.mcAA2.MC_FIELDGA.MC_METHOD6C())) != null
        && (id = playersTeam.MC_METHOD8C().MC_METHOD9C()) >= 0) {
      displayObjective = scoreboard.MC_METHODFA(id + 3);
    }

    MC_CLASSHA objective;
    if ((objective = displayObjective != null ? displayObjective : scoreboard.MC_METHODFA(1))
        != null) {
      for (MC_CLASSJA score : scoreboard.MC_METHOD0C(objective)) {
        playersTeam = scoreboard.MC_METHOD7C(score.MC_METHOD$C());
        MC_CLASSZB mutableComponent = MC_CLASSIA.MC_METHOD_C(score.MC_METHOD$C());
        entityVelocityConsumer.applyObject(
            playersTeam, mutableComponent, score.MC_METHOD$C(), value);
      }
    }
  }

  @Override
  public boolean matchesObject9(Object value) {
    return (!(!(value instanceof MC_CLASSqB) && !(value instanceof MC_CLASSuB)));
  }

  @Override
  public Object readObject() {
    return MC_CLASSsB.MC_METHODAD();
  }

  @Override
  public boolean matchesObject12(Object value) {
    return value instanceof MC_CLASStB;
  }

  @Override
  public Object createObject(Object guiMessage, Object component) {
    MC_CLASSvB guiMessage2 = (MC_CLASSvB) guiMessage;
    MC_CLASSIA component2 = (MC_CLASSIA) component;
    return new MC_CLASSvB(
        guiMessage2.MC_METHODCD(),
        component2,
        guiMessage2.MC_METHODDD(),
        guiMessage2.MC_METHODED());
  }

  @Override
  public boolean matchesObject(Object itemStack2) {
    MC_CLASSyB itemStack;
    if (itemStack2 instanceof MC_CLASSyB) {
      return ((itemStack = (MC_CLASSyB) itemStack2).MC_METHODHD() == MC_CLASSzB.MC_FIELD0B);
    } else {
      return ((MC_CLASS1B) itemStack2).MC_METHODID();
    }
  }

  @Override
  public boolean matchesObject3(Object serverboundPlayerCommandPacket) {
    if (serverboundPlayerCommandPacket instanceof MC_CLASSyB) {
      MC_CLASSyB serverboundPlayerCommandPacket2;
      return (!((serverboundPlayerCommandPacket2 = (MC_CLASSyB) serverboundPlayerCommandPacket)
                  .MC_METHODHD()
              != MC_CLASSzB.MC_FIELD0B
          && serverboundPlayerCommandPacket2.MC_METHODHD() != MC_CLASSzB.MC_FIELD$B));
    } else {
      return super.matchesObject3(serverboundPlayerCommandPacket);
    }
  }

  @Override
  public Object getObject3(Object renderTarget) {
    return MC_CLASS3B.MC_METHODLD((MC_CLASSnB) renderTarget);
  }

  @Override
  public void setObject2(Object object2) {
    ((MC_CLASS2B) object2).MC_METHODMD(0, false);
  }
}
