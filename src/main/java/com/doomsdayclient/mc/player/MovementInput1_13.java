package com.doomsdayclient.mc.player;

import com.doomsdayclient.event.OnPushOutOfBlocksHook;
import com.doomsdayclient.module.ModuleManager;
import com.mojang.authlib.GameProfile;
import java.util.Collection;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSGC;
import net.minecraft.obf.MC_CLASSHC;
import net.minecraft.obf.MC_CLASSIC;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSlA;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSwA;

public class MovementInput1_13 extends MC_CLASSBB implements MovementInputAdapter {
  public MC_CLASSeA mceA;
  public MC_CLASSeA mceA2;
  public int index;
  public static MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();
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
  private int capacity;
  public final ModuleManager moduleManager;
  public Boolean booleanRef;

  @Override
  public Object getMcoB() {
    return this.mceA;
  }

  public MovementInput1_13(
      MC_CLASSCA mcCA2, GameProfile gameProfile, ModuleManager moduleManager2) {
    super(mcCA2.MC_FIELDRA, gameProfile);
    mcCA = mcCA2;
    this.mceA = new MC_CLASSeA();
    this.mceA2 = new MC_CLASSeA();
    this.moduleManager = moduleManager2;
  }

  public boolean MC_METHOD1D(int shift) {
    return ((mcCA.MC_FIELDDA.MC_METHOD2D().MC_METHODKC(MC_FIELDKC) & 1 << shift) != 0);
  }

  public boolean MC_METHOD3D() {
    return mcCA.MC_FIELDDA.MC_METHOD4D();
  }

  public boolean MC_METHOD5D() {
    return mcCA.MC_FIELDDA.MC_METHOD6D();
  }

  public boolean MC_METHOD7D(MC_CLASSFB effect) {
    return mcCA.MC_FIELDDA.MC_METHOD8D(effect);
  }

  public Collection MC_METHODIC() {
    return mcCA.MC_FIELDDA.MC_METHOD9D();
  }

  public MC_CLASSuA MC_METHOD0D(MC_CLASSFB effect) {
    return mcCA.MC_FIELDDA.MC_METHOD$D(effect);
  }

  public boolean MC_METHOD_D() {
    return mcCA.MC_FIELDDA.MC_METHODAE();
  }

  public boolean MC_METHODBE() {
    return mcCA.MC_FIELDDA.MC_METHODCE();
  }

  public MC_CLASSOA MC_METHODDE() {
    return mcCA.MC_FIELDDA.MC_METHODEE();
  }

  public boolean MC_METHODFE() {
    return this.booleanRef != null ? this.booleanRef : mcCA.MC_FIELDDA.MC_METHODGE();
  }

  @Override
  public void MC_METHODHE(boolean booleanRef2) {
    if (this.moduleManager != null
        && this.moduleManager.sprint != null
        && this.moduleManager.sprint.initialized) {
      booleanRef2 = this.moduleManager.sprint.matchesObject(this, booleanRef2);
      this.booleanRef = booleanRef2;
    }

    super.MC_METHODHE(booleanRef2);
  }

  @Override
  public void execute() {
    this.MC_METHODNE(
        mcCA.MC_FIELDDA.MC_FIELDdA, mcCA.MC_FIELDDA.MC_FIELDeA, mcCA.MC_FIELDDA.MC_FIELDfA);
  }

