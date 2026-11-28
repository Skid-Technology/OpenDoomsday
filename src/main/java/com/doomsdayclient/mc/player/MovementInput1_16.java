package com.doomsdayclient.mc.player;

import com.doomsdayclient.event.OnPushOutOfBlocksHook;
import com.doomsdayclient.module.ModuleManager;
import com.mojang.authlib.GameProfile;
import java.util.Collection;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASS9A;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSfA;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSxA;
import net.minecraft.obf.MC_CLASSzA;

public class MovementInput1_16 extends MC_CLASStA implements MovementInputAdapter {
  public MC_CLASSuA mcuA;
  public MC_CLASSuA mcuA2;
  public int index;
  public static MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODMA();
  public int count;
  public float x;
  public float y;
  public float z;
  public float width;
  private int size;
  private float height;
  private boolean enabled;
  public float yaw;
  public float pitch;
  private int length;
  private boolean active;
  private int capacity;
  public final ModuleManager moduleManager;
  public Boolean booleanRef;

  @Override
  public Object getMcoB() {
    return this.mcuA;
  }

  public MovementInput1_16(
      MC_CLASSHA mcHA2, GameProfile gameProfile, ModuleManager moduleManager2) {
    super(mcHA2.MC_FIELDEA, gameProfile);
    mcHA = mcHA2;
    this.mcuA = new MC_CLASSuA();
    this.mcuA2 = new MC_CLASSuA();
    this.moduleManager = moduleManager2;
  }

  public boolean MC_METHODDB(int shift) {
    return ((mcHA.MC_FIELDCA.MC_METHODEB().MC_METHODFB(MC_FIELDSA) & 1 << shift) != 0);
  }

  public boolean MC_METHODGB() {
    return mcHA.MC_FIELDCA.MC_METHODHB();
  }

  public boolean MC_METHODIB() {
    return mcHA.MC_FIELDCA.MC_METHODJB();
  }

  public boolean MC_METHODKB(MC_CLASSxA effect) {
    return mcHA.MC_FIELDCA.MC_METHODLB(effect);
  }

  public Collection MC_METHODMB() {
    return mcHA.MC_FIELDCA.MC_METHODNB();
  }

  public MC_CLASSfA MC_METHODOB(MC_CLASSxA effect) {
    return mcHA.MC_FIELDCA.MC_METHODPB(effect);
  }

  public boolean MC_METHODQB() {
    return mcHA.MC_FIELDCA.MC_METHODRB();
  }

  public boolean MC_METHODSB() {
    return mcHA.MC_FIELDCA.MC_METHODTB();
  }

  public MC_CLASSLA MC_METHODUB() {
    return mcHA.MC_FIELDCA.MC_METHODVB();
  }

  public boolean MC_METHODWB() {
    return this.booleanRef != null ? this.booleanRef : mcHA.MC_FIELDCA.MC_METHODXB();
  }

  public boolean MC_METHODYB() {
    return this.enabled;
  }

  @Override
  public void MC_METHODZB(boolean booleanRef2) {
    if (this.moduleManager != null
        && this.moduleManager.sprint != null
        && this.moduleManager.sprint.initialized) {
      booleanRef2 = this.moduleManager.sprint.matchesObject(this, booleanRef2);
      this.booleanRef = booleanRef2;
    }

    super.MC_METHODZB(booleanRef2);
  }

  @Override
  public void execute() {
    MC_CLASSzA positionVec = mcHA.MC_FIELDCA.MC_METHODeB();
    this.MC_METHODfB(positionVec.MC_FIELDaA, positionVec.MC_FIELDbA, positionVec.MC_FIELDcA);
  }

