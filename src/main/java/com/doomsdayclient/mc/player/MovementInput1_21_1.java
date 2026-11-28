package com.doomsdayclient.mc.player;

import com.doomsdayclient.event.OnPushOutOfBlocksHook;
import com.doomsdayclient.module.ModuleManager;
import com.mojang.authlib.GameProfile;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSFA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSmB;

public class MovementInput1_21_1 extends MC_CLASSLA implements MovementInputAdapter {
  public MC_CLASSSA mcSA;
  public MC_CLASSSA mcSA2;
  public int index;
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public int count;
  public float x;
  public float y;
  public float z;
  public float width;
  private int size;
  private float height;
  public float yaw;
  public float pitch;
  private int length;
  private boolean enabled;
  public final ModuleManager moduleManager;
  public Boolean booleanRef;

  public MovementInput1_21_1(
      MC_CLASSAA mcAA2, GameProfile gameProfile, ModuleManager moduleManager2) {
    super(mcAA2.MC_FIELDEA, gameProfile);
    mcAA = mcAA2;
    this.mcSA = new MC_CLASSSA();
    this.mcSA2 = new MC_CLASSSA();
    this.MC_FIELDiC = new MC_CLASSkB();
    this.moduleManager = moduleManager2;
  }

  public boolean MC_METHOD_C(int shift) {
    return ((mcAA.MC_FIELDFA.MC_METHODAD().MC_METHODBD(0) & 1 << shift) != 0);
  }

  public boolean MC_METHODCD() {
    return mcAA.MC_FIELDFA.MC_METHODDD();
  }

  @Override
  public boolean MC_METHODWC(MC_CLASSTA potion) {
    return mcAA.MC_FIELDFA.MC_METHODED(potion);
  }

  @Override
  public MC_CLASSVA MC_METHODXC(MC_CLASSTA potion) {
    return mcAA.MC_FIELDFA.MC_METHODQA(potion);
  }

  public boolean MC_METHODFD() {
    return mcAA.MC_FIELDFA.MC_METHODnA();
  }

  public boolean MC_METHODGD() {
    return mcAA.MC_FIELDFA.MC_METHODyC();
  }

  public boolean MC_METHODHD() {
    return this.booleanRef != null ? this.booleanRef : mcAA.MC_FIELDFA.MC_METHODOA();
  }

  @Override
  public void MC_METHODID(boolean booleanRef2) {
    if (this.moduleManager != null
        && this.moduleManager.sprint != null
        && this.moduleManager.sprint.initialized) {
      booleanRef2 = this.moduleManager.sprint.matchesObject(this, booleanRef2);
      this.booleanRef = booleanRef2;
    }

    super.MC_METHODID(booleanRef2);
  }

  @Override
  public void execute() {
    this.MC_METHODIF(
        mcAA.MC_FIELDFA.MC_FIELDcC, mcAA.MC_FIELDFA.MC_FIELDdC, mcAA.MC_FIELDFA.MC_FIELDeC);
  }