  public void applyMceA(MC_CLASSeA movementInput, float rotationYaw, float rotationPitch) {
    this.booleanRef = null;
    this.MC_FIELDLC.MC_FIELDNC = mcCA.MC_FIELDDA.MC_FIELDMC.MC_FIELDNC;
    this.MC_FIELDLC.MC_FIELDOC = mcCA.MC_FIELDDA.MC_FIELDMC.MC_FIELDOC;
    this.MC_FIELDLC.MC_FIELDPC = mcCA.MC_FIELDDA.MC_FIELDMC.MC_FIELDPC;
    this.MC_FIELDLC.MC_FIELDQC = mcCA.MC_FIELDDA.MC_FIELDMC.MC_FIELDQC;
    this.MC_FIELDLC.MC_FIELDRC = mcCA.MC_FIELDDA.MC_FIELDMC.MC_FIELDRC;
    this.MC_FIELDLC.MC_METHODJE(mcCA.MC_FIELDDA.MC_FIELDMC.MC_METHODIE());
    this.MC_FIELDLC.MC_METHODLE(mcCA.MC_FIELDDA.MC_FIELDMC.MC_METHODKE());
    MC_CLASSwA positionVec = mcCA.MC_FIELDDA.MC_METHODME();
    this.MC_METHODNE(positionVec.MC_FIELDaA, positionVec.MC_FIELDbA, positionVec.MC_FIELDcA);
    this.MC_FIELDuA = mcCA.MC_FIELDDA.MC_FIELDSC;
    this.MC_FIELDwA = mcCA.MC_FIELDDA.MC_FIELDTC;
    this.MC_FIELDyA = mcCA.MC_FIELDDA.MC_FIELDUC;
    this.MC_FIELDWC = mcCA.MC_FIELDDA.MC_FIELDVC;
    this.MC_FIELDYC = mcCA.MC_FIELDDA.MC_FIELDXC;
    this.MC_FIELDaC = mcCA.MC_FIELDDA.MC_FIELDZC;
    this.MC_FIELDbC = rotationYaw;
    this.MC_FIELDcC = rotationPitch;
    this.MC_FIELDyB = mcCA.MC_FIELDDA.MC_FIELDdC;
    this.MC_FIELDfC = mcCA.MC_FIELDDA.MC_FIELDeC;
    this.MC_FIELDhC = mcCA.MC_FIELDDA.MC_FIELDgC;
    this.MC_METHODPE(mcCA.MC_FIELDDA.MC_METHODOE());
    this.applyMceA(this.mceA, this.mceA2);
    this.applyMceA(movementInput, this.mceA);
    this.MC_FIELDiC = mcCA.MC_FIELDDA.MC_FIELDEA;
    this.MC_FIELDjC = mcCA.MC_FIELDDA.MC_FIELDFC;
    this.MC_FIELDlC = mcCA.MC_FIELDDA.MC_FIELDkC;
    this.MC_FIELD0A.MC_METHODQE(mcCA.MC_FIELDDA.MC_FIELDmC);
    this.MC_FIELDoC = mcCA.MC_FIELDDA.MC_FIELDnC;
    this.MC_FIELDqC = mcCA.MC_FIELDDA.MC_FIELDpC;
    this.MC_FIELDsC = mcCA.MC_FIELDDA.MC_FIELDrC;
    this.MC_FIELDuC = mcCA.MC_FIELDDA.MC_FIELDtC;
    this.MC_FIELDvC = mcCA.MC_FIELDDA.MC_METHODRE();
    this.count = mcCA.MC_FIELDDA.MC_FIELDwC;
    this.MC_METHODTE(mcCA.MC_FIELDDA.MC_METHODSE());
    this.MC_METHODHE(mcCA.MC_FIELDDA.MC_METHODGE());
    this.MC_FIELDxC = mcCA.MC_FIELDDA.MC_METHODUE();
    this.MC_FIELDBD = false;
  }

  private void applyMceA(MC_CLASSeA movementInput, MC_CLASSeA movementInput2) {
    movementInput2.MC_FIELDJC = movementInput.MC_FIELDJC;
    movementInput2.MC_FIELDIC = movementInput.MC_FIELDIC;
    movementInput2.MC_FIELDyC = movementInput.MC_FIELDyC;
    movementInput2.MC_FIELDzC = movementInput.MC_FIELDzC;
    movementInput2.MC_FIELD1C = movementInput.MC_FIELD1C;
    movementInput2.MC_FIELD2C = movementInput.MC_FIELD2C;
    movementInput2.MC_FIELD3C = movementInput.MC_FIELD3C;
    movementInput2.MC_FIELD4C = movementInput.MC_FIELD4C;
  }

