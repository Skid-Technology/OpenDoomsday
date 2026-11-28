package com.doomsdayclient.mc.world;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.entity.EntityVelocityConsumer;
import com.doomsdayclient.mc.inventory.InventoryClickTransaction;
import com.doomsdayclient.mc.registry.RegistryAccessor;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.reflect.MethodInvoker;
import com.doomsdayclient.reflect.ReflectionBinding;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.math.MathHelper;
import com.google.common.collect.Multimap;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.obf.MC_CLASS.B;
import net.minecraft.obf.MC_CLASS0B;
import net.minecraft.obf.MC_CLASS1C;
import net.minecraft.obf.MC_CLASS2C;
import net.minecraft.obf.MC_CLASS3C;
import net.minecraft.obf.MC_CLASS4C;
import net.minecraft.obf.MC_CLASS8B;
import net.minecraft.obf.MC_CLASS9B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAC;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSCC;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSDC;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSEC;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSHC;
import net.minecraft.obf.MC_CLASSIB;
import net.minecraft.obf.MC_CLASSIC;
import net.minecraft.obf.MC_CLASSJC;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSLC;
import net.minecraft.obf.MC_CLASSMB;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSNC;
import net.minecraft.obf.MC_CLASSOB;
import net.minecraft.obf.MC_CLASSPC;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSQC;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSUA;
import net.minecraft.obf.MC_CLASSVC;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASS_B;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASScC;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSdC;
import net.minecraft.obf.MC_CLASSeC;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASSfC;
import net.minecraft.obf.MC_CLASSgC;
import net.minecraft.obf.MC_CLASShC;
import net.minecraft.obf.MC_CLASSjC;
import net.minecraft.obf.MC_CLASSkC;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSmB;
import net.minecraft.obf.MC_CLASSnB;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSoC;
import net.minecraft.obf.MC_CLASSpB;
import net.minecraft.obf.MC_CLASSqB;
import net.minecraft.obf.MC_CLASSrB;
import net.minecraft.obf.MC_CLASSrC;
import net.minecraft.obf.MC_CLASSsC;
import net.minecraft.obf.MC_CLASStC;
import net.minecraft.obf.MC_CLASSuC;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSvB;
import net.minecraft.obf.MC_CLASSvC;
import net.minecraft.obf.MC_CLASSwC;
import net.minecraft.obf.MC_CLASSxC;
import net.minecraft.obf.MC_CLASSyA;
import net.minecraft.obf.MC_CLASSyB;
import net.minecraft.obf.MC_CLASSyC;
import net.minecraft.obf.MC_CLASSzC;

public class ClientWorldAccess1_19 extends ClientWorldAccess {
  public static MC_CLASSKB[] mcKBs;
  public MC_CLASSQA mcQA = MC_CLASSQA.MC_METHODDA();
  public MethodInvoker methodInvoker2;
  public FastHashMap fastHashMap = new FastHashMap();
  public MC_CLASSyA mcyA = new MC_CLASSyA(MC_CLASSDB.MC_FIELD5C);
  public MC_CLASSyA mcyA2 = new MC_CLASSyA(MC_CLASSDB.MC_FIELD6C);
  public byte[] bytes = new byte[128];
  public MC_CLASS_B mc_B = new MC_CLASS_B();
  public long address;
  public int index;

