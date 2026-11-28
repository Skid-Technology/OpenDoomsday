package com.doomsdayclient.mc.player;

import com.doomsdayclient.event.OnPushOutOfBlocksHook;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.WorldStateAdapter;
import com.mojang.authlib.GameProfile;
import it.unimi.dsi.fastutil.objects.Object2DoubleMap;
import java.util.Collection;
import net.minecraft.obf.MC_CLASS9E;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSFF;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSGF;
import net.minecraft.obf.MC_CLASSHF;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSbB;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSxA;

public class MovementInput1_19 extends MC_CLASSGA implements MovementInputAdapter {
  public MC_CLASSJA mcJA = new MC_CLASSJA();
  public MC_CLASSJA mcJA2 = new MC_CLASSJA();
  public int index;
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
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
  public WorldStateAdapter worldStateAdapter;
  public final ModuleManager moduleManager;
  public Boolean booleanRef;

  @Override
  public Object getMcoB() {
    return this.mcJA;
  }

  public MovementInput1_19(
      MC_CLASSAA minecraft, GameProfile gameProfile, ModuleManager moduleManager2) {
    super(minecraft.MC_FIELDjA, MC_CLASSkA.MC_FIELDlH, 0.0F, gameProfile);
    this.moduleManager = moduleManager2;
  }

  public boolean MC_METHODAL(int shift) {
    return ((mcAA.MC_FIELDFA.MC_METHODBL().MC_METHODzF(MC_FIELDBI) & 1 << shift) != 0);
  }

  public boolean MC_METHODCL() {
    return mcAA.MC_FIELDFA.MC_METHODDL();
  }

  public boolean MC_METHODEL() {
    return mcAA.MC_FIELDFA.MC_METHODFL();
  }

  @Override
  public boolean MC_METHODtJ(MC_CLASSvA effect) {
    return mcAA.MC_FIELDFA.MC_METHODAC(effect);
  }

  public Collection MC_METHODxF() {
    return mcAA.MC_FIELDFA.MC_METHODGL();
  }

  @Override
  public MC_CLASSxA MC_METHODuJ(MC_CLASSvA effect) {
    return mcAA.MC_FIELDFA.MC_METHODCB(effect);
  }

  public boolean MC_METHODHL() {
    return mcAA.MC_FIELDFA.MC_METHODVA();
  }

  public boolean MC_METHODIL() {
    return mcAA.MC_FIELDFA.MC_METHODWA();
  }

  public MC_CLASSPA MC_METHODJL() {
    return mcAA.MC_FIELDFA.MC_METHODuK();
  }

  public boolean MC_METHODKL() {
    return this.booleanRef != null ? this.booleanRef : mcAA.MC_FIELDFA.MC_METHOD_A();
  }

  public boolean MC_METHODLL() {
    return this.enabled;
  }

  @Override
  public void MC_METHODML(boolean booleanRef2) {
    if (this.moduleManager != null
        && this.moduleManager.sprint != null
        && this.moduleManager.sprint.initialized) {
      booleanRef2 = this.moduleManager.sprint.matchesObject(this, booleanRef2);
      this.booleanRef = booleanRef2;
    }

    super.MC_METHODML(booleanRef2);
  }

  @Override
  public void execute() {
    MC_CLASSMA positionVec = mcAA.MC_FIELDFA.MC_METHODHC();
    this.MC_METHODRL(positionVec.MC_FIELDSA, positionVec.MC_FIELDTA, positionVec.MC_FIELDUA);
  }