  public void applyMcSA(MC_CLASSSA movementInput, float rotationYaw, float rotationPitch) {
    this.booleanRef = null;
    this.MC_FIELDiC.MC_FIELDkC = mcAA.MC_FIELDFA.MC_FIELDjC.MC_FIELDkC;
    this.MC_FIELDiC.MC_FIELDlC = mcAA.MC_FIELDFA.MC_FIELDjC.MC_FIELDlC;
    this.MC_FIELDiC.MC_FIELDmC = mcAA.MC_FIELDFA.MC_FIELDjC.MC_FIELDmC;
    this.MC_FIELDiC.MC_FIELDnC = mcAA.MC_FIELDFA.MC_FIELDjC.MC_FIELDnC;
    this.MC_FIELDiC.MC_FIELDoC = mcAA.MC_FIELDFA.MC_FIELDjC.MC_FIELDoC;
    this.MC_FIELDiC.MC_METHODKD(mcAA.MC_FIELDFA.MC_FIELDjC.MC_METHODJD());
    this.MC_FIELDiC.MC_METHODMD(mcAA.MC_FIELDFA.MC_FIELDjC.MC_METHODLD());
    this.MC_FIELD1A = mcAA.MC_FIELDFA.MC_FIELDcC;
    this.MC_FIELD3A = mcAA.MC_FIELDFA.MC_FIELDdC;
    this.MC_FIELD5A = mcAA.MC_FIELDFA.MC_FIELDeC;
    this.MC_FIELDBB = mcAA.MC_FIELDFA.MC_FIELDpC;
    this.MC_FIELDCB = mcAA.MC_FIELDFA.MC_FIELDqC;
    this.MC_FIELDDB = mcAA.MC_FIELDFA.MC_FIELDrC;
    this.MC_FIELDtC = mcAA.MC_FIELDFA.MC_FIELDsC;
    this.MC_FIELDvC = mcAA.MC_FIELDFA.MC_FIELDuC;
    this.MC_FIELDxC = mcAA.MC_FIELDFA.MC_FIELDwC;
    this.MC_FIELDyC = rotationYaw;
    this.MC_FIELDzC = rotationPitch;
    this.MC_FIELD2C = mcAA.MC_FIELDFA.MC_FIELD1C;
    this.MC_FIELD4C = mcAA.MC_FIELDFA.MC_FIELD3C;
    this.MC_FIELD6C = mcAA.MC_FIELDFA.MC_FIELD5C;
    this.MC_FIELD8C = mcAA.MC_FIELDFA.MC_FIELD7C;
    this.MC_FIELD9C = mcAA.MC_FIELDFA.MC_FIELDVA;
    this.MC_FIELD0C = mcAA.MC_FIELDFA.MC_FIELDMC;
    this.MC_FIELD$C = mcAA.MC_FIELDFA.MC_FIELDWA;
    this.MC_FIELD_C = mcAA.MC_FIELDFA.MC_FIELDbC;
    this.applyMcSA(this.mcSA, this.mcSA2);
    this.applyMcSA(movementInput, this.mcSA);
    this.MC_FIELDAD = mcAA.MC_FIELDFA.MC_FIELDLA;
    this.MC_FIELDCD = mcAA.MC_FIELDFA.MC_FIELDBD;
    this.MC_FIELDDD = mcAA.MC_FIELDFA.MC_FIELDrA;
    this.MC_FIELDFD = mcAA.MC_FIELDFA.MC_FIELDED;
    this.MC_FIELDVB = mcAA.MC_FIELDFA.MC_FIELDGA;
    this.MC_FIELDHD = mcAA.MC_FIELDFA.MC_FIELDGD;
    this.MC_FIELDJD = mcAA.MC_FIELDFA.MC_FIELDID;
    this.MC_FIELDLD = mcAA.MC_FIELDFA.MC_FIELDKD;
    this.MC_FIELDND = mcAA.MC_FIELDFA.MC_FIELDMD;
    this.MC_FIELDPD = mcAA.MC_FIELDFA.MC_FIELDOD;
    this.MC_FIELDQD = mcAA.MC_FIELDFA.MC_METHODMA();
    this.count = mcAA.MC_FIELDFA.MC_FIELDRD;
    this.MC_METHODOD(mcAA.MC_FIELDFA.MC_METHODND());
    this.MC_METHODID(mcAA.MC_FIELDFA.MC_METHODOA());
    this.MC_FIELDcD = false;
  }

  private void applyMcSA(MC_CLASSSA movementInput, MC_CLASSSA movementInput2) {
    movementInput2.MC_FIELDPA = movementInput.MC_FIELDPA;
    movementInput2.MC_FIELDOA = movementInput.MC_FIELDOA;
    movementInput2.MC_FIELDZC = movementInput.MC_FIELDZC;
    movementInput2.MC_FIELDaC = movementInput.MC_FIELDaC;
  }

  @Override
  public void MC_METHODPD() {
    super.MC_METHODPD();
    if (this.isActive()) {
      this.MC_FIELDSD = this.mcSA.MC_FIELDPA;
      this.MC_FIELDTD = this.mcSA.MC_FIELDOA;
      this.MC_FIELDUD = this.mcSA.MC_FIELDZC;
      this.z = this.x;
      this.width = this.y;
      this.y = (float) (this.y + (this.MC_FIELDzC - this.y) * 0.5);
      this.x = (float) (this.x + (this.MC_FIELDyC - this.x) * 0.5);
    }
  }

  public boolean MC_METHODQD() {
    return true;
  }

  @Override
  public void MC_METHODRD() {
    super.MC_METHODRD();
  }

  public float MC_METHODSD() {
    boolean sprinting = mcAA.MC_FIELDFA.MC_METHODOA();
    mcAA.MC_FIELDFA.MC_METHODTD(this.MC_METHODHD());
    float aIMoveSpeed = mcAA.MC_FIELDFA.MC_METHODUD();
    mcAA.MC_FIELDFA.MC_METHODTD(sprinting);
    return aIMoveSpeed;
  }

  @Override
  public void tick() {
    this.MC_METHODVD();
  }

