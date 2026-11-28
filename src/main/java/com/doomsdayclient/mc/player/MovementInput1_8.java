package com.doomsdayclient.mc.player;

import com.doomsdayclient.event.listener.OnPushOutOfBlocksListener;
import com.doomsdayclient.module.ModuleManager;
import com.mojang.authlib.GameProfile;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSNE;
import net.minecraft.obf.MC_CLASSOE;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSYB;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASSgA;
import net.minecraft.obf.MC_CLASSgB;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASSvA;

public class MovementInput1_8 extends MC_CLASSKA implements MovementInputAdapter {
  public MC_CLASSCA mcCA;
  public MC_CLASSCA mcCA2;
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
  private int capacity;
  public final ModuleManager moduleManager;
  public Boolean booleanRef;

  public MovementInput1_8(MC_CLASSAA mcAA2, GameProfile gameProfile, ModuleManager moduleManager2) {
    super(mcAA2.MC_FIELDjA, gameProfile);
    mcAA = mcAA2;
    this.mcCA = new MC_CLASSCA();
    this.mcCA2 = new MC_CLASSCA();
    this.MC_FIELDbF = new MC_CLASSbB();
    this.moduleManager = moduleManager2;
  }

  public boolean MC_METHODCJ(int shift) {
    return ((mcAA.MC_FIELDAA.MC_METHODDJ().MC_METHODMF(MC_FIELDAH) & 1 << shift) != 0);
  }

  @Override
  public boolean MC_METHODEJ() {
    return mcAA.MC_FIELDAA.MC_METHODFJ();
  }

  public boolean MC_METHODGJ() {
    return mcAA.MC_FIELDAA.MC_METHODHJ();
  }

  @Override
  public boolean MC_METHOD3H(MC_CLASStA potion) {
    return mcAA.MC_FIELDAA.MC_METHODBC(potion);
  }

  @Override
  public MC_CLASSvA MC_METHOD4H(MC_CLASStA potion) {
    return mcAA.MC_FIELDAA.MC_METHODCB(potion);
  }

  public boolean MC_METHODIJ() {
    return mcAA.MC_FIELDAA.MC_METHODaA();
  }

  public boolean MC_METHODJJ() {
    return mcAA.MC_FIELDAA.MC_METHODbA();
  }

  public MC_CLASSHA MC_METHODKJ() {
    return mcAA.MC_FIELDAA.MC_METHODxI();
  }

  public boolean MC_METHODLJ() {
    return this.booleanRef != null ? this.booleanRef : mcAA.MC_FIELDAA.MC_METHOD_A();
  }

  @Override
  public void MC_METHODMJ(boolean booleanRef2) {
    if (this.moduleManager != null
        && this.moduleManager.sprint != null
        && this.moduleManager.sprint.initialized) {
      booleanRef2 = this.moduleManager.sprint.matchesObject(this, booleanRef2);
      this.booleanRef = booleanRef2;
    }

    super.MC_METHODMJ(booleanRef2);
  }

  @Override
  public void execute() {
    this.MC_METHODtM(
        mcAA.MC_FIELDAA.MC_FIELD2A, mcAA.MC_FIELDAA.MC_FIELD3A, mcAA.MC_FIELDAA.MC_FIELD4A);
  }

