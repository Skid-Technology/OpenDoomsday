package com.doomsdayclient.mc.world;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASS1C;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSII;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASSVF;
import net.minecraft.obf.MC_CLASSYI;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASScC;
import net.minecraft.obf.MC_CLASSmF;
import net.minecraft.obf.MC_CLASSpC;
import net.minecraft.obf.MC_CLASSpH;
import net.minecraft.obf.MC_CLASSxI;

public class WorldHudRenderAccess26_1 extends WorldHudRenderAccess {
  private static MC_CLASSAA mcAA3 = MC_CLASSAA.MC_METHODuA();
  private MC_CLASSZC mcZC;
  private MC_CLASScC mccC;

  @Override
  public double getDouble(Object item) {
    if (item instanceof MC_CLASS_A) {
      item = ((MC_CLASS_A) item).MC_METHODlB();
    }

    return ((MC_CLASSxI) ((MC_CLASS6C) item).MC_METHOD_R().MC_METHODAS(MC_CLASSII.MC_FIELD1J))
        .MC_METHODBS(MC_CLASSpH.MC_FIELD2J, 0.0, MC_CLASSVF.MC_FIELDAE);
  }

  @Override
  public Object getObject() {
    return ClientSessionStateAdapter.memberAccessorBase78 == null
        ? null
        : new MC_CLASSbB(mcAA3, ((MC_CLASSpC) Vec3dAccess.getObject20()).MC_FIELD3J, 0, 0);
  }

  @Override
  public void setObject(Object object2) {
    if (this.mcZC == null) {
      this.mcZC =
          (MC_CLASSZC) ClientSessionStateAdapter.memberAccessorBase78.readObject(mcAA3.MC_FIELDmH);
    }

    if (this.mccC == null) {
      this.mccC =
          (MC_CLASScC) ClientSessionStateAdapter.memberAccessorBase80.readObject(mcAA3.MC_FIELDmH);
    }

    Vec3dAccess.processObject(this.mcZC, this.mccC);
    this.mcZC.MC_METHODCS();
  }

  @Override
  public boolean isActive() {
    return mcAA3.MC_FIELDBI.MC_METHODDS();
  }

  @Override
  public void execute() {
    mcAA3.MC_METHODhB().MC_METHODFS(mcAA3.MC_METHODhB().MC_METHODES());
  }

  @Override
  public float findFloat(Object item) {
    if (item instanceof MC_CLASS_A) {
      item = ((MC_CLASS_A) item).MC_METHODlB();
    }

    if (item == MC_CLASSRD.MC_FIELD4J) {
      return 1.54F;
    } else if (item == MC_CLASSRD.MC_FIELD5J) {
      return 1.05F;
    } else if (item == MC_CLASSRD.MC_FIELD6J) {
      return 1.33F;
    } else if (item == MC_CLASSRD.MC_FIELD7J) {
      return 1.18F;
    } else if (item == MC_CLASSRD.MC_FIELD8J) {
      return 1.05F;
    } else if (item == MC_CLASSRD.MC_FIELD9J) {
      return 0.95F;
    } else {
      return item == MC_CLASSRD.MC_FIELD0J ? 0.87F : 1.0F;
    }
  }

  @Override
  public boolean matchesObject23(Object item) {
    if (item instanceof MC_CLASS_A) {
      item = ((MC_CLASS_A) item).MC_METHODlB();
    }

    return (!(item != MC_CLASSRD.MC_FIELD4J
        && item != MC_CLASSRD.MC_FIELD6J
        && item != MC_CLASSRD.MC_FIELD7J
        && item != MC_CLASSRD.MC_FIELD5J
        && item != MC_CLASSRD.MC_FIELD8J
        && item != MC_CLASSRD.MC_FIELD9J
        && item != MC_CLASSRD.MC_FIELD0J));
  }

  @Override
  public Object createObject(Object guiMessage, Object component) {
    MC_CLASSmF guiMessage2 = (MC_CLASSmF) guiMessage;
    MC_CLASSQB component2 = (MC_CLASSQB) component;
    return new MC_CLASSmF(
        guiMessage2.MC_METHODGS(),
        component2,
        guiMessage2.MC_METHODHS(),
        guiMessage2.MC_METHODIS(),
        guiMessage2.MC_METHODJS());
  }

  @Override
  public void updateObject(Object value, int intValue) {
    if (value instanceof MC_CLASS1C) {
      super.moduleManager.clientSessionStateAdapter.memberAccessorBase68.writeObject(
          value, intValue);
    } else {
      if (value instanceof MC_CLASS4A) {
        super.moduleManager.clientSessionStateAdapter.memberAccessorBase22.writeObject(
            value, intValue);
      }
    }
  }

  @Override
  public int lookupInt(Object serverboundAttackPacket) {
    if (serverboundAttackPacket instanceof MC_CLASS1C) {
      return ((MC_CLASS1C) serverboundAttackPacket).MC_METHODKS();
    } else if (serverboundAttackPacket instanceof MC_CLASS4A) {
      return super.moduleManager.clientSessionStateAdapter.memberAccessorBase22.readInt(
          serverboundAttackPacket);
    } else {
      throw new ClientRuntimeException(StringTable.STR_NOT_ATTACK_PACKET);
    }
  }

  @Override
  public boolean matchesObject5(Object value) {
    return value instanceof MC_CLASS1C;
  }

  @Override
  public boolean matchesObject(Object serverboundPlayerInputPacket) {
    return ((MC_CLASSYI) serverboundPlayerInputPacket).MC_METHODLS().MC_METHODaM();
  }
}
