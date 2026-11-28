package com.doomsdayclient.mc.player;

import com.doomsdayclient.event.OnPushOutOfBlocksHook;
import com.doomsdayclient.module.ModuleManager;
import com.mojang.authlib.GameProfile;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSRA;
import net.minecraft.obf.MC_CLASSWA;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSzD;

public class MovementInput1_20 extends MC_CLASSNA implements MovementInputAdapter {
  public MC_CLASSHA mcHA;
  public MC_CLASSHA mcHA2;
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

  @Override
  public Object getMcoB() {
    return this.mcHA;
  }

  public MovementInput1_20(
      MC_CLASSAA mcAA2, GameProfile gameProfile, ModuleManager moduleManager2) {
    super(mcAA2.MC_FIELDlA, gameProfile);
    mcAA = mcAA2;
    this.mcHA = new MC_CLASSHA();
    this.mcHA2 = new MC_CLASSHA();
    this.MC_FIELD_E = new MC_CLASSXB();
    this.moduleManager = moduleManager2;
  }

  public boolean MC_METHODgI(int shift) {
    return ((mcAA.MC_FIELDDA.MC_METHODhI().MC_METHODhE(MC_FIELDhG) & 1 << shift) != 0);
  }

  @Override
  public boolean MC_METHODiI() {
    return mcAA.MC_FIELDDA.MC_METHODjI();
  }

  public boolean MC_METHODkI() {
    return mcAA.MC_FIELDDA.MC_METHODlI();
  }

  @Override
  public boolean MC_METHODbH(MC_CLASSuA potion) {
    return mcAA.MC_FIELDDA.MC_METHOD7B(potion);
  }

  @Override
  public MC_CLASSvA MC_METHODcH(MC_CLASSuA potion) {
    return mcAA.MC_FIELDDA.MC_METHODGB(potion);
  }

  public boolean MC_METHODmI() {
    return mcAA.MC_FIELDDA.MC_METHODgA();
  }

  public boolean MC_METHODnI() {
    return mcAA.MC_FIELDDA.MC_METHODhA();
  }

  public MC_CLASSJA MC_METHODoI() {
    return mcAA.MC_FIELDDA.MC_METHODRI();
  }

  public boolean MC_METHODpI() {
    return this.booleanRef != null ? this.booleanRef : mcAA.MC_FIELDDA.MC_METHODDB();
  }

  @Override
  public void MC_METHODqI(boolean booleanRef2) {
    if (this.moduleManager != null
        && this.moduleManager.sprint != null
        && this.moduleManager.sprint.initialized) {
      booleanRef2 = this.moduleManager.sprint.matchesObject(this, booleanRef2);
      this.booleanRef = booleanRef2;
    }

    super.MC_METHODqI(booleanRef2);
  }

  @Override
  public void execute() {
    this.MC_METHOD1L(
        mcAA.MC_FIELDDA.MC_FIELDoA, mcAA.MC_FIELDDA.MC_FIELDpA, mcAA.MC_FIELDDA.MC_FIELDqA);
  }

