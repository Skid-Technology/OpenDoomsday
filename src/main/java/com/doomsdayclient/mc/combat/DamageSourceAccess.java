package com.doomsdayclient.mc.combat;

import com.doomsdayclient.mc.entity.EntityVelocityConsumer;
import com.doomsdayclient.mc.packet.AttackPacketAccess;
import com.doomsdayclient.mc.physics.BoundingBoxAccess;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.mc.registry.RegistryAccessor;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastHashMap;
import io.netty.buffer.ByteBuf;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS.H;
import net.minecraft.obf.MC_CLASS2B;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS8B;
import net.minecraft.obf.MC_CLASS9D;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSFD;
import net.minecraft.obf.MC_CLASSHC;
import net.minecraft.obf.MC_CLASSIC;
import net.minecraft.obf.MC_CLASSIE;
import net.minecraft.obf.MC_CLASSII;
import net.minecraft.obf.MC_CLASSKF;
import net.minecraft.obf.MC_CLASSND;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASSSC;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSZG;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASS_B;
import net.minecraft.obf.MC_CLASScH;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSeI;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSfI;
import net.minecraft.obf.MC_CLASShE;
import net.minecraft.obf.MC_CLASShI;
import net.minecraft.obf.MC_CLASSiI;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkI;
import net.minecraft.obf.MC_CLASSlH;
import net.minecraft.obf.MC_CLASSmH;
import net.minecraft.obf.MC_CLASSnI;
import net.minecraft.obf.MC_CLASSpH;
import net.minecraft.obf.MC_CLASSpI;
import net.minecraft.obf.MC_CLASSqI;
import net.minecraft.obf.MC_CLASSrI;
import net.minecraft.obf.MC_CLASSsB;
import net.minecraft.obf.MC_CLASSsI;
import net.minecraft.obf.MC_CLASStI;
import net.minecraft.obf.MC_CLASSuI;
import net.minecraft.obf.MC_CLASSvI;
import net.minecraft.obf.MC_CLASSwI;
import net.minecraft.obf.MC_CLASSyD;
import net.minecraft.obf.MC_CLASSzF;

public abstract class DamageSourceAccess extends AttackPacketAccess {
  public static MC_CLASSAA mcAA2 = MC_CLASSAA.MC_METHODuA();
  public static MC_CLASS8B[] mc8Bs = new MC_CLASS8B[64];
  public static Object object;
  public static String[] strings =
      new String[] {
        StringTable.STR_INFIRE.readString().intern(),
        StringTable.STR_ONFIRE.readString().intern(),
        StringTable.protectedString65.readString().intern()
      };
  public static String[] strings2 =
      new String[] {
        StringTable.STR_EXPLOSION.readString().intern(),
        StringTable.STR_EXPLOSION_PLAYER.readString().intern()
      };
  public static String[] strings3 =
      new String[] {
        StringTable.STR_THROWN.readString().intern(),
        StringTable.STR_TRIDENT.readString().intern(),
        StringTable.STR_ARROW.readString().intern(),
        StringTable.STR_FIREBALL.readString().intern()
      };
  public static String[] strings4 =
      new String[] {
        StringTable.STR_GENERIC.readString().intern(),
        StringTable.STR_MOB.readString().intern(),
        StringTable.STR_PLAYER2.readString().intern(),
        StringTable.STR_MAGIC.readString().intern(),
        StringTable.STR_CACTUS2.readString().intern(),
        StringTable.STR_THORNS2.readString().intern(),
        StringTable.STR_STING.readString().intern()
      };

  private static final void initialize7() {
    if (object != mcAA2.MC_FIELDiB) {
      initialize8();
      object = mcAA2.MC_FIELDiB;
    }
  }

