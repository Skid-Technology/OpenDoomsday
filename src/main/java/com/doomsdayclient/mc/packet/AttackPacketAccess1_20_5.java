package com.doomsdayclient.mc.packet;

import com.doomsdayclient.mc.entity.EntityVelocityConsumer;
import com.doomsdayclient.mc.inventory.InventoryClickTransaction;
import com.doomsdayclient.mc.registry.RegistryAccessor;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastHashMap;
import io.netty.buffer.ByteBuf;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS2B;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS4B;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASS9A;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSGB;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSRB;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSUA;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXA;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSZB;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASScB;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSmB;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSnB;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSpB;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSqB;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSrB;
import net.minecraft.obf.MC_CLASSsA;
import net.minecraft.obf.MC_CLASSsB;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASStB;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSuB;
import net.minecraft.obf.MC_CLASSvB;
import net.minecraft.obf.MC_CLASSwA;
import net.minecraft.obf.MC_CLASSwB;
import net.minecraft.obf.MC_CLASSyA;
import net.minecraft.obf.MC_CLASSzA;
import org.joml.Matrix4f;

public class AttackPacketAccess1_20_5 extends AttackPacketAccess {
  public MC_CLASSIA mcIA = MC_CLASSIA.MC_METHODAA();
  public static MC_CLASS4A[] mc4As;
  public MC_CLASSKA mcKA = new MC_CLASSKA(MC_CLASSNA.MC_FIELDqA);
  public MC_CLASSKA mcKA2 = new MC_CLASSKA(MC_CLASSNA.MC_FIELDrA);
  public MC_CLASSZB mcZB = new MC_CLASSZB();
  public Object object;