  public void applyMcuA(MC_CLASSuA movementInput, float rotationYaw, float rotationPitch) {
    this.booleanRef = null;
    this.MC_FIELDTA.MC_FIELDVA = mcHA.MC_FIELDCA.MC_FIELDUA.MC_FIELDVA;
    this.MC_FIELDTA.MC_FIELDWA = mcHA.MC_FIELDCA.MC_FIELDUA.MC_FIELDWA;
    this.MC_FIELDTA.MC_FIELDXA = mcHA.MC_FIELDCA.MC_FIELDUA.MC_FIELDXA;
    this.MC_FIELDTA.MC_FIELDYA = mcHA.MC_FIELDCA.MC_FIELDUA.MC_FIELDYA;
    this.MC_FIELDTA.MC_FIELDZA = mcHA.MC_FIELDCA.MC_FIELDUA.MC_FIELDZA;
    this.MC_FIELDTA.MC_METHODbB(mcHA.MC_FIELDCA.MC_FIELDUA.MC_METHODaB());
    this.MC_FIELDTA.MC_METHODdB(mcHA.MC_FIELDCA.MC_FIELDUA.MC_METHODcB());
    MC_CLASSzA positionVec = mcHA.MC_FIELDCA.MC_METHODeB();
    this.MC_METHODfB(positionVec.MC_FIELDaA, positionVec.MC_FIELDbA, positionVec.MC_FIELDcA);
    this.MC_FIELDeA = mcHA.MC_FIELDCA.MC_FIELDdA;
    this.MC_FIELDgA = mcHA.MC_FIELDCA.MC_FIELDfA;
    this.MC_FIELDiA = mcHA.MC_FIELDCA.MC_FIELDhA;
    this.MC_FIELDkA = mcHA.MC_FIELDCA.MC_FIELDjA;
    this.MC_FIELDmA = mcHA.MC_FIELDCA.MC_FIELDlA;
    this.MC_FIELDoA = mcHA.MC_FIELDCA.MC_FIELDnA;
    this.enabled = mcHA.MC_FIELDCA.MC_METHODgB();
    this.MC_FIELDpA = rotationYaw;
    this.MC_FIELDqA = rotationPitch;
    this.MC_FIELDsA = mcHA.MC_FIELDCA.MC_FIELDrA;
    this.MC_FIELDuA = mcHA.MC_FIELDCA.MC_FIELDtA;
    this.MC_FIELDwA = mcHA.MC_FIELDCA.MC_FIELDvA;
    this.MC_METHODiB(mcHA.MC_FIELDCA.MC_METHODhB());
    this.applyMcuA(this.mcuA, this.mcuA2);
    this.applyMcuA(movementInput, this.mcuA);
    this.MC_FIELDxA = mcHA.MC_FIELDCA.MC_FIELDDA;
    this.MC_FIELDzA = mcHA.MC_FIELDCA.MC_FIELDyA;
    this.MC_FIELD2A = mcHA.MC_FIELDCA.MC_FIELD1A;
    this.MC_FIELD3A.MC_METHODjB(mcHA.MC_FIELDCA.MC_FIELD4A);
    this.MC_FIELD6A = mcHA.MC_FIELDCA.MC_FIELD5A;
    this.MC_FIELD8A = mcHA.MC_FIELDCA.MC_FIELD7A;
    this.MC_FIELD0A = mcHA.MC_FIELDCA.MC_FIELD9A;
    this.MC_FIELD_A = mcHA.MC_FIELDCA.MC_FIELD$A;
    this.MC_FIELDAB = mcHA.MC_FIELDCA.MC_METHODkB();
    this.count = mcHA.MC_FIELDCA.MC_FIELDBB;
    this.MC_METHODmB(mcHA.MC_FIELDCA.MC_METHODlB());
    this.MC_METHODZB(mcHA.MC_FIELDCA.MC_METHODXB());
    this.MC_FIELDCB = mcHA.MC_FIELDCA.MC_METHODnB();
    this.MC_FIELDbB = false;
  }

  private void applyMcuA(MC_CLASSuA movementInput, MC_CLASSuA movementInput2) {
    movementInput2.MC_FIELDDB = movementInput.MC_FIELDDB;
    movementInput2.MC_FIELDEB = movementInput.MC_FIELDEB;
    movementInput2.MC_FIELDFB = movementInput.MC_FIELDFB;
    movementInput2.MC_FIELDGB = movementInput.MC_FIELDGB;
    movementInput2.MC_FIELDHB = movementInput.MC_FIELDHB;
    movementInput2.MC_FIELDIB = movementInput.MC_FIELDIB;
    movementInput2.MC_FIELDJB = movementInput.MC_FIELDJB;
    movementInput2.MC_FIELDKB = movementInput.MC_FIELDKB;
  }