  @Override
  public void MC_METHODVD() {
    if (this.count > 0) {
      this.count--;
      if (this.count == 0) {
        this.MC_METHODID(false);
      }
    }

    this.pitch = this.yaw;
    if (this.MC_FIELDVD) {
      this.yaw += 0.0125F;
      if (this.yaw >= 1.0F) {
        this.yaw = 1.0F;
      }

      this.MC_FIELDVD = false;
    } else if (this.MC_METHODWC(MC_CLASSTA.MC_FIELDQC)
        && this.MC_METHODXC(MC_CLASSTA.MC_FIELDQC).MC_METHODpA() > 60) {
      this.yaw += 0.006666667F;
      if (this.yaw > 1.0F) {
        this.yaw = 1.0F;
      }
    } else {
      if (this.yaw > 0.0F) {
        this.yaw -= 0.05F;
      }

      if (this.yaw < 0.0F) {
        this.yaw = 0.0F;
      }
    }

    if (this.MC_FIELDWD > 0) {
      this.MC_FIELDWD--;
    }

    boolean wasJumping = this.mcSA2.MC_FIELDZC;
    boolean sneak = this.mcSA2.MC_FIELDaC;
    int intValue = this.mcSA2.MC_FIELDOA >= 0.8F ? 1 : 0;
    if (this.MC_METHODFD() && !this.MC_METHODGD()) {
      this.mcSA.MC_FIELDPA *= 0.2F;
      this.mcSA.MC_FIELDOA *= 0.2F;
      this.index = 0;
    }

    this.MC_METHODXD(
        this.MC_FIELD1A - this.MC_FIELDXD * 0.35,
        this.MC_METHODWD().MC_FIELDBC + 0.5,
        this.MC_FIELD5A + this.MC_FIELDXD * 0.35);
    this.MC_METHODXD(
        this.MC_FIELD1A - this.MC_FIELDXD * 0.35,
        this.MC_METHODWD().MC_FIELDBC + 0.5,
        this.MC_FIELD5A - this.MC_FIELDXD * 0.35);
    this.MC_METHODXD(
        this.MC_FIELD1A + this.MC_FIELDXD * 0.35,
        this.MC_METHODWD().MC_FIELDBC + 0.5,
        this.MC_FIELD5A - this.MC_FIELDXD * 0.35);
    this.MC_METHODXD(
        this.MC_FIELD1A + this.MC_FIELDXD * 0.35,
        this.MC_METHODWD().MC_FIELDBC + 0.5,
        this.MC_FIELD5A + this.MC_FIELDXD * 0.35);
    int intValue2 =
        !(mcAA.MC_FIELDFA.MC_METHODYD().MC_METHODZD() > 6.0F) && !this.MC_FIELDiC.MC_FIELDmC
            ? 0
            : 1;
    if (this.MC_FIELDAD
        && !sneak
        && intValue == 0
        && this.mcSA.MC_FIELDOA >= 0.8F
        && !this.MC_METHODHD()
        && intValue2 != 0
        && !this.MC_METHODFD()
        && !this.MC_METHODWC(MC_CLASSTA.MC_FIELDSC)) {
      if (this.index <= 0 && !mcAA.MC_FIELDAA.MC_FIELDYD.MC_METHODBA()) {
        this.index = 7;
      } else {
        this.MC_METHODID(true);
      }
    }

    if (!this.MC_METHODHD()
        && this.mcSA.MC_FIELDOA >= 0.8F
        && intValue2 != 0
        && !this.MC_METHODFD()
        && !this.MC_METHODWC(MC_CLASSTA.MC_FIELDSC)
        && mcAA.MC_FIELDAA.MC_FIELDYD.MC_METHODBA()) {
      this.MC_METHODID(true);
    }

    if (this.MC_METHODHD() && (this.mcSA.MC_FIELDOA < 0.8F || this.MC_FIELDJD || intValue2 == 0)) {
      this.MC_METHODID(false);
    }

    if (this.MC_FIELDiC.MC_FIELDmC) {
      if (mcAA.MC_FIELDKA.MC_METHODaD()) {
        if (!this.MC_FIELDiC.MC_FIELDlC) {
          this.MC_FIELDiC.MC_FIELDlC = true;
          this.MC_METHODbD();
        }
      } else if (!wasJumping && this.mcSA.MC_FIELDZC) {
        if (this.MC_FIELDZD == 0) {
          this.MC_FIELDZD = 7;
        } else {
          this.MC_FIELDiC.MC_FIELDlC = (!(this.MC_FIELDiC.MC_FIELDlC));
          this.MC_METHODbD();
          this.MC_FIELDZD = 0;
        }
      }
    }

    if (this.MC_FIELDiC.MC_FIELDlC && this.isActive()) {
      if (this.mcSA.MC_FIELDaC) {
        this.MC_FIELD0C = this.MC_FIELD0C - this.MC_FIELDiC.MC_METHODJD() * 3.0F;
      }

      if (this.mcSA.MC_FIELDZC) {
        this.MC_FIELD0C = this.MC_FIELD0C + this.MC_FIELDiC.MC_METHODJD() * 3.0F;
      }
    }

    this.updateMountJump(wasJumping);

    super.MC_METHODVD();
    if (this.MC_FIELDAD && this.MC_FIELDiC.MC_FIELDlC && !mcAA.MC_FIELDKA.MC_METHODaD()) {
      this.MC_FIELDiC.MC_FIELDlC = false;
    }

    if (this.index > 0) {
      this.index--;
    }
  }

