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
import net.minecraft.obf.MC_CLASSAC;
import net.minecraft.obf.MC_CLASSBC;
import net.minecraft.obf.MC_CLASSCC;
import net.minecraft.obf.MC_CLASSEC;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSIC;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSJB;
import net.minecraft.obf.MC_CLASSJC;
import net.minecraft.obf.MC_CLASSKC;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSnA;

public class MovementInput1_21_8 extends MC_CLASSPA implements MovementInputAdapter {
  public static MC_CLASSIA mcIA = MC_CLASSIA.MC_METHODDA();
  public MC_CLASSJB mcJB;
  public MC_CLASSJB mcJB2;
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
    return this.mcJB;
  }

  public MC_CLASSJA getMcJA() {
    return mcIA.MC_FIELDBA;
  }

  public MovementInput1_21_8() {
    super(mcIA.MC_FIELDBA, MC_CLASSAC.MC_FIELDrB, 0.0F, mcIA.MC_FIELDCA.MC_METHODJE());
    this.mcJB = new MC_CLASSJB();
    this.mcJB2 = new MC_CLASSJB();
  }

  @Override
  public void MC_METHODKE(double doubleValue, double doubleValue2, double doubleValue3) {
    if (super.MC_METHODLE() == null) {
      MovementInput1_17.clientSessionStateAdapter.memberAccessorBase25.writeObject(
          this, new HashMap());
      ClientLog.setProtectedCharSeque(StringTable.STR_FIX_ACTIVEEFFECTS);
    }

    super.MC_METHODKE(doubleValue, doubleValue2, doubleValue3);
  }

  @Override
  public void tick() {
    this.MC_METHODME();
  }

  @Override
  public void execute() {
    this.MC_METHODKE(
        mcIA.MC_FIELDCA.MC_METHODNE(),
        mcIA.MC_FIELDCA.MC_METHODOE(),
        mcIA.MC_FIELDCA.MC_METHODPE());
  }

  public void applyMcJB(MC_CLASSJB clientInput, float floatValue, float floatValue2) {
    MinecraftGameBridge minecraftGameBridge = MovementInput1_17.minecraftGameBridge;
    MC_CLASSQA player = mcIA.MC_FIELDCA;
    this.booleanRef = null;
    MC_CLASSBC abilities = this.MC_METHODQE();
    MC_CLASSBC abilities2 = player.MC_METHODQE();
    abilities.MC_FIELDsB = abilities2.MC_FIELDsB;
    abilities.MC_FIELDtB = abilities2.MC_FIELDtB;
    abilities.MC_FIELDuB = abilities2.MC_FIELDuB;
    abilities.MC_FIELDvB = abilities2.MC_FIELDvB;
    abilities.MC_FIELDwB = abilities2.MC_FIELDwB;
    abilities.MC_METHODSE(abilities2.MC_METHODRE());
    abilities.MC_METHODUE(abilities2.MC_METHODTE());
    MC_CLASSNA position = player.MC_METHODVE();
    this.MC_METHODKE(position.MC_FIELDEA, position.MC_FIELDFA, position.MC_FIELDGA);
    this.MC_FIELDxB = player.MC_FIELDxB;
    this.MC_FIELDyB = player.MC_FIELDyB;
    this.MC_FIELDzB = player.MC_FIELDzB;
    this.MC_FIELD1B = player.MC_FIELD1B;
    this.MC_FIELD2B = player.MC_FIELD2B;
    this.MC_FIELD3B = player.MC_FIELD3B;
    this.enabled = player.MC_METHODWE();
    this.MC_METHODXE(floatValue);
    this.MC_METHODYE(floatValue2);
    this.MC_FIELD4B = player.MC_FIELD4B;
    this.MC_FIELD5B = player.MC_FIELD5B;
    this.MC_METHODaE(player.MC_METHODZE());
    this.applyMcJB(this.mcJB, this.mcJB2);
    this.applyMcJB(clientInput, this.mcJB);
    this.MC_METHODcE(player.MC_METHODbE());
    this.MC_FIELD6B = player.MC_FIELD6B;
    minecraftGameBridge.applyObject(this, minecraftGameBridge.getFloat(player));
    this.MC_METHODCD().MC_METHODdE(player.MC_METHODCD());
    this.MC_FIELD7B = player.MC_FIELD7B;
    this.MC_FIELD8B = player.MC_FIELD8B;
    minecraftGameBridge.updateObject(this, minecraftGameBridge.matchesObject13(player));
    this.MC_FIELD9B = player.MC_FIELD9B;
    this.MC_FIELD0B = player.MC_FIELD0B;
    this.MC_FIELD$B = player.MC_METHODeE();
    this.MC_METHODgE(player.MC_METHODfE());
    this.MC_METHODiE(player.MC_METHODhE());
    this.MC_FIELD_B = false;
    this.MC_FIELDAC.clear();
    if (player == mcIA.MC_FIELDCA) {
      this.height = mcIA.MC_FIELDCA.MC_METHODjE();
    }

    super.MC_METHODLE().clear();
    super.MC_METHODLE().putAll(player.MC_METHODLE());

    try {
      Object2DoubleMap object2DoubleMap =
          (Object2DoubleMap)
              MovementInput1_17.clientSessionStateAdapter.memberAccessorBase34.readObject(player);
      this.MC_FIELDAC.putAll(object2DoubleMap);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public boolean MC_METHODkE() {
    return mcIA.MC_FIELDCA.MC_METHODlE();
  }

  private void applyMcJB(MC_CLASSJB clientInput, MC_CLASSJB clientInput2) {
    ClientWorldEntitiesAccess.updateObject(clientInput, clientInput2);
  }

  public boolean MC_METHODmE() {
    return mcIA.MC_FIELDCA.MC_METHODnE();
  }

  public boolean MC_METHODoE(int shift) {
    return ((mcIA.MC_FIELDCA.MC_METHODpE().MC_METHODKB(MC_FIELDBC) & 1 << shift) != 0);
  }

  public Collection MC_METHODqE() {
    return mcIA.MC_FIELDCA.MC_METHODrE();
  }

  @Override
  public Map MC_METHODLE() {
    return mcIA.MC_FIELDCA.MC_METHODsE();
  }

  public boolean MC_METHODtE() {
    return mcIA.MC_FIELDCA.MC_METHODuE();
  }

  public boolean MC_METHODvE() {
    return mcIA.MC_FIELDCA.MC_METHODwE();
  }

  public MC_CLASSCC getMcCC() {
    MC_CLASSLA playerRideableJumping;
    if ((playerRideableJumping =
            (MC_CLASSLA) MovementInput1_17.minecraftGameBridge.getObject6(mcIA.MC_FIELDCA))
        instanceof MC_CLASSCC) {
      MC_CLASSCC mcCC = (MC_CLASSCC) playerRideableJumping;
      if (MovementInput1_17.minecraftGameBridge.matchesObject(mcCC, mcIA.MC_FIELDCA)) {
        return mcCC;
      }
    }

    return null;
  }

  @Override
  public boolean MC_METHODhE() {
    return this.booleanRef != null ? this.booleanRef : mcIA.MC_FIELDCA.MC_METHODxE();
  }

  @Override
  public boolean MC_METHODWE() {
    return this.enabled;
  }

  @Override
  public void MC_METHODiE(boolean booleanRef2) {
    if (this.moduleManager != null
        && this.moduleManager.sprint != null
        && this.moduleManager.sprint.initialized) {
      booleanRef2 =
          MovementInput1_17.minecraftGameBridge.moduleManager.sprint.matchesObject(
              this, booleanRef2);
      this.booleanRef = booleanRef2;
    }

    super.MC_METHODiE(booleanRef2);
  }

  public boolean MC_METHODyE() {
    return true;
  }

  public boolean MC_METHODzE() {
    return true;
  }

  public boolean isActive() {
    return (!(!this.MC_METHODWE() && !this.MC_METHOD1E()));
  }

  @Override
  public void MC_METHOD2E() {
    super.MC_METHOD2E();
    if (this.isValid()) {
      this.MC_FIELDCC = ClientWorldEntitiesAccess.parseFloat(this.mcJB);
      this.MC_FIELDDC = ClientWorldEntitiesAccess.fromObject(this.mcJB);
      this.MC_FIELDEC = ClientWorldEntitiesAccess.matchesObject9(this.mcJB);
      this.z = this.x;
      this.width = this.y;
      this.y = this.y + (this.MC_METHOD3E() - this.y) * 0.5F;
      this.x = this.x + (this.MC_METHOD4E() - this.x) * 0.5F;
    }
  }

  public boolean isValid() {
    return (mcIA.MC_METHODgA() == mcIA.MC_FIELDCA);
  }

  public float MC_METHOD5E() {
    boolean sprinting = mcIA.MC_FIELDCA.MC_METHODxE();
    mcIA.MC_FIELDCA.MC_METHOD6E(this.MC_METHODhE());
    float speed = mcIA.MC_FIELDCA.MC_METHOD7E();
    mcIA.MC_FIELDCA.MC_METHOD6E(sprinting);
    return speed;
  }

  public boolean MC_METHOD8E() {
    return mcIA.MC_FIELDCA.MC_METHOD9E();
  }

  private boolean isReady() {
    if (this.MC_METHOD8E()) {
      return this.mcJB2.MC_METHOD0E();
    } else {
      return (ClientWorldEntitiesAccess.fromObject(this.mcJB2) >= 0.8);
    }
  }

  private boolean isSupported() {
    if (this.MC_METHOD8E()) {
      return this.mcJB.MC_METHOD0E();
    } else {
      return (ClientWorldEntitiesAccess.fromObject(this.mcJB2) >= 0.8);
    }
  }

  private boolean canRun() {
    return (!(!this.MC_METHODtE()
        && !(mcIA.MC_FIELDCA.MC_METHOD$E().MC_METHOD_E() > 6.0F)
        && !this.MC_METHODQE().MC_FIELDuB));
  }

  public void MC_METHODAF() {}

  private boolean matchesMcLA(MC_CLASSLA entity) {
    if (MovementInput1_17.minecraftGameBridge.isActive6()) {
      return true;
    } else {
      return (MovementInput1_17.minecraftGameBridge.matchesObject21(entity)
          && entity.MC_METHODNA());
    }
  }

  private boolean isActive2() {
    return (!this.MC_METHODhE()
        && this.isSupported()
        && this.canRun()
        && !this.MC_METHODvE()
        && !RegistryAccessor.containsObject(mcIA.MC_FIELDCA, 15)
        && (!this.MC_METHODtE() || this.matchesMcLA(this.MC_METHODBF()))
        && !this.MC_METHODCF());
  }

  public MC_CLASSLA MC_METHODBF() {
    return mcIA.MC_FIELDCA.MC_METHODDF();
  }

  public boolean matchesMcEC(MC_CLASSEC pose) {
    return mcIA.MC_FIELDBA.MC_METHODHF(
        this, this.MC_METHODEF(pose).MC_METHODFF(this.MC_METHODVE()).MC_METHODGF(1.0E-7));
  }

  @Override
  public void MC_METHODME() {
    boolean wasJumping = ClientWorldEntitiesAccess.matchesObject9(this.mcJB2);
    boolean wasSneaking = ClientWorldEntitiesAccess.matchesObject4(this.mcJB2);
    int intValue;
    boolean hadForwardMovement = this.isReady();
    int count2;
    this.enabled =
        (!(this.MC_METHODQE().MC_FIELDtB
            || this.MC_METHODIF()
            || this.MC_METHODtE()
            || !this.matchesMcEC(MC_CLASSEC.MC_FIELDFC)
            || !this.MC_METHODJF()
                && (this.MC_METHODKF() || this.matchesMcEC(MC_CLASSEC.MC_FIELDGC))));
    this.MC_METHOD2E();
    if (this.MC_METHODvE() && !this.MC_METHODtE()) {
      MC_CLASSJB mcJB3 = this.mcJB;
      float product = ClientWorldEntitiesAccess.parseFloat(this.mcJB) * 0.2F;
      float product2 = ClientWorldEntitiesAccess.fromObject(this.mcJB) * 0.2F;
      ClientWorldEntitiesAccess.updateObject(mcJB3, product2, product);
      this.index = 0;
    }

    if (this.isActive() && ENABLED) {
      float floatValue =
          this.moduleManager.minecraftBridge.mouseCursorDeltaAccess.getFloat(mcIA.MC_FIELDCA);
      MC_CLASSJB mcJB4 = this.mcJB;
      float product3 = ClientWorldEntitiesAccess.parseFloat(this.mcJB) * floatValue;
      float product4 = ClientWorldEntitiesAccess.fromObject(this.mcJB) * floatValue;
      ClientWorldEntitiesAccess.updateObject(mcJB4, product4, product3);
    }

    byte byteValue = 0;
    if (this.size > 0) {
      this.size--;
      byteValue = 1;
      ClientWorldEntitiesAccess.applyObject9(this.mcJB, true);
    }

    if (!this.MC_FIELD0B) {
      this.applyDouble(
          this.MC_METHODLF() - this.MC_METHODMF() * 0.35,
          this.MC_METHODNF() + this.MC_METHODMF() * 0.35);
      this.applyDouble(
          this.MC_METHODLF() - this.MC_METHODMF() * 0.35,
          this.MC_METHODNF() - this.MC_METHODMF() * 0.35);
      this.applyDouble(
          this.MC_METHODLF() + this.MC_METHODMF() * 0.35,
          this.MC_METHODNF() - this.MC_METHODMF() * 0.35);
      this.applyDouble(
          this.MC_METHODLF() + this.MC_METHODMF() * 0.35,
          this.MC_METHODNF() + this.MC_METHODMF() * 0.35);
    }

    if (wasSneaking) {
      this.index = 0;
    }

    boolean active2 = this.isActive2();
    boolean flag = this.MC_METHODtE() ? this.MC_METHODBF().MC_METHODOF() : this.MC_METHODOF();
    intValue = !wasSneaking && !hadForwardMovement ? 1 : 0;
    if ((flag || this.MC_METHOD8E()) && intValue != 0 && active2) {
      if (this.index <= 0 && !mcIA.MC_FIELDPA.MC_FIELDHC.MC_METHODPF()) {
        this.index = 7;
      } else {
        this.MC_METHODiE(true);
      }
    }

    if ((!this.MC_METHODeE() || this.MC_METHOD8E())
        && active2
        && mcIA.MC_FIELDPA.MC_FIELDHC.MC_METHODPF()) {
      this.MC_METHODiE(true);
    }

    if (this.MC_METHODhE()) {
      count2 =
          (intValue = this.mcJB.MC_METHOD0E() && this.canRun() ? 0 : 1) != 0
                  || this.MC_FIELD7B && !MovementInput1_17.minecraftGameBridge.matchesObject13(this)
                  || this.MC_METHODeE() && !this.MC_METHOD8E()
              ? 1
              : 0;
      if (this.MC_METHODIF()) {
        if (!this.MC_METHODOF()
                && !ClientWorldEntitiesAccess.matchesObject4(this.mcJB)
                && intValue != 0
            || !this.MC_METHODeE()) {
          this.MC_METHODiE(false);
        }
      } else if (count2 != 0) {
        this.MC_METHODiE(false);
      }
    }

    if (this.MC_METHODQE().MC_FIELDuB) {
      if (mcIA.MC_FIELDIC.MC_METHODQF()) {
        if (!this.MC_METHODQE().MC_FIELDtB) {
          this.MC_METHODQE().MC_FIELDtB = true;
          this.MC_METHODRF();
        }
      } else if (!wasJumping
          && ClientWorldEntitiesAccess.matchesObject9(this.mcJB)
          && byteValue == 0) {
        if (this.MC_FIELDJC == 0) {
          this.MC_FIELDJC = 7;
        } else if (!this.MC_METHODIF()) {
          this.MC_METHODQE().MC_FIELDtB = (!(this.MC_METHODQE().MC_FIELDtB));
          this.MC_METHODRF();
          this.MC_FIELDJC = 0;
        }
      }
    }

    this.running = this.MC_METHODCF();
    if (this.MC_METHODeE()
        && ClientWorldEntitiesAccess.matchesObject4(this.mcJB)
        && this.MC_METHODSF()) {
      this.MC_METHODTF();
    }

    if (this.MC_METHODQE().MC_FIELDtB && this.isValid()) {
      count2 = 0;
      if (ClientWorldEntitiesAccess.matchesObject4(this.mcJB)) {
        count2 = -1;
      }

      if (ClientWorldEntitiesAccess.matchesObject9(this.mcJB)) {
        count2++;
      }

      if (count2 != 0) {
        this.MC_METHODaE(
            this.MC_METHODZE()
                .MC_METHODUF(0.0, count2 * this.MC_METHODQE().MC_METHODRE() * 3.0F, 0.0));
      }
    }

    this.updateMountJump(wasJumping);

    super.MC_METHODME();
    if (this.MC_METHODOF() && this.MC_METHODQE().MC_FIELDtB && !mcIA.MC_FIELDIC.MC_METHODQF()) {
      this.MC_METHODQE().MC_FIELDtB = false;
      this.MC_METHODRF();
    }

    if (this.index > 0) {
      this.index--;
    }
  }

  public void MC_METHODRF() {}

  public static MC_CLASSAC createMcAC(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASSAC(
        MC_CLASSnA.MC_METHODXF(doubleValue),
        MC_CLASSnA.MC_METHODXF(doubleValue2),
        MC_CLASSnA.MC_METHODXF(doubleValue3));
  }

  private void applyDouble(double doubleValue, double doubleValue2) {
    if (!OnPushOutOfBlocksHook.isValid()) {
      MC_CLASSAC mcAC = createMcAC(doubleValue, this.MC_METHODYF(), doubleValue2);
      if (MovementInput1_17.minecraftGameBridge.supportsObject(this, mcAC)) {
        double difference = doubleValue - mcAC.MC_METHODZF();
        double difference2 = doubleValue2 - mcAC.MC_METHODaF();
        MC_CLASSIC direction = null;
        double maxValue = Double.MAX_VALUE;
        MC_CLASSIC[] directions =
            new MC_CLASSIC[] {
              MC_CLASSIC.MC_FIELDKC,
              MC_CLASSIC.MC_FIELDLC,
              MC_CLASSIC.MC_FIELDMC,
              MC_CLASSIC.MC_FIELDNC
            };

        for (int directionIndex = 0; directionIndex < 4; directionIndex++) {
          MC_CLASSIC direction2;
          double doubleValue3 =
              (direction2 = directions[directionIndex])
                  .MC_METHODbF().MC_METHODcF(difference, 0.0, difference2);
          double doubleValue4;
          if ((doubleValue4 =
                      direction2.MC_METHODdF() == MC_CLASSKC.MC_FIELDOC
                          ? 1.0 - doubleValue3
                          : doubleValue3)
                  < maxValue
              && !MovementInput1_17.minecraftGameBridge.supportsObject(
                  this, mcAC.MC_METHODeF(direction2))) {
            maxValue = doubleValue4;
            direction = direction2;
          }
        }

        if (direction != null) {
          MC_CLASSNA deltaMovement = this.MC_METHODZE();
          if (direction.MC_METHODbF() == MC_CLASSJC.MC_FIELDPC) {
            this.MC_METHODgF(
                0.1 * direction.MC_METHODfF(), deltaMovement.MC_FIELDFA, deltaMovement.MC_FIELDGA);
            return;
          }

          this.MC_METHODgF(
              deltaMovement.MC_FIELDEA, deltaMovement.MC_FIELDFA, 0.1 * direction.MC_METHODhF());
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
  public void applyObject(Object clientInput, float floatValue, float floatValue2) {
    this.applyMcJB((MC_CLASSJB) clientInput, floatValue, floatValue2);
  }

  @Override
  public Object getObject() {
    return this.MC_METHODZE();
  }

  @Override
  public Object readObject() {
    return this.MC_METHODVE();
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

      if (wasJumping && !ClientWorldEntitiesAccess.matchesObject9(this.mcJB)) {
        this.count = -10;
        mcCC.MC_METHODWF(MC_CLASSnA.MC_METHODVF(this.getHeight() * 100.0F));
        return;
      }

      if (wasJumping || !ClientWorldEntitiesAccess.matchesObject9(this.mcJB)) {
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