  static {
    (mcKBs = new MC_CLASSKB[64])[0] = MC_CLASSPC.MC_FIELDMD;
    mcKBs[1] = MC_CLASSPC.MC_FIELDND;
    mcKBs[2] = MC_CLASSPC.MC_FIELDOD;
    mcKBs[3] = MC_CLASSPC.MC_FIELDPD;
    mcKBs[4] = MC_CLASSPC.MC_FIELDQD;
    mcKBs[5] = MC_CLASSPC.MC_FIELDRD;
    mcKBs[6] = MC_CLASSPC.MC_FIELDSD;
    mcKBs[7] = MC_CLASSPC.MC_FIELDTD;
    mcKBs[8] = MC_CLASSPC.MC_FIELDUD;
    mcKBs[9] = MC_CLASSPC.MC_FIELDVD;
    mcKBs[10] = MC_CLASSPC.MC_FIELDWD;
    mcKBs[11] = MC_CLASSPC.MC_FIELDXD;
    mcKBs[12] = MC_CLASSPC.MC_FIELDYD;
    mcKBs[13] = MC_CLASSPC.MC_FIELDZD;
    mcKBs[14] = MC_CLASSPC.MC_FIELDaD;
    mcKBs[15] = MC_CLASSPC.MC_FIELDbD;
    mcKBs[16] = MC_CLASSPC.MC_FIELDcD;
    mcKBs[17] = MC_CLASSPC.MC_FIELDdD;
    mcKBs[18] = MC_CLASSPC.MC_FIELDeD;
    mcKBs[19] = MC_CLASSPC.MC_FIELDfD;
    mcKBs[20] = MC_CLASSPC.MC_FIELDgD;
    mcKBs[21] = MC_CLASSPC.MC_FIELDhD;
    mcKBs[22] = MC_CLASSPC.MC_FIELDiD;
    mcKBs[23] = MC_CLASSPC.MC_FIELDjD;
    mcKBs[24] = MC_CLASSPC.MC_FIELDkD;
    mcKBs[25] = MC_CLASSPC.MC_FIELDlD;
    mcKBs[26] = MC_CLASSPC.MC_FIELDmD;
    mcKBs[27] = MC_CLASSPC.MC_FIELDnD;
    mcKBs[28] = MC_CLASSPC.MC_FIELDoD;
    mcKBs[29] = MC_CLASSPC.MC_FIELDpD;
    mcKBs[30] = MC_CLASSPC.MC_FIELDqD;
    mcKBs[31] = MC_CLASSPC.MC_FIELDrD;
    mcKBs[32] = MC_CLASSPC.MC_FIELDsD;
    mcKBs[33] = MC_CLASSPC.MC_FIELDtD;
    mcKBs[34] = MC_CLASSPC.MC_FIELDuD;
    mcKBs[35] = MC_CLASSPC.MC_FIELDvD;
    mcKBs[36] = MC_CLASSPC.MC_FIELDwD;
    mcKBs[40] = MC_CLASSPC.MC_FIELDxD;
    mcKBs[41] = MC_CLASSPC.MC_FIELDyD;
  }

  @Override
  public int getInt(Object abstractTexture) {
    return ((MC_CLASSfC) abstractTexture).MC_METHODwG();
  }

  @Override
  public float createFloat(Object value, Object value2, Object value3) {
    return 0.0F;
  }

  @Override
  public void execute() {
    this.mcQA.MC_METHODeA().MC_METHODbH(this.mcQA.MC_METHODeA().MC_METHODQC());
  }

  @Override
  public void updateObject(Object uniform, Object matrix4f) {
    ((MC_CLASSrB) uniform).MC_METHODVE((MC_CLASSAA) matrix4f);
  }

  @Override
  public boolean matchesObject15(Object value) {
    return (value == MC_CLASSDB.MC_FIELDWC);
  }

  @Override
  public boolean isActive() {
    return this.mcQA.MC_FIELDBA.MC_FIELDRB;
  }

  @Override
  public double getDouble() {
    return (Double) this.mcQA.MC_FIELDBA.MC_METHODpG().MC_METHODXE();
  }