  static {
    (mc4As = new MC_CLASS4A[64])[0] = MC_CLASSQB.MC_FIELDQB;
    mc4As[1] = MC_CLASSQB.MC_FIELDRB;
    mc4As[2] = MC_CLASSQB.MC_FIELDSB;
    mc4As[3] = MC_CLASSQB.MC_FIELDTB;
    mc4As[4] = MC_CLASSQB.MC_FIELDUB;
    mc4As[5] = MC_CLASSQB.MC_FIELDVB;
    mc4As[6] = MC_CLASSQB.MC_FIELDWB;
    mc4As[7] = MC_CLASSQB.MC_FIELDXB;
    mc4As[8] = MC_CLASSQB.MC_FIELDYB;
    mc4As[9] = MC_CLASSQB.MC_FIELDZB;
    mc4As[10] = MC_CLASSQB.MC_FIELDaB;
    mc4As[11] = MC_CLASSQB.MC_FIELDbB;
    mc4As[12] = MC_CLASSQB.MC_FIELDcB;
    mc4As[13] = MC_CLASSQB.MC_FIELDdB;
    mc4As[14] = MC_CLASSQB.MC_FIELDeB;
    mc4As[15] = MC_CLASSQB.MC_FIELDfB;
    mc4As[16] = MC_CLASSQB.MC_FIELDgB;
    mc4As[17] = MC_CLASSQB.MC_FIELDhB;
    mc4As[18] = MC_CLASSQB.MC_FIELDiB;
    mc4As[19] = MC_CLASSQB.MC_FIELDjB;
    mc4As[20] = MC_CLASSQB.MC_FIELDkB;
    mc4As[21] = MC_CLASSQB.MC_FIELDlB;
    mc4As[22] = MC_CLASSQB.MC_FIELDmB;
    mc4As[23] = MC_CLASSQB.MC_FIELDnB;
    mc4As[24] = MC_CLASSQB.MC_FIELDoB;
    mc4As[25] = MC_CLASSQB.MC_FIELDpB;
    mc4As[26] = MC_CLASSQB.MC_FIELDqB;
    mc4As[27] = MC_CLASSQB.MC_FIELDrB;
    mc4As[28] = MC_CLASSQB.MC_FIELDsB;
    mc4As[29] = MC_CLASSQB.MC_FIELDtB;
    mc4As[30] = MC_CLASSQB.MC_FIELDuB;
    mc4As[31] = MC_CLASSQB.MC_FIELDvB;
    mc4As[32] = MC_CLASSQB.MC_FIELDwB;
    mc4As[33] = MC_CLASSQB.MC_FIELDxB;
    mc4As[34] = MC_CLASSQB.MC_FIELDyB;
    mc4As[35] = MC_CLASSQB.MC_FIELDzB;
    mc4As[36] = MC_CLASSQB.MC_FIELD1B;
    mc4As[37] = MC_CLASSQB.MC_FIELD2B;
    mc4As[38] = MC_CLASSQB.MC_FIELD3B;
    mc4As[39] = MC_CLASSQB.MC_FIELD4B;
    mc4As[40] = MC_CLASSQB.MC_FIELD5B;
    mc4As[41] = MC_CLASSQB.MC_FIELD6B;
  }

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object serverboundContainerClickPacket) {
    MC_CLASSdB serverboundContainerClickPacket2 = (MC_CLASSdB) serverboundContainerClickPacket;
    return new InventoryClickTransaction(
        serverboundContainerClickPacket2.MC_METHODzB(),
        serverboundContainerClickPacket2.MC_METHOD1B(),
        serverboundContainerClickPacket2.MC_METHOD2B(),
        serverboundContainerClickPacket2.MC_METHOD3B().ordinal(),
        this.mcIA.MC_FIELDvA);
  }

  @Override
  public int getInt(Object abstractTexture) {
    return ((MC_CLASSaB) abstractTexture).MC_METHODuB();
  }

  @Override
  public boolean isActive() {
    return this.mcIA.MC_METHODBA().MC_METHODCA();
  }

  @Override
  public void applyInt(int intValue, Object entity) {
    this.mcIA.MC_FIELDsA.MC_METHODDA((MC_CLASSDA) entity);
  }

  @Override
  public void setString(String string) {
    if (string.length() > 0) {
      if (string.charAt(0) == '/') {
        string = string.substring(1);
      }

      this.mcIA.MC_FIELDvA.MC_FIELD7B.MC_METHODlB(string);
    }
  }

  @Override
  public void applyObject(Object livingEntity, float floatValue) {
    ((MC_CLASSRA) livingEntity)
        .MC_METHODEA()
        .MC_METHODFA(MC_CLASSTA.MC_FIELDtA)
        .MC_METHODGA(floatValue);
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
        .MC_METHODKA(doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, intValue);
  }

  @Override
  public int createInt(Object entity2, int index) {
    try {
      MC_CLASSZA entity = (MC_CLASSZA) entity2;
      MC_CLASSaA scoreboard;
      MC_CLASSeA playerScoreInfo;
      MC_CLASScA displayObjective;
      if ((scoreboard = entity.MC_METHODLA()) != null
          && (displayObjective = scoreboard.MC_METHODNA(MC_CLASSbA.MC_METHODMA()[index])) != null
          && (playerScoreInfo = scoreboard.MC_METHODOA(entity, displayObjective)) != null) {
        return ((MC_CLASSfA) playerScoreInfo).MC_METHODPA();
      }
    } catch (Exception exception) {
    }

    return -1;
  }

  @Override
  public int getInt() {
    return this.mcIA.MC_FIELDvA.MC_METHODvB().MC_FIELDBC;
  }

  @Override
  public void setInt(int selected) {
    this.mcIA.MC_FIELDvA.MC_METHODvB().MC_FIELDBC = selected;
  }

  @Override
  public float createFloat(Object value, Object value2, Object value3) {
    return 0.0F;
  }

  @Override
  public Object lookupObject(Object entity) {
    return ((MC_CLASSDA) entity).MC_METHODQA();
  }

  @Override
  public float buildFloat() {
    return MC_CLASSRB.MC_METHODmB(this.mcIA.MC_FIELDvA);
  }

  @Override
  public float readFloat() {
    return (float) this.mcIA.MC_FIELDvA.MC_METHODWA();
  }

  @Override
  public void dispatch() {
    MC_CLASSkA.MC_METHODXA().popMatrix();
  }

  @Override
  public void onUpdate() {
    MC_CLASSkA.MC_METHODXA().pushMatrix();
  }

  @Override
  public void execute2() {
    MC_CLASSkA.MC_METHODXA().set(MC_CLASSkA.MC_METHODYA());
  }

  @Override
  public void execute() {
    this.mcIA.MC_METHODTC().MC_METHODVC(this.mcIA.MC_METHODTC().MC_METHODUC());
  }

  @Override
  public int getInt2(Object itemStack) {
    MC_CLASSnA colorComponent =
        (MC_CLASSnA) ((MC_CLASSKA) itemStack).MC_METHODaA(MC_CLASSmA.MC_FIELDwA);
    if (colorComponent == null) {
      return -1;
    } else {
      int intValue;
      int intValue2 = (intValue = colorComponent.MC_METHODbA()) >> 16 & 0xFF;
      int intValue3 = intValue >> 8 & 0xFF;
      return (intValue & 0xFF) << 16 | intValue3 << 8 | intValue2 | 0xFF000000;
    }
  }

  @Override
  public void applyObject(Object itemStack, int intValue) {
    ((MC_CLASSKA) itemStack).MC_METHODcA(MC_CLASSmA.MC_FIELDwA, new MC_CLASSnA(intValue, false));
  }

  @Override
  public void writeObject(Object friendlyByteBuf, Object serverboundInteractPacket) {
    if (serverboundInteractPacket.getClass() == MC_CLASSoA.class) {
      MC_CLASSoA.MC_FIELDxA.MC_METHODdA(
          (MC_CLASSqA) friendlyByteBuf, (MC_CLASSoA) serverboundInteractPacket);
    } else if (serverboundInteractPacket.getClass() == MC_CLASSrA.class) {
      MC_CLASSrA.MC_FIELDyA.MC_METHODdA(
          (MC_CLASSqA) friendlyByteBuf, (MC_CLASSrA) serverboundInteractPacket);
    } else {
      if (serverboundInteractPacket.getClass() == MC_CLASSsA.class) {
        MC_CLASSsA.MC_FIELDzA.MC_METHODdA(
            new MC_CLASStA((MC_CLASSqA) friendlyByteBuf, null),
            (MC_CLASSsA) serverboundInteractPacket);
      }
    }
  }

  @Override
  public Object computeObject(Object registryFriendlyByteBuf, Object value) {
    registryFriendlyByteBuf =
        new MC_CLASStA(
            (ByteBuf) registryFriendlyByteBuf, MC_CLASSuA.MC_METHODeA(MC_CLASSWA.MC_FIELD1A));
    this.writeObject(registryFriendlyByteBuf, value);
    return registryFriendlyByteBuf;
  }

  @Override
  public Object findObject(Object entityDataSerializer, Object registryFriendlyByteBuf) {
    return ((MC_CLASSwA) entityDataSerializer)
        .MC_METHODfA().MC_METHODgA((MC_CLASStA) registryFriendlyByteBuf);
  }

  @Override
  public double getDouble(Object item) {
    if (item instanceof MC_CLASSKA) {
      item = ((MC_CLASSKA) item).MC_METHODsA();
    }

    return ((MC_CLASSyA) ((MC_CLASSMA) item).MC_METHODhA().MC_METHODiA(MC_CLASSmA.MC_FIELD2A))
        .MC_METHODjA(0.0, MC_CLASSzA.MC_FIELD3A);
  }

  @Override
  public boolean checkObject(Object item) {
    if (item instanceof MC_CLASSKA) {
      item = ((MC_CLASSKA) item).MC_METHODsA();
    }

    return item instanceof MC_CLASS8A;
  }

  @Override
  public double createDouble(
      float floatValue, Object damageSource, float floatValue2, float floatValue3) {
    return MC_CLASS2A.MC_METHODkA(floatValue, (MC_CLASS1A) damageSource, floatValue2, floatValue3);
  }

  @Override
  public void applyObject(Object itemStack, FastHashMap fastHashMap) {
    MC_CLASS3A orDefault;
    Iterator iterator =
        (orDefault =
                (MC_CLASS3A)
                    ((MC_CLASSKA) itemStack)
                        .MC_METHODlA(MC_CLASSmA.MC_FIELD4A, MC_CLASS3A.MC_FIELD5A))
            .MC_METHODmA().iterator();

    while (iterator.hasNext()) {
      MC_CLASSJA item;
      MC_CLASS4A enchantment = (MC_CLASS4A) (item = (MC_CLASSJA) iterator.next()).MC_METHODIA();
      fastHashMap.createObject(item.MC_METHODIA(), orDefault.MC_METHODnA(enchantment));
    }
  }

  @Override
  public Object getObject2(Object itemStack) {
    return ((MC_CLASSKA) itemStack).MC_METHODiB();
  }

  @Override
  public double lookupDouble(Object itemStack2) {
    MC_CLASSKA itemStack = (MC_CLASSKA) itemStack2;
    float floatValue = 1.0F;
    if (itemStack.MC_METHODsA() instanceof MC_CLASS7A) {
      MC_CLASS7A item = (MC_CLASS7A) itemStack.MC_METHODsA();
      floatValue = (float) (1.0 + this.getDouble(item));
    } else if (itemStack.MC_METHODsA() instanceof MC_CLASS8A) {
      MC_CLASS8A item2 = (MC_CLASS8A) itemStack.MC_METHODsA();
      floatValue = (float) (1.0 + this.getDouble(item2));
    }

    return floatValue;
  }

  @Override
  public double parseDouble(Object livingEntity) {
    MC_CLASSSA attributes;
    if ((attributes = ((MC_CLASSRA) livingEntity).MC_METHODEA())
        .MC_METHODfB(MC_CLASSTA.MC_FIELD6A)) {
      MC_CLASSUA attribute = attributes.MC_METHODFA(MC_CLASSTA.MC_FIELD6A);
      double baseValue = attribute.MC_METHODgB();
      attribute.MC_METHODGA(baseValue + 1.0);
      attribute.MC_METHODGA(baseValue);
      return attribute.MC_METHODhB();
    } else {
      return ((MC_CLASSRA) livingEntity).MC_METHODeB(MC_CLASSTA.MC_FIELD6A);
    }
  }

  @Override
  public double createDouble(Object livingEntity) {
    return ((MC_CLASSRA) livingEntity).MC_METHODeB(MC_CLASSTA.MC_FIELD6A);
  }

  @Override
  public Object getObject(Map entries) {
    return entries.get(MC_CLASSTA.MC_FIELD6A);
  }

  @Override
  public double findDouble(Object item) {
    item = ((MC_CLASSKA) item).MC_METHODsA();
    double total = this.mcIA.MC_FIELDvA.MC_METHODtA(MC_CLASSTA.MC_FIELD6A);
    Iterator iterator =
        ((MC_CLASSyA) ((MC_CLASSMA) item).MC_METHODhA().MC_METHODiA(MC_CLASSmA.MC_FIELD2A))
            .MC_METHODuA().iterator();

    while (iterator.hasNext()) {
      MC_CLASS9A item2;
      if ((item2 = (MC_CLASS9A) iterator.next()).MC_METHODvA() == MC_CLASSTA.MC_FIELD6A) {
        total += item2.MC_METHODwA().MC_METHODxA();
      }
    }

    return total;
  }

  @Override
  public int findInt(Object itemStack2) {
    MC_CLASSKA itemStack;
    if ((itemStack = (MC_CLASSKA) itemStack2).MC_METHODsA() instanceof A) {
      A item;
      if ((item = (A) itemStack.MC_METHODsA()).MC_METHODyA() == MC_CLASS_A.MC_FIELD7A) {
        return 5;
      }

      if (item.MC_METHODyA() == MC_CLASS_A.MC_FIELD8A
          || item.MC_METHODyA() == MC_CLASS_A.MC_FIELD9A) {
        return 4;
      }

      if (item.MC_METHODyA() == MC_CLASS_A.MC_FIELD0A) {
        return 3;
      }

      if (item.MC_METHODyA() == MC_CLASS_A.MC_FIELD$A) {
        return 2;
      }

      if (item.MC_METHODyA() == MC_CLASS_A.MC_FIELD_A) {
        return 6;
      }
    } else {
      if (itemStack.MC_METHODsA() instanceof MC_CLASS7A) {
        return (int)
            super.moduleManager.minecraftBridge.minecraftGameBridge.getDouble(
                itemStack.MC_METHODsA());
      }

      if (itemStack.MC_METHODsA() instanceof MC_CLASSAB) {
        if (((MC_CLASSAB) itemStack.MC_METHODsA())
                .MC_METHOD1A(itemStack, MC_CLASSCB.MC_FIELDAB.MC_METHODzA())
            > this.mcKA.MC_METHODsA().MC_METHOD2A(this.mcKA, MC_CLASSCB.MC_FIELDAB.MC_METHODzA())) {
          return 6;
        }

        if (itemStack.MC_METHODsA() == MC_CLASSNA.MC_FIELDqA) {
          return 5;
        }

        if (itemStack.MC_METHODsA() == MC_CLASSNA.MC_FIELDBB) {
          return 4;
        }

        if (itemStack.MC_METHODsA() == MC_CLASSNA.MC_FIELDCB) {
          return 2;
        }

        return 1;
      }

      if (itemStack.MC_METHODsA() instanceof MC_CLASSEB) {
        if (((MC_CLASSEB) itemStack.MC_METHODsA())
                .MC_METHOD3A(itemStack, MC_CLASSCB.MC_FIELDDB.MC_METHODzA())
            > this.mcKA2
                .MC_METHODsA()
                .MC_METHOD2A(this.mcKA2, MC_CLASSCB.MC_FIELDDB.MC_METHODzA())) {
          return 6;
        }

        if (itemStack.MC_METHODsA() == MC_CLASSNA.MC_FIELDrA) {
          return 5;
        }

        if (itemStack.MC_METHODsA() == MC_CLASSNA.MC_FIELDEB) {
          return 4;
        }

        if (itemStack.MC_METHODsA() == MC_CLASSNA.MC_FIELDFB) {
          return 2;
        }

        return 1;
      }
    }

    return 0;
  }

  @Override
  public int parseInt(Object livingEntity) {
    MC_CLASSKA useItem;
    MC_CLASSRA livingEntity2;
    return !(useItem = (livingEntity2 = (MC_CLASSRA) livingEntity).MC_METHOD4A()).MC_METHOD5A()
        ? useItem.MC_METHOD6A() - livingEntity2.MC_METHOD7A()
        : 0;
  }

  @Override
  public float getFloat() {
    return this.mcIA.MC_METHOD8A();
  }

  @Override
  public int createInt(int mc4AIndex, Object itemStack) {
    return ((MC_CLASSKA) itemStack).MC_METHODaB().MC_METHODnA(mc4As[mc4AIndex]);
  }

  @Override
  public boolean matchesObject22(Object item) {
    if (item instanceof MC_CLASSKA) {
      item = ((MC_CLASSKA) item).MC_METHODsA();
    }

    return item instanceof MC_CLASSSB;
  }

  @Override
  public boolean containsObject(Object item) {
    if (item instanceof MC_CLASSKA) {
      item = ((MC_CLASSKA) item).MC_METHODsA();
    }

    return item instanceof MC_CLASS7A;
  }

  @Override
  public int createInt(Object items, Object damageSource) {
    MC_CLASS1A damageSource2 = (MC_CLASS1A) damageSource;
    return MC_CLASSRB.MC_METHODbB((Iterable) items, damageSource2);
  }

  @Override
  public boolean matchesObject(Object holder, int mc4AIndex) {
    if (holder instanceof MC_CLASSJA) {
      return (((MC_CLASSJA) holder).MC_METHODIA() == mc4As[mc4AIndex]);
    } else {
      return (holder == mc4As[mc4AIndex]);
    }
  }

  @Override
  public void update() {
    MC_CLASSkA.MC_METHODnB();
  }

  @Override
  public boolean matchesObject16(Object value) {
    return value instanceof MC_CLASSVB;
  }

  @Override
  public Object createObject(Object itemStack) {
    Object value;
    return (value = ((MC_CLASSKA) itemStack).MC_METHODaA(MC_CLASSmA.MC_FIELD8B)) == null
        ? "player"
        : value;
  }

  @Override
  public boolean matchesObject4(Object itemStack) {
    MC_CLASSWB chargedProjectiles;
    return (!((chargedProjectiles =
                (MC_CLASSWB) ((MC_CLASSKA) itemStack).MC_METHODaA(MC_CLASSmA.MC_FIELD9B))
            == null)
        && (chargedProjectiles.MC_METHODoB(MC_CLASSNA.MC_FIELD0B)));
  }

  @Override
  public int createInt(Object itemStack2) {
    MC_CLASSKA itemStack = (MC_CLASSKA) itemStack2;
    MC_CLASSXB component;
    if (itemStack.MC_METHODsA() == MC_CLASSNA.MC_FIELD_B
        && (component = (MC_CLASSXB) itemStack.MC_METHODaA(MC_CLASSmA.MC_FIELDAC)) != null) {
      for (MC_CLASSXA mobEffectInstance : component.MC_METHODqB()) {
        if (RegistryAccessor.supportsInt(6, mobEffectInstance.MC_METHODHA())) {
          return mobEffectInstance.MC_METHODrB() + 1;
        }
      }
    }

    return 0;
  }

  @Override
  public Object getObject(Object player) {
    return ((MC_CLASSZA) player).MC_METHODsB().MC_METHODtB(3);
  }

  @Override
  public boolean matchesObject2(Object item) {
    if (item instanceof MC_CLASSKA) {
      item = ((MC_CLASSKA) item).MC_METHODsA();
    }

    return item instanceof MC_CLASSEB;
  }

  @Override
  public boolean isValidObject(Object item) {
    if (item instanceof MC_CLASSKA) {
      item = ((MC_CLASSKA) item).MC_METHODsA();
    }

    return item instanceof A;
  }

  @Override
  public Object findObject(Object player) {
    return ((MC_CLASSZA) player).MC_METHODsB().MC_METHODtB(2);
  }

  @Override
  public Object fromObject(Object player) {
    return ((MC_CLASSZA) player).MC_METHODsB().MC_METHODtB(1);
  }

  @Override
  public Object parseObject(Object player) {
    return ((MC_CLASSZA) player).MC_METHODsB().MC_METHODtB(0);
  }

  @Override
  public final boolean supportsObject(Object abstractArrow) {
    ((MC_CLASSbB) abstractArrow).MC_METHODwB(this.mcZB);
    return this.mcZB.MC_METHODxB("inGround");
  }

  @Override
  public void updateObject(Object uniform, Object matrix4f) {
    ((MC_CLASScB) uniform).MC_METHODyB((Matrix4f) matrix4f);
  }

  @Override
  public Object getObject() {
    return new MC_CLASSfB(this.mcIA, this.mcIA.MC_METHOD4B().MC_METHOD5B());
  }

  @Override
  public void setObject(Object object2) {
    ((MC_CLASSfB) object2).MC_METHOD6B();
  }

  @Override
  public void tick() {
    this.mcIA.MC_FIELDsA.MC_METHOD7B();
  }

  @Override
  public void writeObject(Object guiGraphics) {
    ((MC_CLASSfB) guiGraphics).MC_METHOD8B().MC_METHOD9B();
  }

  @Override
  public void onObject(Object guiGraphics) {
    ((MC_CLASSfB) guiGraphics).MC_METHOD8B().MC_METHOD0B();
  }

  @Override
  public void applyObject(
      Object guiGraphics, float floatValue, float floatValue2, float floatValue3) {
    ((MC_CLASSfB) guiGraphics).MC_METHOD8B().MC_METHOD$B(floatValue, floatValue2, floatValue3);
  }

  @Override
  public void applyObject(Object guiGraphics, double x, double y, double z) {
    ((MC_CLASSfB) guiGraphics).MC_METHOD8B().MC_METHOD_B(x, y, z);
  }

  @Override
  public void applyObject(Object poseStack) {
    MC_CLASSiB poseStack2 = (MC_CLASSiB) poseStack;
    MC_CLASSkB mainCamera = MC_CLASSIA.MC_METHODAA().MC_FIELDCC.MC_METHODAC();
    poseStack2.MC_METHODDC(MC_CLASSlB.MC_FIELDDC.MC_METHODCC(mainCamera.MC_METHODBC()));
    poseStack2.MC_METHODDC(MC_CLASSlB.MC_FIELDEC.MC_METHODCC(mainCamera.MC_METHODEC() + 180.0F));
  }

  @Override
  public void applyObject(Object framebufferTarget, Object value) {
    int frameBufferId = this.mcIA.MC_METHODGC().MC_FIELDFC;
    if (framebufferTarget instanceof FramebufferTarget) {
      this.mcIA.MC_METHODGC().MC_FIELDFC = ((FramebufferTarget) framebufferTarget).getInt();
    } else if (framebufferTarget instanceof MC_CLASSmB) {
      this.mcIA.MC_METHODGC().MC_FIELDFC = ((MC_CLASSmB) framebufferTarget).MC_FIELDFC;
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

    if (framebufferTarget instanceof MC_CLASSmB) {
      ((MC_CLASSmB) framebufferTarget).MC_METHODHC(true);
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

      this.mcIA.MC_METHODGC().MC_FIELDFC = intValues[0];
      FramebufferAdapter.onBoolean(true);
    }
  }

  @Override
  public boolean matchesObject25(Object itemStack) {
    if (itemStack instanceof MC_CLASSKA) {
      return ((MC_CLASSKA) itemStack).MC_METHODsA() instanceof MC_CLASSnB;
    } else {
      return ((itemStack instanceof MC_CLASSMA) && ((MC_CLASSMA) itemStack instanceof MC_CLASSnB));
    }
  }

  @Override
  public void applyEntityVelocityCons(EntityVelocityConsumer entityVelocityConsumer, Object value) {
    MC_CLASSaA scoreboard = this.mcIA.MC_FIELDsA.MC_METHODIC();
    MC_CLASScA displayObjective = null;
    MC_CLASSgA playersTeam;
    MC_CLASSbA displaySlot;
    if ((playersTeam = scoreboard.MC_METHODKC(this.mcIA.MC_FIELDvA.MC_METHODJC())) != null
        && (displaySlot = MC_CLASSbA.MC_METHODMC(playersTeam.MC_METHODLC())) != null) {
      displayObjective = scoreboard.MC_METHODNA(displaySlot);
    }

    MC_CLASScA objective;
    if ((objective =
            displayObjective != null
                ? displayObjective
                : scoreboard.MC_METHODNA(MC_CLASSbA.MC_FIELDGC))
        != null) {
      Iterator iterator = scoreboard.MC_METHODNC(objective).iterator();

      while (iterator.hasNext()) {
        MC_CLASSpB item;
        String text = (item = (MC_CLASSpB) iterator.next()).MC_METHODOC();
        MC_CLASSgA playersTeam2 = scoreboard.MC_METHODKC(text);
        MC_CLASSqB component = item.MC_METHODPC();
        entityVelocityConsumer.applyObject(playersTeam2, component, text, value);
      }
    }
  }

  @Override
  public boolean matchesObject20(Object value) {
    return value instanceof MC_CLASSrB;
  }

  @Override
  public boolean matchesObject9(Object value) {
    return (!(!(value instanceof MC_CLASSsB) && !(value instanceof MC_CLASSvB)));
  }

  @Override
  public Object readObject() {
    if (this.object == null) {
      this.object =
          createMcuB(
              StringTable.STR_TEXTURES_ENTITY_PLAYER_SLIM_STEVE.readString(),
              MC_CLASStB.MC_FIELDHC);
    }

    return this.object;
  }

  private static MC_CLASSuB createMcuB(String text, MC_CLASStB model) {
    return new MC_CLASSuB(new MC_CLASSGB(text), null, null, null, model, true);
  }

  @Override
  public Object createObject(Object guiMessage, Object component) {
    MC_CLASSwB guiMessage2 = (MC_CLASSwB) guiMessage;
    MC_CLASSqB component2 = (MC_CLASSqB) component;
    return new MC_CLASSwB(
        guiMessage2.MC_METHODQC(),
        component2,
        guiMessage2.MC_METHODRC(),
        guiMessage2.MC_METHODSC());
  }

  @Override
  public boolean matchesObject(Object itemStack2) {
    MC_CLASS1B itemStack;
    if (itemStack2 instanceof MC_CLASS1B) {
      return ((itemStack = (MC_CLASS1B) itemStack2).MC_METHODWC() == MC_CLASS2B.MC_FIELDIC);
    } else {
      return ((MC_CLASS3B) itemStack2).MC_METHODXC();
    }
  }

  @Override
  public boolean matchesObject3(Object serverboundPlayerCommandPacket) {
    if (serverboundPlayerCommandPacket instanceof MC_CLASS1B) {
      MC_CLASS1B serverboundPlayerCommandPacket2;
      return (!((serverboundPlayerCommandPacket2 = (MC_CLASS1B) serverboundPlayerCommandPacket)
                  .MC_METHODWC()
              != MC_CLASS2B.MC_FIELDIC
          && serverboundPlayerCommandPacket2.MC_METHODWC() != MC_CLASS2B.MC_FIELDJC));
    } else {
      return super.matchesObject3(serverboundPlayerCommandPacket);
    }
  }

  @Override
  public Object getObject3(Object renderTarget) {
    return MC_CLASS5B.MC_METHODZC((MC_CLASSmB) renderTarget);
  }

  @Override
  public void setObject2(Object object2) {
    ((MC_CLASS4B) object2).MC_METHODaC(0, false);
  }
}