  public void applyMcHA(MC_CLASSHA movementInput, float rotationYaw, float rotationPitch) {
    this.booleanRef = null;
    this.MC_FIELD_E.MC_FIELDiG = mcAA.MC_FIELDDA.MC_FIELDvB.MC_FIELDiG;
    this.MC_FIELD_E.MC_FIELDwB = mcAA.MC_FIELDDA.MC_FIELDvB.MC_FIELDwB;
    this.MC_FIELD_E.MC_FIELDjG = mcAA.MC_FIELDDA.MC_FIELDvB.MC_FIELDjG;
    this.MC_FIELD_E.MC_FIELDkG = mcAA.MC_FIELDDA.MC_FIELDvB.MC_FIELDkG;
    this.MC_FIELD_E.MC_FIELDlG = mcAA.MC_FIELDDA.MC_FIELDvB.MC_FIELDlG;
    this.MC_FIELD_E.MC_METHODsI(mcAA.MC_FIELDDA.MC_FIELDvB.MC_METHODrI());
    this.MC_FIELD_E.MC_METHODuI(mcAA.MC_FIELDDA.MC_FIELDvB.MC_METHODtI());
    this.MC_FIELDFD = mcAA.MC_FIELDDA.MC_FIELDoA;
    this.MC_FIELDGD = mcAA.MC_FIELDDA.MC_FIELDpA;
    this.MC_FIELDHD = mcAA.MC_FIELDDA.MC_FIELDqA;
    this.MC_FIELDUD = mcAA.MC_FIELDDA.MC_FIELDpB;
    this.MC_FIELDVD = mcAA.MC_FIELDDA.MC_FIELDoB;
    this.MC_FIELDWD = mcAA.MC_FIELDDA.MC_FIELDqB;
    this.MC_FIELDmG = mcAA.MC_FIELDDA.MC_FIELD6B;
    this.MC_FIELDnG = mcAA.MC_FIELDDA.MC_FIELD5B;
    this.MC_FIELDoG = mcAA.MC_FIELDDA.MC_FIELD7B;
    this.MC_FIELDpG = rotationYaw;
    this.MC_FIELDqG = rotationPitch;
    this.MC_FIELDsG = mcAA.MC_FIELDDA.MC_FIELDrG;
    this.MC_FIELDuG = mcAA.MC_FIELDDA.MC_FIELDtG;
    this.MC_FIELDvG = mcAA.MC_FIELDDA.MC_FIELDBE;
    this.MC_FIELDwG = mcAA.MC_FIELDDA.MC_FIELDAE;
    this.MC_FIELDxG = mcAA.MC_FIELDDA.MC_FIELD4A;
    this.MC_FIELDyG = mcAA.MC_FIELDDA.MC_FIELDIA;
    this.MC_FIELDzG = mcAA.MC_FIELDDA.MC_FIELD5A;
    this.applyMcHA(this.mcHA, this.mcHA2);
    this.applyMcHA(movementInput, this.mcHA);
    this.MC_FIELD2G = mcAA.MC_FIELDDA.MC_FIELD1G;
    this.MC_FIELD3G = mcAA.MC_FIELDDA.MC_FIELD3A;
    this.MC_FIELD4G = mcAA.MC_FIELDDA.MC_FIELDGG;
    this.MC_FIELD5G = mcAA.MC_FIELDDA.MC_FIELD3B;
    this.MC_FIELD6G = mcAA.MC_FIELDDA.MC_FIELDmB;
    this.MC_FIELDID = mcAA.MC_FIELDDA.MC_FIELDnA;

    try {
      this.MC_FIELD8G = mcAA.MC_FIELDDA.MC_FIELD7G;
      this.MC_FIELD9G = mcAA.MC_FIELDDA.MC_FIELD4B;
      this.MC_FIELD$G = mcAA.MC_FIELDDA.MC_FIELD0G;
    } catch (Throwable exception) {
    }

    this.MC_FIELD_G = mcAA.MC_FIELDDA.MC_FIELDPC;
    this.MC_FIELDBH = mcAA.MC_FIELDDA.MC_FIELDAH;
    this.MC_FIELDCH = mcAA.MC_FIELDDA.MC_METHODBB();
    this.count = mcAA.MC_FIELDDA.MC_FIELDDH;
    this.MC_METHODvI(mcAA.MC_FIELDDA.MC_METHOD4B());
    this.MC_METHODqI(mcAA.MC_FIELDDA.MC_METHODDB());
    this.MC_FIELDSH = false;
  }

  private void applyMcHA(MC_CLASSHA movementInput, MC_CLASSHA movementInput2) {
    movementInput2.MC_FIELDGA = movementInput.MC_FIELDGA;
    movementInput2.MC_FIELDFA = movementInput.MC_FIELDFA;
    movementInput2.MC_FIELDKA = movementInput.MC_FIELDKA;
    movementInput2.MC_FIELDMA = movementInput.MC_FIELDMA;
    movementInput2.MC_FIELDOA = movementInput.MC_FIELDOA;
    movementInput2.MC_FIELDQA = movementInput.MC_FIELDQA;
    movementInput2.MC_FIELDRA = movementInput.MC_FIELDRA;
    movementInput2.MC_FIELDSA = movementInput.MC_FIELDSA;
  }

  @Override
  public void MC_METHODwI() {
    super.MC_METHODwI();
    if (this.isActive()) {
      this.MC_FIELDEH = this.mcHA.MC_FIELDGA;
      this.MC_FIELDFH = this.mcHA.MC_FIELDFA;
      this.MC_FIELDGH = this.mcHA.MC_FIELDRA;
      this.z = this.x;
      this.width = this.y;
      this.y = (float) (this.y + (this.MC_FIELDqG - this.y) * 0.5);
      this.x = (float) (this.x + (this.MC_FIELDpG - this.x) * 0.5);
    }
  }

  public boolean MC_METHODxI() {
    return true;
  }

  @Override
  public void MC_METHODnG() {
    super.MC_METHODnG();
  }

  public float MC_METHODqG() {
    boolean sprinting = mcAA.MC_FIELDDA.MC_METHODDB();
    mcAA.MC_FIELDDA.MC_METHODEA(this.MC_METHODpI());
    float aIMoveSpeed = mcAA.MC_FIELDDA.MC_METHODxC();
    mcAA.MC_FIELDDA.MC_METHODEA(sprinting);
    return aIMoveSpeed;
  }