  public void applyMcCA(MC_CLASSCA movementInput, float rotationYaw, float rotationPitch) {
    this.booleanRef = null;
    this.MC_FIELDbF.MC_FIELDBH = mcAA.MC_FIELDAA.MC_FIELDvB.MC_FIELDBH;
    this.MC_FIELDbF.MC_FIELDwB = mcAA.MC_FIELDAA.MC_FIELDvB.MC_FIELDwB;
    this.MC_FIELDbF.MC_FIELDCH = mcAA.MC_FIELDAA.MC_FIELDvB.MC_FIELDCH;
    this.MC_FIELDbF.MC_FIELDDH = mcAA.MC_FIELDAA.MC_FIELDvB.MC_FIELDDH;
    this.MC_FIELDbF.MC_FIELDEH = mcAA.MC_FIELDAA.MC_FIELDvB.MC_FIELDEH;
    this.MC_FIELDbF.MC_METHODOJ(mcAA.MC_FIELDAA.MC_FIELDvB.MC_METHODNJ());
    this.MC_FIELDbF.MC_METHODQJ(mcAA.MC_FIELDAA.MC_FIELDvB.MC_METHODPJ());
    this.MC_FIELDHD = mcAA.MC_FIELDAA.MC_FIELD2A;
    this.MC_FIELDID = mcAA.MC_FIELDAA.MC_FIELD3A;
    this.MC_FIELDJD = mcAA.MC_FIELDAA.MC_FIELD4A;
    this.MC_FIELDRD = mcAA.MC_FIELDAA.MC_FIELDpB;
    this.MC_FIELDSD = mcAA.MC_FIELDAA.MC_FIELDoB;
    this.MC_FIELDTD = mcAA.MC_FIELDAA.MC_FIELDqB;
    this.MC_FIELDFH = mcAA.MC_FIELDAA.MC_FIELD3B;
    this.MC_FIELDGH = mcAA.MC_FIELDAA.MC_FIELD2B;
    this.MC_FIELDHH = mcAA.MC_FIELDAA.MC_FIELD4B;
    this.MC_FIELDIH = rotationYaw;
    this.MC_FIELDJH = rotationPitch;
    this.MC_FIELDDE = mcAA.MC_FIELDAA.MC_FIELDKH;
    this.MC_FIELDFE = mcAA.MC_FIELDAA.MC_FIELDLH;
    this.MC_FIELDMH = mcAA.MC_FIELDAA.MC_FIELDLC;
    this.MC_FIELDNH = mcAA.MC_FIELDAA.MC_FIELDHE;
    this.MC_FIELDOH = mcAA.MC_FIELDAA.MC_FIELDsA;
    this.MC_FIELDPH = mcAA.MC_FIELDAA.MC_FIELDWA;
    this.MC_FIELDQH = mcAA.MC_FIELDAA.MC_FIELDtA;
    this.applyMcCA(this.mcCA, this.mcCA2);
    this.applyMcCA(movementInput, this.mcCA);
    this.MC_FIELDSH = mcAA.MC_FIELDAA.MC_FIELDRH;
    this.MC_FIELDTH = mcAA.MC_FIELDAA.MC_FIELDrA;
    this.MC_FIELDUH = mcAA.MC_FIELDAA.MC_FIELDyB;
    this.MC_FIELDVH = mcAA.MC_FIELDAA.MC_FIELDmB;
    this.MC_FIELDhD = mcAA.MC_FIELDAA.MC_FIELDkA;
    this.MC_FIELDXH = mcAA.MC_FIELDAA.MC_FIELDWH;
    this.MC_FIELDYH = mcAA.MC_FIELDAA.MC_FIELDzB;
    this.MC_FIELDaH = mcAA.MC_FIELDAA.MC_FIELDZH;
    this.MC_FIELDbH = mcAA.MC_FIELDAA.MC_FIELDOC;
    this.MC_FIELDdH = mcAA.MC_FIELDAA.MC_FIELDcH;
    this.MC_FIELDeH = mcAA.MC_FIELDAA.MC_METHOD0A();
    this.count = mcAA.MC_FIELDAA.MC_FIELDfH;
    this.MC_METHODRJ(mcAA.MC_FIELDAA.MC_METHOD$B());
    this.MC_METHODMJ(mcAA.MC_FIELDAA.MC_METHOD_A());
    this.MC_FIELDgH = mcAA.MC_FIELDAA.MC_METHODSJ();
    this.MC_FIELDsH = false;
  }

  private void applyMcCA(MC_CLASSCA movementInput, MC_CLASSCA movementInput2) {
    movementInput2.MC_FIELDCA = movementInput.MC_FIELDCA;
    movementInput2.MC_FIELDDA = movementInput.MC_FIELDDA;
    movementInput2.MC_FIELDGA = movementInput.MC_FIELDGA;
    movementInput2.MC_FIELDIA = movementInput.MC_FIELDIA;
    movementInput2.MC_FIELDKA = movementInput.MC_FIELDKA;
    movementInput2.MC_FIELDMA = movementInput.MC_FIELDMA;
    movementInput2.MC_FIELDOA = movementInput.MC_FIELDOA;
    movementInput2.MC_FIELDQA = movementInput.MC_FIELDQA;
  }