  @Override
  public void MC_METHODoB() {
    super.MC_METHODoB();
    if (this.isSupported()) {
      this.MC_FIELDLB = this.mcuA.MC_FIELDDB;
      this.MC_FIELDMB = this.mcuA.MC_FIELDEB;
      this.MC_FIELDNB = this.mcuA.MC_FIELDJB;
      this.z = this.x;
      this.width = this.y;
      this.y = (float) (this.y + (this.MC_FIELDqA - this.y) * 0.5);
      this.x = (float) (this.x + (this.MC_FIELDpA - this.x) * 0.5);
    }
  }

  public boolean MC_METHODpB() {
    return true;
  }

  @Override
  public void MC_METHODqB() {
    super.MC_METHODqB();
  }

  public float MC_METHODrB() {
    boolean sprinting = mcHA.MC_FIELDCA.MC_METHODXB();
    mcHA.MC_FIELDCA.MC_METHODsB(this.MC_METHODWB());
    float aIMoveSpeed = mcHA.MC_FIELDCA.MC_METHODtB();
    mcHA.MC_FIELDCA.MC_METHODsB(sprinting);
    return aIMoveSpeed;
  }

  @Override
  public void tick() {
    this.MC_METHODuB();
  }

  private boolean isActive() {
    if (this.MC_METHODvB()) {
      return (this.mcuA.MC_FIELDEB > 1.0E-5F);
    } else {
      return (this.mcuA.MC_FIELDEB >= 0.8);
    }
  }

  private boolean isValid() {
    if (this.MC_METHODvB()) {
      return (this.mcuA2.MC_FIELDEB > 1.0E-5F);
    } else {
      return (this.mcuA2.MC_FIELDEB >= 0.8);
    }
  }

  public boolean isReady() {
    return (!(!this.MC_METHODYB() && !this.MC_METHODwB()));
  }

