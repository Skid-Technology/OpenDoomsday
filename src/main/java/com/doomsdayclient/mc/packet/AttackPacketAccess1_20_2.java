package com.doomsdayclient.mc.packet;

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
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSPB;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXA;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSZB;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASScB;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSeB;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSmB;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSpB;
import net.minecraft.obf.MC_CLASSqB;
import net.minecraft.obf.MC_CLASSrB;
import net.minecraft.obf.MC_CLASSsA;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSvB;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSwB;
import net.minecraft.obf.MC_CLASSxB;
import net.minecraft.obf.MC_CLASSyA;
import net.minecraft.obf.MC_CLASSyB;
import net.minecraft.obf.MC_CLASSzB;
import org.joml.Matrix4f;

public class AttackPacketAccess1_20_2 extends AttackPacketAccess {
  public static MC_CLASSnA[] mcnAs;
  public MC_CLASSAA mcAA2 = MC_CLASSAA.MC_METHODAA();
  public FastHashMap fastHashMap = new FastHashMap();
  public MC_CLASShA mchA = new MC_CLASShA(MC_CLASSwA.MC_FIELDoA);
  public MC_CLASShA mchA2 = new MC_CLASShA(MC_CLASSwA.MC_FIELDpA);
  public MC_CLASSoA mcoA = new MC_CLASSoA();
  public Object object;

  static {
    (mcnAs = new MC_CLASSnA[64])[0] = MC_CLASSIB.MC_FIELDBB;
    mcnAs[1] = MC_CLASSIB.MC_FIELDCB;
    mcnAs[2] = MC_CLASSIB.MC_FIELDDB;
    mcnAs[3] = MC_CLASSIB.MC_FIELDEB;
    mcnAs[4] = MC_CLASSIB.MC_FIELDFB;
    mcnAs[5] = MC_CLASSIB.MC_FIELDGB;
    mcnAs[6] = MC_CLASSIB.MC_FIELDHB;
    mcnAs[7] = MC_CLASSIB.MC_FIELDIB;
    mcnAs[8] = MC_CLASSIB.MC_FIELDJB;
    mcnAs[9] = MC_CLASSIB.MC_FIELDKB;
    mcnAs[10] = MC_CLASSIB.MC_FIELDLB;
    mcnAs[11] = MC_CLASSIB.MC_FIELDMB;
    mcnAs[12] = MC_CLASSIB.MC_FIELDNB;
    mcnAs[13] = MC_CLASSIB.MC_FIELDOB;
    mcnAs[14] = MC_CLASSIB.MC_FIELDPB;
    mcnAs[15] = MC_CLASSIB.MC_FIELDQB;
    mcnAs[16] = MC_CLASSIB.MC_FIELDRB;
    mcnAs[17] = MC_CLASSIB.MC_FIELDSB;
    mcnAs[18] = MC_CLASSIB.MC_FIELDTB;
    mcnAs[19] = MC_CLASSIB.MC_FIELDUB;
    mcnAs[20] = MC_CLASSIB.MC_FIELDVB;
    mcnAs[21] = MC_CLASSIB.MC_FIELDWB;
    mcnAs[22] = MC_CLASSIB.MC_FIELDXB;
    mcnAs[23] = MC_CLASSIB.MC_FIELDYB;
    mcnAs[24] = MC_CLASSIB.MC_FIELDZB;
    mcnAs[25] = MC_CLASSIB.MC_FIELDaB;
    mcnAs[26] = MC_CLASSIB.MC_FIELDbB;
    mcnAs[27] = MC_CLASSIB.MC_FIELDcB;
    mcnAs[28] = MC_CLASSIB.MC_FIELDdB;
    mcnAs[29] = MC_CLASSIB.MC_FIELDeB;
    mcnAs[30] = MC_CLASSIB.MC_FIELDfB;
    mcnAs[31] = MC_CLASSIB.MC_FIELDgB;
    mcnAs[32] = MC_CLASSIB.MC_FIELDhB;
    mcnAs[33] = MC_CLASSIB.MC_FIELDiB;
    mcnAs[34] = MC_CLASSIB.MC_FIELDjB;
    mcnAs[35] = MC_CLASSIB.MC_FIELDkB;
    mcnAs[36] = MC_CLASSIB.MC_FIELDlB;
    mcnAs[40] = MC_CLASSIB.MC_FIELDmB;
    mcnAs[41] = MC_CLASSIB.MC_FIELDnB;
  }