  @Override
  public void MC_METHODTJ() {
    super.MC_METHODTJ();
    if (this.isActive()) {
      this.MC_FIELDhH = this.mcCA.MC_FIELDCA;
      this.MC_FIELDiH = this.mcCA.MC_FIELDDA;
      this.MC_FIELDjH = this.mcCA.MC_FIELDOA;
      this.z = this.x;
      this.width = this.y;
      this.y = (float) (this.y + (this.MC_FIELDJH - this.y) * 0.5);
      this.x = (float) (this.x + (this.MC_FIELDIH - this.x) * 0.5);
    }
  }

  public boolean MC_METHODUJ() {
    return true;
  }

  @Override
  public void MC_METHODAH() {
    super.MC_METHODAH();
  }

  public float MC_METHODDH() {
    boolean sprinting = mcAA.MC_FIELDAA.MC_METHOD_A();
    mcAA.MC_FIELDAA.MC_METHODHA(this.MC_METHODLJ());
    float aIMoveSpeed = mcAA.MC_FIELDAA.MC_METHOD_C();
    mcAA.MC_FIELDAA.MC_METHODHA(sprinting);
    return aIMoveSpeed;
  }

  @Override
  public void tick() {
    this.MC_METHODVJ();
  }

  @Override
  public void MC_METHODVJ() {
    this.count++;
    this.pitch = this.yaw;
    if (this.MC_FIELDkH) {
      this.yaw += 0.0125F;
      if (this.yaw >= 1.0F) {
        this.yaw = 1.0F;
      }

      this.MC_FIELDkH = false;
    } else if (this.MC_METHOD3H(MC_CLASSYB.MC_FIELDjF)
        && this.MC_METHOD4H(MC_CLASSYB.MC_FIELDjF).MC_METHODwD() > 60) {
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

    if (this.MC_FIELDlH > 0) {
      this.MC_FIELDlH--;
    }

    boolean wasJumping = this.mcCA2.MC_FIELDOA;
    boolean wasSneaking = this.mcCA2.MC_FIELDQA;
    int intValue;
    int intValue2 = this.mcCA2.MC_FIELDDA >= 0.8F ? 1 : 0;
    this.MC_METHODTJ();
    if (this.MC_METHODIJ() && !this.MC_METHODJJ()) {
      this.mcCA.MC_FIELDCA *= 0.2F;
      this.mcCA.MC_FIELDDA *= 0.2F;
      this.index = 0;
    }

    byte byteValue = 0;
    if (this.length > 0) {
      this.length--;
      byteValue = 1;
      this.mcCA.MC_FIELDOA = true;
    }

    MC_CLASSXB boundingBox = this.MC_METHODWJ();
    this.MC_METHODXJ(
        this.MC_FIELDHD - this.MC_FIELDmH * 0.35,
        boundingBox.MC_FIELDlB + 0.5,
        this.MC_FIELDJD + this.MC_FIELDmH * 0.35);
    this.MC_METHODXJ(
        this.MC_FIELDHD - this.MC_FIELDmH * 0.35,
        boundingBox.MC_FIELDlB + 0.5,
        this.MC_FIELDJD - this.MC_FIELDmH * 0.35);
    this.MC_METHODXJ(
        this.MC_FIELDHD + this.MC_FIELDmH * 0.35,
        boundingBox.MC_FIELDlB + 0.5,
        this.MC_FIELDJD - this.MC_FIELDmH * 0.35);
    this.MC_METHODXJ(
        this.MC_FIELDHD + this.MC_FIELDmH * 0.35,
        boundingBox.MC_FIELDlB + 0.5,
        this.MC_FIELDJD + this.MC_FIELDmH * 0.35);
    int intValue3 =
        !(mcAA.MC_FIELDAA.MC_METHODKA().MC_METHODLA() > 6.0F) && !this.MC_FIELDbF.MC_FIELDCH
            ? 0
            : 1;
    if ((this.MC_FIELDTH || this.MC_METHODYJ())
        && !wasSneaking
        && intValue2 == 0
        && this.mcCA.MC_FIELDDA >= 0.8F
        && !this.MC_METHODLJ()
        && intValue3 != 0
        && !this.MC_METHODIJ()
        && !this.MC_METHOD3H(MC_CLASSYB.MC_FIELDpF)) {
      if (this.index <= 0 && !mcAA.MC_FIELDEA.MC_FIELDnH.MC_METHODhA()) {
        this.index = 7;
      } else {
        this.MC_METHODMJ(true);
      }
    }

    if (!this.MC_METHODLJ()
        && (!this.MC_METHODZJ() || this.MC_METHODYJ())
        && this.mcCA.MC_FIELDDA >= 0.8F
        && intValue3 != 0
        && !this.MC_METHODIJ()
        && !this.MC_METHOD3H(MC_CLASSYB.MC_FIELDpF)
        && mcAA.MC_FIELDEA.MC_FIELDnH.MC_METHODhA()) {
      this.MC_METHODMJ(true);
    }

    if (this.MC_METHODLJ()) {
      intValue2 =
          (intValue = !(this.mcCA.MC_FIELDDA < 0.8F) && intValue3 != 0 ? 0 : 1) != 0
                  || this.MC_FIELDYH
                  || this.MC_METHODZJ() && !this.MC_METHODYJ()
              ? 1
              : 0;
      if (this.MC_METHODaJ()) {
        if (!this.MC_FIELDTH && !this.mcCA.MC_FIELDQA && intValue != 0 || !this.MC_METHODZJ()) {
          this.MC_METHODMJ(false);
        }
      } else if (intValue2 != 0) {
        this.MC_METHODMJ(false);
      }
    }

    if (this.MC_FIELDbF.MC_FIELDCH) {
      if (mcAA.MC_FIELDnA.MC_METHODbJ()) {
        if (!this.MC_FIELDbF.MC_FIELDwB) {
          this.MC_FIELDbF.MC_FIELDwB = true;
          this.MC_METHODcJ();
        }
      } else if (!wasJumping && this.mcCA.MC_FIELDOA && byteValue == 0) {
        if (this.MC_FIELDoH == 0) {
          this.MC_FIELDoH = 7;
        } else if (!this.MC_METHODaJ()) {
          this.MC_FIELDbF.MC_FIELDwB = (!(this.MC_FIELDbF.MC_FIELDwB));
          this.MC_FIELDoH = 0;
        }
      }
    }

    this.enabled = this.MC_METHODdJ();
    if (this.MC_METHODZJ() && this.mcCA.MC_FIELDQA) {
      this.MC_METHODeJ();
    }

    if (this.MC_METHODfJ(MC_CLASSNE.MC_FIELDpH)) {
      intValue = this.MC_METHODEJ() ? 10 : 1;
      this.capacity = MC_CLASSgB.MC_METHODgJ(this.capacity + intValue, 0, 600);
    } else if (this.capacity > 0) {
      this.MC_METHODfJ(MC_CLASSNE.MC_FIELDpH);
      this.capacity = MC_CLASSgB.MC_METHODgJ(this.capacity - 10, 0, 600);
    }

    if (this.MC_FIELDbF.MC_FIELDwB && this.isActive()) {
      if (this.mcCA.MC_FIELDQA) {
        this.mcCA.MC_FIELDCA = (float) (this.mcCA.MC_FIELDCA / 0.3);
        this.mcCA.MC_FIELDDA = (float) (this.mcCA.MC_FIELDDA / 0.3);
        this.MC_FIELDPH = this.MC_FIELDPH - this.MC_FIELDbF.MC_METHODNJ() * 3.0F;
      }

      if (this.mcCA.MC_FIELDOA) {
        this.MC_FIELDPH = this.MC_FIELDPH + this.MC_FIELDbF.MC_METHODNJ() * 3.0F;
      }
    }

    this.updateMountJump(wasJumping);

    super.MC_METHODVJ();
    if (this.MC_FIELDTH && this.MC_FIELDbF.MC_FIELDwB && !mcAA.MC_FIELDnA.MC_METHODbJ()) {
      this.MC_FIELDbF.MC_FIELDwB = false;
    }

    if (this.index > 0) {
      this.index--;
    }
  }

  public void MC_METHODiJ(MC_CLASSHA entity) {}

  public boolean isActive() {
    return (mcAA.MC_METHODvC() == mcAA.MC_FIELDAA);
  }

  public boolean isValid() {
    MC_CLASSHA ridingEntity = this.MC_METHODKJ();
    return (this.MC_METHODJJ()
        && ridingEntity instanceof MC_CLASSOE
        && ((MC_CLASSOE) ridingEntity).MC_METHODjJ());
  }

  public float getHeight() {
    return this.height;
  }

  public boolean MC_METHODXJ(double doubleValue, double doubleValue2, double doubleValue3) {
    if (OnPushOutOfBlocksListener.isValid()) {
      return false;
    } else if (this.MC_FIELDdH) {
      return false;
    } else {
      MC_CLASSgA blockPos = new MC_CLASSgA(doubleValue, doubleValue2, doubleValue3);
      double difference = doubleValue - blockPos.MC_METHOD1A();
      double difference2 = doubleValue3 - blockPos.MC_METHOD3A();
      if (!this.matchesMcgA(blockPos)) {
        byte byteValue = -1;
        double doubleValue4 = 9999.0;
        if (this.matchesMcgA(blockPos.MC_METHODkJ()) && difference < 9999.0) {
          doubleValue4 = difference;
          byteValue = 0;
        }

        if (this.matchesMcgA(blockPos.MC_METHODlJ()) && 1.0 - difference < doubleValue4) {
          doubleValue4 = 1.0 - difference;
          byteValue = 1;
        }

        if (this.matchesMcgA(blockPos.MC_METHODmJ()) && difference2 < doubleValue4) {
          doubleValue4 = difference2;
          byteValue = 4;
        }

        if (this.matchesMcgA(blockPos.MC_METHODnJ()) && 1.0 - difference2 < doubleValue4) {
          byteValue = 5;
        }

        if (byteValue == 0) {
          this.MC_FIELDOH = -0.1F;
        }

        if (byteValue == 1) {
          this.MC_FIELDOH = 0.1F;
        }

        if (byteValue == 4) {
          this.MC_FIELDQH = -0.1F;
        }

        if (byteValue == 5) {
          this.MC_FIELDQH = 0.1F;
        }
      }

      return false;
    }
  }

  public boolean MC_METHODYJ() {
    return this.MC_FIELDqH;
  }

  private boolean matchesMcgA(MC_CLASSgA blockPos) {
    return (!this.MC_FIELDrH.MC_METHODcH(blockPos).MC_METHODoJ()
        && !this.MC_FIELDrH.MC_METHODcH(blockPos.MC_METHODpJ()).MC_METHODoJ());
  }

  @Override
  public Object getMcoB() {
    return this.mcCA;
  }

  @Override
  public void setIndex(int index2) {
    this.index = index2;
  }

  @Override
  public void applyObject(Object movementInput, float floatValue, float floatValue2) {
    this.applyMcCA((MC_CLASSCA) movementInput, floatValue, floatValue2);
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
      MC_CLASSOE ridingEntity = (MC_CLASSOE) this.MC_METHODKJ();
      if (this.size < 0) {
        this.size++;
        if (this.size == 0) {
          this.height = 0.0F;
        }
      }

      if (wasJumping && !this.mcCA.MC_FIELDOA) {
        this.size = -10;
        ridingEntity.MC_METHODhJ(MC_CLASSgB.MC_METHODGD(this.getHeight() * 100.0F));
        return;
      }

      if (wasJumping || !this.mcCA.MC_FIELDOA) {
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