  @Override
  public void MC_METHODuB() {
    this.count++;
    boolean wasJumping = this.mcuA2.MC_FIELDJB;
    boolean wasSneaking = this.mcuA2.MC_FIELDKB;
    int intValue;
    boolean hadForwardMovement = this.isValid();
    int count2;
    this.MC_METHODoB();
    if (this.MC_METHODQB() && !this.MC_METHODSB()) {
      this.mcuA.MC_FIELDDB *= 0.2F;
      this.mcuA.MC_FIELDEB *= 0.2F;
      this.index = 0;
    }

    byte byteValue = 0;
    if (this.length > 0) {
      this.length--;
      byteValue = 1;
      this.mcuA.MC_FIELDJB = true;
    }

    if (!this.MC_FIELD_A) {
      this.MC_METHOD2B(
          this.MC_METHODxB() - this.MC_METHODyB() * 0.35,
          this.MC_METHODzB() + 0.5,
          this.MC_METHOD1B() + this.MC_METHODyB() * 0.35);
      this.MC_METHOD2B(
          this.MC_METHODxB() - this.MC_METHODyB() * 0.35,
          this.MC_METHODzB() + 0.5,
          this.MC_METHOD1B() - this.MC_METHODyB() * 0.35);
      this.MC_METHOD2B(
          this.MC_METHODxB() + this.MC_METHODyB() * 0.35,
          this.MC_METHODzB() + 0.5,
          this.MC_METHOD1B() - this.MC_METHODyB() * 0.35);
      this.MC_METHOD2B(
          this.MC_METHODxB() + this.MC_METHODyB() * 0.35,
          this.MC_METHODzB() + 0.5,
          this.MC_METHOD1B() + this.MC_METHODyB() * 0.35);
    }

    int intValue2 =
        !(mcHA.MC_FIELDCA.MC_METHOD3B().MC_METHOD4B() > 6.0F) && !this.MC_FIELDTA.MC_FIELDXA
            ? 0
            : 1;
    if ((this.MC_FIELDxA || this.MC_METHODvB())
        && !wasSneaking
        && !hadForwardMovement
        && this.isActive()
        && !this.MC_METHODWB()
        && intValue2 != 0
        && !this.MC_METHODQB()
        && !this.MC_METHODKB(MC_CLASS3A.MC_FIELDOB)) {
      if (this.index <= 0 && !mcHA.MC_FIELDIA.MC_FIELDPB.MC_METHOD5B()) {
        this.index = 7;
      } else {
        this.MC_METHODZB(true);
      }
    }

    if (!this.MC_METHODWB()
        && (!this.MC_METHOD6B() || this.MC_METHODvB())
        && this.isActive()
        && intValue2 != 0
        && !this.MC_METHODQB()
        && !this.MC_METHODKB(MC_CLASS3A.MC_FIELDOB)
        && mcHA.MC_FIELDIA.MC_FIELDPB.MC_METHOD5B()) {
      this.MC_METHODZB(true);
    }

    if (this.MC_METHODWB()) {
      count2 =
          (intValue = this.mcuA.MC_METHOD7B() && intValue2 != 0 ? 0 : 1) != 0
                  || this.MC_FIELD6A
                  || this.MC_METHOD6B() && !this.MC_METHODvB()
              ? 1
              : 0;
      if (this.MC_METHOD8B()) {
        if (!this.MC_FIELDxA && !this.mcuA.MC_FIELDKB && intValue != 0 || !this.MC_METHOD6B()) {
          this.MC_METHODZB(false);
        }
      } else if (count2 != 0) {
        this.MC_METHODZB(false);
      }
    }

    if (this.MC_FIELDTA.MC_FIELDXA) {
      if (mcHA.MC_FIELDQB.MC_METHOD9B()) {
        if (!this.MC_FIELDTA.MC_FIELDWA) {
          this.MC_FIELDTA.MC_FIELDWA = true;
        }
      } else if (!wasJumping && this.mcuA.MC_FIELDJB && byteValue == 0) {
        if (this.MC_FIELDRB == 0) {
          this.MC_FIELDRB = 7;
        } else if (!this.MC_METHOD8B()) {
          this.MC_FIELDTA.MC_FIELDWA = (!(this.MC_FIELDTA.MC_FIELDWA));
          this.MC_FIELDRB = 0;
        }
      }
    }

    this.active = this.MC_METHOD0B();
    if (this.MC_METHOD6B() && this.mcuA.MC_FIELDKB) {
      this.MC_METHOD$B();
    }

    if (this.MC_METHOD_B(MC_CLASS7A.MC_FIELDSB)) {
      count2 = this.MC_METHODGB() ? 10 : 1;
      this.capacity = MC_CLASS8A.MC_METHODAC(this.capacity + count2, 0, 600);
    } else if (this.capacity > 0) {
      this.MC_METHOD_B(MC_CLASS7A.MC_FIELDSB);
      this.capacity = MC_CLASS8A.MC_METHODAC(this.capacity - 10, 0, 600);
    }

    if (this.MC_FIELDTA.MC_FIELDWA && this.isSupported()) {
      count2 = 0;
      if (this.mcuA.MC_FIELDKB) {
        count2 = -1;
      }

      if (this.mcuA.MC_FIELDJB) {
        count2++;
      }

      if (count2 != 0) {
        this.MC_METHODiB(
            this.MC_METHODBC()
                .MC_METHODCC(0.0, count2 * this.MC_FIELDTA.MC_METHODaB() * 3.0F, 0.0));
      }
    }

    this.updateMountJump(wasJumping);

    super.MC_METHODuB();
    if (this.MC_FIELDxA && this.MC_FIELDTA.MC_FIELDWA && !mcHA.MC_FIELDQB.MC_METHOD9B()) {
      this.MC_FIELDTA.MC_FIELDWA = false;
    }

    if (this.index > 0) {
      this.index--;
    }
  }

  public void MC_METHODGC(MC_CLASSLA entity) {}

  public boolean isSupported() {
    return (mcHA.MC_METHODHC() == mcHA.MC_FIELDCA);
  }

  public boolean canRun() {
    MC_CLASSLA ridingEntity = this.MC_METHODUB();
    return (this.MC_METHODSB()
        && ridingEntity instanceof MC_CLASS9A
        && ((MC_CLASS9A) ridingEntity).MC_METHODIC());
  }