  @Override
  public void tick() {
    this.MC_METHODyI();
  }

  @Override
  public void MC_METHODyI() {
    this.count++;
    this.pitch = this.yaw;
    if (this.MC_FIELDHH) {
      this.yaw += 0.0125F;
      if (this.yaw >= 1.0F) {
        this.yaw = 1.0F;
      }

      this.MC_FIELDHH = false;
    } else if (this.MC_METHODbH(MC_CLASSWB.MC_FIELDGF)
        && this.MC_METHODcH(MC_CLASSWB.MC_FIELDGF).MC_METHODhD() > 60) {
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

    if (this.MC_FIELDIH > 0) {
      this.MC_FIELDIH--;
    }

    boolean wasJumping = this.mcHA2.MC_FIELDRA;
    boolean sneak = this.mcHA2.MC_FIELDSA;
    int intValue = this.mcHA2.MC_FIELDFA >= 0.8F ? 1 : 0;
    this.MC_METHODwI();
    if (this.MC_METHODmI() && !this.MC_METHODnI()) {
      this.mcHA.MC_FIELDGA *= 0.2F;
      this.mcHA.MC_FIELDFA *= 0.2F;
      this.index = 0;
    }

    byte byteValue = 0;
    if (this.length > 0) {
      this.length--;
      byteValue = 1;
      this.mcHA.MC_FIELDRA = true;
    }

    MC_CLASSWA entityBoundingBox = this.MC_METHODzI();
    this.MC_METHOD1I(
        this.MC_FIELDFD - this.MC_FIELDJH * 0.35,
        entityBoundingBox.MC_FIELDlB + 0.5,
        this.MC_FIELDHD + this.MC_FIELDJH * 0.35);
    this.MC_METHOD1I(
        this.MC_FIELDFD - this.MC_FIELDJH * 0.35,
        entityBoundingBox.MC_FIELDlB + 0.5,
        this.MC_FIELDHD - this.MC_FIELDJH * 0.35);
    this.MC_METHOD1I(
        this.MC_FIELDFD + this.MC_FIELDJH * 0.35,
        entityBoundingBox.MC_FIELDlB + 0.5,
        this.MC_FIELDHD - this.MC_FIELDJH * 0.35);
    this.MC_METHOD1I(
        this.MC_FIELDFD + this.MC_FIELDJH * 0.35,
        entityBoundingBox.MC_FIELDlB + 0.5,
        this.MC_FIELDHD + this.MC_FIELDJH * 0.35);
    int intValue2 =
        !(mcAA.MC_FIELDDA.MC_METHODNA().MC_METHODOA() > 6.0F) && !this.MC_FIELD_E.MC_FIELDjG
            ? 0
            : 1;
    if (this.MC_FIELD3G
        && !sneak
        && intValue == 0
        && this.mcHA.MC_FIELDFA >= 0.8F
        && !this.MC_METHODpI()
        && intValue2 != 0
        && !this.MC_METHODmI()
        && !this.MC_METHODbH(MC_CLASSWB.MC_FIELDMF)) {
      if (this.index <= 0 && !mcAA.MC_FIELDAA.MC_FIELDKH.MC_METHODLA()) {
        this.index = 7;
      } else {
        this.MC_METHODqI(true);
      }
    }

    if (!this.MC_METHODpI()
        && this.mcHA.MC_FIELDFA >= 0.8F
        && intValue2 != 0
        && !this.MC_METHODmI()
        && !this.MC_METHODbH(MC_CLASSWB.MC_FIELDMF)
        && mcAA.MC_FIELDAA.MC_FIELDKH.MC_METHODLA()) {
      this.MC_METHODqI(true);
    }

    if (this.MC_METHODpI() && (this.mcHA.MC_FIELDFA < 0.8F || this.MC_FIELD9G || intValue2 == 0)) {
      this.MC_METHODqI(false);
    }

    if (this.MC_FIELD_E.MC_FIELDjG) {
      if (mcAA.MC_FIELDkA.MC_METHOD2I()) {
        if (!this.MC_FIELD_E.MC_FIELDwB) {
          this.MC_FIELD_E.MC_FIELDwB = true;
        }
      } else if (!wasJumping && this.mcHA.MC_FIELDRA && byteValue == 0) {
        if (this.MC_FIELDLH == 0) {
          this.MC_FIELDLH = 7;
        } else {
          this.MC_FIELD_E.MC_FIELDwB = (!(this.MC_FIELD_E.MC_FIELDwB));
          this.MC_METHOD3I();
          this.MC_FIELDLH = 0;
        }
      }
    }

    this.enabled = this.MC_METHOD4I();
    if (this.MC_FIELD_E.MC_FIELDwB && this.isActive()) {
      if (this.mcHA.MC_FIELDSA) {
        this.mcHA.MC_FIELDGA = (float) (this.mcHA.MC_FIELDGA / 0.3);
        this.mcHA.MC_FIELDFA = (float) (this.mcHA.MC_FIELDFA / 0.3);
        this.MC_FIELDyG = this.MC_FIELDyG - this.MC_FIELD_E.MC_METHODrI() * 3.0F;
      }

      if (this.mcHA.MC_FIELDRA) {
        this.MC_FIELDyG = this.MC_FIELDyG + this.MC_FIELD_E.MC_METHODrI() * 3.0F;
      }
    }

    this.updateMountJump(wasJumping);

    mcAA.MC_FIELDDA.MC_FIELDMH = true;
    super.MC_METHODyI();
    mcAA.MC_FIELDDA.MC_FIELDMH = false;
    if (this.MC_FIELD3G && this.MC_FIELD_E.MC_FIELDwB && !mcAA.MC_FIELDkA.MC_METHOD2I()) {
      this.MC_FIELD_E.MC_FIELDwB = false;
    }
  }

  public boolean isActive() {
    return (mcAA.MC_METHODnC() == mcAA.MC_FIELDDA);
  }

  public boolean isValid() {
    MC_CLASSJA ridingEntity = this.MC_METHODoI();
    return (this.MC_METHODnI()
        && ridingEntity instanceof MC_CLASSzD
        && ((MC_CLASSzD) ridingEntity).MC_METHOD6I());
  }

  public float getHeight() {
    return this.height;
  }

  public boolean MC_METHOD1I(double doubleValue, double doubleValue2, double doubleValue3) {
    if (OnPushOutOfBlocksHook.isValid()) {
      return false;
    } else if (this.MC_FIELDBH) {
      return false;
    } else {
      MC_CLASSoA blockPos = new MC_CLASSoA(doubleValue, doubleValue2, doubleValue3);
      double difference = doubleValue - blockPos.MC_METHOD6A();
      double difference2 = doubleValue3 - blockPos.MC_METHOD8A();
      if (!this.matchesMcoA(blockPos)) {
        byte byteValue = -1;
        double doubleValue4 = 9999.0;
        if (this.matchesMcoA(blockPos.MC_METHOD_F()) && difference < 9999.0) {
          doubleValue4 = difference;
          byteValue = 0;
        }

        if (this.matchesMcoA(blockPos.MC_METHODBG()) && 1.0 - difference < doubleValue4) {
          doubleValue4 = 1.0 - difference;
          byteValue = 1;
        }

        if (this.matchesMcoA(blockPos.MC_METHOD$F()) && difference2 < doubleValue4) {
          doubleValue4 = difference2;
          byteValue = 4;
        }

        if (this.matchesMcoA(blockPos.MC_METHODAG()) && 1.0 - difference2 < doubleValue4) {
          byteValue = 5;
        }

        if (byteValue == 0) {
          this.MC_FIELDxG = -0.1F;
        }

        if (byteValue == 1) {
          this.MC_FIELDxG = 0.1F;
        }

        if (byteValue == 4) {
          this.MC_FIELDzG = -0.1F;
        }

        if (byteValue == 5) {
          this.MC_FIELDzG = 0.1F;
        }
      }

      return false;
    }
  }

  private boolean matchesMcoA(MC_CLASSoA blockPos) {
    return (!this.MC_FIELDNH.MC_METHODEH(blockPos).MC_METHOD7I()
        && !this.MC_FIELDNH.MC_METHODEH(blockPos.MC_METHOD8I()).MC_METHOD7I());
  }

  @Override
  public void setIndex(int index2) {
    this.index = index2;
  }

  @Override
  public void applyObject(Object movementInput, float floatValue, float floatValue2) {
    this.applyMcHA((MC_CLASSHA) movementInput, floatValue, floatValue2);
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
      MC_CLASSzD ridingEntity = (MC_CLASSzD) this.MC_METHODoI();
      if (this.size < 0) {
        this.size++;
        if (this.size == 0) {
          this.height = 0.0F;
        }
      }

      if (wasJumping && !this.mcHA.MC_FIELDRA) {
        this.size = -10;
        ridingEntity.MC_METHOD5I(MC_CLASSRA.MC_METHOD$C(this.getHeight() * 100.0F));
        return;
      }

      if (wasJumping || !this.mcHA.MC_FIELDRA) {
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