  public void applyMcJA(MC_CLASSJA movementInput, float rotationYaw, float rotationPitch) {
    this.booleanRef = null;
    this.MC_FIELDUG.MC_FIELDCI = mcAA.MC_FIELDFA.MC_FIELDrB.MC_FIELDCI;
    this.MC_FIELDUG.MC_FIELDsB = mcAA.MC_FIELDFA.MC_FIELDrB.MC_FIELDsB;
    this.MC_FIELDUG.MC_FIELDDI = mcAA.MC_FIELDFA.MC_FIELDrB.MC_FIELDDI;
    this.MC_FIELDUG.MC_FIELDEI = mcAA.MC_FIELDFA.MC_FIELDrB.MC_FIELDEI;
    this.MC_FIELDUG.MC_FIELDFI = mcAA.MC_FIELDFA.MC_FIELDrB.MC_FIELDFI;
    this.MC_FIELDUG.MC_METHODOL(mcAA.MC_FIELDFA.MC_FIELDrB.MC_METHODNL());
    this.MC_FIELDUG.MC_METHODQL(mcAA.MC_FIELDFA.MC_FIELDrB.MC_METHODPL());
    MC_CLASSMA positionVec = mcAA.MC_FIELDFA.MC_METHODHC();
    this.MC_METHODRL(positionVec.MC_FIELDSA, positionVec.MC_FIELDTA, positionVec.MC_FIELDUA);
    this.MC_FIELDLD = mcAA.MC_FIELDFA.MC_FIELDkB;
    this.MC_FIELDMD = mcAA.MC_FIELDFA.MC_FIELDjB;
    this.MC_FIELDND = mcAA.MC_FIELDFA.MC_FIELDlB;
    this.MC_FIELDGI = mcAA.MC_FIELDFA.MC_FIELD0B;
    this.MC_FIELDHI = mcAA.MC_FIELDFA.MC_FIELD9B;
    this.MC_FIELDII = mcAA.MC_FIELDFA.MC_FIELD$B;
    this.enabled = mcAA.MC_FIELDFA.MC_METHODSL();
    this.MC_FIELDJI = rotationYaw;
    this.MC_FIELDKI = rotationPitch;
    this.MC_FIELDeE = mcAA.MC_FIELDFA.MC_FIELDLI;
    this.MC_FIELDMI = mcAA.MC_FIELDFA.MC_FIELDiE;
    this.MC_FIELDNI = mcAA.MC_FIELDFA.MC_FIELDhE;
    this.MC_METHODTL(mcAA.MC_FIELDFA.MC_METHODeA());
    this.applyMcJA(this.mcJA, this.mcJA2);
    this.applyMcJA(movementInput, this.mcJA);
    this.MC_FIELDOI = mcAA.MC_FIELDFA.MC_METHODEB();
    this.MC_FIELDPI = mcAA.MC_FIELDFA.MC_FIELDpB;
    this.MC_FIELDQI = mcAA.MC_FIELDFA.MC_FIELDhB;
    this.MC_FIELDZD.MC_METHODIB(mcAA.MC_FIELDFA.MC_FIELDkA);
    this.MC_FIELDRI = mcAA.MC_FIELDFA.MC_FIELD7B;
    this.MC_FIELDTI = mcAA.MC_FIELDFA.MC_FIELDSI;
    this.MC_FIELDUI = mcAA.MC_FIELDFA.MC_FIELDXC;
    this.MC_FIELDWI = mcAA.MC_FIELDFA.MC_FIELDVI;
    this.MC_FIELDXI = mcAA.MC_FIELDFA.MC_METHOD0A();
    this.count = mcAA.MC_FIELDFA.MC_FIELDYI;
    this.MC_METHODUL(mcAA.MC_FIELDFA.MC_METHOD0B());
    this.MC_METHODML(mcAA.MC_FIELDFA.MC_METHOD_A());
    this.MC_FIELDZI.clear();
    this.MC_FIELDjI = false;

    try {
      Object2DoubleMap object2DoubleMap =
          (Object2DoubleMap)
              this.worldStateAdapter.memberAccessorBase63.readObject(mcAA.MC_FIELDFA);
      this.MC_FIELDZI.putAll(object2DoubleMap);
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  private void applyMcJA(MC_CLASSJA movementInput, MC_CLASSJA movementInput2) {
    movementInput2.MC_FIELDHA = movementInput.MC_FIELDHA;
    movementInput2.MC_FIELDIA = movementInput.MC_FIELDIA;
    movementInput2.MC_FIELDJA = movementInput.MC_FIELDJA;
    movementInput2.MC_FIELDKA = movementInput.MC_FIELDKA;
    movementInput2.MC_FIELDLA = movementInput.MC_FIELDLA;
    movementInput2.MC_FIELDMA = movementInput.MC_FIELDMA;
    movementInput2.MC_FIELDOA = movementInput.MC_FIELDOA;
    movementInput2.MC_FIELDQA = movementInput.MC_FIELDQA;
  }

  @Override
  public void MC_METHODVL() {
    super.MC_METHODVL();
    if (this.isSupported()) {
      this.MC_FIELDaI = this.mcJA.MC_FIELDHA;
      this.MC_FIELDbI = this.mcJA.MC_FIELDIA;
      this.MC_FIELDcI = this.mcJA.MC_FIELDOA;
      this.z = this.x;
      this.width = this.y;
      this.y = (float) (this.y + (this.MC_FIELDKI - this.y) * 0.5);
      this.x = (float) (this.x + (this.MC_FIELDJI - this.x) * 0.5);
    }
  }

  public boolean MC_METHODWL() {
    return true;
  }

  public float MC_METHOD7I() {
    boolean sprinting = mcAA.MC_FIELDFA.MC_METHOD_A();
    mcAA.MC_FIELDFA.MC_METHODIA(this.MC_METHODKL());
    float aIMoveSpeed = mcAA.MC_FIELDFA.MC_METHODHD();
    mcAA.MC_FIELDFA.MC_METHODIA(sprinting);
    return aIMoveSpeed;
  }

  public void updateMcJA(MC_CLASSJA movementInput, float floatValue, float floatValue2) {
    this.MC_METHODXL();
  }

  private boolean isActive() {
    if (this.MC_METHODYL()) {
      return (this.mcJA.MC_FIELDIA > 1.0E-5F);
    } else {
      return (this.mcJA.MC_FIELDIA >= 0.8);
    }
  }

  private boolean isValid() {
    if (this.MC_METHODYL()) {
      return (this.mcJA2.MC_FIELDIA > 1.0E-5F);
    } else {
      return (this.mcJA2.MC_FIELDIA >= 0.8);
    }
  }

  public boolean isReady() {
    return (!(!this.MC_METHODLL() && !this.MC_METHODZL()));
  }

  @Override
  public void MC_METHODXL() {
    this.count++;
    boolean wasJumping = this.mcJA2.MC_FIELDOA;
    boolean wasSneaking = this.mcJA2.MC_FIELDQA;
    int intValue;
    boolean hadForwardMovement = this.isValid();
    int count2;
    this.enabled =
        (!(this.MC_FIELDUG.MC_FIELDsB
            || this.MC_METHODaL()
            || !this.MC_METHODbL(MC_CLASS9E.MC_FIELD5H)
            || !this.MC_METHODcL()
                && (this.MC_METHODdL() || this.MC_METHODbL(MC_CLASS9E.MC_FIELDdI))));
    this.MC_METHODVL();
    if (this.MC_METHODHL() && !this.MC_METHODIL()) {
      this.mcJA.MC_FIELDHA *= 0.2F;
      this.mcJA.MC_FIELDIA *= 0.2F;
      this.index = 0;
    }

    byte byteValue = 0;
    if (this.length > 0) {
      this.length--;
      byteValue = 1;
      this.mcJA.MC_FIELDOA = true;
    }

    if (!this.MC_FIELDWI) {
      MC_CLASSMA positionVec = this.MC_METHODyE();
      this.applyDouble(
          positionVec.MC_FIELDSA - this.MC_METHODeL() * 0.35,
          positionVec.MC_FIELDUA + this.MC_METHODeL() * 0.35);
      this.applyDouble(
          positionVec.MC_FIELDSA - this.MC_METHODeL() * 0.35,
          positionVec.MC_FIELDUA - this.MC_METHODeL() * 0.35);
      this.applyDouble(
          positionVec.MC_FIELDSA + this.MC_METHODeL() * 0.35,
          positionVec.MC_FIELDUA - this.MC_METHODeL() * 0.35);
      this.applyDouble(
          positionVec.MC_FIELDSA + this.MC_METHODeL() * 0.35,
          positionVec.MC_FIELDUA + this.MC_METHODeL() * 0.35);
    }

    if (wasSneaking) {
      this.index = 0;
    }

    int intValue2 =
        !(mcAA.MC_FIELDFA.MC_METHODFA().MC_METHODGA() > 6.0F) && !this.MC_FIELDUG.MC_FIELDDI
            ? 0
            : 1;
    if ((this.MC_FIELDOI || this.MC_METHODYL())
        && !wasSneaking
        && !hadForwardMovement
        && this.isActive()
        && !this.MC_METHODKL()
        && intValue2 != 0
        && !this.MC_METHODHL()
        && !this.MC_METHODtJ(MC_CLASSbB.MC_FIELDjG)) {
      if (this.index <= 0 && !mcAA.MC_FIELDAA.MC_FIELDeI.MC_METHODdA()) {
        this.index = 7;
      } else {
        this.MC_METHODML(true);
      }
    }

    if (!this.MC_METHODKL()
        && (!this.MC_METHODfL() || this.MC_METHODYL())
        && this.isActive()
        && intValue2 != 0
        && !this.MC_METHODHL()
        && !this.MC_METHODtJ(MC_CLASSbB.MC_FIELDjG)
        && mcAA.MC_FIELDAA.MC_FIELDeI.MC_METHODdA()) {
      this.MC_METHODML(true);
    }

    if (this.MC_METHODKL()) {
      count2 =
          (intValue = this.mcJA.MC_FIELDIA > 1.0E-5F && intValue2 != 0 ? 0 : 1) != 0
                  || this.MC_FIELDRI
                  || this.MC_METHODfL() && !this.MC_METHODYL()
              ? 1
              : 0;
      if (this.MC_METHODaL()) {
        if (!this.MC_FIELDOI && !this.mcJA.MC_FIELDQA && intValue != 0 || !this.MC_METHODfL()) {
          this.MC_METHODML(false);
        }
      } else if (count2 != 0) {
        this.MC_METHODML(false);
      }
    }

    if (this.MC_FIELDUG.MC_FIELDDI) {
      if (mcAA.MC_FIELDnA.MC_METHODgL()) {
        if (!this.MC_FIELDUG.MC_FIELDsB) {
          this.MC_FIELDUG.MC_FIELDsB = true;
        }
      } else if (!wasJumping && this.mcJA.MC_FIELDOA && byteValue == 0) {
        if (this.MC_FIELDfI == 0) {
          this.MC_FIELDfI = 7;
        } else if (!this.MC_METHODaL()) {
          this.MC_FIELDUG.MC_FIELDsB = (!(this.MC_FIELDUG.MC_FIELDsB));
          this.MC_FIELDfI = 0;
        }
      }
    }

    this.active = this.MC_METHODiL();
    if (this.MC_METHODfL() && this.mcJA.MC_FIELDQA && this.MC_METHODjL()) {
      this.MC_METHODkL();
    }

    if (this.MC_METHODlL(MC_CLASSFF.MC_FIELDgI)) {
      count2 = this.MC_METHODCL() ? 10 : 1;
      this.capacity = MC_CLASSkB.MC_METHODmL(this.capacity + count2, 0, 600);
    } else if (this.capacity > 0) {
      this.MC_METHODlL(MC_CLASSFF.MC_FIELDgI);
      this.capacity = MC_CLASSkB.MC_METHODmL(this.capacity - 10, 0, 600);
    }

    if (this.MC_FIELDUG.MC_FIELDsB && this.isSupported()) {
      count2 = 0;
      if (this.mcJA.MC_FIELDQA) {
        count2 = -1;
      }

      if (this.mcJA.MC_FIELDOA) {
        count2++;
      }

      if (count2 != 0) {
        this.MC_METHODTL(
            this.MC_METHODnL()
                .MC_METHODPE(0.0, count2 * this.MC_FIELDUG.MC_METHODNL() * 3.0F, 0.0));
      }
    }

    this.updateMountJump(wasJumping);

    super.MC_METHODXL();
    if (this.MC_FIELDOI && this.MC_FIELDUG.MC_FIELDsB && !mcAA.MC_FIELDnA.MC_METHODgL()) {
      this.MC_FIELDUG.MC_FIELDsB = false;
      this.MC_METHODhL();
    }

    if (this.index > 0) {
      this.index--;
    }
  }

  public void MC_METHODpL(MC_CLASSPA entity) {}

  public boolean isSupported() {
    return (mcAA.MC_METHOD9C() == mcAA.MC_FIELDFA);
  }

  public boolean canRun() {
    MC_CLASSPA ridingEntity = this.MC_METHODJL();
    return (this.MC_METHODIL()
        && ridingEntity instanceof MC_CLASSGF
        && ((MC_CLASSGF) ridingEntity).MC_METHODqL());
  }

  public float getHeight() {
    return this.height;
  }

  private void applyDouble(double doubleValue, double doubleValue2) {
    if (!OnPushOutOfBlocksHook.isValid()) {
      MC_CLASSkA blockPos = new MC_CLASSkA(doubleValue, this.MC_METHODrL(), doubleValue2);
      if (this.matchesMckA(blockPos)) {
        double difference = doubleValue - blockPos.MC_METHOD1A();
        double difference2 = doubleValue2 - blockPos.MC_METHOD3A();
        MC_CLASSDB direction = null;
        double maxValue = Double.MAX_VALUE;
        MC_CLASSDB[] directions =
            new MC_CLASSDB[] {
              MC_CLASSDB.MC_FIELDkC,
              MC_CLASSDB.MC_FIELDlC,
              MC_CLASSDB.MC_FIELDiC,
              MC_CLASSDB.MC_FIELDjC
            };

        for (int directionIndex = 0; directionIndex < 4; directionIndex++) {
          MC_CLASSDB direction2;
          double coordinate =
              (direction2 = directions[directionIndex])
                  .MC_METHODsL().MC_METHODtL(difference, 0.0, difference2);
          double doubleValue3;
          if ((doubleValue3 =
                      direction2.MC_METHODuL() == MC_CLASSHF.MC_FIELDhI
                          ? 1.0 - coordinate
                          : coordinate)
                  < maxValue
              && !this.matchesMckA(blockPos.MC_METHOD5B(direction2))) {
            maxValue = doubleValue3;
            direction = direction2;
          }
        }

        if (direction != null) {
          MC_CLASSMA motion = this.MC_METHODnL();
          if (direction.MC_METHODsL() == MC_CLASSdB.MC_FIELDnB) {
            this.MC_METHODwL(0.1 * direction.MC_METHODvL(), motion.MC_FIELDTA, motion.MC_FIELDUA);
            return;
          }

          this.MC_METHODwL(motion.MC_FIELDSA, motion.MC_FIELDTA, 0.1 * direction.MC_METHODxL());
        }
      }
    }
  }

  public boolean MC_METHODYL() {
    return this.MC_FIELDiI;
  }

  private boolean matchesMckA(MC_CLASSkA blockPos) {
    MC_CLASSaB boundingBox = this.MC_METHODyL();
    MC_CLASSlB mutable =
        new MC_CLASSlB(blockPos.MC_METHOD1A(), blockPos.MC_METHOD2A(), blockPos.MC_METHOD3A());

    for (int index2 = MC_CLASSkB.MC_METHODVC(boundingBox.MC_FIELDgB);
        index2 < MC_CLASSkB.MC_METHODYC(boundingBox.MC_FIELDfB);
        index2++) {
      mutable.MC_METHODzL(index2);
      if (!this.MC_METHOD1L(mutable)) {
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
    this.applyMcJA((MC_CLASSJA) movementInput, floatValue, floatValue2);
  }

  @Override
  public Object getObject() {
    return this.MC_METHODnL();
  }

  @Override
  public Object readObject() {
    return this.MC_METHODyE();
  }

  @Override
  public void tick() {}

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {}

  private void updateMountJump(boolean wasJumping) {
    if (this.canRun()) {
      MC_CLASSGF ridingEntity = (MC_CLASSGF) this.MC_METHODJL();
      if (this.size < 0) {
        this.size++;
        if (this.size == 0) {
          this.height = 0.0F;
        }
      }

      if (wasJumping && !this.mcJA.MC_FIELDOA) {
        this.size = -10;
        ridingEntity.MC_METHODoL(MC_CLASSkB.MC_METHODND(this.getHeight() * 100.0F));
        return;
      }

      if (wasJumping || !this.mcJA.MC_FIELDOA) {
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
