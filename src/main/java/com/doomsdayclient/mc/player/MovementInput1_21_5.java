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
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSBC;
import net.minecraft.obf.MC_CLASSCC;
import net.minecraft.obf.MC_CLASSEC;
import net.minecraft.obf.MC_CLASSGC;
import net.minecraft.obf.MC_CLASSHC;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSvB;
import net.minecraft.obf.MC_CLASSwA;

public class MovementInput1_21_5 extends MC_CLASSYA implements MovementInputAdapter {
  public static MC_CLASSLA mcLA = MC_CLASSLA.MC_METHODBA();
  public MC_CLASSAB mcAB;
  public MC_CLASSAB mcAB2;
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
    return this.mcAB;
  }

  public MC_CLASSPA getMcPA() {
    return mcLA.MC_FIELDIA;
  }

  public MovementInput1_21_5() {
    super(mcLA.MC_FIELDIA, MC_CLASSIA.MC_FIELDZB, 0.0F, mcLA.MC_FIELDLA.MC_METHODXD());
    this.mcAB = new MC_CLASSAB();
    this.mcAB2 = new MC_CLASSAB();
  }

  @Override
  public void MC_METHODYD(double doubleValue, double doubleValue2, double doubleValue3) {
    if (super.MC_METHODZD() == null) {
      MovementInput1_17.clientSessionStateAdapter.memberAccessorBase25.writeObject(
          this, new HashMap());
      ClientLog.setProtectedCharSeque(StringTable.STR_FIX_ACTIVEEFFECTS);
    }

    super.MC_METHODYD(doubleValue, doubleValue2, doubleValue3);
  }

  @Override
  public void tick() {
    this.MC_METHODaD();
  }

  @Override
  public void execute() {
    this.MC_METHODYD(
        mcLA.MC_FIELDLA.MC_METHODSC(),
        mcLA.MC_FIELDLA.MC_METHODbD(),
        mcLA.MC_FIELDLA.MC_METHODTC());
  }

  public void applyMcAB(MC_CLASSAB input, float floatValue, float floatValue2) {
    MinecraftGameBridge minecraftGameBridge = MovementInput1_17.minecraftGameBridge;
    MC_CLASScA player = mcLA.MC_FIELDLA;
    this.booleanRef = null;
    MC_CLASSBC abilities = this.MC_METHODcD();
    MC_CLASSBC abilities2 = player.MC_METHODcD();
    abilities.MC_FIELDaB = abilities2.MC_FIELDaB;
    abilities.MC_FIELDbB = abilities2.MC_FIELDbB;
    abilities.MC_FIELDcB = abilities2.MC_FIELDcB;
    abilities.MC_FIELDdB = abilities2.MC_FIELDdB;
    abilities.MC_FIELDeB = abilities2.MC_FIELDeB;
    abilities.MC_METHODeD(abilities2.MC_METHODdD());
    abilities.MC_METHODgD(abilities2.MC_METHODfD());
    MC_CLASSwA position = player.MC_METHODhD();
    this.MC_METHODYD(position.MC_FIELDgA, position.MC_FIELDhA, position.MC_FIELDiA);
    this.MC_FIELDfB = player.MC_FIELDfB;
    this.MC_FIELDgB = player.MC_FIELDgB;
    this.MC_FIELDhB = player.MC_FIELDhB;
    this.MC_FIELDiB = player.MC_FIELDiB;
    this.MC_FIELDjB = player.MC_FIELDjB;
    this.MC_FIELDkB = player.MC_FIELDkB;
    this.enabled = player.MC_METHODiD();
    this.MC_METHODjD(floatValue);
    this.MC_METHODkD(floatValue2);
    this.MC_FIELDlB = player.MC_FIELDlB;
    this.MC_FIELDmB = player.MC_FIELDmB;
    this.MC_METHODmD(player.MC_METHODlD());
    this.applyMcAB(this.mcAB, this.mcAB2);
    this.applyMcAB(input, this.mcAB);
    this.MC_METHODoD(player.MC_METHODnD());
    this.MC_FIELDnB = player.MC_FIELDnB;
    minecraftGameBridge.applyObject(this, minecraftGameBridge.getFloat(player));
    this.MC_METHODUC().MC_METHODpD(player.MC_METHODUC());
    this.MC_FIELDoB = player.MC_FIELDoB;
    this.MC_FIELDpB = player.MC_FIELDpB;
    minecraftGameBridge.updateObject(this, minecraftGameBridge.matchesObject13(player));
    this.MC_FIELDqB = player.MC_FIELDqB;
    this.MC_FIELDrB = player.MC_FIELDrB;
    this.MC_FIELDsB = player.MC_METHODqD();
    this.MC_METHODsD(player.MC_METHODrD());
    this.MC_METHODuD(player.MC_METHODtD());
    this.MC_FIELDtB = false;
    this.MC_FIELDuB.clear();
    if (player == mcLA.MC_FIELDLA) {
      this.height = mcLA.MC_FIELDLA.MC_METHODvD();
    }

    super.MC_METHODZD().clear();
    super.MC_METHODZD().putAll(player.MC_METHODZD());

    try {
      Object2DoubleMap object2DoubleMap =
          (Object2DoubleMap)
              MovementInput1_17.clientSessionStateAdapter.memberAccessorBase34.readObject(player);
      this.MC_FIELDuB.putAll(object2DoubleMap);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public boolean MC_METHODwD() {
    return mcLA.MC_FIELDLA.MC_METHODxD();
  }

  private void applyMcAB(MC_CLASSAB input, MC_CLASSAB input2) {
    ClientWorldEntitiesAccess.updateObject(input, input2);
  }

  public boolean MC_METHODyD() {
    return mcLA.MC_FIELDLA.MC_METHODzD();
  }

  public boolean MC_METHOD1D(int shift) {
    return ((mcLA.MC_FIELDLA.MC_METHOD2D().MC_METHODrC(MC_FIELDvB) & 1 << shift) != 0);
  }

  public Collection MC_METHOD3D() {
    return mcLA.MC_FIELDLA.MC_METHOD4D();
  }

  @Override
  public Map MC_METHODZD() {
    return mcLA.MC_FIELDLA.MC_METHOD5D();
  }

  public boolean MC_METHOD6D() {
    return mcLA.MC_FIELDLA.MC_METHODaA();
  }

  public boolean MC_METHOD7D() {
    return mcLA.MC_FIELDLA.MC_METHOD8D();
  }

  public MC_CLASSCC getMcCC() {
    MC_CLASSrA playerRideableJumping;
    if ((playerRideableJumping =
            (MC_CLASSrA) MovementInput1_17.minecraftGameBridge.getObject6(mcLA.MC_FIELDLA))
        instanceof MC_CLASSCC) {
      MC_CLASSCC mcCC = (MC_CLASSCC) playerRideableJumping;
      if (MovementInput1_17.minecraftGameBridge.matchesObject(mcCC, mcLA.MC_FIELDLA)) {
        return mcCC;
      }
    }

    return null;
  }

  @Override
  public boolean MC_METHODtD() {
    return this.booleanRef != null ? this.booleanRef : mcLA.MC_FIELDLA.MC_METHOD9D();
  }

  @Override
  public boolean MC_METHODiD() {
    return this.enabled;
  }

  @Override
  public void MC_METHODuD(boolean booleanRef2) {
    if (this.moduleManager != null
        && this.moduleManager.sprint != null
        && this.moduleManager.sprint.initialized) {
      booleanRef2 =
          MovementInput1_17.minecraftGameBridge.moduleManager.sprint.matchesObject(
              this, booleanRef2);
      this.booleanRef = booleanRef2;
    }

    super.MC_METHODuD(booleanRef2);
  }

  public boolean MC_METHOD0D() {
    return true;
  }

  public boolean MC_METHOD$D() {
    return true;
  }

  public boolean isActive() {
    return (!(!this.MC_METHODiD() && !this.MC_METHOD_D()));
  }

  @Override
  public void MC_METHODAE() {
    super.MC_METHODAE();
    if (this.isValid()) {
      this.MC_FIELDwB = ClientWorldEntitiesAccess.parseFloat(this.mcAB);
      this.MC_FIELDxB = ClientWorldEntitiesAccess.fromObject(this.mcAB);
      this.MC_FIELDyB = ClientWorldEntitiesAccess.matchesObject9(this.mcAB);
      this.z = this.x;
      this.width = this.y;
      this.y = this.y + (this.MC_METHODBE() - this.y) * 0.5F;
      this.x = this.x + (this.MC_METHODCE() - this.x) * 0.5F;
    }
  }

  public boolean isValid() {
    return (mcLA.MC_METHODTB() == mcLA.MC_FIELDLA);
  }

  public float MC_METHODDE() {
    boolean sprinting = mcLA.MC_FIELDLA.MC_METHOD9D();
    mcLA.MC_FIELDLA.MC_METHODEE(this.MC_METHODtD());
    float speed = mcLA.MC_FIELDLA.MC_METHODFE();
    mcLA.MC_FIELDLA.MC_METHODEE(sprinting);
    return speed;
  }

  public boolean MC_METHODGE() {
    return mcLA.MC_FIELDLA.MC_METHODHE();
  }

  private boolean isReady() {
    if (this.MC_METHODGE()) {
      return this.mcAB2.MC_METHODIE();
    } else {
      return (ClientWorldEntitiesAccess.fromObject(this.mcAB2) >= 0.8);
    }
  }

  private boolean isSupported() {
    if (this.MC_METHODGE()) {
      return this.mcAB.MC_METHODIE();
    } else {
      return (ClientWorldEntitiesAccess.fromObject(this.mcAB2) >= 0.8);
    }
  }

  private boolean canRun() {
    return (!(!this.MC_METHOD6D()
        && !(mcLA.MC_FIELDLA.MC_METHODJE().MC_METHODKE() > 6.0F)
        && !this.MC_METHODcD().MC_FIELDcB));
  }

  public void MC_METHODLE() {}

  private boolean matchesMcrA(MC_CLASSrA entity) {
    if (MovementInput1_17.minecraftGameBridge.isActive6()) {
      return true;
    } else {
      return (MovementInput1_17.minecraftGameBridge.matchesObject21(entity)
          && entity.MC_METHODYB());
    }
  }

  private boolean isActive2() {
    return (!this.MC_METHODtD()
        && this.isSupported()
        && this.canRun()
        && !this.MC_METHOD7D()
        && !RegistryAccessor.containsObject(mcLA.MC_FIELDLA, 15)
        && (!this.MC_METHOD6D() || this.matchesMcrA(this.MC_METHODME()))
        && !this.MC_METHODNE());
  }

  public MC_CLASSrA MC_METHODME() {
    return mcLA.MC_FIELDLA.MC_METHODOE();
  }

  public boolean matchesMcEC(MC_CLASSEC pose) {
    return mcLA.MC_FIELDIA.MC_METHODSE(
        this, this.MC_METHODPE(pose).MC_METHODQE(this.MC_METHODhD()).MC_METHODRE(1.0E-7));
  }

  @Override
  public void MC_METHODaD() {
    boolean wasJumping = ClientWorldEntitiesAccess.matchesObject9(this.mcAB2);
    boolean wasSneaking = ClientWorldEntitiesAccess.matchesObject4(this.mcAB2);
    int intValue;
    boolean hadForwardMovement = this.isReady();
    int count2;
    this.enabled =
        (!(this.MC_METHODcD().MC_FIELDbB
            || this.MC_METHODTE()
            || this.MC_METHOD6D()
            || !this.matchesMcEC(MC_CLASSEC.MC_FIELDzB)
            || !this.MC_METHODUE()
                && (this.MC_METHODVE() || this.matchesMcEC(MC_CLASSEC.MC_FIELD1B))));
    this.MC_METHODAE();
    if (this.MC_METHOD7D() && !this.MC_METHOD6D()) {
      MC_CLASSAB mcAB3 = this.mcAB;
      float product = ClientWorldEntitiesAccess.parseFloat(this.mcAB) * 0.2F;
      float product2 = ClientWorldEntitiesAccess.fromObject(this.mcAB) * 0.2F;
      ClientWorldEntitiesAccess.updateObject(mcAB3, product2, product);
      this.index = 0;
    }

    if (this.isActive() && ENABLED) {
      float floatValue =
          this.moduleManager.minecraftBridge.mouseCursorDeltaAccess.getFloat(mcLA.MC_FIELDLA);
      MC_CLASSAB mcAB4 = this.mcAB;
      float product3 = ClientWorldEntitiesAccess.parseFloat(this.mcAB) * floatValue;
      float product4 = ClientWorldEntitiesAccess.fromObject(this.mcAB) * floatValue;
      ClientWorldEntitiesAccess.updateObject(mcAB4, product4, product3);
    }

    byte byteValue = 0;
    if (this.size > 0) {
      this.size--;
      byteValue = 1;
      ClientWorldEntitiesAccess.applyObject9(this.mcAB, true);
    }

    if (!this.MC_FIELDrB) {
      this.applyDouble(
          this.MC_METHODWE() - this.MC_METHODXE() * 0.35,
          this.MC_METHODYE() + this.MC_METHODXE() * 0.35);
      this.applyDouble(
          this.MC_METHODWE() - this.MC_METHODXE() * 0.35,
          this.MC_METHODYE() - this.MC_METHODXE() * 0.35);
      this.applyDouble(
          this.MC_METHODWE() + this.MC_METHODXE() * 0.35,
          this.MC_METHODYE() - this.MC_METHODXE() * 0.35);
      this.applyDouble(
          this.MC_METHODWE() + this.MC_METHODXE() * 0.35,
          this.MC_METHODYE() + this.MC_METHODXE() * 0.35);
    }

    if (wasSneaking) {
      this.index = 0;
    }

    boolean active2 = this.isActive2();
    boolean flag = this.MC_METHOD6D() ? this.MC_METHODME().MC_METHODZE() : this.MC_METHODZE();
    intValue = !wasSneaking && !hadForwardMovement ? 1 : 0;
    if ((flag || this.MC_METHODGE()) && intValue != 0 && active2) {
      if (this.index <= 0 && !mcLA.MC_FIELD4A.MC_FIELD5A.MC_METHODGB()) {
        this.index = 7;
      } else {
        this.MC_METHODuD(true);
      }
    }

    if ((!this.MC_METHODqD() || this.MC_METHODGE())
        && active2
        && mcLA.MC_FIELD4A.MC_FIELD5A.MC_METHODGB()) {
      this.MC_METHODuD(true);
    }

    if (this.MC_METHODtD()) {
      count2 =
          (intValue = this.mcAB.MC_METHODIE() && this.canRun() ? 0 : 1) != 0
                  || this.MC_FIELDoB && !MovementInput1_17.minecraftGameBridge.matchesObject13(this)
                  || this.MC_METHODqD() && !this.MC_METHODGE()
              ? 1
              : 0;
      if (this.MC_METHODTE()) {
        if (!this.MC_METHODZE()
                && !ClientWorldEntitiesAccess.matchesObject4(this.mcAB)
                && intValue != 0
            || !this.MC_METHODqD()) {
          this.MC_METHODuD(false);
        }
      } else if (count2 != 0) {
        this.MC_METHODuD(false);
      }
    }

    if (this.MC_METHODcD().MC_FIELDcB) {
      if (mcLA.MC_FIELDKA.MC_METHODaE()) {
        if (!this.MC_METHODcD().MC_FIELDbB) {
          this.MC_METHODcD().MC_FIELDbB = true;
          this.MC_METHODbE();
        }
      } else if (!wasJumping
          && ClientWorldEntitiesAccess.matchesObject9(this.mcAB)
          && byteValue == 0) {
        if (this.MC_FIELD2B == 0) {
          this.MC_FIELD2B = 7;
        } else if (!this.MC_METHODTE()) {
          this.MC_METHODcD().MC_FIELDbB = (!(this.MC_METHODcD().MC_FIELDbB));
          this.MC_METHODbE();
          this.MC_FIELD2B = 0;
        }
      }
    }

    this.running = this.MC_METHODNE();
    if (this.MC_METHODqD()
        && ClientWorldEntitiesAccess.matchesObject4(this.mcAB)
        && this.MC_METHODcE()) {
      this.MC_METHODdE();
    }

    if (this.MC_METHODcD().MC_FIELDbB && this.isValid()) {
      count2 = 0;
      if (ClientWorldEntitiesAccess.matchesObject4(this.mcAB)) {
        count2 = -1;
      }

      if (ClientWorldEntitiesAccess.matchesObject9(this.mcAB)) {
        count2++;
      }

      if (count2 != 0) {
        this.MC_METHODmD(
            this.MC_METHODlD()
                .MC_METHODeE(0.0, count2 * this.MC_METHODcD().MC_METHODdD() * 3.0F, 0.0));
      }
    }

    this.updateMountJump(wasJumping);

    super.MC_METHODaD();
    if (this.MC_METHODZE() && this.MC_METHODcD().MC_FIELDbB && !mcLA.MC_FIELDKA.MC_METHODaE()) {
      this.MC_METHODcD().MC_FIELDbB = false;
      this.MC_METHODbE();
    }

    if (this.index > 0) {
      this.index--;
    }
  }

  public void MC_METHODbE() {}

  public static MC_CLASSIA createMcIA(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASSIA(
        MC_CLASSvB.MC_METHODhE(doubleValue),
        MC_CLASSvB.MC_METHODhE(doubleValue2),
        MC_CLASSvB.MC_METHODhE(doubleValue3));
  }

  private void applyDouble(double doubleValue, double doubleValue2) {
    if (!OnPushOutOfBlocksHook.isValid()) {
      MC_CLASSIA mcIA = createMcIA(doubleValue, this.MC_METHODiE(), doubleValue2);
      if (MovementInput1_17.minecraftGameBridge.supportsObject(this, mcIA)) {
        double difference = doubleValue - mcIA.MC_METHODjE();
        double difference2 = doubleValue2 - mcIA.MC_METHODkE();
        MC_CLASSJA direction = null;
        double maxValue = Double.MAX_VALUE;
        MC_CLASSJA[] directions =
            new MC_CLASSJA[] {
              MC_CLASSJA.MC_FIELD3B,
              MC_CLASSJA.MC_FIELD4B,
              MC_CLASSJA.MC_FIELD5B,
              MC_CLASSJA.MC_FIELD6B
            };

        for (int directionIndex = 0; directionIndex < 4; directionIndex++) {
          MC_CLASSJA direction2;
          double doubleValue3 =
              (direction2 = directions[directionIndex])
                  .MC_METHODlE().MC_METHODmE(difference, 0.0, difference2);
          double doubleValue4;
          if ((doubleValue4 =
                      direction2.MC_METHODnE() == MC_CLASSHC.MC_FIELD7B
                          ? 1.0 - doubleValue3
                          : doubleValue3)
                  < maxValue
              && !MovementInput1_17.minecraftGameBridge.supportsObject(
                  this, mcIA.MC_METHODoE(direction2))) {
            maxValue = doubleValue4;
            direction = direction2;
          }
        }

        if (direction != null) {
          MC_CLASSwA deltaMovement = this.MC_METHODlD();
          if (direction.MC_METHODlE() == MC_CLASSGC.MC_FIELD8B) {
            this.MC_METHODqE(
                0.1 * direction.MC_METHODpE(), deltaMovement.MC_FIELDhA, deltaMovement.MC_FIELDiA);
            return;
          }

          this.MC_METHODqE(
              deltaMovement.MC_FIELDgA, deltaMovement.MC_FIELDhA, 0.1 * direction.MC_METHODrE());
        }
      }
    }
  }

  public float getHeight() {
    return this.height;
  }

  @Override
  public void setIndex(int index2) {
    this.index = index2;
  }

  @Override
  public void applyObject(Object input, float floatValue, float floatValue2) {
    this.applyMcAB((MC_CLASSAB) input, floatValue, floatValue2);
  }

  @Override
  public Object getObject() {
    return this.MC_METHODlD();
  }

  @Override
  public Object readObject() {
    return this.MC_METHODhD();
  }

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {
    this.moduleManager = moduleManager2;
  }

  private void updateMountJump(boolean wasJumping) {
    MC_CLASSCC mcCC;
    if ((mcCC = this.getMcCC()) != null
        && MovementInput1_17.minecraftGameBridge.getInt11(mcCC) == 0) {
      if (this.count < 0) {
        this.count++;
        if (this.count == 0) {
          this.height = 0.0F;
        }
      }

      if (wasJumping && !ClientWorldEntitiesAccess.matchesObject9(this.mcAB)) {
        this.count = -10;
        mcCC.MC_METHODgE(MC_CLASSvB.MC_METHODfE(this.getHeight() * 100.0F));
        return;
      }

      if (wasJumping || !ClientWorldEntitiesAccess.matchesObject9(this.mcAB)) {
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
