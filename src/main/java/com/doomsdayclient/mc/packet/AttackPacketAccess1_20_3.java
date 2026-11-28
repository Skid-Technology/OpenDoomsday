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
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSLB;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSRB;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSZB;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSmB;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSnB;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSpB;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSqB;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSuB;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSvB;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSwB;
import net.minecraft.obf.MC_CLASSxA;
import net.minecraft.obf.MC_CLASSxB;
import net.minecraft.obf.MC_CLASSyA;
import net.minecraft.obf.MC_CLASSyB;
import org.joml.Matrix4f;

public class AttackPacketAccess1_20_3 extends AttackPacketAccess {
  public static MC_CLASSpA[] mcpAs;
  public MC_CLASSBA mcBA = MC_CLASSBA.MC_METHODAA();
  public FastHashMap fastHashMap = new FastHashMap();
  public MC_CLASSZA mcZA = new MC_CLASSZA(MC_CLASSyA.MC_FIELDrA);
  public MC_CLASSZA mcZA2 = new MC_CLASSZA(MC_CLASSyA.MC_FIELDsA);
  public MC_CLASSqA mcqA = new MC_CLASSqA();
  public Object object;

  static {
    (mcpAs = new MC_CLASSpA[64])[0] = MC_CLASSKB.MC_FIELDEB;
    mcpAs[1] = MC_CLASSKB.MC_FIELDFB;
    mcpAs[2] = MC_CLASSKB.MC_FIELDGB;
    mcpAs[3] = MC_CLASSKB.MC_FIELDHB;
    mcpAs[4] = MC_CLASSKB.MC_FIELDIB;
    mcpAs[5] = MC_CLASSKB.MC_FIELDJB;
    mcpAs[6] = MC_CLASSKB.MC_FIELDKB;
    mcpAs[7] = MC_CLASSKB.MC_FIELDLB;
    mcpAs[8] = MC_CLASSKB.MC_FIELDMB;
    mcpAs[9] = MC_CLASSKB.MC_FIELDNB;
    mcpAs[10] = MC_CLASSKB.MC_FIELDOB;
    mcpAs[11] = MC_CLASSKB.MC_FIELDPB;
    mcpAs[12] = MC_CLASSKB.MC_FIELDQB;
    mcpAs[13] = MC_CLASSKB.MC_FIELDRB;
    mcpAs[14] = MC_CLASSKB.MC_FIELDSB;
    mcpAs[15] = MC_CLASSKB.MC_FIELDTB;
    mcpAs[16] = MC_CLASSKB.MC_FIELDUB;
    mcpAs[17] = MC_CLASSKB.MC_FIELDVB;
    mcpAs[18] = MC_CLASSKB.MC_FIELDWB;
    mcpAs[19] = MC_CLASSKB.MC_FIELDXB;
    mcpAs[20] = MC_CLASSKB.MC_FIELDYB;
    mcpAs[21] = MC_CLASSKB.MC_FIELDZB;
    mcpAs[22] = MC_CLASSKB.MC_FIELDaB;
    mcpAs[23] = MC_CLASSKB.MC_FIELDbB;
    mcpAs[24] = MC_CLASSKB.MC_FIELDcB;
    mcpAs[25] = MC_CLASSKB.MC_FIELDdB;
    mcpAs[26] = MC_CLASSKB.MC_FIELDeB;
    mcpAs[27] = MC_CLASSKB.MC_FIELDfB;
    mcpAs[28] = MC_CLASSKB.MC_FIELDgB;
    mcpAs[29] = MC_CLASSKB.MC_FIELDhB;
    mcpAs[30] = MC_CLASSKB.MC_FIELDiB;
    mcpAs[31] = MC_CLASSKB.MC_FIELDjB;
    mcpAs[32] = MC_CLASSKB.MC_FIELDkB;
    mcpAs[33] = MC_CLASSKB.MC_FIELDlB;
    mcpAs[34] = MC_CLASSKB.MC_FIELDmB;
    mcpAs[35] = MC_CLASSKB.MC_FIELDnB;
    mcpAs[36] = MC_CLASSKB.MC_FIELDoB;
    mcpAs[40] = MC_CLASSKB.MC_FIELDpB;
    mcpAs[41] = MC_CLASSKB.MC_FIELDqB;
  }