  @Override
  public void MC_METHODVE() {
    super.MC_METHODVE();
    if (this.isReady()) {
      this.MC_FIELD5C = this.mceA.MC_FIELDJC;
      this.MC_FIELD6C = this.mceA.MC_FIELDIC;
      this.MC_FIELD7C = this.mceA.MC_FIELD3C;
      this.z = this.x;
      this.width = this.y;
      this.y = (float) (this.y + (this.MC_FIELDcC - this.y) * 0.5);
      this.x = (float) (this.x + (this.MC_FIELDbC - this.x) * 0.5);
    }
  }

  public boolean MC_METHODWE() {
    return true;
  }

  @Override
  public void MC_METHODXE() {
    super.MC_METHODXE();
  }

  public float MC_METHODYE() {
    boolean sprinting = mcCA.MC_FIELDDA.MC_METHODGE();
    mcCA.MC_FIELDDA.MC_METHODZE(this.MC_METHODFE());
    float aIMoveSpeed = mcCA.MC_FIELDDA.MC_METHODaE();
    mcCA.MC_FIELDDA.MC_METHODZE(sprinting);
    return aIMoveSpeed;
  }

  @Override
  public void tick() {
    this.MC_METHODbE();
  }

  private boolean isActive() {
    if (this.MC_METHODcE()) {
      return (this.mceA.MC_FIELDIC > 1.0E-5F);
    } else {
      return (this.mceA.MC_FIELDIC >= 0.8);
    }
  }

  private boolean isValid() {
    if (this.MC_METHODcE()) {
      return (this.mceA2.MC_FIELDIC > 1.0E-5F);
    } else {
      return (this.mceA2.MC_FIELDIC >= 0.8);
    }
  }