  public boolean isActive() {
    return (mcAA.MC_METHODrA() == mcAA.MC_FIELDFA);
  }

  public boolean isValid() {
    return (this.MC_FIELD_C != null
        && this.MC_FIELD_C instanceof MC_CLASSmB
        && ((MC_CLASSmB) this.MC_FIELD_C).MC_METHODcD());
  }

  public float getHeight() {
    return this.height;
  }

  public boolean MC_METHODXD(double doubleValue, double doubleValue2, double doubleValue3) {
    if (OnPushOutOfBlocksHook.isValid()) {
      return false;
    } else if (this.MC_FIELDPD) {
      return false;
    } else {
      MC_CLASSFA blockPos = new MC_CLASSFA(doubleValue, doubleValue2, doubleValue3);
      double difference = doubleValue - blockPos.MC_METHODDA();
      double difference2 = doubleValue3 - blockPos.MC_METHODFA();
      if (!this.matchesMcFA(blockPos)) {
        byte byteValue = -1;
        double doubleValue4 = 9999.0;
        if (this.matchesMcFA(blockPos.MC_METHODdD()) && difference < 9999.0) {
          doubleValue4 = difference;
          byteValue = 0;
        }

        if (this.matchesMcFA(blockPos.MC_METHODeD()) && 1.0 - difference < doubleValue4) {
          doubleValue4 = 1.0 - difference;
          byteValue = 1;
        }

        if (this.matchesMcFA(blockPos.MC_METHODfD()) && difference2 < doubleValue4) {
          doubleValue4 = difference2;
          byteValue = 4;
        }

        if (this.matchesMcFA(blockPos.MC_METHODgD()) && 1.0 - difference2 < doubleValue4) {
          byteValue = 5;
        }

        if (byteValue == 0) {
          this.MC_FIELD9C = -0.1F;
        }

        if (byteValue == 1) {
          this.MC_FIELD9C = 0.1F;
        }

        if (byteValue == 4) {
          this.MC_FIELD$C = -0.1F;
        }

        if (byteValue == 5) {
          this.MC_FIELD$C = 0.1F;
        }
      }

      return false;
    }
  }

  private boolean matchesMcFA(MC_CLASSFA blockPos) {
    return (!this.MC_FIELDaD.MC_METHODDC(blockPos).MC_METHODIA().MC_METHODhD()
        && !this.MC_FIELDaD.MC_METHODDC(blockPos.MC_METHODiD()).MC_METHODIA().MC_METHODhD());
  }

  @Override
  public Object getMcoB() {
    return this.mcSA;
  }

  @Override
  public void setIndex(int index2) {
    this.index = index2;
  }

  @Override
  public void applyObject(Object movementInput, float floatValue, float floatValue2) {
    this.applyMcSA((MC_CLASSSA) movementInput, floatValue, floatValue2);
  }

  @Override
  public Object getObject() {
    return null;
  }

  @Override
  public Object readObject() {
    return null;
  }

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {}

  private void updateMountJump(boolean wasJumping) {
    if (this.isValid()) {
      if (this.size < 0) {
        this.size++;
        if (this.size == 0) {
          this.height = 0.0F;
        }
      }

      if (wasJumping && !this.mcSA.MC_FIELDZC) {
        this.size = -10;
        return;
      }

      if (wasJumping || !this.mcSA.MC_FIELDZC) {
        if (wasJumping) {
          this.size++;
          if (this.size < 10) {
            this.height = this.size * 0.1F;
          } else {
            this.height = 0.8F + 2.0F / (this.size - 9) * 0.1F;
          }
        }
        return;
      }

      this.size = 0;
    }

    this.height = 0.0F;
  }
}