  @Override
  public int getInt(Object abstractTexture) {
    return ((MC_CLASSWB) abstractTexture).MC_METHOD3B();
  }

  @Override
  public boolean isActive() {
    return this.mcBA.MC_METHODDA().MC_METHODEA();
  }

  @Override
  public void applyInt(int intValue, Object entity) {
    this.mcBA.MC_FIELDiA.MC_METHODFA((MC_CLASSIA) entity);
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
    ((MC_CLASSIA) entity)
        .MC_METHODGA(doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, intValue);
  }

  @Override
  public void execute() {
    this.mcBA.MC_METHODaC().MC_METHODcC(this.mcBA.MC_METHODaC().MC_METHODbC());
  }

  @Override
  public int createInt(Object entity2, int index) {
    try {
      MC_CLASSJA entity = (MC_CLASSJA) entity2;
      MC_CLASSKA scoreboard;
      MC_CLASSOA playerScoreInfo;
      MC_CLASSMA displayObjective;
      if ((scoreboard = entity.MC_METHODHA()) != null
          && (displayObjective = scoreboard.MC_METHODJA(MC_CLASSLA.MC_METHODIA()[index])) != null
          && (playerScoreInfo = scoreboard.MC_METHODKA(entity, displayObjective)) != null) {
        return ((MC_CLASSPA) playerScoreInfo).MC_METHODLA();
      }
    } catch (Exception exception) {
    }

    return -1;
  }

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object serverboundContainerClickPacket) {
    MC_CLASSZB serverboundContainerClickPacket2 = (MC_CLASSZB) serverboundContainerClickPacket;
    return new InventoryClickTransaction(
        serverboundContainerClickPacket2.MC_METHOD8B(),
        serverboundContainerClickPacket2.MC_METHOD9B(),
        serverboundContainerClickPacket2.MC_METHOD0B(),
        serverboundContainerClickPacket2.MC_METHOD$B().ordinal(),
        this.mcBA.MC_FIELDoA);
  }

  @Override
  public float createFloat(Object value, Object value2, Object value3) {
    return 0.0F;
  }

  @Override
  public Object lookupObject(Object entity) {
    return ((MC_CLASSIA) entity).MC_METHODMA();
  }

  @Override
  public float buildFloat() {
    return MC_CLASS_A.MC_METHODsB(this.mcBA.MC_FIELDoA);
  }

  @Override
  public void setString(String string) {
    if (string.length() > 0) {
      if (string.charAt(0) == '/') {
        string = string.substring(1);
      }

      this.mcBA.MC_FIELDoA.MC_FIELDrB.MC_METHODrB(string);
    }
  }

  @Override
  public void applyObject(Object entity, float floatValue) {
    ((MC_CLASSIA) entity).MC_METHODQA(floatValue);
  }

  @Override
  public float readFloat() {
    return this.mcBA.MC_FIELDjA.MC_METHODTA();
  }

  @Override
  public void dispatch() {
    MC_CLASSWA.MC_METHODUA().MC_METHODVA();
  }

  @Override
  public void onUpdate() {
    MC_CLASSWA.MC_METHODUA().MC_METHODWA();
  }

  @Override
  public void execute2() {
    MC_CLASSWA.MC_METHODUA().MC_METHODXA().MC_METHODYA().set(MC_CLASSWA.MC_METHODZA());
  }

  @Override
  public int getInt() {
    return this.mcBA.MC_FIELDoA.MC_METHOD4B().MC_FIELDxB;
  }

  @Override
  public void setInt(int selected) {
    this.mcBA.MC_FIELDoA.MC_METHOD4B().MC_FIELDxB = selected;
  }

  @Override
  public int getInt2(Object itemStack2) {
    MC_CLASSZA itemStack;
    int color = -1;
    if ((itemStack = (MC_CLASSZA) itemStack2).MC_METHODaA() instanceof MC_CLASSbA) {
      int intValue =
          (color = ((MC_CLASSbA) itemStack.MC_METHODaA()).MC_METHODbA(itemStack)) >> 16 & 0xFF;
      int intValue2 = color >> 8 & 0xFF;
      color = (color & 0xFF) << 16 | intValue2 << 8 | intValue | 0xFF000000;
    }

    return color;
  }

  @Override
  public void applyObject(Object itemStack2, int intValue) {
    MC_CLASSZA itemStack;
    if ((itemStack = (MC_CLASSZA) itemStack2).MC_METHODaA() instanceof MC_CLASSbA) {
      ((MC_CLASSbA) itemStack.MC_METHODaA()).MC_METHODcA(itemStack, -1);
    }
  }

  @Override
  public void writeObject(Object friendlyByteBuf, Object packet) {
    ((MC_CLASScA) packet).MC_METHODdA((MC_CLASSdA) friendlyByteBuf);
  }

  @Override
  public Object computeObject(Object value, Object value2) {
    this.writeObject(value, value2);
    return value;
  }

  @Override
  public Object findObject(Object entityDataSerializer, Object friendlyByteBuf) {
    return ((MC_CLASSmA) entityDataSerializer).MC_METHODpA((MC_CLASSdA) friendlyByteBuf);
  }

  @Override
  public double getDouble(Object item) {
    if (item instanceof MC_CLASSZA) {
      item = ((MC_CLASSZA) item).MC_METHODaA();
    }

    return ((MC_CLASSnA) item).MC_METHODqA();
  }

  @Override
  public boolean checkObject(Object item) {
    if (item instanceof MC_CLASSZA) {
      item = ((MC_CLASSZA) item).MC_METHODaA();
    }

    return item instanceof MC_CLASSxA;
  }

  @Override
  public double createDouble(float floatValue, Object value, float floatValue2, float floatValue3) {
    return MC_CLASSoA.MC_METHODrA(floatValue, floatValue2, floatValue3);
  }

  public MC_CLASSpA getMcpA(String text) {
    MC_CLASSpA mcpA;
    if ((mcpA = (MC_CLASSpA) this.fastHashMap.getObject(text)) == null) {
      mcpA = (MC_CLASSpA) MC_CLASSEA.MC_FIELDnA.MC_METHODsA(new MC_CLASShA(text));
      this.fastHashMap.createObject(text, mcpA);
    }

    return mcpA;
  }

  @Override
  public void applyObject(Object itemStack, FastHashMap fastHashMap2) {
    MC_CLASSqA tag = ((MC_CLASSZA) itemStack).MC_METHODtA();
    if (tag != null) {
      MC_CLASSrA enchantments = tag.MC_METHODuA("Enchantments", 10);
      if (enchantments != null) {
        for (int index = 0; index < enchantments.MC_METHODyA(); index++) {
          MC_CLASSqA compound = enchantments.MC_METHODvA(index);
          MC_CLASSpA mcpA = this.getMcpA(compound.MC_METHODwA("id"));
          short shortValue = compound.MC_METHODxA("lvl");
          fastHashMap2.createObject(mcpA, shortValue);
        }
      }
    }
  }

  @Override
  public double parseDouble(Object livingEntity) {
    MC_CLASSMB attributes;
    if ((attributes = ((MC_CLASSRA) livingEntity).MC_METHODjB())
        .MC_METHODkB(MC_CLASSuA.MC_FIELDpA)) {
      MC_CLASSNB attribute = attributes.MC_METHODlB(MC_CLASSuA.MC_FIELDpA);
      double baseValue = attribute.MC_METHODmB();
      attribute.MC_METHODnB(baseValue + 1.0);
      attribute.MC_METHODnB(baseValue);
      return attribute.MC_METHODoB();
    } else {
      return ((MC_CLASSRA) livingEntity).MC_METHODiB(MC_CLASSuA.MC_FIELDpA);
    }
  }

  @Override
  public double createDouble(Object livingEntity) {
    return ((MC_CLASSRA) livingEntity).MC_METHODiB(MC_CLASSuA.MC_FIELDpA);
  }

  @Override
  public Object getObject(Map entries) {
    return entries.get(MC_CLASSuA.MC_FIELDpA);
  }

  @Override
  public double findDouble(Object itemStack2) {
    MC_CLASSZA itemStack = (MC_CLASSZA) itemStack2;
    double total = this.mcBA.MC_FIELDoA.MC_METHODzA(MC_CLASSuA.MC_FIELDpA);
    Multimap defaultAttributeModifiers;
    Collection items;
    Iterator iterator;
    if ((defaultAttributeModifiers = itemStack.MC_METHODaA().MC_METHOD1A(MC_CLASSvA.MC_FIELDqA))
            != null
        && (items = defaultAttributeModifiers.get(MC_CLASSuA.MC_FIELDpA)) != null
        && (iterator = items.iterator()).hasNext()) {
      MC_CLASSwA item = (MC_CLASSwA) iterator.next();
      total += item.MC_METHOD2A();
    }

    return total;
  }

  @Override
  public Object getObject2(Object itemStack) {
    return ((MC_CLASSZA) itemStack).MC_METHODtA();
  }

  @Override
  public double lookupDouble(Object itemStack2) {
    MC_CLASSZA itemStack = (MC_CLASSZA) itemStack2;
    float floatValue = 1.0F;
    if (itemStack.MC_METHODaA() instanceof MC_CLASSnA) {
      MC_CLASSnA item = (MC_CLASSnA) itemStack.MC_METHODaA();
      floatValue = 1.0F + item.MC_METHODqA();
    } else if (itemStack.MC_METHODaA() instanceof MC_CLASSxA) {
      MC_CLASSxA item2 = (MC_CLASSxA) itemStack.MC_METHODaA();
      floatValue = 1.0F + item2.MC_METHOD3A();
    }

    return floatValue;
  }

  @Override
  public int findInt(Object itemStack2) {
    MC_CLASSZA itemStack;
    if ((itemStack = (MC_CLASSZA) itemStack2).MC_METHODaA() instanceof MC_CLASS1A) {
      MC_CLASS1A item;
      if ((item = (MC_CLASS1A) itemStack.MC_METHODaA()).MC_METHOD4A() == MC_CLASS3A.MC_FIELDtA) {
        return 5;
      }

      if (item.MC_METHOD4A() == MC_CLASS3A.MC_FIELDuA
          || item.MC_METHOD4A() == MC_CLASS3A.MC_FIELDvA) {
        return 4;
      }

      if (item.MC_METHOD4A() == MC_CLASS3A.MC_FIELDwA) {
        return 3;
      }

      if (item.MC_METHOD4A() == MC_CLASS3A.MC_FIELDxA) {
        return 2;
      }

      if (item.MC_METHOD4A() == MC_CLASS3A.MC_FIELDyA) {
        return 6;
      }
    } else {
      if (itemStack.MC_METHODaA() instanceof MC_CLASSnA) {
        return (int)
            super.moduleManager.minecraftBridge.minecraftGameBridge.getDouble(
                itemStack.MC_METHODaA());
      }

      if (itemStack.MC_METHODaA() instanceof MC_CLASS4A) {
        if (((MC_CLASS4A) itemStack.MC_METHODaA())
                .MC_METHOD6A(itemStack, MC_CLASS6A.MC_FIELDzA.MC_METHOD5A())
            > this.mcZA.MC_METHODaA().MC_METHOD7A(this.mcZA, MC_CLASS6A.MC_FIELDzA.MC_METHOD5A())) {
          return 6;
        }

        if (itemStack.MC_METHODaA() == MC_CLASSyA.MC_FIELDrA) {
          return 5;
        }

        if (itemStack.MC_METHODaA() == MC_CLASSyA.MC_FIELD1A) {
          return 4;
        }

        if (itemStack.MC_METHODaA() == MC_CLASSyA.MC_FIELD2A) {
          return 2;
        }

        return 1;
      }

      if (itemStack.MC_METHODaA() instanceof MC_CLASS8A) {
        if (((MC_CLASS8A) itemStack.MC_METHODaA())
                .MC_METHOD8A(itemStack, MC_CLASS6A.MC_FIELD3A.MC_METHOD5A())
            > this.mcZA2
                .MC_METHODaA()
                .MC_METHOD7A(this.mcZA2, MC_CLASS6A.MC_FIELD3A.MC_METHOD5A())) {
          return 6;
        }

        if (itemStack.MC_METHODaA() == MC_CLASSyA.MC_FIELDsA) {
          return 5;
        }

        if (itemStack.MC_METHODaA() == MC_CLASSyA.MC_FIELD4A) {
          return 4;
        }

        if (itemStack.MC_METHODaA() == MC_CLASSyA.MC_FIELD5A) {
          return 2;
        }

        return 1;
      }
    }

    return 0;
  }

  @Override
  public int parseInt(Object livingEntity) {
    MC_CLASSZA useItem;
    MC_CLASSRA livingEntity2;
    return !(useItem = (livingEntity2 = (MC_CLASSRA) livingEntity).MC_METHOD0A()).MC_METHOD$A()
        ? useItem.MC_METHOD_A() - livingEntity2.MC_METHODAB()
        : 0;
  }

  @Override
  public float getFloat() {
    return this.mcBA.MC_METHODBB();
  }

  @Override
  public int createInt(int mcpAIndex, Object itemStack) {
    MC_CLASSZA itemStack2 = (MC_CLASSZA) itemStack;
    return MC_CLASS_A.MC_METHODgB(mcpAs[mcpAIndex], itemStack2);
  }

  @Override
  public int createInt(Object items, Object damageSource) {
    MC_CLASSLB damageSource2 = (MC_CLASSLB) damageSource;
    return MC_CLASS_A.MC_METHODhB((Iterable) items, damageSource2);
  }

  @Override
  public boolean matchesObject(Object value, int mcpAIndex) {
    return (value == mcpAs[mcpAIndex]);
  }

  @Override
  public void update() {
    MC_CLASSWA.MC_METHODtB();
  }

  @Override
  public boolean matchesObject16(Object value) {
    return value instanceof MC_CLASSQB;
  }

  @Override
  public Object createObject(Object itemStack2) {
    MC_CLASSZA itemStack;
    if ((itemStack = (MC_CLASSZA) itemStack2).MC_METHODaA() == MC_CLASSyA.MC_FIELDsB) {
      String text = null;
      MC_CLASSqA tag;
      if ((tag = itemStack.MC_METHODtA()) == null) {
        return "player";
      } else {
        if (tag.MC_METHODuB("SkullOwner", 8)) {
          text = tag.MC_METHODwA("SkullOwner");
        } else if (tag.MC_METHODuB("SkullOwner", 10)) {
          if ((tag = tag.MC_METHODvB("SkullOwner")).MC_METHODuB("Name", 8)) {
            text = tag.MC_METHODwA("Name");
          } else if (tag.MC_METHODuB("Id", 11)) {
            int[] intArray = tag.MC_METHODOC("Id");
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
    return MC_CLASSRB.MC_METHODwB((MC_CLASSZA) itemStack, MC_CLASSyA.MC_FIELDtB);
  }

  @Override
  public int createInt(Object itemStack2) {
    MC_CLASSZA itemStack = (MC_CLASSZA) itemStack2;
    if (itemStack.MC_METHODaA() != MC_CLASSyA.MC_FIELDwB) {
      return 0;
    } else {
      MC_CLASSSB potion;
      if ((potion = MC_CLASSTB.MC_METHODxB(itemStack)) == MC_CLASSUB.MC_FIELDvB) {
        return 0;
      } else {
        for (MC_CLASSFA mobEffectInstance : potion.MC_METHODyB()) {
          if (RegistryAccessor.supportsInt(6, mobEffectInstance.MC_METHODBA())) {
            return mobEffectInstance.MC_METHODzB() + 1;
          }
        }

        return 0;
      }
    }
  }

  @Override
  public boolean containsObject(Object item) {
    if (item instanceof MC_CLASSZA) {
      item = ((MC_CLASSZA) item).MC_METHODaA();
    }

    return item instanceof MC_CLASSnA;
  }

  @Override
  public boolean matchesObject2(Object item) {
    if (item instanceof MC_CLASSZA) {
      item = ((MC_CLASSZA) item).MC_METHODaA();
    }

    return item instanceof MC_CLASS8A;
  }

  @Override
  public boolean isValidObject(Object item) {
    if (item instanceof MC_CLASSZA) {
      item = ((MC_CLASSZA) item).MC_METHODaA();
    }

    return item instanceof MC_CLASS1A;
  }

  @Override
  public Object getObject(Object player) {
    return ((MC_CLASSJA) player).MC_METHOD1B().MC_METHOD2B(3);
  }

  @Override
  public Object findObject(Object player) {
    return ((MC_CLASSJA) player).MC_METHOD1B().MC_METHOD2B(2);
  }

  @Override
  public Object fromObject(Object player) {
    return ((MC_CLASSJA) player).MC_METHOD1B().MC_METHOD2B(1);
  }

  @Override
  public Object parseObject(Object player) {
    return ((MC_CLASSJA) player).MC_METHOD1B().MC_METHOD2B(0);
  }

  @Override
  public final boolean supportsObject(Object abstractArrow) {
    ((MC_CLASSXB) abstractArrow).MC_METHOD5B(this.mcqA);
    return this.mcqA.MC_METHOD6B("inGround");
  }

  @Override
  public void updateObject(Object uniform, Object matrix4f) {
    ((MC_CLASSYB) uniform).MC_METHOD7B((Matrix4f) matrix4f);
  }

  @Override
  public Object getObject() {
    return new MC_CLASSbB(this.mcBA, this.mcBA.MC_METHOD_B().MC_METHODAC());
  }

  @Override
  public void setObject(Object object2) {
    ((MC_CLASSbB) object2).MC_METHODBC();
  }

  @Override
  public void tick() {
    this.mcBA.MC_FIELDiA.MC_METHODCC();
  }

  @Override
  public void writeObject(Object guiGraphics) {
    ((MC_CLASSbB) guiGraphics).MC_METHODDC().MC_METHODVA();
  }

  @Override
  public void onObject(Object guiGraphics) {
    ((MC_CLASSbB) guiGraphics).MC_METHODDC().MC_METHODWA();
  }

  @Override
  public void applyObject(
      Object guiGraphics, float floatValue, float floatValue2, float floatValue3) {
    ((MC_CLASSbB) guiGraphics).MC_METHODDC().MC_METHODEC(floatValue, floatValue2, floatValue3);
  }

  @Override
  public void applyObject(Object guiGraphics, double x, double y, double z) {
    ((MC_CLASSbB) guiGraphics).MC_METHODDC().MC_METHODFC(x, y, z);
  }

  @Override
  public void applyObject(Object poseStack) {
    MC_CLASSVA poseStack2 = (MC_CLASSVA) poseStack;
    MC_CLASSfB mainCamera = MC_CLASSBA.MC_METHODAA().MC_FIELDyB.MC_METHODGC();
    poseStack2.MC_METHODJC(MC_CLASSgB.MC_FIELDzB.MC_METHODIC(mainCamera.MC_METHODHC()));
    poseStack2.MC_METHODJC(MC_CLASSgB.MC_FIELD1B.MC_METHODIC(mainCamera.MC_METHODKC() + 180.0F));
  }

  @Override
  public void applyObject(Object framebufferTarget, Object value) {
    int frameBufferId = this.mcBA.MC_METHODMC().MC_FIELD2B;
    if (framebufferTarget instanceof FramebufferTarget) {
      this.mcBA.MC_METHODMC().MC_FIELD2B = ((FramebufferTarget) framebufferTarget).getInt();
    } else if (framebufferTarget instanceof MC_CLASShB) {
      this.mcBA.MC_METHODMC().MC_FIELD2B = ((MC_CLASShB) framebufferTarget).MC_FIELD2B;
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

    if (framebufferTarget instanceof MC_CLASShB) {
      ((MC_CLASShB) framebufferTarget).MC_METHODNC(true);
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

      this.mcBA.MC_METHODMC().MC_FIELD2B = intValues[0];
      FramebufferAdapter.onBoolean(true);
    }
  }

  @Override
  public void applyEntityVelocityCons(EntityVelocityConsumer entityVelocityConsumer, Object value) {
    MC_CLASSKA scoreboard = this.mcBA.MC_FIELDiA.MC_METHODPC();
    MC_CLASSMA displayObjective = null;
    MC_CLASSQA playersTeam;
    MC_CLASSLA displaySlot;
    if ((playersTeam = scoreboard.MC_METHODRC(this.mcBA.MC_FIELDoA.MC_METHODQC())) != null
        && (displaySlot = MC_CLASSLA.MC_METHODTC(playersTeam.MC_METHODSC())) != null) {
      displayObjective = scoreboard.MC_METHODJA(displaySlot);
    }

    MC_CLASSMA objective;
    if ((objective =
            displayObjective != null
                ? displayObjective
                : scoreboard.MC_METHODJA(MC_CLASSLA.MC_FIELD3B))
        != null) {
      Iterator iterator = scoreboard.MC_METHODUC(objective).iterator();

      while (iterator.hasNext()) {
        MC_CLASSjB item;
        String text = (item = (MC_CLASSjB) iterator.next()).MC_METHODVC();
        MC_CLASSQA playersTeam2 = scoreboard.MC_METHODRC(text);
        MC_CLASSkB component = item.MC_METHODWC();
        entityVelocityConsumer.applyObject(playersTeam2, component, text, value);
      }
    }
  }

  @Override
  public boolean matchesObject20(Object value) {
    return value instanceof MC_CLASSlB;
  }

  @Override
  public boolean matchesObject9(Object value) {
    return (!(!(value instanceof MC_CLASSmB) && !(value instanceof MC_CLASSpB)));
  }

  @Override
  public Object readObject() {
    if (this.object == null) {
      this.object =
          createMcoB(
              StringTable.STR_TEXTURES_ENTITY_PLAYER_SLIM_STEVE.readString(),
              MC_CLASSnB.MC_FIELD4B);
    }

    return this.object;
  }

  private static MC_CLASSoB createMcoB(String text, MC_CLASSnB model) {
    return new MC_CLASSoB(new MC_CLASShA(text), null, null, null, model, true);
  }

  @Override
  public Object createObject(Object guiMessage, Object component) {
    MC_CLASSqB guiMessage2 = (MC_CLASSqB) guiMessage;
    MC_CLASSkB component2 = (MC_CLASSkB) component;
    return new MC_CLASSqB(
        guiMessage2.MC_METHODXC(),
        component2,
        guiMessage2.MC_METHODYC(),
        guiMessage2.MC_METHODZC());
  }

  @Override
  public boolean matchesObject(Object itemStack2) {
    MC_CLASSuB itemStack;
    if (itemStack2 instanceof MC_CLASSuB) {
      return ((itemStack = (MC_CLASSuB) itemStack2).MC_METHODdC() == MC_CLASSvB.MC_FIELD5B);
    } else {
      return ((MC_CLASSwB) itemStack2).MC_METHODeC();
    }
  }

  @Override
  public boolean matchesObject3(Object serverboundPlayerCommandPacket) {
    if (serverboundPlayerCommandPacket instanceof MC_CLASSuB) {
      MC_CLASSuB serverboundPlayerCommandPacket2;
      return (!((serverboundPlayerCommandPacket2 = (MC_CLASSuB) serverboundPlayerCommandPacket)
                  .MC_METHODdC()
              != MC_CLASSvB.MC_FIELD5B
          && serverboundPlayerCommandPacket2.MC_METHODdC() != MC_CLASSvB.MC_FIELD6B));
    } else {
      return super.matchesObject3(serverboundPlayerCommandPacket);
    }
  }

  @Override
  public Object getObject3(Object renderTarget) {
    return MC_CLASSyB.MC_METHODgC((MC_CLASShB) renderTarget);
  }

  @Override
  public void setObject2(Object object2) {
    ((MC_CLASSxB) object2).MC_METHODhC(0, false);
  }
}