  @Override
  public int getInt(Object abstractTexture) {
    return ((MC_CLASSZB) abstractTexture).MC_METHODIC();
  }

  @Override
  public boolean isActive() {
    return this.mcAA2.MC_METHODBA().MC_METHODCA();
  }

  @Override
  public void setString(String string) {
    if (string.length() > 0) {
      if (string.charAt(0) == '/') {
        string = string.substring(1);
      }

      this.mcAA2.MC_FIELDlA.MC_FIELDpB.MC_METHOD7B(string);
    }
  }

  @Override
  public void applyInt(int intValue, Object entity) {
    this.mcAA2.MC_FIELDAA.MC_METHODDA((MC_CLASSDA) entity);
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
    ((MC_CLASSDA) entity)
        .MC_METHODEA(doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, intValue);
  }

  @Override
  public float createFloat(Object value, Object value2, Object value3) {
    return 0.0F;
  }

  @Override
  public int createInt(Object itemStack2, int index) {
    MC_CLASSEA itemStack;
    try {
      MC_CLASSFA scoreboard;
      MC_CLASSHA displayObjective;
      if ((scoreboard = (itemStack = (MC_CLASSEA) itemStack2).MC_METHODFA()) != null
          && (displayObjective = scoreboard.MC_METHODHA(MC_CLASSGA.MC_METHODGA()[index])) != null) {
        String text = itemStack.MC_METHODIA().MC_METHODJA();
        MC_CLASSJA orCreatePlayerScore;
        if (scoreboard.MC_METHODKA(text, displayObjective)
            && (orCreatePlayerScore = scoreboard.MC_METHODLA(text, displayObjective)) != null) {
          return orCreatePlayerScore.MC_METHODMA();
        }
      }
    } catch (Exception exception) {
    }

    return -1;
  }

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object serverboundContainerClickPacket) {
    MC_CLASScB serverboundContainerClickPacket2 = (MC_CLASScB) serverboundContainerClickPacket;
    return new InventoryClickTransaction(
        serverboundContainerClickPacket2.MC_METHODNC(),
        serverboundContainerClickPacket2.MC_METHODOC(),
        serverboundContainerClickPacket2.MC_METHODPC(),
        serverboundContainerClickPacket2.MC_METHODQC().ordinal(),
        this.mcAA2.MC_FIELDlA);
  }

  @Override
  public int getInt() {
    return this.mcAA2.MC_FIELDlA.MC_METHODJC().MC_FIELDwB;
  }

  @Override
  public void execute() {
    this.mcAA2.MC_METHOD1C().MC_METHOD3C(this.mcAA2.MC_METHOD1C().MC_METHOD2C());
  }

  @Override
  public void setInt(int selected) {
    this.mcAA2.MC_FIELDlA.MC_METHODJC().MC_FIELDwB = selected;
  }

  @Override
  public Object lookupObject(Object entity) {
    return ((MC_CLASSDA) entity).MC_METHODZA();
  }

  @Override
  public float buildFloat() {
    return MC_CLASS0A.MC_METHOD$B(this.mcAA2.MC_FIELDlA);
  }

  @Override
  public void applyObject(Object entity, float floatValue) {
    ((MC_CLASSDA) entity).MC_METHODfA(floatValue);
  }

  @Override
  public float readFloat() {
    return this.mcAA2.MC_FIELDjA.MC_METHODiA();
  }

  @Override
  public void dispatch() {
    MC_CLASSeA.MC_METHODjA().MC_METHODkA();
  }

  @Override
  public void onUpdate() {
    MC_CLASSeA.MC_METHODjA().MC_METHODlA();
  }

  @Override
  public void execute2() {
    MC_CLASSeA.MC_METHODjA().MC_METHODmA().MC_METHODnA().set(MC_CLASSeA.MC_METHODoA());
  }

  @Override
  public int getInt2(Object itemStack2) {
    MC_CLASShA itemStack;
    int color = -1;
    if ((itemStack = (MC_CLASShA) itemStack2).MC_METHODpA() instanceof MC_CLASSjA) {
      int intValue =
          (color = ((MC_CLASSjA) itemStack.MC_METHODpA()).MC_METHODqA(itemStack)) >> 16 & 0xFF;
      int intValue2 = color >> 8 & 0xFF;
      color = (color & 0xFF) << 16 | intValue2 << 8 | intValue | 0xFF000000;
    }

    return color;
  }

  @Override
  public void applyObject(Object itemStack2, int intValue) {
    MC_CLASShA itemStack;
    if ((itemStack = (MC_CLASShA) itemStack2).MC_METHODpA() instanceof MC_CLASSjA) {
      ((MC_CLASSjA) itemStack.MC_METHODpA()).MC_METHODrA(itemStack, -1);
    }
  }

  @Override
  public void writeObject(Object friendlyByteBuf, Object packet) {
    ((MC_CLASSOA) packet).MC_METHODsA((MC_CLASSQA) friendlyByteBuf);
  }

  @Override
  public Object computeObject(Object value, Object value2) {
    this.writeObject(value, value2);
    return value;
  }

  @Override
  public Object findObject(Object entityDataSerializer, Object friendlyByteBuf) {
    return ((MC_CLASSkA) entityDataSerializer).MC_METHODtA((MC_CLASSQA) friendlyByteBuf);
  }

  @Override
  public double getDouble(Object item) {
    if (item instanceof MC_CLASShA) {
      item = ((MC_CLASShA) item).MC_METHODpA();
    }

    return ((MC_CLASSlA) item).MC_METHODuA();
  }

  @Override
  public boolean checkObject(Object item) {
    if (item instanceof MC_CLASShA) {
      item = ((MC_CLASShA) item).MC_METHODpA();
    }

    return item instanceof MC_CLASSvA;
  }

  @Override
  public double createDouble(float floatValue, Object value, float floatValue2, float floatValue3) {
    return MC_CLASSmA.MC_METHODvA(floatValue, floatValue2, floatValue3);
  }

  public MC_CLASSnA getMcnA(String text) {
    MC_CLASSnA mcnA;
    if ((mcnA = (MC_CLASSnA) this.fastHashMap.getObject(text)) == null) {
      mcnA = (MC_CLASSnA) MC_CLASSXA.MC_FIELDkA.MC_METHODwA(new MC_CLASSPA(text));
      this.fastHashMap.createObject(text, mcnA);
    }

    return mcnA;
  }

  @Override
  public void applyObject(Object itemStack, FastHashMap fastHashMap2) {
    MC_CLASSoA tag = ((MC_CLASShA) itemStack).MC_METHODxA();
    if (tag != null) {
      MC_CLASSpA enchantments = tag.MC_METHODyA("Enchantments", 10);
      if (enchantments != null) {
        for (int index = 0; index < enchantments.MC_METHOD3A(); index++) {
          MC_CLASSoA compound = enchantments.MC_METHODzA(index);
          MC_CLASSnA mcnA = this.getMcnA(compound.MC_METHOD1A("id"));
          short shortValue = compound.MC_METHOD2A("lvl");
          fastHashMap2.createObject(mcnA, shortValue);
        }
      }
    }
  }

  @Override
  public double parseDouble(Object livingEntity) {
    MC_CLASSOB attributes;
    if ((attributes = ((MC_CLASSZA) livingEntity).MC_METHODyB())
        .MC_METHODzB(MC_CLASSsA.MC_FIELDmA)) {
      MC_CLASSPB attribute = attributes.MC_METHOD1B(MC_CLASSsA.MC_FIELDmA);
      double baseValue = attribute.MC_METHOD2B();
      attribute.MC_METHOD3B(baseValue + 1.0);
      attribute.MC_METHOD3B(baseValue);
      return attribute.MC_METHOD4B();
    } else {
      return ((MC_CLASSZA) livingEntity).MC_METHODxB(MC_CLASSsA.MC_FIELDmA);
    }
  }

  @Override
  public double createDouble(Object livingEntity) {
    return ((MC_CLASSZA) livingEntity).MC_METHODxB(MC_CLASSsA.MC_FIELDmA);
  }

  @Override
  public Object getObject(Map entries) {
    return entries.get(MC_CLASSsA.MC_FIELDmA);
  }

  @Override
  public double findDouble(Object itemStack2) {
    MC_CLASShA itemStack = (MC_CLASShA) itemStack2;
    double total = this.mcAA2.MC_FIELDlA.MC_METHOD4A(MC_CLASSsA.MC_FIELDmA);
    Multimap defaultAttributeModifiers;
    Collection items;
    Iterator iterator;
    if ((defaultAttributeModifiers = itemStack.MC_METHODpA().MC_METHOD5A(MC_CLASStA.MC_FIELDnA))
            != null
        && (items = defaultAttributeModifiers.get(MC_CLASSsA.MC_FIELDmA)) != null
        && (iterator = items.iterator()).hasNext()) {
      MC_CLASSuA item = (MC_CLASSuA) iterator.next();
      total += item.MC_METHOD6A();
    }

    return total;
  }

  @Override
  public Object getObject2(Object itemStack) {
    return ((MC_CLASShA) itemStack).MC_METHODxA();
  }

  @Override
  public double lookupDouble(Object itemStack2) {
    MC_CLASShA itemStack = (MC_CLASShA) itemStack2;
    float floatValue = 1.0F;
    if (itemStack.MC_METHODpA() instanceof MC_CLASSlA) {
      MC_CLASSlA item = (MC_CLASSlA) itemStack.MC_METHODpA();
      floatValue = 1.0F + item.MC_METHODuA();
    } else if (itemStack.MC_METHODpA() instanceof MC_CLASSvA) {
      MC_CLASSvA item2 = (MC_CLASSvA) itemStack.MC_METHODpA();
      floatValue = 1.0F + item2.MC_METHOD7A();
    }

    return floatValue;
  }

  @Override
  public int findInt(Object itemStack2) {
    MC_CLASShA itemStack;
    if ((itemStack = (MC_CLASShA) itemStack2).MC_METHODpA() instanceof MC_CLASSyA) {
      MC_CLASSyA item;
      if ((item = (MC_CLASSyA) itemStack.MC_METHODpA()).MC_METHOD8A() == MC_CLASS1A.MC_FIELDqA) {
        return 5;
      }

      if (item.MC_METHOD8A() == MC_CLASS1A.MC_FIELDrA
          || item.MC_METHOD8A() == MC_CLASS1A.MC_FIELDsA) {
        return 4;
      }

      if (item.MC_METHOD8A() == MC_CLASS1A.MC_FIELDtA) {
        return 3;
      }

      if (item.MC_METHOD8A() == MC_CLASS1A.MC_FIELDuA) {
        return 2;
      }

      if (item.MC_METHOD8A() == MC_CLASS1A.MC_FIELDvA) {
        return 6;
      }
    } else {
      if (itemStack.MC_METHODpA() instanceof MC_CLASSlA) {
        return (int)
            super.moduleManager.minecraftBridge.minecraftGameBridge.getDouble(
                itemStack.MC_METHODpA());
      }

      if (itemStack.MC_METHODpA() instanceof MC_CLASS2A) {
        if (((MC_CLASS2A) itemStack.MC_METHODpA())
                .MC_METHOD0A(itemStack, MC_CLASS4A.MC_FIELDwA.MC_METHOD9A())
            > this.mchA.MC_METHODpA().MC_METHOD$A(this.mchA, MC_CLASS4A.MC_FIELDwA.MC_METHOD9A())) {
          return 6;
        }

        if (itemStack.MC_METHODpA() == MC_CLASSwA.MC_FIELDoA) {
          return 5;
        }

        if (itemStack.MC_METHODpA() == MC_CLASSwA.MC_FIELDxA) {
          return 4;
        }

        if (itemStack.MC_METHODpA() == MC_CLASSwA.MC_FIELDyA) {
          return 2;
        }

        return 1;
      }

      if (itemStack.MC_METHODpA() instanceof MC_CLASS6A) {
        if (((MC_CLASS6A) itemStack.MC_METHODpA())
                .MC_METHOD_A(itemStack, MC_CLASS4A.MC_FIELDzA.MC_METHOD9A())
            > this.mchA2
                .MC_METHODpA()
                .MC_METHOD$A(this.mchA2, MC_CLASS4A.MC_FIELDzA.MC_METHOD9A())) {
          return 6;
        }

        if (itemStack.MC_METHODpA() == MC_CLASSwA.MC_FIELDpA) {
          return 5;
        }

        if (itemStack.MC_METHODpA() == MC_CLASSwA.MC_FIELD1A) {
          return 4;
        }

        if (itemStack.MC_METHODpA() == MC_CLASSwA.MC_FIELD2A) {
          return 2;
        }

        return 1;
      }
    }

    return 0;
  }

  @Override
  public int parseInt(Object livingEntity) {
    MC_CLASShA useItem;
    MC_CLASSZA livingEntity2;
    return !(useItem = (livingEntity2 = (MC_CLASSZA) livingEntity).MC_METHODBB()).MC_METHODCB()
        ? useItem.MC_METHODDB() - livingEntity2.MC_METHODEB()
        : 0;
  }

  @Override
  public float getFloat() {
    return this.mcAA2.MC_METHODFB();
  }

  @Override
  public int createInt(int mcnAIndex, Object itemStack) {
    MC_CLASShA itemStack2 = (MC_CLASShA) itemStack;
    return MC_CLASS0A.MC_METHODjB(mcnAs[mcnAIndex], itemStack2);
  }

  @Override
  public int createInt(Object items, Object damageSource) {
    MC_CLASSJB damageSource2 = (MC_CLASSJB) damageSource;
    return MC_CLASS0A.MC_METHODkB((Iterable) items, damageSource2);
  }

  @Override
  public boolean matchesObject(Object value, int mcnAIndex) {
    return (value == mcnAs[mcnAIndex]);
  }

  @Override
  public void update() {
    MC_CLASSeA.MC_METHOD_B();
  }

  @Override
  public boolean matchesObject16(Object value) {
    return value instanceof MC_CLASSTB;
  }

  @Override
  public Object createObject(Object itemStack2) {
    MC_CLASShA itemStack;
    if ((itemStack = (MC_CLASShA) itemStack2).MC_METHODpA() == MC_CLASSwA.MC_FIELDrB) {
      String text = null;
      MC_CLASSoA tag;
      if ((tag = itemStack.MC_METHODxA()) == null) {
        return "player";
      } else {
        if (tag.MC_METHODAC("SkullOwner", 8)) {
          text = tag.MC_METHOD1A("SkullOwner");
        } else if (tag.MC_METHODAC("SkullOwner", 10)) {
          if ((tag = tag.MC_METHODBC("SkullOwner")).MC_METHODAC("Name", 8)) {
            text = tag.MC_METHOD1A("Name");
          } else if (tag.MC_METHODAC("Id", 11)) {
            int[] intArray = tag.MC_METHODgC("Id");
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
    return MC_CLASSUB.MC_METHODCC((MC_CLASShA) itemStack, MC_CLASSwA.MC_FIELDsB);
  }

  @Override
  public int createInt(Object itemStack2) {
    MC_CLASShA itemStack = (MC_CLASShA) itemStack2;
    if (itemStack.MC_METHODpA() != MC_CLASSwA.MC_FIELDvB) {
      return 0;
    } else {
      MC_CLASSVB potion;
      if ((potion = MC_CLASSWB.MC_METHODDC(itemStack)) == MC_CLASSXB.MC_FIELDuB) {
        return 0;
      } else {
        for (MC_CLASSYA mobEffectInstance : potion.MC_METHODEC()) {
          if (RegistryAccessor.supportsInt(6, mobEffectInstance.MC_METHODaA())) {
            return mobEffectInstance.MC_METHODFC() + 1;
          }
        }

        return 0;
      }
    }
  }

  @Override
  public boolean containsObject(Object item) {
    if (item instanceof MC_CLASShA) {
      item = ((MC_CLASShA) item).MC_METHODpA();
    }

    return item instanceof MC_CLASSlA;
  }

  @Override
  public boolean matchesObject2(Object item) {
    if (item instanceof MC_CLASShA) {
      item = ((MC_CLASShA) item).MC_METHODpA();
    }

    return item instanceof MC_CLASS6A;
  }

  @Override
  public boolean isValidObject(Object item) {
    if (item instanceof MC_CLASShA) {
      item = ((MC_CLASShA) item).MC_METHODpA();
    }

    return item instanceof MC_CLASSyA;
  }

  @Override
  public Object getObject(Object player) {
    return ((MC_CLASSEA) player).MC_METHODGC().MC_METHODHC(3);
  }

  @Override
  public Object findObject(Object player) {
    return ((MC_CLASSEA) player).MC_METHODGC().MC_METHODHC(2);
  }

  @Override
  public Object fromObject(Object player) {
    return ((MC_CLASSEA) player).MC_METHODGC().MC_METHODHC(1);
  }

  @Override
  public Object parseObject(Object player) {
    return ((MC_CLASSEA) player).MC_METHODGC().MC_METHODHC(0);
  }

  @Override
  public final boolean supportsObject(Object abstractArrow) {
    ((MC_CLASSaB) abstractArrow).MC_METHODKC(this.mcoA);
    return this.mcoA.MC_METHODLC("inGround");
  }

  @Override
  public void updateObject(Object uniform, Object matrix4f) {
    ((MC_CLASSbB) uniform).MC_METHODMC((Matrix4f) matrix4f);
  }

  @Override
  public Object getObject() {
    return new MC_CLASSeB(this.mcAA2, this.mcAA2.MC_METHODRC().MC_METHODSC());
  }

  @Override
  public void setObject(Object object2) {
    ((MC_CLASSeB) object2).MC_METHODTC();
  }

  @Override
  public void tick() {
    this.mcAA2.MC_FIELDAA.MC_METHODUC();
  }

  @Override
  public void writeObject(Object guiGraphics) {
    ((MC_CLASSeB) guiGraphics).MC_METHODVC().MC_METHODkA();
  }

  @Override
  public void onObject(Object guiGraphics) {
    ((MC_CLASSeB) guiGraphics).MC_METHODVC().MC_METHODlA();
  }

  @Override
  public void applyObject(
      Object guiGraphics, float floatValue, float floatValue2, float floatValue3) {
    ((MC_CLASSeB) guiGraphics).MC_METHODVC().MC_METHODWC(floatValue, floatValue2, floatValue3);
  }

  @Override
  public void applyObject(Object guiGraphics, double x, double y, double z) {
    ((MC_CLASSeB) guiGraphics).MC_METHODVC().MC_METHODXC(x, y, z);
  }

  @Override
  public void applyObject(Object poseStack) {
    MC_CLASSdA poseStack2 = (MC_CLASSdA) poseStack;
    MC_CLASSiB mainCamera = MC_CLASSAA.MC_METHODAA().MC_FIELDxB.MC_METHODYC();
    poseStack2.MC_METHODbC(MC_CLASSjB.MC_FIELDyB.MC_METHODaC(mainCamera.MC_METHODZC()));
    poseStack2.MC_METHODbC(MC_CLASSjB.MC_FIELDzB.MC_METHODaC(mainCamera.MC_METHODcC() + 180.0F));
  }

  @Override
  public void applyObject(Object framebufferTarget, Object value) {
    int frameBufferId = this.mcAA2.MC_METHODeC().MC_FIELD1B;
    if (framebufferTarget instanceof FramebufferTarget) {
      this.mcAA2.MC_METHODeC().MC_FIELD1B = ((FramebufferTarget) framebufferTarget).getInt();
    } else if (framebufferTarget instanceof MC_CLASSkB) {
      this.mcAA2.MC_METHODeC().MC_FIELD1B = ((MC_CLASSkB) framebufferTarget).MC_FIELD1B;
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

    if (framebufferTarget instanceof MC_CLASSkB) {
      ((MC_CLASSkB) framebufferTarget).MC_METHODfC(true);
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

      this.mcAA2.MC_METHODeC().MC_FIELD1B = intValues[0];
      FramebufferAdapter.onBoolean(true);
    }
  }

  @Override
  public void applyEntityVelocityCons(EntityVelocityConsumer entityVelocityConsumer, Object value) {
    MC_CLASSFA scoreboard = this.mcAA2.MC_FIELDAA.MC_METHODoC();
    MC_CLASSHA displayObjective = null;
    MC_CLASSmB playersTeam;
    MC_CLASSGA displaySlot;
    if ((playersTeam = scoreboard.MC_METHODqC(this.mcAA2.MC_FIELDlA.MC_METHODpC())) != null
        && (displaySlot = MC_CLASSGA.MC_METHODsC(playersTeam.MC_METHODrC())) != null) {
      displayObjective = scoreboard.MC_METHODHA(displaySlot);
    }

    MC_CLASSHA objective;
    if ((objective =
            displayObjective != null
                ? displayObjective
                : scoreboard.MC_METHODHA(MC_CLASSGA.MC_FIELD2B))
        != null) {
      for (MC_CLASSJA score : scoreboard.MC_METHODtC(objective)) {
        playersTeam = scoreboard.MC_METHODqC(score.MC_METHODuC());
        MC_CLASSSB mutableComponent = MC_CLASSIA.MC_METHODvC(score.MC_METHODuC());
        entityVelocityConsumer.applyObject(
            playersTeam, mutableComponent, score.MC_METHODuC(), value);
      }
    }
  }

  @Override
  public boolean matchesObject9(Object value) {
    return (!(!(value instanceof MC_CLASSlB) && !(value instanceof MC_CLASSqB)));
  }

  @Override
  public Object readObject() {
    if (this.object == null) {
      this.object =
          createMcpB(
              StringTable.STR_TEXTURES_ENTITY_PLAYER_SLIM_STEVE.readString(),
              MC_CLASSoB.MC_FIELD3B);
    }

    return this.object;
  }

  private static MC_CLASSpB createMcpB(String text, MC_CLASSoB model) {
    return new MC_CLASSpB(new MC_CLASSPA(text), null, null, null, model, true);
  }

  @Override
  public Object createObject(Object guiMessage, Object component) {
    MC_CLASSrB guiMessage2 = (MC_CLASSrB) guiMessage;
    MC_CLASSIA component2 = (MC_CLASSIA) component;
    return new MC_CLASSrB(
        guiMessage2.MC_METHODxC(),
        component2,
        guiMessage2.MC_METHODyC(),
        guiMessage2.MC_METHODzC());
  }

  @Override
  public boolean matchesObject(Object itemStack2) {
    MC_CLASSvB itemStack;
    if (itemStack2 instanceof MC_CLASSvB) {
      return ((itemStack = (MC_CLASSvB) itemStack2).MC_METHOD4C() == MC_CLASSwB.MC_FIELD4B);
    } else {
      return ((MC_CLASSxB) itemStack2).MC_METHOD5C();
    }
  }

  @Override
  public boolean matchesObject3(Object serverboundPlayerCommandPacket) {
    if (serverboundPlayerCommandPacket instanceof MC_CLASSvB) {
      MC_CLASSvB serverboundPlayerCommandPacket2;
      return (!((serverboundPlayerCommandPacket2 = (MC_CLASSvB) serverboundPlayerCommandPacket)
                  .MC_METHOD4C()
              != MC_CLASSwB.MC_FIELD4B
          && serverboundPlayerCommandPacket2.MC_METHOD4C() != MC_CLASSwB.MC_FIELD5B));
    } else {
      return super.matchesObject3(serverboundPlayerCommandPacket);
    }
  }

  @Override
  public Object getObject3(Object renderTarget) {
    return MC_CLASSzB.MC_METHOD7C((MC_CLASSkB) renderTarget);
  }

  @Override
  public void setObject2(Object object2) {
    ((MC_CLASSyB) object2).MC_METHOD8C(0, false);
  }
}