  @Override
  public boolean isActive4() {
    return (Boolean) this.mcQA.MC_FIELDBA.MC_METHODqG().MC_METHODXE();
  }

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object serverboundContainerClickPacket) {
    MC_CLASShC serverboundContainerClickPacket2 = (MC_CLASShC) serverboundContainerClickPacket;
    return new InventoryClickTransaction(
        serverboundContainerClickPacket2.MC_METHODzG(),
        serverboundContainerClickPacket2.MC_METHOD1G(),
        serverboundContainerClickPacket2.MC_METHOD2G(),
        serverboundContainerClickPacket2.MC_METHOD3G().ordinal(),
        this.mcQA.MC_FIELDVB);
  }

  @Override
  public void applyInt(int intValue, Object abstractClientPlayer) {
    if (abstractClientPlayer instanceof MC_CLASSvA) {
      this.mcQA.MC_FIELDSB.MC_METHODnC(intValue, (MC_CLASSvA) abstractClientPlayer);
    } else {
      this.mcQA.MC_FIELDSB.MC_METHODoC(intValue, (MC_CLASSSA) abstractClientPlayer);
    }
  }

  @Override
  public float getFloat(Object entity) {
    return ((MC_CLASSSA) entity).MC_FIELDMB;
  }

  @Override
  public void applyObject(Object entity, float maxUpStep) {
    ((MC_CLASSSA) entity).MC_FIELDMB = maxUpStep;
  }

  @Override
  public boolean matchesObject13(Object entity) {
    return ((MC_CLASSSA) entity).MC_FIELDTB;
  }

  @Override
  public void updateObject(Object entity, boolean minorHorizontalCollision) {
    ((MC_CLASSSA) entity).MC_FIELDTB = minorHorizontalCollision;
  }

  @Override
  public Object getObject6(Object entity) {
    return ((MC_CLASSSA) entity).MC_METHODqC();
  }

  @Override
  public boolean matchesObject(Object playerRideableJumping, Object value) {
    return ((MC_CLASSXB) playerRideableJumping).MC_METHODrC();
  }

  @Override
  public void setString(String string) {
    if (string.length() > 0) {
      if (string.charAt(0) != '/') {
        string = "/".concat(String.valueOf(string));
      }

      if (this.methodInvoker2 == null) {
        ProtectedString[] texts =
            new ProtectedString[] {
              StringTable.STR_D2,
              StringTable.STR_M_108739,
              StringTable.STR_CHAT3,
              StringTable.STR_METHOD_3142,
              StringTable.STR_SENDCHATMESSAGE
            };

        for (int textIndex = 0; textIndex < texts.length; textIndex++) {
          ReflectionBinding reflectionBinding;
          if ((reflectionBinding =
                  Reflector.createReflectionBinding(
                      MC_CLASSEA.class, texts[textIndex], StringTable.STR_LJAVA_LANG_STRING_V))
              != null) {
            this.methodInvoker2 = Reflector.getJvmMethodInvoker(reflectionBinding);
          }
        }
      }

      if (this.methodInvoker2 != null) {
        this.methodInvoker2.createObject(this.mcQA.MC_FIELDVB, string);
      }
    }
  }

  @Override
  public int getInt() {
    return this.mcQA.MC_FIELDVB.MC_METHODNA().MC_FIELD7D;
  }

  @Override
  public void setInt(int selected) {
    this.mcQA.MC_FIELDVB.MC_METHODNA().MC_FIELD7D = selected;
  }

  @Override
  public boolean supportsObject(Object entity, Object minecraftValue2) {
    MC_CLASSSA entity2 = (MC_CLASSSA) entity;
    MC_CLASSaA minecraftValue = (MC_CLASSaA) minecraftValue2;
    MC_CLASSWA boundingBox = entity2.MC_METHODzB();
    MC_CLASSWA aabb =
        new MC_CLASSWA(
                minecraftValue.MC_METHODaA(),
                boundingBox.MC_FIELDHA,
                minecraftValue.MC_METHODcA(),
                minecraftValue.MC_METHODaA() + 1.0,
                boundingBox.MC_FIELDKA,
                minecraftValue.MC_METHODcA() + 1.0)
            .MC_METHODsC(1.0E-7);
    return this.mcQA.MC_FIELDSB.MC_METHODtC(entity2, aabb);
  }

  @Override
  public boolean matchesObject11(Object clientboundSoundPacket) {
    MC_CLASSmB soundEvent = ((MC_CLASSlB) clientboundSoundPacket).MC_METHODJE();
    return (StringTable.STR_ENTITY_FISHING_BOBBER_SPLASH.matchesString(
        soundEvent.MC_METHODKE().MC_METHODGC()));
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
    ((MC_CLASSSA) entity)
        .MC_METHODNE(
            doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, intValue, false);
  }

  @Override
  public int createInt(Object minecraftValue2, int intValue) {
    MC_CLASSGA minecraftValue;
    try {
      MC_CLASSoB scoreboard;
      MC_CLASSpB displayObjective;
      if ((scoreboard = (minecraftValue = (MC_CLASSGA) minecraftValue2).MC_METHODOE()) != null
          && (displayObjective = scoreboard.MC_METHODPE(intValue)) != null) {
        String text = minecraftValue.MC_METHODQE().MC_METHODRE();
        MC_CLASSqB orCreatePlayerScore;
        if (scoreboard.MC_METHODSE(text, displayObjective)
            && (orCreatePlayerScore = scoreboard.MC_METHODTE(text, displayObjective)) != null) {
          return orCreatePlayerScore.MC_METHODUE();
        }
      }
    } catch (Exception exception) {
    }

    return -1;
  }

  @Override
  public int buildInt() {
    return (Integer) this.mcQA.MC_FIELDBA.MC_METHODWE().MC_METHODXE();
  }

  @Override
  public int createInt() {
    return super.moduleManager.clientSessionStateAdapter.memberAccessorBase37.readInt(
        this.mcQA.MC_METHODYE());
  }

  @Override
  public Object lookupObject(Object entity) {
    return ((MC_CLASSSA) entity).MC_METHODBF();
  }

  @Override
  public float buildFloat() {
    return MC_CLASSNC.MC_METHODgG(this.mcQA.MC_FIELDVB);
  }

  @Override
  public boolean isActive2() {
    return (Boolean) this.mcQA.MC_FIELDBA.MC_METHODKF().MC_METHODXE();
  }

  @Override
  public boolean isActive3() {
    return (Boolean) this.mcQA.MC_FIELDBA.MC_METHODBH().MC_METHODXE();
  }

  @Override
  public float createFloat() {
    return ((Double) this.mcQA.MC_FIELDBA.MC_METHODCH().MC_METHODXE()).floatValue();
  }

  @Override
  public float readFloat() {
    return this.mcQA.MC_FIELDEC.MC_METHODRF();
  }

  @Override
  public void dispatch() {
    MC_CLASSfA.MC_METHOD7A().MC_METHODwA();
  }

  @Override
  public void onUpdate() {
    MC_CLASSfA.MC_METHOD7A().MC_METHODxA();
  }

  @Override
  public void execute2() {
    MC_CLASSfA.MC_METHOD7A().MC_METHODVA().MC_METHODWA().MC_METHODsE(MC_CLASSfA.MC_METHODnE());
  }

  @Override
  public int getInt2(Object minecraftValue2) {
    MC_CLASSyA minecraftValue;
    int color = -1;
    if ((minecraftValue = (MC_CLASSyA) minecraftValue2).MC_METHODSF() instanceof MC_CLASS8B) {
      int intValue =
          (color = ((MC_CLASS8B) minecraftValue.MC_METHODSF()).MC_METHODTF(minecraftValue)) >> 16
              & 0xFF;
      int intValue2 = color >> 8 & 0xFF;
      color = (color & 0xFF) << 16 | intValue2 << 8 | intValue | 0xFF000000;
    }

    return color;
  }

  @Override
  public void applyObject(Object minecraftValue2, int intValue) {
    MC_CLASSyA minecraftValue;
    if ((minecraftValue = (MC_CLASSyA) minecraftValue2).MC_METHODSF() instanceof MC_CLASS8B) {
      ((MC_CLASS8B) minecraftValue.MC_METHODSF()).MC_METHODUF(minecraftValue, -1);
    }
  }

  @Override
  public void writeObject(Object friendlyByteBuf, Object packet) {
    ((MC_CLASSyB) packet).MC_METHODVF((MC_CLASSvB) friendlyByteBuf);
  }

  @Override
  public Object computeObject(Object value, Object value2) {
    this.writeObject(value, value2);
    return value;
  }

  @Override
  public Object findObject(Object entityDataSerializer, Object friendlyByteBuf) {
    return ((MC_CLASS9B) entityDataSerializer).MC_METHODWF((MC_CLASSvB) friendlyByteBuf);
  }

  @Override
  public double getDouble(Object item) {
    if (item instanceof MC_CLASSyA) {
      item = ((MC_CLASSyA) item).MC_METHODSF();
    }

    return ((MC_CLASS0B) item).MC_METHODXF();
  }

  @Override
  public boolean checkObject(Object item) {
    if (item instanceof MC_CLASSyA) {
      item = ((MC_CLASSyA) item).MC_METHODSF();
    }

    return item instanceof MC_CLASSEC;
  }

  @Override
  public double createDouble(float floatValue, Object value, float floatValue2, float floatValue3) {
    return B.MC_METHODYF(floatValue, floatValue2, floatValue3);
  }

  public MC_CLASSKB getMcKB(String text) {
    MC_CLASSKB mcKB;
    if ((mcKB = (MC_CLASSKB) this.fastHashMap.getObject(text)) == null) {
      mcKB = (MC_CLASSKB) MC_CLASSdA.MC_FIELDIB.MC_METHODEC(new MC_CLASSIB(text));
      this.fastHashMap.createObject(text, mcKB);
    }

    return mcKB;
  }

  @Override
  public void applyObject(Object itemStack, FastHashMap fastHashMap2) {
    MC_CLASS_B tag = ((MC_CLASSyA) itemStack).MC_METHODZF();
    if (tag != null) {
      MC_CLASSAC enchantments = tag.MC_METHODaF("Enchantments", 10);
      if (enchantments != null) {
        for (int index2 = 0; index2 < enchantments.MC_METHODeF(); index2++) {
          MC_CLASS_B compound = enchantments.MC_METHODbF(index2);
          MC_CLASSKB mcKB = this.getMcKB(compound.MC_METHODcF("id"));
          short shortValue = compound.MC_METHODdF("lvl");
          fastHashMap2.createObject(mcKB, shortValue);
        }
      }
    }
  }

  @Override
  public double parseDouble(Object livingEntity) {
    MC_CLASSVC attributes;
    if ((attributes = ((MC_CLASSHA) livingEntity).MC_METHODQG())
        .MC_METHODRG(MC_CLASSCC.MC_FIELD3C)) {
      MC_CLASSWC attribute = attributes.MC_METHODSG(MC_CLASSCC.MC_FIELD3C);
      double baseValue = attribute.MC_METHODTG();
      attribute.MC_METHODUG(baseValue + 1.0);
      attribute.MC_METHODUG(baseValue);
      return attribute.MC_METHODVG();
    } else {
      return ((MC_CLASSHA) livingEntity).MC_METHODPG(MC_CLASSCC.MC_FIELD3C);
    }
  }

  @Override
  public double createDouble(Object livingEntity) {
    return ((MC_CLASSHA) livingEntity).MC_METHODPG(MC_CLASSCC.MC_FIELD3C);
  }

  @Override
  public Object getObject(Map entries) {
    return entries.get(MC_CLASSCC.MC_FIELD3C);
  }

  @Override
  public double findDouble(Object minecraftValue2) {
    MC_CLASSyA minecraftValue = (MC_CLASSyA) minecraftValue2;
    double total = this.mcQA.MC_FIELDVB.MC_METHODfF(MC_CLASSCC.MC_FIELD3C);
    Multimap defaultAttributeModifiers;
    Collection items;
    Iterator iterator;
    if ((defaultAttributeModifiers =
                minecraftValue.MC_METHODSF().MC_METHODgF(MC_CLASSNB.MC_FIELD4C))
            != null
        && (items = defaultAttributeModifiers.get(MC_CLASSCC.MC_FIELD3C)) != null
        && (iterator = items.iterator()).hasNext()) {
      MC_CLASSDC item = (MC_CLASSDC) iterator.next();
      total += item.MC_METHODhF();
    }

    return total;
  }

  @Override
  public Object getObject2(Object itemStack) {
    return ((MC_CLASSyA) itemStack).MC_METHODZF();
  }

  @Override
  public double lookupDouble(Object minecraftValue2) {
    MC_CLASSyA minecraftValue = (MC_CLASSyA) minecraftValue2;
    float floatValue = 1.0F;
    if (minecraftValue.MC_METHODSF() instanceof MC_CLASS0B) {
      MC_CLASS0B item = (MC_CLASS0B) minecraftValue.MC_METHODSF();
      floatValue = 1.0F + item.MC_METHODXF();
    } else if (minecraftValue.MC_METHODSF() instanceof MC_CLASSEC) {
      MC_CLASSEC item2 = (MC_CLASSEC) minecraftValue.MC_METHODSF();
      floatValue = 1.0F + item2.MC_METHODiF();
    }

    return floatValue;
  }

  @Override
  public int findInt(Object minecraftValue2) {
    MC_CLASSyA minecraftValue;
    if ((minecraftValue = (MC_CLASSyA) minecraftValue2).MC_METHODSF() instanceof MC_CLASSMB) {
      MC_CLASSMB item;
      if ((item = (MC_CLASSMB) minecraftValue.MC_METHODSF()).MC_METHODjF()
          == MC_CLASSHC.MC_FIELD7C) {
        return 5;
      }

      if (item.MC_METHODjF() == MC_CLASSHC.MC_FIELD8C
          || item.MC_METHODjF() == MC_CLASSHC.MC_FIELD9C) {
        return 4;
      }

      if (item.MC_METHODjF() == MC_CLASSHC.MC_FIELD0C) {
        return 3;
      }

      if (item.MC_METHODjF() == MC_CLASSHC.MC_FIELD$C) {
        return 2;
      }

      if (item.MC_METHODjF() == MC_CLASSHC.MC_FIELD_C) {
        return 6;
      }
    } else {
      if (minecraftValue.MC_METHODSF() instanceof MC_CLASS0B) {
        return (int)
            super.moduleManager.minecraftBridge.minecraftGameBridge.getDouble(
                minecraftValue.MC_METHODSF());
      }

      if (minecraftValue.MC_METHODSF() instanceof MC_CLASSIC) {
        if (((MC_CLASSIC) minecraftValue.MC_METHODSF())
                .MC_METHODlF(minecraftValue, MC_CLASSJC.MC_FIELDAD.MC_METHODkF())
            > this.mcyA.MC_METHODSF().MC_METHODmF(this.mcyA, MC_CLASSJC.MC_FIELDAD.MC_METHODkF())) {
          return 6;
        }

        if (minecraftValue.MC_METHODSF() == MC_CLASSDB.MC_FIELD5C) {
          return 5;
        }

        if (minecraftValue.MC_METHODSF() == MC_CLASSDB.MC_FIELDBD) {
          return 4;
        }

        if (minecraftValue.MC_METHODSF() == MC_CLASSDB.MC_FIELDCD) {
          return 2;
        }

        return 1;
      }

      if (minecraftValue.MC_METHODSF() instanceof MC_CLASSLC) {
        if (((MC_CLASSLC) minecraftValue.MC_METHODSF())
                .MC_METHODnF(minecraftValue, MC_CLASSJC.MC_FIELDDD.MC_METHODkF())
            > this.mcyA2
                .MC_METHODSF()
                .MC_METHODmF(this.mcyA2, MC_CLASSJC.MC_FIELDDD.MC_METHODkF())) {
          return 6;
        }

        if (minecraftValue.MC_METHODSF() == MC_CLASSDB.MC_FIELD6C) {
          return 5;
        }

        if (minecraftValue.MC_METHODSF() == MC_CLASSDB.MC_FIELDED) {
          return 4;
        }

        if (minecraftValue.MC_METHODSF() == MC_CLASSDB.MC_FIELDFD) {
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
    MC_CLASSvB friendlyByteBuf = new MC_CLASSvB(byteBuf);
    super.moduleManager.minecraftBridge.minecraftGameBridge.writeObject(friendlyByteBuf, value);
    friendlyByteBuf.MC_METHODpF();
    return friendlyByteBuf.MC_METHODpF();
  }

  @Override
  public int parseInt(Object livingEntity) {
    MC_CLASSyA useItem;
    MC_CLASSHA livingEntity2;
    return !(useItem = (livingEntity2 = (MC_CLASSHA) livingEntity).MC_METHODuF()).MC_METHODVB()
        ? useItem.MC_METHODvF() - livingEntity2.MC_METHODwF()
        : 0;
  }

  @Override
  public float getFloat() {
    return this.mcQA.MC_METHODKB();
  }

  @Override
  public int createInt(int mcKBIndex, Object itemStack) {
    MC_CLASSyA itemStack2 = (MC_CLASSyA) itemStack;
    return MC_CLASSNC.MC_METHOD8F(mcKBs[mcKBIndex], itemStack2);
  }

  @Override
  public int createInt(Object items, Object damageSource) {
    MC_CLASSOB damageSource2 = (MC_CLASSOB) damageSource;
    return MC_CLASSNC.MC_METHOD9F((Iterable) items, damageSource2);
  }

  @Override
  public boolean matchesObject(Object value, int mcKBIndex) {
    return (value == mcKBs[mcKBIndex]);
  }

  @Override
  public void applyString(String text) {
    this.mcQA.MC_FIELDVB.MC_METHOD_F(MC_CLASSFA.MC_METHOD0F().MC_METHOD$F(text));
  }

  @Override
  public void update() {
    MC_CLASSfA.MC_METHODlE();
  }

  @Override
  public Object createObject(Object minecraftValue2) {
    MC_CLASSyA minecraftValue;
    if ((minecraftValue = (MC_CLASSyA) minecraftValue2).MC_METHODSF() == MC_CLASSDB.MC_FIELD2D) {
      String text = null;
      MC_CLASS_B tag;
      if ((tag = minecraftValue.MC_METHODZF()) == null) {
        return "player";
      } else {
        if (tag.MC_METHODmG("SkullOwner", 8)) {
          text = tag.MC_METHODcF("SkullOwner");
        } else if (tag.MC_METHODmG("SkullOwner", 10)) {
          if ((tag = tag.MC_METHODnG("SkullOwner")).MC_METHODmG("Name", 8)) {
            text = tag.MC_METHODcF("Name");
          } else if (tag.MC_METHODmG("Id", 11)) {
            int[] intArray = tag.MC_METHODDH("Id");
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
    return MC_CLASSEB.MC_METHODoG((MC_CLASSyA) itemStack, MC_CLASSDB.MC_FIELD3D);
  }

  @Override
  public int createInt(Object itemStack2) {
    MC_CLASSyA itemStack = (MC_CLASSyA) itemStack2;
    if (itemStack.MC_METHODSF() != MC_CLASSDB.MC_FIELD6D) {
      return 0;
    } else {
      MC_CLASScC potion;
      if ((potion = MC_CLASSdC.MC_METHODsG(itemStack)) == MC_CLASSeC.MC_FIELD5D) {
        return 0;
      } else {
        for (MC_CLASSnB mobEffectInstance : potion.MC_METHODtG()) {
          if (RegistryAccessor.supportsInt(6, mobEffectInstance.MC_METHODLF())) {
            return mobEffectInstance.MC_METHODuG() + 1;
          }
        }

        return 0;
      }
    }
  }

  @Override
  public boolean containsObject(Object item) {
    if (item instanceof MC_CLASSyA) {
      item = ((MC_CLASSyA) item).MC_METHODSF();
    }

    return item instanceof MC_CLASS0B;
  }

  @Override
  public boolean matchesObject2(Object item) {
    if (item instanceof MC_CLASSyA) {
      item = ((MC_CLASSyA) item).MC_METHODSF();
    }

    return item instanceof MC_CLASSLC;
  }

  @Override
  public boolean isValidObject(Object item) {
    if (item instanceof MC_CLASSyA) {
      item = ((MC_CLASSyA) item).MC_METHODSF();
    }

    return item instanceof MC_CLASSMB;
  }

  @Override
  public Object getObject(Object player) {
    return ((MC_CLASSGA) player).MC_METHOD$C().MC_METHODvG(3);
  }

  @Override
  public Object findObject(Object player) {
    return ((MC_CLASSGA) player).MC_METHOD$C().MC_METHODvG(2);
  }

  @Override
  public Object fromObject(Object player) {
    return ((MC_CLASSGA) player).MC_METHOD$C().MC_METHODvG(1);
  }

  @Override
  public Object parseObject(Object player) {
    return ((MC_CLASSGA) player).MC_METHOD$C().MC_METHODvG(0);
  }

  @Override
  public final boolean supportsObject(Object abstractArrow) {
    ((MC_CLASSgC) abstractArrow).MC_METHODxG(this.mc_B);
    return this.mc_B.MC_METHODyG("inGround");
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
  public boolean matchesObject7(Object value) {
    return value instanceof MC_CLASSjC;
  }

  @Override
  public void applyObject(Object value, float floatValue, float floatValue2, float floatValue3) {}

  @Override
  public void applyObject(
      Object value, double doubleValue, double doubleValue2, double doubleValue3) {}

  @Override
  public void tick() {
    this.mcQA.MC_FIELDSB.MC_METHOD7G();
  }

  @Override
  public void applyObject(Object poseStack) {
    MC_CLASSUA poseStack2 = (MC_CLASSUA) poseStack;
    MC_CLASSYA mainCamera = MC_CLASSQA.MC_METHODDA().MC_FIELDOC.MC_METHODmE();
    poseStack2.MC_METHODvA(MC_CLASSBA.MC_FIELD6A.MC_METHODmB(mainCamera.MC_METHODoE()));
    poseStack2.MC_METHODvA(MC_CLASSBA.MC_FIELD4A.MC_METHODmB(mainCamera.MC_METHODqE() + 180.0F));
  }

  @Override
  public void applyObject(Object framebufferTarget, Object value) {
    int frameBufferId = this.mcQA.MC_METHOD_G().MC_FIELD9D;
    if (framebufferTarget instanceof FramebufferTarget) {
      this.mcQA.MC_METHOD_G().MC_FIELD9D = ((FramebufferTarget) framebufferTarget).getInt();
    } else if (framebufferTarget instanceof MC_CLASSkC) {
      this.mcQA.MC_METHOD_G().MC_FIELD9D = ((MC_CLASSkC) framebufferTarget).MC_FIELD9D;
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

    if (framebufferTarget instanceof MC_CLASSkC) {
      ((MC_CLASSkC) framebufferTarget).MC_METHODAH(true);
    } else {
      if (framebufferTarget instanceof FramebufferAdapter) {
        ((FramebufferAdapter) framebufferTarget).applyBoolean(false);
      }
    }
  }

  @Override
  public void applyEntityVelocityCons(EntityVelocityConsumer entityVelocityConsumer, Object value) {
    MC_CLASSoB scoreboard = this.mcQA.MC_FIELDSB.MC_METHODPH();
    MC_CLASSpB displayObjective = null;
    MC_CLASSoC playersTeam;
    int id;
    if ((playersTeam = scoreboard.MC_METHODRH(this.mcQA.MC_FIELDVB.MC_METHODQH())) != null
        && (id = playersTeam.MC_METHODSH().MC_METHODTH()) >= 0) {
      displayObjective = scoreboard.MC_METHODPE(id + 3);
    }

    MC_CLASSpB objective;
    if ((objective = displayObjective != null ? displayObjective : scoreboard.MC_METHODPE(1))
        != null) {
      for (MC_CLASSqB score : scoreboard.MC_METHODUH(objective)) {
        playersTeam = scoreboard.MC_METHODRH(score.MC_METHODVH());
        MC_CLASSQC mutableComponent = MC_CLASSFA.MC_METHODWH(score.MC_METHODVH());
        entityVelocityConsumer.applyObject(
            playersTeam, mutableComponent, score.MC_METHODVH(), value);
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

      this.mcQA.MC_METHOD_G().MC_FIELD9D = intValues[0];
      FramebufferAdapter.onBoolean(true);
    }
  }

  @Override
  public Object readObject() {
    return MC_CLASSrC.MC_METHODXH();
  }

  @Override
  public boolean matchesObject12(Object value) {
    return value instanceof MC_CLASSsC;
  }

  @Override
  public int lookupInt(Object value) {
    if (value instanceof MC_CLASStC) {
      return super.moduleManager.clientSessionStateAdapter.memberAccessorBase22.readInt(value);
    } else {
      throw new ClientRuntimeException(StringTable.STR_NOT_ATTACK_PACKET);
    }
  }

  @Override
  public boolean matchesObject5(Object value) {
    if (value instanceof MC_CLASStC) {
      return (this.getInt5(value) == 1);
    } else {
      return false;
    }
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    this.mcQA.MC_FIELDVB.MC_METHODcH(MC_CLASSuC.MC_FIELD$D, floatValue, floatValue2);
  }

  @Override
  public int getInt3(Object clientboundEntityEventPacket) {
    MC_CLASSSA entity;
    MC_CLASSvC clientboundEntityEventPacket2;
    return clientboundEntityEventPacket instanceof MC_CLASSvC
            && (entity =
                    (clientboundEntityEventPacket2 = (MC_CLASSvC) clientboundEntityEventPacket)
                        .MC_METHODdH(this.mcQA.MC_FIELDSB))
                != null
            && clientboundEntityEventPacket2.MC_METHODeH() == 2
        ? entity.MC_METHODfH()
        : -1;
  }

  @Override
  public boolean matchesObject6(Object clientboundEntityEventPacket) {
    MC_CLASSvC clientboundEntityEventPacket2;
    return (clientboundEntityEventPacket instanceof MC_CLASSvC
        && (clientboundEntityEventPacket2 = (MC_CLASSvC) clientboundEntityEventPacket)
                .MC_METHODdH(this.mcQA.MC_FIELDSB)
            != null
        && clientboundEntityEventPacket2.MC_METHODeH() == 2);
  }

  @Override
  public int getInt7(Object clientboundBlockChangedAckPacket) {
    return ((MC_CLASSwC) clientboundBlockChangedAckPacket).MC_METHODgH();
  }

  @Override
  public boolean matchesObject18(Object value) {
    return value instanceof MC_CLASSwC;
  }

  @Override
  public int getInt6(Object serverboundPlayerActionPacket) {
    if (serverboundPlayerActionPacket instanceof MC_CLASSxC) {
      return ((MC_CLASSxC) serverboundPlayerActionPacket).MC_METHODhH();
    } else if (serverboundPlayerActionPacket instanceof MC_CLASSyC) {
      return ((MC_CLASSyC) serverboundPlayerActionPacket).MC_METHODiH();
    } else {
      return serverboundPlayerActionPacket instanceof MC_CLASSzC
          ? ((MC_CLASSzC) serverboundPlayerActionPacket).MC_METHODjH()
          : 0;
    }
  }

  @Override
  public boolean matchesObject17(Object value) {
    if (value instanceof MC_CLASSxC) {
      return true;
    } else if (value instanceof MC_CLASSyC) {
      return true;
    } else {
      return (value instanceof MC_CLASSzC);
    }
  }

  @Override
  public boolean matchesObject(Object minecraftValue2) {
    MC_CLASS1C minecraftValue;
    if (minecraftValue2 instanceof MC_CLASS1C) {
      return ((minecraftValue = (MC_CLASS1C) minecraftValue2).MC_METHODkH()
          == MC_CLASS2C.MC_FIELD_D);
    } else {
      return ((MC_CLASS3C) minecraftValue2).MC_METHODlH();
    }
  }

  @Override
  public boolean matchesObject3(Object serverboundPlayerCommandPacket) {
    if (serverboundPlayerCommandPacket instanceof MC_CLASS1C) {
      MC_CLASS1C serverboundPlayerCommandPacket2;
      return (!((serverboundPlayerCommandPacket2 = (MC_CLASS1C) serverboundPlayerCommandPacket)
                  .MC_METHODkH()
              != MC_CLASS2C.MC_FIELD_D
          && serverboundPlayerCommandPacket2.MC_METHODkH() != MC_CLASS2C.MC_FIELDAE));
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
                MC_CLASSQA.class);
      } catch (Throwable exception) {
        this.index = -1;
      }

      this.address = address2;
    }

    return this.index;
  }

  @Override
  public void setObject2(Object object2) {
    ((MC_CLASS4C) object2).MC_METHODnH(0, false);
  }
}