  private static final void initialize8() {
    if (mcAA2.MC_FIELDiB != null) {
      MC_CLASSeI registryLookup =
          (MC_CLASSeI) mcAA2.MC_FIELDiB.MC_METHODWO().MC_METHODWR(MC_CLASSmH.MC_FIELDBH).get();
      mc8Bs[0] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELD8I).get();
      mc8Bs[1] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELD9I).get();
      mc8Bs[2] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELD0I).get();
      mc8Bs[3] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELD$I).get();
      mc8Bs[4] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELD_I).get();
      mc8Bs[5] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDAJ).get();
      mc8Bs[6] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDBJ).get();
      mc8Bs[7] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDCJ).get();
      mc8Bs[8] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDDJ).get();
      mc8Bs[9] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDEJ).get();
      mc8Bs[10] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDFJ).get();
      mc8Bs[11] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDGJ).get();
      mc8Bs[12] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDHJ).get();
      mc8Bs[13] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDIJ).get();
      mc8Bs[14] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDJJ).get();
      mc8Bs[15] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDKJ).get();
      mc8Bs[16] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDLJ).get();
      mc8Bs[17] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDMJ).get();
      mc8Bs[18] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDNJ).get();
      mc8Bs[19] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDOJ).get();
      mc8Bs[20] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDPJ).get();
      mc8Bs[21] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDQJ).get();
      mc8Bs[22] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDRJ).get();
      mc8Bs[23] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDSJ).get();
      mc8Bs[24] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDTJ).get();
      mc8Bs[25] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDUJ).get();
      mc8Bs[26] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDVJ).get();
      mc8Bs[27] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDWJ).get();
      mc8Bs[28] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDXJ).get();
      mc8Bs[29] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDYJ).get();
      mc8Bs[30] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDZJ).get();
      mc8Bs[31] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDaJ).get();
      mc8Bs[32] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDbJ).get();
      mc8Bs[33] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDcJ).get();
      mc8Bs[34] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDdJ).get();
      mc8Bs[35] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDeJ).get();
      mc8Bs[36] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDfJ).get();
      mc8Bs[37] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDgJ).get();
      mc8Bs[38] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDhJ).get();
      mc8Bs[39] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDiJ).get();
      mc8Bs[40] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDjJ).get();
      mc8Bs[41] = (MC_CLASS8B) registryLookup.MC_METHODXR(MC_CLASSfI.MC_FIELDkJ).get();
    }
  }

  @Override
  public void applyInt(int intValue, Object entity) {
    ((MC_CLASSVA) entity).MC_METHODYR(intValue);
    mcAA2.MC_FIELDiB.MC_METHODHB((MC_CLASSVA) entity);
  }

  @Override
  public void applyObject(Object livingEntity, float floatValue) {
    ((MC_CLASSeA) livingEntity)
        .MC_METHODZR()
        .MC_METHODaR(MC_CLASSpH.MC_FIELDlJ)
        .MC_METHODbR(floatValue);
  }

  @Override
  public int createInt(Object scoreHolder2, int index) {
    try {
      MC_CLASSkA scoreHolder = (MC_CLASSkA) scoreHolder2;
      MC_CLASS2B scoreboard;
      MC_CLASShI playerScoreInfo;
      MC_CLASSfB displayObjective;
      if ((scoreboard = scoreHolder.MC_METHODcR().MC_METHODdR()) != null
          && (displayObjective = scoreboard.MC_METHODfR(H.MC_METHODeR()[index])) != null
          && (playerScoreInfo = scoreboard.MC_METHODgR(scoreHolder, displayObjective)) != null) {
        return ((MC_CLASSiI) playerScoreInfo).MC_METHODhR();
      }
    } catch (Throwable exception) {
    }

    return -1;
  }

  @Override
  public float createFloat(Object value, Object value2, Object value3) {
    return 0.0F;
  }

  @Override
  public Object lookupObject(Object entity) {
    return ((MC_CLASSVA) entity).MC_METHODiR();
  }

  @Override
  public float buildFloat() {
    return (float) mcAA2.MC_FIELDWA.MC_METHODjR(MC_CLASSpH.MC_FIELDmJ);
  }

  @Override
  public float readFloat() {
    return (float) mcAA2.MC_FIELDWA.MC_METHODkR();
  }

  @Override
  public void dispatch() {
    MC_CLASSKF.MC_METHOD$P().popMatrix();
  }

  @Override
  public void onUpdate() {
    MC_CLASSKF.MC_METHOD$P().pushMatrix();
  }

  @Override
  public void execute2() {
    Vec3dAccess.initialize3();
  }

  @Override
  public void writeObject(Object friendlyByteBuf, Object serverboundInteractPacket) {
    if (serverboundInteractPacket.getClass() == MC_CLASS4A.class) {
      MC_CLASS4A.MC_FIELDnJ.MC_METHODlR(
          (MC_CLASS9D) friendlyByteBuf, (MC_CLASS4A) serverboundInteractPacket);
    } else if (serverboundInteractPacket.getClass() == MC_CLASS_B.class) {
      MC_CLASS_B.MC_FIELDoJ.MC_METHODlR(
          (MC_CLASS9D) friendlyByteBuf, (MC_CLASS_B) serverboundInteractPacket);
    } else {
      if (serverboundInteractPacket.getClass() == MC_CLASSsB.class) {
        MC_CLASSsB.MC_FIELDpJ.MC_METHODlR(
            new MC_CLASSkI((MC_CLASS9D) friendlyByteBuf, null),
            (MC_CLASSsB) serverboundInteractPacket);
      }
    }
  }

  @Override
  public Object computeObject(Object registryFriendlyByteBuf, Object value) {
    registryFriendlyByteBuf =
        new MC_CLASSkI(
            (ByteBuf) registryFriendlyByteBuf, MC_CLASScH.MC_METHODmR(MC_CLASSlH.MC_FIELDqJ));
    this.writeObject(registryFriendlyByteBuf, value);
    return registryFriendlyByteBuf;
  }

  @Override
  public Object findObject(Object entityDataSerializer, Object registryFriendlyByteBuf) {
    return ((MC_CLASShE) entityDataSerializer)
        .MC_METHODnR().MC_METHODoR((MC_CLASSkI) registryFriendlyByteBuf);
  }

  @Override
  public double createDouble(
      float floatValue, Object damageSource, float floatValue2, float floatValue3) {
    return MC_CLASSZG.MC_METHODpR(
        mcAA2.MC_FIELDWA, floatValue, (MC_CLASSND) damageSource, floatValue2, floatValue3);
  }

  @Override
  public Object getObject2(Object itemStack) {
    return ((MC_CLASS_A) itemStack).MC_METHODqR();
  }

  @Override
  public double lookupDouble(Object itemStack) {
    MC_CLASS_A itemStack2 = (MC_CLASS_A) itemStack;
    float floatValue = 1.0F;
    if (this.containsObject(itemStack2)) {
      floatValue = (float) (1.0 + this.getDouble(itemStack2));
    } else if (this.checkObject(itemStack2)) {
      floatValue = (float) (1.0 + this.getDouble(itemStack2));
    }

    return floatValue;
  }

  @Override
  public double parseDouble(Object livingEntity) {
    MC_CLASSHC attributes;
    if ((attributes = ((MC_CLASSeA) livingEntity).MC_METHODZR())
        .MC_METHODrR(MC_CLASSpH.MC_FIELDrJ)) {
      MC_CLASSIC attribute = attributes.MC_METHODaR(MC_CLASSpH.MC_FIELDrJ);
      double baseValue = attribute.MC_METHODsR();
      attribute.MC_METHODbR(baseValue + 1.0);
      attribute.MC_METHODbR(baseValue);
      return attribute.MC_METHODtR();
    } else {
      return ((MC_CLASSeA) livingEntity).MC_METHODFP(MC_CLASSpH.MC_FIELDrJ);
    }
  }

  @Override
  public double createDouble(Object livingEntity) {
    return ((MC_CLASSeA) livingEntity).MC_METHODFP(MC_CLASSpH.MC_FIELDrJ);
  }

  @Override
  public Object getObject(Map entries) {
    return entries.get(MC_CLASSpH.MC_FIELDrJ);
  }

  @Override
  public int parseInt(Object livingEntity) {
    MC_CLASS_A useItem;
    MC_CLASSeA livingEntity2;
    return !(useItem = (livingEntity2 = (MC_CLASSeA) livingEntity).MC_METHODuR()).MC_METHODHC()
        ? useItem.MC_METHODvR(livingEntity2) - livingEntity2.MC_METHODwR()
        : 0;
  }

  @Override
  public float getFloat() {
    return mcAA2.MC_METHODxR().MC_METHODyR(false);
  }

  @Override
  public int createInt(int mc8BIndex, Object itemStack) {
    initialize7();
    return ((MC_CLASS_A) itemStack).MC_METHODzR().MC_METHOD1R(mc8Bs[mc8BIndex]);
  }

  private static final boolean matchesStringArray(String[] strings5, String text) {
    for (int stringIndex = 0; stringIndex < strings5.length; stringIndex++) {
      if (strings5[stringIndex].equals(text)) {
        return true;
      }
    }

    return false;
  }

  @Override
  public int createInt(Object items, Object damageSource) {
    MC_CLASSND damageSource2 = (MC_CLASSND) damageSource;
    int total = 0;

    for (Object elem : (Iterable<?>) items) {
      int intValue = computeInt(0, elem);
      int intValue2 = computeInt(1, elem);
      int intValue3 = computeInt(3, elem);
      int intValue4 = computeInt(4, elem);
      String[] strings22 = strings2;
      String text = damageSource2.MC_METHOD2R().MC_METHOD3R();

      if (matchesStringArray(strings22, text)) {
        if (intValue > 0) {
          total += intValue;
        } else if (intValue3 > 0) {
          total += intValue3 << 1;
        }
      } else {
        String[] strings5 = strings;
        String text2 = damageSource2.MC_METHOD2R().MC_METHOD3R();

        if (matchesStringArray(strings5, text2)) {
          if (intValue > 0) {
            total += intValue;
          } else if (intValue2 > 0) {
            total += intValue2 << 1;
          }
        } else {
          String[] strings32 = strings3;
          String text3 = damageSource2.MC_METHOD2R().MC_METHOD3R();

          if (matchesStringArray(strings32, text3)) {
            if (intValue > 0) {
              total += intValue;
            } else if (intValue4 > 0) {
              total += intValue4 << 1;
            }
          } else {
            String[] strings42 = strings4;
            String text4 = damageSource2.MC_METHOD2R().MC_METHOD3R();

            if (matchesStringArray(strings42, text4) && intValue > 0) {
              total += intValue;
            }
          }
        }
      }
    }

    return total;
  }

  @Override
  public boolean matchesObject22(Object item) {
    if (item instanceof MC_CLASS_A) {
      item = ((MC_CLASS_A) item).MC_METHODlB();
    }

    return item instanceof MC_CLASSyD;
  }

  @Override
  public boolean matchesObject(Object holder, int mc8BIndex) {
    if (holder instanceof MC_CLASS8B) {
      return (((MC_CLASS8B) holder).MC_METHODqQ() == mc8Bs[mc8BIndex]);
    } else {
      return (holder == mc8Bs[mc8BIndex]);
    }
  }

  @Override
  public int getInt2(Object itemStack) {
    MC_CLASSpI colorComponent =
        (MC_CLASSpI) ((MC_CLASS_A) itemStack).MC_METHODOQ(MC_CLASSII.MC_FIELDsJ);
    if (colorComponent == null) {
      return -1;
    } else {
      int intValue;
      int intValue2 = (intValue = colorComponent.MC_METHOD4R()) >> 16 & 0xFF;
      int intValue3 = intValue >> 8 & 0xFF;
      return (intValue & 0xFF) << 16 | intValue3 << 8 | intValue2 | 0xFF000000;
    }
  }

  @Override
  public boolean matchesObject4(Object itemStack) {
    MC_CLASSqI chargedProjectiles;
    return (!((chargedProjectiles =
                (MC_CLASSqI) ((MC_CLASS_A) itemStack).MC_METHODOQ(MC_CLASSII.MC_FIELDtJ))
            == null)
        && (chargedProjectiles.MC_METHOD5R(MC_CLASSRD.MC_FIELDuJ)));
  }

  @Override
  public Object createObject(Object itemStack) {
    Object value;
    return (value = ((MC_CLASS_A) itemStack).MC_METHODOQ(MC_CLASSII.MC_FIELDvJ)) == null
        ? "player"
        : value;
  }

  @Override
  public int createInt(Object itemStack2) {
    MC_CLASS_A itemStack = (MC_CLASS_A) itemStack2;
    MC_CLASSrI component;
    if (itemStack.MC_METHODlB() == MC_CLASSRD.MC_FIELD2C
        && (component = (MC_CLASSrI) itemStack.MC_METHODOQ(MC_CLASSII.MC_FIELDwJ)) != null) {
      for (A a : component.MC_METHOD6R()) {
        if (RegistryAccessor.supportsInt(6, a.MC_METHODpQ())) {
          return a.MC_METHOD_C() + 1;
        }
      }
    }

    return 0;
  }

  @Override
  public void applyObject(Object itemStack, FastHashMap fastHashMap) {
    MC_CLASSnI orDefault;
    Iterator iterator =
        (orDefault =
                (MC_CLASSnI)
                    ((MC_CLASS_A) itemStack)
                        .MC_METHOD7R(MC_CLASSII.MC_FIELDxJ, MC_CLASSnI.MC_FIELDyJ))
            .MC_METHOD8R()
            .iterator();

    while (iterator.hasNext()) {
      MC_CLASS8B holder = (MC_CLASS8B) iterator.next();
      MC_CLASSzF enchantment = (MC_CLASSzF) holder.MC_METHODqQ();
      fastHashMap.createObject(enchantment, orDefault.MC_METHOD1R(holder));
    }
  }

  @Override
  public boolean matchesObject25(Object itemStack) {
    if (itemStack instanceof MC_CLASS_A) {
      return ((MC_CLASS_A) itemStack).MC_METHODlB() instanceof MC_CLASSsI;
    } else {
      return ((itemStack instanceof MC_CLASS6C) && ((MC_CLASS6C) itemStack instanceof MC_CLASSsI));
    }
  }

  @Override
  public Object createObject(Object serverboundUseItemPacket, float floatValue, float floatValue2) {
    MC_CLASSSC serverboundUseItemPacket2;
    return BoundingBoxAccess.lookupFloat(
                    serverboundUseItemPacket2 = (MC_CLASSSC) serverboundUseItemPacket)
                == floatValue2
            && BoundingBoxAccess.getFloat2(serverboundUseItemPacket2) == floatValue
        ? null
        : new MC_CLASSSC(
            (MC_CLASSFD) BoundingBoxAccess.getObject2(serverboundUseItemPacket2),
            BoundingBoxAccess.getInt4(serverboundUseItemPacket2),
            floatValue,
            floatValue2);
  }

  @Override
  public void applyEntityVelocityCons(EntityVelocityConsumer entityVelocityConsumer, Object value) {
    MC_CLASS2B scoreboard = mcAA2.MC_FIELDiB.MC_METHODMJ();
    MC_CLASSfB displayObjective = null;
    MC_CLASSIE playersTeam;
    H h;
    if ((playersTeam = scoreboard.MC_METHODhM(mcAA2.MC_FIELDWA.MC_METHODQH())) != null
        && (h = (H) Vec3dAccess.getObject2(playersTeam)) != null) {
      displayObjective = scoreboard.MC_METHODfR(h);
    }

    MC_CLASSfB objective;
    if ((objective =
            displayObjective != null ? displayObjective : scoreboard.MC_METHODfR(H.MC_FIELDzJ))
        != null) {
      Iterator iterator = scoreboard.MC_METHOD9R(objective).iterator();

      while (iterator.hasNext()) {
        MC_CLASStI item;
        String text = (item = (MC_CLASStI) iterator.next()).MC_METHOD0R();
        MC_CLASSIE playersTeam2 = scoreboard.MC_METHODhM(text);
        MC_CLASSQB component = item.MC_METHOD$R();
        entityVelocityConsumer.applyObject(playersTeam2, component, text, value);
      }
    }
  }

  @Override
  public boolean matchesObject20(Object value) {
    return value instanceof MC_CLASSuI;
  }

  @Override
  public boolean matchesObject9(Object value) {
    return (!(!(value instanceof MC_CLASSvI) && !(value instanceof MC_CLASSwI)));
  }
}