  @Override
  public void MC_METHODbE() {
    this.count++;
    boolean wasJumping = this.mceA2.MC_FIELD3C;
    boolean wasSneaking = this.mceA2.MC_FIELD4C;
    int count2;
    boolean hadForwardMovement = this.isValid();
    int intValue;
    int intValue2 = !this.MC_METHODdE() && !this.func_213300_bk() ? 0 : 1;
    this.mceA.MC_METHODmA(((intValue2 != 0)), this.MC_METHOD3D());
    mcCA.MC_METHODeE().MC_METHODfE(this.mceA);
    if (this.MC_METHOD_D() && !this.MC_METHODBE()) {
      this.mceA.MC_FIELDJC *= 0.2F;
      this.mceA.MC_FIELDIC *= 0.2F;
      this.index = 0;
    }

    byte byteValue = 0;
    if (this.length > 0) {
      this.length--;
      byteValue = 1;
      this.mceA.MC_FIELD3C = true;
    }

    if (!this.MC_FIELDuC) {
      MC_CLASSbA boundingBox = this.MC_METHODgE();
      this.MC_METHODiE(
          this.MC_FIELDvA - this.MC_METHODhE() * 0.35,
          boundingBox.MC_FIELDRB + 0.5,
          this.MC_FIELDzA + this.MC_METHODhE() * 0.35);
      this.MC_METHODiE(
          this.MC_FIELDvA - this.MC_METHODhE() * 0.35,
          boundingBox.MC_FIELDRB + 0.5,
          this.MC_FIELDzA - this.MC_METHODhE() * 0.35);
      this.MC_METHODiE(
          this.MC_FIELDvA + this.MC_METHODhE() * 0.35,
          boundingBox.MC_FIELDRB + 0.5,
          this.MC_FIELDzA - this.MC_METHODhE() * 0.35);
      this.MC_METHODiE(
          this.MC_FIELDvA + this.MC_METHODhE() * 0.35,
          boundingBox.MC_FIELDRB + 0.5,
          this.MC_FIELDzA + this.MC_METHODhE() * 0.35);
    }

    int intValue3 =
        !(mcCA.MC_FIELDDA.MC_METHODjE().MC_METHODkE() > 6.0F) && !this.MC_FIELDLC.MC_FIELDPC
            ? 0
            : 1;
    if ((this.MC_FIELDiC || this.MC_METHODcE())
        && !wasSneaking
        && !hadForwardMovement
        && this.isActive()
        && !this.MC_METHODFE()
        && intValue3 != 0
        && !this.MC_METHOD_D()
        && !this.MC_METHOD7D(MC_CLASSUB.MC_FIELD8C)) {
      if (this.index <= 0 && !mcCA.MC_FIELDgA.MC_FIELD9C.MC_METHODlE()) {
        this.index = 7;
      } else {
        this.MC_METHODHE(true);
      }
    }

    if (!this.MC_METHODFE()
        && (!this.MC_METHODmE() || this.MC_METHODcE())
        && this.isActive()
        && intValue3 != 0
        && !this.MC_METHOD_D()
        && !this.MC_METHOD7D(MC_CLASSUB.MC_FIELD8C)
        && mcCA.MC_FIELDgA.MC_FIELD9C.MC_METHODlE()) {
      this.MC_METHODHE(true);
    }

    if (this.MC_METHODFE()) {
      intValue =
          (count2 = this.mceA.MC_FIELDIC > 1.0E-5F && intValue3 != 0 ? 0 : 1) != 0
                  || this.MC_FIELDoC
                  || this.MC_METHODmE() && !this.MC_METHODcE()
              ? 1
              : 0;
      if (this.MC_METHODnE()) {
        if (!this.MC_FIELDiC && !this.mceA.MC_FIELD4C && count2 != 0 || !this.MC_METHODmE()) {
          this.MC_METHODHE(false);
        }
      } else if (intValue != 0) {
        this.MC_METHODHE(false);
      }
    }

    if (this.MC_FIELDLC.MC_FIELDPC) {
      if (mcCA.MC_FIELD0C.MC_METHODoE()) {
        if (!this.MC_FIELDLC.MC_FIELDOC) {
          this.MC_FIELDLC.MC_FIELDOC = true;
        }
      } else if (!wasJumping && this.mceA.MC_FIELD3C && byteValue == 0) {
        if (this.MC_FIELD$C == 0) {
          this.MC_FIELD$C = 7;
        } else if (!this.MC_METHODnE()) {
          this.MC_FIELDLC.MC_FIELDOC = (!(this.MC_FIELDLC.MC_FIELDOC));
          this.MC_FIELD$C = 0;
        }
      }
    }

    this.enabled = this.MC_METHODpE();
    if (this.MC_METHODmE() && this.mceA.MC_FIELD4C) {
      this.MC_METHODqE();
    }

    if (this.MC_METHODrE(MC_CLASSGC.MC_FIELD_C)) {
      count2 = this.MC_METHOD3D() ? 10 : 1;
      this.capacity = MC_CLASSQB.MC_METHODsE(this.capacity + count2, 0, 600);
    } else if (this.capacity > 0) {
      this.MC_METHODrE(MC_CLASSGC.MC_FIELD_C);
      this.capacity = MC_CLASSQB.MC_METHODsE(this.capacity - 10, 0, 600);
    }

    if (this.MC_FIELDLC.MC_FIELDOC && this.isReady()) {
      count2 = 0;
      if (this.mceA.MC_FIELD4C) {
        this.mceA.MC_FIELDJC = (float) (this.mceA.MC_FIELDJC / 0.3);
        this.mceA.MC_FIELDIC = (float) (this.mceA.MC_FIELDIC / 0.3);
        count2 = -1;
      }

      if (this.mceA.MC_FIELD3C) {
        count2++;
      }

      if (count2 != 0) {
        this.MC_METHODPE(
            this.MC_METHODtE()
                .MC_METHODuE(0.0, count2 * this.MC_FIELDLC.MC_METHODIE() * 3.0F, 0.0));
      }
    }

    this.updateMountJump(wasJumping);

    super.MC_METHODbE();
    if (this.MC_FIELDiC && this.MC_FIELDLC.MC_FIELDOC && !mcCA.MC_FIELD0C.MC_METHODoE()) {
      this.MC_FIELDLC.MC_FIELDOC = false;
      this.MC_METHODxE();
    }

    if (this.index > 0) {
      this.index--;
    }
  }

  public void MC_METHODyE(MC_CLASSOA entity) {}

  public boolean isReady() {
    return (mcCA.MC_METHOD6A() == mcCA.MC_FIELDDA);
  }

