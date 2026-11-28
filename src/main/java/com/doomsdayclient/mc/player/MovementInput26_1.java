package com.doomsdayclient.mc.player;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.event.OnPushOutOfBlocksHook;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.registry.RegistryAccessor;
import com.doomsdayclient.mc.world.ClientWorldEntitiesAccess;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.text.StringTable;
import it.unimi.dsi.fastutil.objects.Object2DoubleMap;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.obf.MC_CLASS3D;
import net.minecraft.obf.MC_CLASS6G;
import net.minecraft.obf.MC_CLASS7G;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSCE;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSgE;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSlE;
import net.minecraft.obf.MC_CLASSoB;

public class MovementInput26_1 extends MC_CLASSkA implements MovementInputAdapter {
  public static MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public MC_CLASSoB mcoB;
  public MC_CLASSoB mcoB2;
  private boolean enabled;
  public int index;
  public float x;
  public float y;
  public float z;
  public float width;
  private int count;
  private float height;
  public float yaw;
  public float pitch;
  private boolean active;
  private boolean visible;
  private boolean initialized = true;
  private int size;
  private boolean running;
  private int length;
  public ModuleManager moduleManager;
  private static final boolean ENABLED =
      MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_3);
  public Boolean booleanRef;

  @Override
  public Object getMcoB() {
    return this.mcoB;
  }

  public MC_CLASSCA getMcCA() {
    return mcAA.MC_FIELDiB;
  }

  public MovementInput26_1() {
    super(MC_CLASSAA.MC_METHODuA().MC_FIELDiB, MC_CLASSAA.MC_METHODuA().MC_FIELDWA.MC_METHODGN());
    this.mcoB = new MC_CLASSoB();
    this.mcoB2 = new MC_CLASSoB();
  }

  @Override
  public void MC_METHODHN(double doubleValue, double doubleValue2, double doubleValue3) {
    if (super.MC_METHODIN() == null) {
      MovementInput1_17.clientSessionStateAdapter.memberAccessorBase25.writeObject(
          this, new HashMap());
      ClientLog.setProtectedCharSeque(StringTable.STR_FIX_ACTIVEEFFECTS);
    }

    super.MC_METHODHN(doubleValue, doubleValue2, doubleValue3);
  }

  @Override
  public void tick() {
    this.MC_METHODJN();
  }

  @Override
  public void execute() {
    this.MC_METHODHN(
        mcAA.MC_FIELDWA.MC_METHODvD(),
        mcAA.MC_FIELDWA.MC_METHODwD(),
        mcAA.MC_FIELDWA.MC_METHODxD());
  }

  public void applyMcoB(MC_CLASSoB clientInput, float floatValue, float floatValue2) {
    MinecraftGameBridge minecraftGameBridge = MovementInput1_17.minecraftGameBridge;
    MC_CLASSBA player = mcAA.MC_FIELDWA;
    this.booleanRef = null;
    MC_CLASSgE abilities2 = this.MC_METHODKN();
    MC_CLASSgE abilities3 = player.MC_METHODKN();
    abilities2.MC_FIELDLG = abilities3.MC_FIELDLG;
    abilities2.MC_FIELDVD = abilities3.MC_FIELDVD;
    abilities2.MC_FIELDMG = abilities3.MC_FIELDMG;
    abilities2.MC_FIELDNG = abilities3.MC_FIELDNG;
    abilities2.MC_FIELDOG = abilities3.MC_FIELDOG;
    abilities2.MC_METHODMN(abilities3.MC_METHODLN());
    abilities2.MC_METHODON(abilities3.MC_METHODNN());
    MC_CLASSDA position2 = player.MC_METHODdD();
    this.MC_METHODHN(position2.MC_FIELDlA, position2.MC_FIELDmA, position2.MC_FIELDnA);
    this.MC_FIELDgE = player.MC_FIELDgE;
    this.MC_FIELDhE = player.MC_FIELDhE;
    this.MC_FIELDiE = player.MC_FIELDiE;
    this.MC_FIELDPG = player.MC_FIELDPG;
    this.MC_FIELDQG = player.MC_FIELDQG;
    this.MC_FIELDRG = player.MC_FIELDRG;
    this.enabled = player.MC_METHODPN();
    this.MC_METHODQN(floatValue);
    this.MC_METHODRN(floatValue2);
    this.MC_FIELDSG = player.MC_FIELDSG;
    this.MC_FIELDTG = player.MC_FIELDTG;
    this.MC_METHODTN(player.MC_METHODSN());
    this.applyMcoB(this.mcoB, this.mcoB2);
    this.applyMcoB(clientInput, this.mcoB);
    this.MC_METHODVN(player.MC_METHODUN());
    this.MC_FIELDUG = player.MC_FIELDUG;
    minecraftGameBridge.applyObject(this, minecraftGameBridge.getFloat(player));
    this.MC_METHODbD().MC_METHODcD(player.MC_METHODbD());
    this.MC_FIELDVG = player.MC_FIELDVG;
    this.MC_FIELDWG = player.MC_FIELDWG;
    minecraftGameBridge.updateObject(this, minecraftGameBridge.matchesObject13(player));
    this.MC_FIELDXG = player.MC_FIELDXG;
    this.MC_FIELDYG = player.MC_FIELDYG;
    this.MC_FIELDZG = player.MC_METHODWN();
    this.MC_METHODXN(player.MC_METHOD5J());
    this.MC_METHODZN(player.MC_METHODYN());
    this.MC_FIELDaG = false;
    Object2DoubleMap object2DoubleMap = null;
    if (MovementInput1_17.clientSessionStateAdapter.memberAccessorBase34 != null) {
      (object2DoubleMap =
              (Object2DoubleMap)
                  MovementInput1_17.clientSessionStateAdapter.memberAccessorBase34.readObject(this))
          .clear();
    }

    if (player == mcAA.MC_FIELDWA) {
      this.height = mcAA.MC_FIELDWA.MC_METHODaN();
    }

    super.MC_METHODIN().clear();
    super.MC_METHODIN().putAll(player.MC_METHODIN());

    try {
      if (MovementInput1_17.clientSessionStateAdapter.memberAccessorBase34 != null) {
        Object2DoubleMap object2DoubleMap2 =
            (Object2DoubleMap)
                MovementInput1_17.clientSessionStateAdapter.memberAccessorBase34.readObject(player);
        object2DoubleMap.putAll(object2DoubleMap2);
        return;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public void update() {}

  public boolean MC_METHODbN() {
    return mcAA.MC_FIELDWA.MC_METHODdF();
  }

  private void applyMcoB(MC_CLASSoB clientInput, MC_CLASSoB clientInput2) {
    ClientWorldEntitiesAccess.updateObject(clientInput, clientInput2);
  }

  public boolean MC_METHODcN() {
    return mcAA.MC_FIELDWA.MC_METHODeF();
  }

  public boolean MC_METHODdN(int shift) {
    return ((mcAA.MC_FIELDWA.MC_METHODeN().MC_METHODMH(MC_FIELDbG) & 1 << shift) != 0);
  }

  public Collection MC_METHODlK() {
    return mcAA.MC_FIELDWA.MC_METHODfN();
  }

  @Override
  public Map MC_METHODIN() {
    return mcAA.MC_FIELDWA.MC_METHODgN();
  }

  public boolean MC_METHODhN() {
    return mcAA.MC_FIELDWA.MC_METHODWA();
  }

  public boolean MC_METHODiN() {
    return mcAA.MC_FIELDWA.MC_METHODVA();
  }

  public MC_CLASS6G getMc6G() {
    MC_CLASSVA playerRideableJumping;
    if ((playerRideableJumping =
            (MC_CLASSVA) MovementInput1_17.minecraftGameBridge.getObject6(mcAA.MC_FIELDWA))
        instanceof MC_CLASS6G) {
      MC_CLASS6G mc6G = (MC_CLASS6G) playerRideableJumping;
      if (MovementInput1_17.minecraftGameBridge.matchesObject(mc6G, mcAA.MC_FIELDWA)) {
        return mc6G;
      }
    }

    return null;
  }

  @Override
  public boolean MC_METHODYN() {
    return this.booleanRef != null ? this.booleanRef : mcAA.MC_FIELDWA.MC_METHODRE();
  }

  @Override
  public boolean MC_METHODPN() {
    return this.enabled;
  }

  @Override
  public void MC_METHODZN(boolean booleanRef2) {
    if (this.moduleManager != null
        && this.moduleManager.sprint != null
        && this.moduleManager.sprint.initialized) {
      booleanRef2 =
          MovementInput1_17.minecraftGameBridge.moduleManager.sprint.matchesObject(
              this, booleanRef2);
      this.booleanRef = booleanRef2;
    }

    super.MC_METHODZN(booleanRef2);
  }

  public boolean MC_METHODjN() {
    return true;
  }

  public boolean MC_METHODkN() {
    return true;
  }

  public boolean isActive() {
    return (!(!this.MC_METHODPN() && !this.MC_METHODlN()));
  }

  @Override
  public void MC_METHODmN() {
    super.MC_METHODmN();
    if (this.isValid()) {
      this.MC_FIELDcG = ClientWorldEntitiesAccess.parseFloat(this.mcoB);
      this.MC_FIELDdG = ClientWorldEntitiesAccess.fromObject(this.mcoB);
      this.MC_FIELDeG = ClientWorldEntitiesAccess.matchesObject9(this.mcoB);
      this.z = this.x;
      this.width = this.y;
      this.y = this.y + (this.MC_METHODfD() - this.y) * 0.5F;
      this.x = this.x + (this.MC_METHODeD() - this.x) * 0.5F;
    }
  }

  public boolean isValid() {
    return (mcAA.MC_METHOD7B() == mcAA.MC_FIELDWA);
  }

  public float MC_METHODnN() {
    boolean sprinting = mcAA.MC_FIELDWA.MC_METHODRE();
    mcAA.MC_FIELDWA.MC_METHODPA(this.MC_METHODYN());
    float speed2 = mcAA.MC_FIELDWA.MC_METHOD1G();
    mcAA.MC_FIELDWA.MC_METHODPA(sprinting);
    return speed2;
  }

  public boolean MC_METHODoN() {
    return mcAA.MC_FIELDWA.MC_METHODpN();
  }

  private boolean isReady() {
    if (this.MC_METHODoN()) {
      return this.mcoB2.MC_METHODqN();
    } else {
      return (ClientWorldEntitiesAccess.fromObject(this.mcoB2) >= 0.8);
    }
  }

  private boolean isSupported() {
    if (this.MC_METHODoN()) {
      return this.mcoB.MC_METHODqN();
    } else {
      return (ClientWorldEntitiesAccess.fromObject(this.mcoB2) >= 0.8);
    }
  }

  private boolean canRun() {
    return (!(!this.MC_METHODhN()
        && !(mcAA.MC_FIELDWA.MC_METHODxF().MC_METHODyF() > 6.0F)
        && !this.MC_METHODKN().MC_FIELDMG));
  }

  public void MC_METHODrN() {}

  private boolean matchesMcVA(MC_CLASSVA entity) {
    if (MovementInput1_17.minecraftGameBridge.isActive6()) {
      return true;
    } else {
      return (MovementInput1_17.minecraftGameBridge.matchesObject21(entity)
          && entity.MC_METHODOD());
    }
  }

  private boolean isActive2() {
    return (!this.MC_METHODYN()
        && this.isSupported()
        && this.canRun()
        && !this.MC_METHODiN()
        && !RegistryAccessor.containsObject(mcAA.MC_FIELDWA, 15)
        && (!this.MC_METHODhN() || this.matchesMcVA(this.MC_METHODsN()))
        && !this.MC_METHODtN());
  }

  public MC_CLASSVA MC_METHODsN() {
    return mcAA.MC_FIELDWA.MC_METHOD3B();
  }

  public boolean matchesMc3D(MC_CLASS3D pose) {
    return mcAA.MC_FIELDiB.MC_METHODwN(
        this, this.MC_METHODuN(pose).MC_METHODGE(this.MC_METHODdD()).MC_METHODvN(1.0E-7));
  }

  @Override
  public void MC_METHODJN() {
    boolean wasJumping = ClientWorldEntitiesAccess.matchesObject9(this.mcoB2);
    boolean wasSneaking = ClientWorldEntitiesAccess.matchesObject4(this.mcoB2);
    int intValue;
    boolean hadForwardMovement = this.isReady();
    int count2;
    this.enabled =
        (!(this.MC_METHODKN().MC_FIELDVD
            || this.MC_METHODxN()
            || this.MC_METHODhN()
            || !this.matchesMc3D(MC_CLASS3D.MC_FIELDfG)
            || !this.MC_METHODyN()
                && (this.MC_METHODzN() || this.matchesMc3D(MC_CLASS3D.MC_FIELDgG))));
    this.MC_METHODmN();
    if (this.MC_METHODiN() && !this.MC_METHODhN()) {
      MC_CLASSoB mcoB3 = this.mcoB;
      float product = ClientWorldEntitiesAccess.parseFloat(this.mcoB) * 0.2F;
      float product2 = ClientWorldEntitiesAccess.fromObject(this.mcoB) * 0.2F;
      ClientWorldEntitiesAccess.updateObject(mcoB3, product2, product);
      this.index = 0;
    }

    if (this.isActive() && ENABLED) {
      float floatValue =
          this.moduleManager.minecraftBridge.mouseCursorDeltaAccess.getFloat(mcAA.MC_FIELDWA);
      MC_CLASSoB mcoB4 = this.mcoB;
      float product3 = ClientWorldEntitiesAccess.parseFloat(this.mcoB) * floatValue;
      float product4 = ClientWorldEntitiesAccess.fromObject(this.mcoB) * floatValue;
      ClientWorldEntitiesAccess.updateObject(mcoB4, product4, product3);
    }

    byte byteValue = 0;
    if (this.size > 0) {
      this.size--;
      byteValue = 1;
      ClientWorldEntitiesAccess.applyObject9(this.mcoB, true);
    }

    if (!this.MC_FIELDYG) {
      this.applyDouble(
          this.MC_METHOD6J() - this.MC_METHOD1N() * 0.35,
          this.MC_METHOD8J() + this.MC_METHOD1N() * 0.35);
      this.applyDouble(
          this.MC_METHOD6J() - this.MC_METHOD1N() * 0.35,
          this.MC_METHOD8J() - this.MC_METHOD1N() * 0.35);
      this.applyDouble(
          this.MC_METHOD6J() + this.MC_METHOD1N() * 0.35,
          this.MC_METHOD8J() - this.MC_METHOD1N() * 0.35);
      this.applyDouble(
          this.MC_METHOD6J() + this.MC_METHOD1N() * 0.35,
          this.MC_METHOD8J() + this.MC_METHOD1N() * 0.35);
    }

    if (wasSneaking) {
      this.index = 0;
    }

    boolean active2 = this.isActive2();
    boolean flag = this.MC_METHODhN() ? this.MC_METHODsN().MC_METHODcF() : this.MC_METHODcF();
    intValue = !wasSneaking && !hadForwardMovement ? 1 : 0;
    if ((flag || this.MC_METHODoN()) && intValue != 0 && active2) {
      if (this.index <= 0 && !mcAA.MC_FIELDxB.MC_FIELDhG.MC_METHODeC()) {
        this.index = 7;
      } else {
        this.MC_METHODZN(true);
      }
    }

    if ((!this.MC_METHODWN() || this.MC_METHODoN())
        && active2
        && mcAA.MC_FIELDxB.MC_FIELDhG.MC_METHODeC()) {
      this.MC_METHODZN(true);
    }

    if (this.MC_METHODYN()) {
      count2 =
          (intValue = this.mcoB.MC_METHODqN() && this.canRun() ? 0 : 1) != 0
                  || this.MC_FIELDVG && !MovementInput1_17.minecraftGameBridge.matchesObject13(this)
                  || this.MC_METHODWN() && !this.MC_METHODoN()
              ? 1
              : 0;
      if (this.MC_METHODxN()) {
        if (!this.MC_METHODcF()
                && !ClientWorldEntitiesAccess.matchesObject4(this.mcoB)
                && intValue != 0
            || !this.MC_METHODWN()) {
          this.MC_METHODZN(false);
        }
      } else if (count2 != 0) {
        this.MC_METHODZN(false);
      }
    }

    if (this.MC_METHODKN().MC_FIELDMG) {
      if (mcAA.MC_FIELDvB.MC_METHOD2N()) {
        if (!this.MC_METHODKN().MC_FIELDVD) {
          this.MC_METHODKN().MC_FIELDVD = true;
          this.MC_METHOD3N();
        }
      } else if (!wasJumping
          && ClientWorldEntitiesAccess.matchesObject9(this.mcoB)
          && byteValue == 0) {
        if (this.MC_FIELDiG == 0) {
          this.MC_FIELDiG = 7;
        } else if (!this.MC_METHODxN()) {
          this.MC_METHODKN().MC_FIELDVD = (!(this.MC_METHODKN().MC_FIELDVD));
          this.MC_METHOD3N();
          this.MC_FIELDiG = 0;
        }
      }
    }

    this.running = this.MC_METHODtN();
    if (this.MC_METHODWN()
        && ClientWorldEntitiesAccess.matchesObject4(this.mcoB)
        && this.MC_METHOD4N()) {
      this.MC_METHOD5N();
    }

    if (this.MC_METHODKN().MC_FIELDVD && this.isValid()) {
      count2 = 0;
      if (ClientWorldEntitiesAccess.matchesObject4(this.mcoB)) {
        count2 = -1;
      }

      if (ClientWorldEntitiesAccess.matchesObject9(this.mcoB)) {
        count2++;
      }

      if (count2 != 0) {
        this.MC_METHODTN(
            this.MC_METHODSN()
                .MC_METHODwB(0.0, count2 * this.MC_METHODKN().MC_METHODLN() * 3.0F, 0.0));
      }
    }

    this.updateMountJump(wasJumping);

    super.MC_METHODJN();
    if (this.MC_METHODcF() && this.MC_METHODKN().MC_FIELDVD && !mcAA.MC_FIELDvB.MC_METHOD2N()) {
      this.MC_METHODKN().MC_FIELDVD = false;
      this.MC_METHOD3N();
    }

    if (this.index > 0) {
      this.index--;
    }
  }

  public void MC_METHOD3N() {}

  public static MC_CLASSMA createMcMA(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASSMA(
        MC_CLASSBD.MC_METHODXC(doubleValue),
        MC_CLASSBD.MC_METHODXC(doubleValue2),
        MC_CLASSBD.MC_METHODXC(doubleValue3));
  }

  private void applyDouble(double doubleValue, double doubleValue2) {
    if (!OnPushOutOfBlocksHook.isValid()) {
      MC_CLASSMA mcMA = createMcMA(doubleValue, this.MC_METHOD7J(), doubleValue2);
      if (MovementInput1_17.minecraftGameBridge.supportsObject(this, mcMA)) {
        double difference = doubleValue - mcMA.MC_METHODlC();
        double difference2 = doubleValue2 - mcMA.MC_METHODnC();
        MC_CLASSaA direction = null;
        double maxValue = Double.MAX_VALUE;
        MC_CLASSaA[] directions =
            new MC_CLASSaA[] {
              MC_CLASSaA.MC_FIELDBC,
              MC_CLASSaA.MC_FIELDAC,
              MC_CLASSaA.MC_FIELDDC,
              MC_CLASSaA.MC_FIELDCC
            };

        for (int directionIndex = 0; directionIndex < 4; directionIndex++) {
          MC_CLASSaA direction2;
          double doubleValue3 =
              (direction2 = directions[directionIndex])
                  .MC_METHOD7N()
                  .MC_METHOD8N(difference, 0.0, difference2);
          double doubleValue4;
          if ((doubleValue4 =
                      direction2.MC_METHOD9N() == MC_CLASS7G.MC_FIELDjG
                          ? 1.0 - doubleValue3
                          : doubleValue3)
                  < maxValue
              && !MovementInput1_17.minecraftGameBridge.supportsObject(
                  this, mcMA.MC_METHODdB(direction2))) {
            maxValue = doubleValue4;
            direction = direction2;
          }
        }

        if (direction != null) {
          MC_CLASSDA deltaMovement2 = this.MC_METHODSN();
          if (direction.MC_METHOD7N() == MC_CLASSlE.MC_FIELDXD) {
            this.MC_METHOD0N(
                0.1 * direction.MC_METHODUI(),
                deltaMovement2.MC_FIELDmA,
                deltaMovement2.MC_FIELDnA);
            return;
          }

          this.MC_METHOD0N(
              deltaMovement2.MC_FIELDlA, deltaMovement2.MC_FIELDmA, 0.1 * direction.MC_METHODWI());
        }
      }
    }
  }

  public float getHeight() {
    return this.height;
  }

  public MC_CLASSCE MC_METHOD$N() {
    return mcAA.MC_FIELDWA.MC_METHOD_N();
  }

  @Override
  public void setIndex(int index2) {
    this.index = index2;
  }

  @Override
  public void applyObject(Object clientInput, float floatValue, float floatValue2) {
    this.applyMcoB((MC_CLASSoB) clientInput, floatValue, floatValue2);
  }

  @Override
  public Object getObject() {
    return this.MC_METHODSN();
  }

  @Override
  public Object readObject() {
    return this.MC_METHODdD();
  }

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {
    this.moduleManager = moduleManager2;
  }

  private void updateMountJump(boolean wasJumping) {
    MC_CLASS6G mc6G;
    if ((mc6G = this.getMc6G()) != null
        && MovementInput1_17.minecraftGameBridge.getInt11(mc6G) == 0) {
      if (this.count < 0) {
        this.count++;
        if (this.count == 0) {
          this.height = 0.0F;
        }
      }

      if (wasJumping && !ClientWorldEntitiesAccess.matchesObject9(this.mcoB)) {
        this.count = -10;
        mc6G.MC_METHOD6N(MC_CLASSBD.MC_METHODFI(this.getHeight() * 100.0F));
        return;
      }

      if (wasJumping || !ClientWorldEntitiesAccess.matchesObject9(this.mcoB)) {
        if (wasJumping) {
          this.count++;
          if (this.count < 10) {
            this.height = this.count * 0.1F;
          } else {
            this.height = 0.8F + 2.0F / (this.count - 9) * 0.1F;
          }
        }
        return;
      }

      this.count = 0;
    }

    this.height = 0.0F;
  }
}