  public float getHeight() {
    return this.height;
  }

  public boolean MC_METHODvB() {
    return this.MC_FIELDTB;
  }

  public void MC_METHOD2B(double doubleValue, double doubleValue2, double doubleValue3) {
    if (!OnPushOutOfBlocksHook.isValid()) {
      MC_CLASSaA blockPos = new MC_CLASSaA(doubleValue, doubleValue2, doubleValue3);
      if (this.matchesMcaA(blockPos)) {
        double difference = doubleValue - blockPos.MC_METHODLC();
        double difference2 = doubleValue3 - blockPos.MC_METHODMC();
        MC_CLASSbA west = null;
        double doubleValue4 = 9999.0;
        if (!this.matchesMcaA(blockPos.MC_METHODNC()) && difference < 9999.0) {
          doubleValue4 = difference;
          west = MC_CLASSbA.MC_FIELDVB;
        }

        if (!this.matchesMcaA(blockPos.MC_METHODOC()) && 1.0 - difference < doubleValue4) {
          doubleValue4 = 1.0 - difference;
          west = MC_CLASSbA.MC_FIELDWB;
        }

        if (!this.matchesMcaA(blockPos.MC_METHODPC()) && difference2 < doubleValue4) {
          doubleValue4 = difference2;
          west = MC_CLASSbA.MC_FIELDXB;
        }

        if (!this.matchesMcaA(blockPos.MC_METHODQC()) && 1.0 - difference2 < doubleValue4) {
          west = MC_CLASSbA.MC_FIELDYB;
        }

        if (west != null) {
          MC_CLASSzA motion = this.MC_METHODBC();
          if (west == MC_CLASSbA.MC_FIELDVB) {
            this.MC_METHODRC(-0.1, motion.MC_FIELDbA, motion.MC_FIELDcA);
            return;
          }

          if (west == MC_CLASSbA.MC_FIELDWB) {
            this.MC_METHODRC(0.1, motion.MC_FIELDbA, motion.MC_FIELDcA);
            return;
          }

          if (west == MC_CLASSbA.MC_FIELDXB) {
            this.MC_METHODRC(motion.MC_FIELDaA, motion.MC_FIELDbA, -0.1);
            return;
          }

          if (west == MC_CLASSbA.MC_FIELDYB) {
            this.MC_METHODRC(motion.MC_FIELDaA, motion.MC_FIELDbA, 0.1);
          }
        }
      }
    }
  }

  private boolean matchesMcaA(MC_CLASSaA blockPos) {
    MC_CLASSSA boundingBox = this.MC_METHODSC();
    A a = new A(blockPos);

    for (int index2 = MC_CLASS8A.MC_METHODTC(boundingBox.MC_FIELDZB);
        index2 < MC_CLASS8A.MC_METHODWC(boundingBox.MC_FIELDaB);
        index2++) {
      a.MC_METHODUC(index2);
      if (!this.MC_METHODVC(a)) {
        return true;
      }
    }

    return false;
  }

  @Override
  public void setIndex(int index2) {
    this.index = index2;
  }

  @Override
  public void applyObject(Object movementInput, float floatValue, float floatValue2) {
    this.applyMcuA((MC_CLASSuA) movementInput, floatValue, floatValue2);
  }

  @Override
  public Object getObject() {
    return this.MC_METHODBC();
  }

  @Override
  public Object readObject() {
    return this.MC_METHODKC();
  }

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {}

  private void updateMountJump(boolean wasJumping) {
    if (this.canRun()) {
      MC_CLASS9A ridingEntity = (MC_CLASS9A) this.MC_METHODUB();
      if (this.size < 0) {
        this.size++;
        if (this.size == 0) {
          this.height = 0.0F;
        }
      }

      if (wasJumping && !this.mcuA.MC_FIELDJB) {
        this.size = -10;
        ridingEntity.MC_METHODEC(MC_CLASS8A.MC_METHODDC(this.getHeight() * 100.0F));
        return;
      }

      if (wasJumping || !this.mcuA.MC_FIELDJB) {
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