  public boolean isSupported() {
    MC_CLASSOA ridingEntity = this.MC_METHODDE();
    return (this.MC_METHODBE()
        && ridingEntity instanceof MC_CLASSHC
        && ((MC_CLASSHC) ridingEntity).MC_METHODzE());
  }

  public float getHeight() {
    return this.height;
  }

  public boolean MC_METHODcE() {
    return this.MC_FIELDAD;
  }

  public void MC_METHODiE(double doubleValue, double doubleValue2, double doubleValue3) {
    if (!OnPushOutOfBlocksHook.isValid()) {
      MC_CLASSlA blockPos = new MC_CLASSlA(doubleValue, doubleValue2, doubleValue3);
      if (this.matchesMclA(blockPos)) {
        double difference = doubleValue - blockPos.MC_METHODMD();
        double difference2 = doubleValue3 - blockPos.MC_METHODOD();
        MC_CLASSmA west = null;
        double doubleValue4 = 9999.0;
        if (!this.matchesMclA(blockPos.MC_METHOD2E()) && difference < 9999.0) {
          doubleValue4 = difference;
          west = MC_CLASSmA.MC_FIELD4B;
        }

        if (!this.matchesMclA(blockPos.MC_METHOD3E()) && 1.0 - difference < doubleValue4) {
          doubleValue4 = 1.0 - difference;
          west = MC_CLASSmA.MC_FIELD6B;
        }

        if (!this.matchesMclA(blockPos.MC_METHOD4E()) && difference2 < doubleValue4) {
          doubleValue4 = difference2;
          west = MC_CLASSmA.MC_FIELD3B;
        }

        if (!this.matchesMclA(blockPos.MC_METHOD5E()) && 1.0 - difference2 < doubleValue4) {
          west = MC_CLASSmA.MC_FIELD5B;
        }

        if (west != null) {
          MC_CLASSwA motion = this.MC_METHODtE();
          if (west == MC_CLASSmA.MC_FIELD4B) {
            this.MC_METHOD6E(-0.1, motion.MC_FIELDbA, motion.MC_FIELDcA);
            return;
          }

          if (west == MC_CLASSmA.MC_FIELD6B) {
            this.MC_METHOD6E(0.1, motion.MC_FIELDbA, motion.MC_FIELDcA);
            return;
          }

          if (west == MC_CLASSmA.MC_FIELD3B) {
            this.MC_METHOD6E(motion.MC_FIELDaA, motion.MC_FIELDbA, -0.1);
            return;
          }

          if (west == MC_CLASSmA.MC_FIELD5B) {
            this.MC_METHOD6E(motion.MC_FIELDaA, motion.MC_FIELDbA, 0.1);
          }
        }
      }
    }
  }

  private boolean matchesMclA(MC_CLASSlA blockPos) {
    MC_CLASSbA boundingBox = this.MC_METHODgE();
    MC_CLASSIC mutableBlockPos = new MC_CLASSIC(blockPos);

    for (int index2 = MC_CLASSQB.MC_METHOD7E(boundingBox.MC_FIELDRB);
        index2 < MC_CLASSQB.MC_METHOD0E(boundingBox.MC_FIELDUB);
        index2++) {
      mutableBlockPos.MC_METHOD8E(index2);
      if (!this.MC_METHOD9E(mutableBlockPos)) {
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
    this.applyMceA((MC_CLASSeA) movementInput, floatValue, floatValue2);
  }

  @Override
  public Object getObject() {
    return this.MC_METHODtE();
  }

  @Override
  public Object readObject() {
    return this.MC_METHODPC();
  }

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {}

  private void updateMountJump(boolean wasJumping) {
    if (this.isSupported()) {
      MC_CLASSHC ridingEntity = (MC_CLASSHC) this.MC_METHODDE();
      if (this.size < 0) {
        this.size++;
        if (this.size == 0) {
          this.height = 0.0F;
        }
      }

      if (wasJumping && !this.mceA.MC_FIELD3C) {
        this.size = -10;
        ridingEntity.MC_METHODwE(MC_CLASSQB.MC_METHODvE(this.getHeight() * 100.0F));
        return;
      }

      if (wasJumping || !this.mceA.MC_FIELD3C) {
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
