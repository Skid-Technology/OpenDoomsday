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
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASS9A;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASSeA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSsA;
import net.minecraft.obf.MC_CLASSuA;
import net.minecraft.obf.MC_CLASSvA;

public class MovementInput1_21_9 extends MC_CLASSoA implements MovementInputAdapter {
  public static MC_CLASSMA mcMA = MC_CLASSMA.MC_METHODPA();
  public MC_CLASSpA mcpA;
  public MC_CLASSpA mcpA2;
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
    return this.mcpA;
  }

  public MC_CLASSqA getMcqA() {
    return mcMA.MC_FIELDYA;
  }

  public MovementInput1_21_9() {
    super(mcMA.MC_FIELDYA, MC_CLASSrA.MC_FIELDZA, 0.0F, mcMA.MC_FIELDaA.MC_METHODuB());
    this.mcpA = new MC_CLASSpA();
    this.mcpA2 = new MC_CLASSpA();
  }

  @Override
  public void MC_METHODvB(double doubleValue, double doubleValue2, double doubleValue3) {
    if (super.MC_METHODwB() == null) {
      MovementInput1_17.clientSessionStateAdapter.memberAccessorBase25.writeObject(
          this, new HashMap());
      ClientLog.setProtectedCharSeque(StringTable.STR_FIX_ACTIVEEFFECTS);
    }

    super.MC_METHODvB(doubleValue, doubleValue2, doubleValue3);
  }

  @Override
  public void tick() {
    this.MC_METHODxB();
  }

  @Override
  public void execute() {
    this.MC_METHODvB(
        mcMA.MC_FIELDaA.MC_METHODyB(),
        mcMA.MC_FIELDaA.MC_METHODzB(),
        mcMA.MC_FIELDaA.MC_METHOD1B());
  }

  public void applyMcpA(MC_CLASSpA clientInput, float floatValue, float floatValue2) {
    MinecraftGameBridge minecraftGameBridge = MovementInput1_17.minecraftGameBridge;
    MC_CLASSsA player = mcMA.MC_FIELDaA;
    this.booleanRef = null;
    MC_CLASSuA abilities = this.MC_METHOD2B();
    MC_CLASSuA abilities2 = player.MC_METHOD2B();
    abilities.MC_FIELDbA = abilities2.MC_FIELDbA;
    abilities.MC_FIELDcA = abilities2.MC_FIELDcA;
    abilities.MC_FIELDdA = abilities2.MC_FIELDdA;
    abilities.MC_FIELDeA = abilities2.MC_FIELDeA;
    abilities.MC_FIELDfA = abilities2.MC_FIELDfA;
    abilities.MC_METHOD4B(abilities2.MC_METHOD3B());
    abilities.MC_METHOD6B(abilities2.MC_METHOD5B());
    MC_CLASSvA position = player.MC_METHOD7B();
    this.MC_METHODvB(position.MC_FIELDgA, position.MC_FIELDhA, position.MC_FIELDiA);
    this.MC_FIELDjA = player.MC_FIELDjA;
    this.MC_FIELDkA = player.MC_FIELDkA;
    this.MC_FIELDlA = player.MC_FIELDlA;
    this.MC_FIELDmA = player.MC_FIELDmA;
    this.MC_FIELDnA = player.MC_FIELDnA;
    this.MC_FIELDoA = player.MC_FIELDoA;
    this.enabled = player.MC_METHOD8B();
    this.MC_METHOD9B(floatValue);
    this.MC_METHOD0B(floatValue2);
    this.MC_FIELDpA = player.MC_FIELDpA;
    this.MC_FIELDqA = player.MC_FIELDqA;
    this.MC_METHOD_B(player.MC_METHOD$B());
    this.applyMcpA(this.mcpA, this.mcpA2);
    this.applyMcpA(clientInput, this.mcpA);
    this.MC_METHODBC(player.MC_METHODAC());
    this.MC_FIELDrA = player.MC_FIELDrA;
    minecraftGameBridge.applyObject(this, minecraftGameBridge.getFloat(player));
    this.MC_METHODCC().MC_METHODDC(player.MC_METHODCC());
    this.MC_FIELDsA = player.MC_FIELDsA;
    this.MC_FIELDtA = player.MC_FIELDtA;
    minecraftGameBridge.updateObject(this, minecraftGameBridge.matchesObject13(player));
    this.MC_FIELDuA = player.MC_FIELDuA;
    this.MC_FIELDvA = player.MC_FIELDvA;
    this.MC_FIELDwA = player.MC_METHODEC();
    this.MC_METHODGC(player.MC_METHODFC());
    this.MC_METHODIC(player.MC_METHODHC());
    this.MC_FIELDxA = false;
    this.MC_FIELDyA.clear();
    if (player == mcMA.MC_FIELDaA) {
      this.height = mcMA.MC_FIELDaA.MC_METHODJC();
    }

    super.MC_METHODwB().clear();
    super.MC_METHODwB().putAll(player.MC_METHODwB());

    try {
      Object2DoubleMap object2DoubleMap =
          (Object2DoubleMap)
              MovementInput1_17.clientSessionStateAdapter.memberAccessorBase34.readObject(player);
      this.MC_FIELDyA.putAll(object2DoubleMap);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public boolean MC_METHODKC() {
    return mcMA.MC_FIELDaA.MC_METHODLC();
  }

  private void applyMcpA(MC_CLASSpA clientInput, MC_CLASSpA clientInput2) {
    ClientWorldEntitiesAccess.updateObject(clientInput, clientInput2);
  }

  public boolean MC_METHODMC() {
    return mcMA.MC_FIELDaA.MC_METHODNC();
  }

  public boolean MC_METHODOC(int shift) {
    return ((mcMA.MC_FIELDaA.MC_METHODPC().MC_METHODQC(MC_FIELDzA) & 1 << shift) != 0);
  }

  public Collection MC_METHODRC() {
    return mcMA.MC_FIELDaA.MC_METHODSC();
  }

  @Override
  public Map MC_METHODwB() {
    return mcMA.MC_FIELDaA.MC_METHODTC();
  }

  public boolean MC_METHODUC() {
    return mcMA.MC_FIELDaA.MC_METHODVC();
  }

  public boolean MC_METHODWC() {
    return mcMA.MC_FIELDaA.MC_METHODXC();
  }

  public MC_CLASS1A getMc1A() {
    MC_CLASSeA playerRideableJumping;
    if ((playerRideableJumping =
            (MC_CLASSeA) MovementInput1_17.minecraftGameBridge.getObject6(mcMA.MC_FIELDaA))
        instanceof MC_CLASS1A) {
      MC_CLASS1A mc1A = (MC_CLASS1A) playerRideableJumping;
      if (MovementInput1_17.minecraftGameBridge.matchesObject(mc1A, mcMA.MC_FIELDaA)) {
        return mc1A;
      }
    }

    return null;
  }

  @Override
  public boolean MC_METHODHC() {
    return this.booleanRef != null ? this.booleanRef : mcMA.MC_FIELDaA.MC_METHODYC();
  }

  @Override
  public boolean MC_METHOD8B() {
    return this.enabled;
  }

  @Override
  public void MC_METHODIC(boolean booleanRef2) {
    if (this.moduleManager != null
        && this.moduleManager.sprint != null
        && this.moduleManager.sprint.initialized) {
      booleanRef2 =
          MovementInput1_17.minecraftGameBridge.moduleManager.sprint.matchesObject(
              this, booleanRef2);
      this.booleanRef = booleanRef2;
    }

    super.MC_METHODIC(booleanRef2);
  }

  public boolean MC_METHODZC() {
    return true;
  }

  public boolean MC_METHODaC() {
    return true;
  }

  public boolean isActive() {
    return (!(!this.MC_METHOD8B() && !this.MC_METHODbC()));
  }

  @Override
  public void MC_METHODcC() {
    super.MC_METHODcC();
    if (this.isValid()) {
      this.MC_FIELD1A = ClientWorldEntitiesAccess.parseFloat(this.mcpA);
      this.MC_FIELD2A = ClientWorldEntitiesAccess.fromObject(this.mcpA);
      this.MC_FIELD3A = ClientWorldEntitiesAccess.matchesObject9(this.mcpA);
      this.z = this.x;
      this.width = this.y;
      this.y = this.y + (this.MC_METHODdC() - this.y) * 0.5F;
      this.x = this.x + (this.MC_METHODeC() - this.x) * 0.5F;
    }
  }

  public boolean isValid() {
    return (mcMA.MC_METHODfC() == mcMA.MC_FIELDaA);
  }

  public float MC_METHODgC() {
    boolean sprinting = mcMA.MC_FIELDaA.MC_METHODYC();
    mcMA.MC_FIELDaA.MC_METHODhC(this.MC_METHODHC());
    float speed = mcMA.MC_FIELDaA.MC_METHODiC();
    mcMA.MC_FIELDaA.MC_METHODhC(sprinting);
    return speed;
  }

  public boolean MC_METHODjC() {
    return mcMA.MC_FIELDaA.MC_METHODkC();
  }

  private boolean isReady() {
    if (this.MC_METHODjC()) {
      return this.mcpA2.MC_METHODlC();
    } else {
      return (ClientWorldEntitiesAccess.fromObject(this.mcpA2) >= 0.8);
    }
  }

  private boolean isSupported() {
    if (this.MC_METHODjC()) {
      return this.mcpA.MC_METHODlC();
    } else {
      return (ClientWorldEntitiesAccess.fromObject(this.mcpA2) >= 0.8);
    }
  }

  private boolean canRun() {
    return (!(!this.MC_METHODUC()
        && !(mcMA.MC_FIELDaA.MC_METHODmC().MC_METHODnC() > 6.0F)
        && !this.MC_METHOD2B().MC_FIELDdA));
  }

  public void MC_METHODoC() {}

  private boolean matchesMceA(MC_CLASSeA entity) {
    if (MovementInput1_17.minecraftGameBridge.isActive6()) {
      return true;
    } else {
      return (MovementInput1_17.minecraftGameBridge.matchesObject21(entity)
          && entity.MC_METHODpC());
    }
  }

  private boolean isActive2() {
    return (!this.MC_METHODHC()
        && this.isSupported()
        && this.canRun()
        && !this.MC_METHODWC()
        && !RegistryAccessor.containsObject(mcMA.MC_FIELDaA, 15)
        && (!this.MC_METHODUC() || this.matchesMceA(this.MC_METHODqC()))
        && !this.MC_METHODrC());
  }

  public MC_CLASSeA MC_METHODqC() {
    return mcMA.MC_FIELDaA.MC_METHODsC();
  }

  public boolean matchesMc3A(MC_CLASS3A pose) {
    return mcMA.MC_FIELDYA.MC_METHODwC(
        this, this.MC_METHODtC(pose).MC_METHODuC(this.MC_METHOD7B()).MC_METHODvC(1.0E-7));
  }

  @Override
  public void MC_METHODxB() {
    boolean wasJumping = ClientWorldEntitiesAccess.matchesObject9(this.mcpA2);
    boolean wasSneaking = ClientWorldEntitiesAccess.matchesObject4(this.mcpA2);
    int intValue;
    boolean hadForwardMovement = this.isReady();
    int count2;
    this.enabled =
        (!(this.MC_METHOD2B().MC_FIELDcA
            || this.MC_METHODxC()
            || this.MC_METHODUC()
            || !this.matchesMc3A(MC_CLASS3A.MC_FIELD4A)
            || !this.MC_METHODyC()
                && (this.MC_METHODzC() || this.matchesMc3A(MC_CLASS3A.MC_FIELD5A))));
    this.MC_METHODcC();
    if (this.MC_METHODWC() && !this.MC_METHODUC()) {
      MC_CLASSpA mcpA3 = this.mcpA;
      float product = ClientWorldEntitiesAccess.parseFloat(this.mcpA) * 0.2F;
      float product2 = ClientWorldEntitiesAccess.fromObject(this.mcpA) * 0.2F;
      ClientWorldEntitiesAccess.updateObject(mcpA3, product2, product);
      this.index = 0;
    }

    if (this.isActive() && ENABLED) {
      float floatValue =
          this.moduleManager.minecraftBridge.mouseCursorDeltaAccess.getFloat(mcMA.MC_FIELDaA);
      MC_CLASSpA mcpA4 = this.mcpA;
      float product3 = ClientWorldEntitiesAccess.parseFloat(this.mcpA) * floatValue;
      float product4 = ClientWorldEntitiesAccess.fromObject(this.mcpA) * floatValue;
      ClientWorldEntitiesAccess.updateObject(mcpA4, product4, product3);
    }

    byte byteValue = 0;
    if (this.size > 0) {
      this.size--;
      byteValue = 1;
      ClientWorldEntitiesAccess.applyObject9(this.mcpA, true);
    }

    if (!this.MC_FIELDvA) {
      this.applyDouble(
          this.MC_METHOD1C() - this.MC_METHOD2C() * 0.35,
          this.MC_METHOD3C() + this.MC_METHOD2C() * 0.35);
      this.applyDouble(
          this.MC_METHOD1C() - this.MC_METHOD2C() * 0.35,
          this.MC_METHOD3C() - this.MC_METHOD2C() * 0.35);
      this.applyDouble(
          this.MC_METHOD1C() + this.MC_METHOD2C() * 0.35,
          this.MC_METHOD3C() - this.MC_METHOD2C() * 0.35);
      this.applyDouble(
          this.MC_METHOD1C() + this.MC_METHOD2C() * 0.35,
          this.MC_METHOD3C() + this.MC_METHOD2C() * 0.35);
    }

    if (wasSneaking) {
      this.index = 0;
    }

    boolean active2 = this.isActive2();
    boolean flag = this.MC_METHODUC() ? this.MC_METHODqC().MC_METHOD4C() : this.MC_METHOD4C();
    intValue = !wasSneaking && !hadForwardMovement ? 1 : 0;
    if ((flag || this.MC_METHODjC()) && intValue != 0 && active2) {
      if (this.index <= 0 && !mcMA.MC_FIELD6A.MC_FIELD7A.MC_METHOD5C()) {
        this.index = 7;
      } else {
        this.MC_METHODIC(true);
      }
    }

    if ((!this.MC_METHODEC() || this.MC_METHODjC())
        && active2
        && mcMA.MC_FIELD6A.MC_FIELD7A.MC_METHOD5C()) {
      this.MC_METHODIC(true);
    }

    if (this.MC_METHODHC()) {
      count2 =
          (intValue = this.mcpA.MC_METHODlC() && this.canRun() ? 0 : 1) != 0
                  || this.MC_FIELDsA && !MovementInput1_17.minecraftGameBridge.matchesObject13(this)
                  || this.MC_METHODEC() && !this.MC_METHODjC()
              ? 1
              : 0;
      if (this.MC_METHODxC()) {
        if (!this.MC_METHOD4C()
                && !ClientWorldEntitiesAccess.matchesObject4(this.mcpA)
                && intValue != 0
            || !this.MC_METHODEC()) {
          this.MC_METHODIC(false);
        }
      } else if (count2 != 0) {
        this.MC_METHODIC(false);
      }
    }

    if (this.MC_METHOD2B().MC_FIELDdA) {
      if (mcMA.MC_FIELD8A.MC_METHOD6C()) {
        if (!this.MC_METHOD2B().MC_FIELDcA) {
          this.MC_METHOD2B().MC_FIELDcA = true;
          this.MC_METHOD7C();
        }
      } else if (!wasJumping
          && ClientWorldEntitiesAccess.matchesObject9(this.mcpA)
          && byteValue == 0) {
        if (this.MC_FIELD9A == 0) {
          this.MC_FIELD9A = 7;
        } else if (!this.MC_METHODxC()) {
          this.MC_METHOD2B().MC_FIELDcA = (!(this.MC_METHOD2B().MC_FIELDcA));
          this.MC_METHOD7C();
          this.MC_FIELD9A = 0;
        }
      }
    }

    this.running = this.MC_METHODrC();
    if (this.MC_METHODEC()
        && ClientWorldEntitiesAccess.matchesObject4(this.mcpA)
        && this.MC_METHOD8C()) {
      this.MC_METHOD9C();
    }

    if (this.MC_METHOD2B().MC_FIELDcA && this.isValid()) {
      count2 = 0;
      if (ClientWorldEntitiesAccess.matchesObject4(this.mcpA)) {
        count2 = -1;
      }

      if (ClientWorldEntitiesAccess.matchesObject9(this.mcpA)) {
        count2++;
      }

      if (count2 != 0) {
        this.MC_METHOD_B(
            this.MC_METHOD$B()
                .MC_METHOD0C(0.0, count2 * this.MC_METHOD2B().MC_METHOD3B() * 3.0F, 0.0));
      }
    }

    this.updateMountJump(wasJumping);

    super.MC_METHODxB();
    if (this.MC_METHOD4C() && this.MC_METHOD2B().MC_FIELDcA && !mcMA.MC_FIELD8A.MC_METHOD6C()) {
      this.MC_METHOD2B().MC_FIELDcA = false;
      this.MC_METHOD7C();
    }

    if (this.index > 0) {
      this.index--;
    }
  }

  public void MC_METHOD7C() {}

  public static MC_CLASSrA createMcrA(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASSrA(
        MC_CLASSTA.MC_METHODAD(doubleValue),
        MC_CLASSTA.MC_METHODAD(doubleValue2),
        MC_CLASSTA.MC_METHODAD(doubleValue3));
  }

  private void applyDouble(double doubleValue, double doubleValue2) {
    if (!OnPushOutOfBlocksHook.isValid()) {
      MC_CLASSrA mcrA = createMcrA(doubleValue, this.MC_METHODBD(), doubleValue2);
      if (MovementInput1_17.minecraftGameBridge.supportsObject(this, mcrA)) {
        double difference = doubleValue - mcrA.MC_METHODCD();
        double difference2 = doubleValue2 - mcrA.MC_METHODDD();
        MC_CLASS8A direction = null;
        double maxValue = Double.MAX_VALUE;
        MC_CLASS8A[] directions =
            new MC_CLASS8A[] {
              MC_CLASS8A.MC_FIELD0A,
              MC_CLASS8A.MC_FIELD$A,
              MC_CLASS8A.MC_FIELD_A,
              MC_CLASS8A.MC_FIELDAB
            };

        for (int directionIndex = 0; directionIndex < 4; directionIndex++) {
          MC_CLASS8A direction2;
          double doubleValue3 =
              (direction2 = directions[directionIndex])
                  .MC_METHODED()
                  .MC_METHODFD(difference, 0.0, difference2);
          double doubleValue4;
          if ((doubleValue4 =
                      direction2.MC_METHODGD() == MC_CLASS0A.MC_FIELDBB
                          ? 1.0 - doubleValue3
                          : doubleValue3)
                  < maxValue
              && !MovementInput1_17.minecraftGameBridge.supportsObject(
                  this, mcrA.MC_METHODHD(direction2))) {
            maxValue = doubleValue4;
            direction = direction2;
          }
        }

        if (direction != null) {
          MC_CLASSvA deltaMovement = this.MC_METHOD$B();
          if (direction.MC_METHODED() == MC_CLASS9A.MC_FIELDCB) {
            this.MC_METHODJD(
                0.1 * direction.MC_METHODID(), deltaMovement.MC_FIELDhA, deltaMovement.MC_FIELDiA);
            return;
          }

          this.MC_METHODJD(
              deltaMovement.MC_FIELDgA, deltaMovement.MC_FIELDhA, 0.1 * direction.MC_METHODKD());
        }
      }
    }
  }

  public float getHeight() {
    return this.height;
  }

  public A MC_METHODLD() {
    return mcMA.MC_FIELDaA.MC_METHODMD();
  }

  @Override
  public void setIndex(int index2) {
    this.index = index2;
  }

  @Override
  public void applyObject(Object clientInput, float floatValue, float floatValue2) {
    this.applyMcpA((MC_CLASSpA) clientInput, floatValue, floatValue2);
  }

  @Override
  public Object getObject() {
    return this.MC_METHOD$B();
  }

  @Override
  public Object readObject() {
    return this.MC_METHOD7B();
  }

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {
    this.moduleManager = moduleManager2;
  }

  private void updateMountJump(boolean wasJumping) {
    MC_CLASS1A mc1A;
    if ((mc1A = this.getMc1A()) != null
        && MovementInput1_17.minecraftGameBridge.getInt11(mc1A) == 0) {
      if (this.count < 0) {
        this.count++;
        if (this.count == 0) {
          this.height = 0.0F;
        }
      }

      if (wasJumping && !ClientWorldEntitiesAccess.matchesObject9(this.mcpA)) {
        this.count = -10;
        mc1A.MC_METHOD_C(MC_CLASSTA.MC_METHOD$C(this.getHeight() * 100.0F));
        return;
      }

      if (wasJumping || !ClientWorldEntitiesAccess.matchesObject9(this.mcpA)) {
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
