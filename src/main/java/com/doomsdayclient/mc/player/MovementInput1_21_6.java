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
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSKB;
import net.minecraft.obf.MC_CLASSLB;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSNB;
import net.minecraft.obf.MC_CLASSPB;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSUB;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSwA;

public class MovementInput1_21_6 extends MC_CLASSaA implements MovementInputAdapter {
  public static MC_CLASSIA mcIA = MC_CLASSIA.MC_METHODMA();
  public MC_CLASSCA mcCA;
  public MC_CLASSCA mcCA2;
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
    return this.mcCA;
  }

  public MC_CLASSMA getMcMA() {
    return mcIA.MC_FIELDDA;
  }

  public MovementInput1_21_6() {
    super(mcIA.MC_FIELDDA, MC_CLASSKB.MC_FIELDzA, 0.0F, mcIA.MC_FIELDEA.MC_METHODXC());
    this.mcCA = new MC_CLASSCA();
    this.mcCA2 = new MC_CLASSCA();
  }

  @Override
  public void MC_METHODYC(double doubleValue, double doubleValue2, double doubleValue3) {
    if (super.MC_METHODZC() == null) {
      MovementInput1_17.clientSessionStateAdapter.memberAccessorBase25.writeObject(
          this, new HashMap());
      ClientLog.setProtectedCharSeque(StringTable.STR_FIX_ACTIVEEFFECTS);
    }

    super.MC_METHODYC(doubleValue, doubleValue2, doubleValue3);
  }

  @Override
  public void tick() {
    this.MC_METHODaC();
  }

  @Override
  public void execute() {
    this.MC_METHODYC(
        mcIA.MC_FIELDEA.MC_METHODbC(),
        mcIA.MC_FIELDEA.MC_METHODcC(),
        mcIA.MC_FIELDEA.MC_METHODdC());
  }

  public void applyMcCA(MC_CLASSCA clientInput, float floatValue, float floatValue2) {
    MinecraftGameBridge minecraftGameBridge = MovementInput1_17.minecraftGameBridge;
    MC_CLASSNA player = mcIA.MC_FIELDEA;
    this.booleanRef = null;
    MC_CLASSLB abilities = this.MC_METHODeC();
    MC_CLASSLB abilities2 = player.MC_METHODeC();
    abilities.MC_FIELD1A = abilities2.MC_FIELD1A;
    abilities.MC_FIELD2A = abilities2.MC_FIELD2A;
    abilities.MC_FIELD3A = abilities2.MC_FIELD3A;
    abilities.MC_FIELD4A = abilities2.MC_FIELD4A;
    abilities.MC_FIELD5A = abilities2.MC_FIELD5A;
    abilities.MC_METHODgC(abilities2.MC_METHODfC());
    abilities.MC_METHODiC(abilities2.MC_METHODhC());
    MC_CLASSYA position = player.MC_METHODjC();
    this.MC_METHODYC(position.MC_FIELDJA, position.MC_FIELDKA, position.MC_FIELDLA);
    this.MC_FIELD6A = player.MC_FIELD6A;
    this.MC_FIELD7A = player.MC_FIELD7A;
    this.MC_FIELD8A = player.MC_FIELD8A;
    this.MC_FIELD9A = player.MC_FIELD9A;
    this.MC_FIELD0A = player.MC_FIELD0A;
    this.MC_FIELD$A = player.MC_FIELD$A;
    this.enabled = player.MC_METHODkC();
    this.MC_METHODlC(floatValue);
    this.MC_METHODmC(floatValue2);
    this.MC_FIELD_A = player.MC_FIELD_A;
    this.MC_FIELDAB = player.MC_FIELDAB;
    this.MC_METHODoC(player.MC_METHODnC());
    this.applyMcCA(this.mcCA, this.mcCA2);
    this.applyMcCA(clientInput, this.mcCA);
    this.MC_METHODqC(player.MC_METHODpC());
    this.MC_FIELDBB = player.MC_FIELDBB;
    minecraftGameBridge.applyObject(this, minecraftGameBridge.getFloat(player));
    this.MC_METHODrC().MC_METHODsC(player.MC_METHODrC());
    this.MC_FIELDCB = player.MC_FIELDCB;
    this.MC_FIELDDB = player.MC_FIELDDB;
    minecraftGameBridge.updateObject(this, minecraftGameBridge.matchesObject13(player));
    this.MC_FIELDEB = player.MC_FIELDEB;
    this.MC_FIELDFB = player.MC_FIELDFB;
    this.MC_FIELDGB = player.MC_METHODtC();
    this.MC_METHODvC(player.MC_METHODuC());
    this.MC_METHODxC(player.MC_METHODwC());
    this.MC_FIELDHB = false;
    this.MC_FIELDIB.clear();
    if (player == mcIA.MC_FIELDEA) {
      this.height = mcIA.MC_FIELDEA.MC_METHODyC();
    }

    super.MC_METHODZC().clear();
    super.MC_METHODZC().putAll(player.MC_METHODZC());

    try {
      Object2DoubleMap object2DoubleMap =
          (Object2DoubleMap)
              MovementInput1_17.clientSessionStateAdapter.memberAccessorBase34.readObject(player);
      this.MC_FIELDIB.putAll(object2DoubleMap);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public boolean MC_METHODzC() {
    return mcIA.MC_FIELDEA.MC_METHOD1C();
  }

  private void applyMcCA(MC_CLASSCA clientInput, MC_CLASSCA clientInput2) {
    ClientWorldEntitiesAccess.updateObject(clientInput, clientInput2);
  }

  public boolean MC_METHOD2C() {
    return mcIA.MC_FIELDEA.MC_METHOD3C();
  }

  public boolean MC_METHOD4C(int shift) {
    return ((mcIA.MC_FIELDEA.MC_METHOD5C().MC_METHODaB(MC_FIELDJB) & 1 << shift) != 0);
  }

  public Collection MC_METHOD6C() {
    return mcIA.MC_FIELDEA.MC_METHOD7C();
  }

  @Override
  public Map MC_METHODZC() {
    return mcIA.MC_FIELDEA.MC_METHOD8C();
  }

  public boolean MC_METHOD9C() {
    return mcIA.MC_FIELDEA.MC_METHOD0C();
  }

  public boolean MC_METHOD$C() {
    return mcIA.MC_FIELDEA.MC_METHOD_C();
  }

  public MC_CLASSNB getMcNB() {
    MC_CLASSKA playerRideableJumping;
    if ((playerRideableJumping =
            (MC_CLASSKA) MovementInput1_17.minecraftGameBridge.getObject6(mcIA.MC_FIELDEA))
        instanceof MC_CLASSNB) {
      MC_CLASSNB mcNB = (MC_CLASSNB) playerRideableJumping;
      if (MovementInput1_17.minecraftGameBridge.matchesObject(mcNB, mcIA.MC_FIELDEA)) {
        return mcNB;
      }
    }

    return null;
  }

  @Override
  public boolean MC_METHODwC() {
    return this.booleanRef != null ? this.booleanRef : mcIA.MC_FIELDEA.MC_METHODAD();
  }

  @Override
  public boolean MC_METHODkC() {
    return this.enabled;
  }

  @Override
  public void MC_METHODxC(boolean booleanRef2) {
    if (this.moduleManager != null
        && this.moduleManager.sprint != null
        && this.moduleManager.sprint.initialized) {
      booleanRef2 =
          MovementInput1_17.minecraftGameBridge.moduleManager.sprint.matchesObject(
              this, booleanRef2);
      this.booleanRef = booleanRef2;
    }

    super.MC_METHODxC(booleanRef2);
  }

  public boolean MC_METHODBD() {
    return true;
  }

  public boolean MC_METHODCD() {
    return true;
  }

  public boolean isActive() {
    return (!(!this.MC_METHODkC() && !this.MC_METHODDD()));
  }

  @Override
  public void MC_METHODED() {
    super.MC_METHODED();
    if (this.isValid()) {
      this.MC_FIELDKB = ClientWorldEntitiesAccess.parseFloat(this.mcCA);
      this.MC_FIELDLB = ClientWorldEntitiesAccess.fromObject(this.mcCA);
      this.MC_FIELDMB = ClientWorldEntitiesAccess.matchesObject9(this.mcCA);
      this.z = this.x;
      this.width = this.y;
      this.y = this.y + (this.MC_METHODFD() - this.y) * 0.5F;
      this.x = this.x + (this.MC_METHODGD() - this.x) * 0.5F;
    }
  }

  public boolean isValid() {
    return (mcIA.MC_METHODwA() == mcIA.MC_FIELDEA);
  }

  public float MC_METHODHD() {
    boolean sprinting = mcIA.MC_FIELDEA.MC_METHODAD();
    mcIA.MC_FIELDEA.MC_METHODID(this.MC_METHODwC());
    float speed = mcIA.MC_FIELDEA.MC_METHODJD();
    mcIA.MC_FIELDEA.MC_METHODID(sprinting);
    return speed;
  }

  public boolean MC_METHODKD() {
    return mcIA.MC_FIELDEA.MC_METHODLD();
  }

  private boolean isReady() {
    if (this.MC_METHODKD()) {
      return this.mcCA2.MC_METHODMD();
    } else {
      return (ClientWorldEntitiesAccess.fromObject(this.mcCA2) >= 0.8);
    }
  }

  private boolean isSupported() {
    if (this.MC_METHODKD()) {
      return this.mcCA.MC_METHODMD();
    } else {
      return (ClientWorldEntitiesAccess.fromObject(this.mcCA2) >= 0.8);
    }
  }

  private boolean canRun() {
    return (!(!this.MC_METHOD9C()
        && !(mcIA.MC_FIELDEA.MC_METHODND().MC_METHODOD() > 6.0F)
        && !this.MC_METHODeC().MC_FIELD3A));
  }

  public void MC_METHODPD() {}

  private boolean matchesMcKA(MC_CLASSKA entity) {
    if (MovementInput1_17.minecraftGameBridge.isActive6()) {
      return true;
    } else {
      return (MovementInput1_17.minecraftGameBridge.matchesObject21(entity)
          && entity.MC_METHODdA());
    }
  }

  private boolean isActive2() {
    return (!this.MC_METHODwC()
        && this.isSupported()
        && this.canRun()
        && !this.MC_METHOD$C()
        && !RegistryAccessor.containsObject(mcIA.MC_FIELDEA, 15)
        && (!this.MC_METHOD9C() || this.matchesMcKA(this.MC_METHODQD()))
        && !this.MC_METHODRD());
  }

  public MC_CLASSKA MC_METHODQD() {
    return mcIA.MC_FIELDEA.MC_METHODSD();
  }

  public boolean matchesMcPB(MC_CLASSPB pose) {
    return mcIA.MC_FIELDDA.MC_METHODWD(
        this, this.MC_METHODTD(pose).MC_METHODUD(this.MC_METHODjC()).MC_METHODVD(1.0E-7));
  }

  @Override
  public void MC_METHODaC() {
    boolean wasJumping = ClientWorldEntitiesAccess.matchesObject9(this.mcCA2);
    boolean wasSneaking = ClientWorldEntitiesAccess.matchesObject4(this.mcCA2);
    int intValue;
    boolean hadForwardMovement = this.isReady();
    int count2;
    this.enabled =
        (!(this.MC_METHODeC().MC_FIELD2A
            || this.MC_METHODXD()
            || this.MC_METHOD9C()
            || !this.matchesMcPB(MC_CLASSPB.MC_FIELDNB)
            || !this.MC_METHODYD()
                && (this.MC_METHODZD() || this.matchesMcPB(MC_CLASSPB.MC_FIELDOB))));
    this.MC_METHODED();
    if (this.MC_METHOD$C() && !this.MC_METHOD9C()) {
      MC_CLASSCA mcCA3 = this.mcCA;
      float product = ClientWorldEntitiesAccess.parseFloat(this.mcCA) * 0.2F;
      float product2 = ClientWorldEntitiesAccess.fromObject(this.mcCA) * 0.2F;
      ClientWorldEntitiesAccess.updateObject(mcCA3, product2, product);
      this.index = 0;
    }

    if (this.isActive() && ENABLED) {
      float floatValue =
          this.moduleManager.minecraftBridge.mouseCursorDeltaAccess.getFloat(mcIA.MC_FIELDEA);
      MC_CLASSCA mcCA4 = this.mcCA;
      float product3 = ClientWorldEntitiesAccess.parseFloat(this.mcCA) * floatValue;
      float product4 = ClientWorldEntitiesAccess.fromObject(this.mcCA) * floatValue;
      ClientWorldEntitiesAccess.updateObject(mcCA4, product4, product3);
    }

    byte byteValue = 0;
    if (this.size > 0) {
      this.size--;
      byteValue = 1;
      ClientWorldEntitiesAccess.applyObject9(this.mcCA, true);
    }

    if (!this.MC_FIELDFB) {
      this.applyDouble(
          this.MC_METHODaD() - this.MC_METHODbD() * 0.35,
          this.MC_METHODcD() + this.MC_METHODbD() * 0.35);
      this.applyDouble(
          this.MC_METHODaD() - this.MC_METHODbD() * 0.35,
          this.MC_METHODcD() - this.MC_METHODbD() * 0.35);
      this.applyDouble(
          this.MC_METHODaD() + this.MC_METHODbD() * 0.35,
          this.MC_METHODcD() - this.MC_METHODbD() * 0.35);
      this.applyDouble(
          this.MC_METHODaD() + this.MC_METHODbD() * 0.35,
          this.MC_METHODcD() + this.MC_METHODbD() * 0.35);
    }

    if (wasSneaking) {
      this.index = 0;
    }

    boolean active2 = this.isActive2();
    boolean flag = this.MC_METHOD9C() ? this.MC_METHODQD().MC_METHODdD() : this.MC_METHODdD();
    intValue = !wasSneaking && !hadForwardMovement ? 1 : 0;
    if ((flag || this.MC_METHODKD()) && intValue != 0 && active2) {
      if (this.index <= 0 && !mcIA.MC_FIELDUA.MC_FIELDPB.MC_METHODeD()) {
        this.index = 7;
      } else {
        this.MC_METHODxC(true);
      }
    }

    if ((!this.MC_METHODtC() || this.MC_METHODKD())
        && active2
        && mcIA.MC_FIELDUA.MC_FIELDPB.MC_METHODeD()) {
      this.MC_METHODxC(true);
    }

    if (this.MC_METHODwC()) {
      count2 =
          (intValue = this.mcCA.MC_METHODMD() && this.canRun() ? 0 : 1) != 0
                  || this.MC_FIELDCB && !MovementInput1_17.minecraftGameBridge.matchesObject13(this)
                  || this.MC_METHODtC() && !this.MC_METHODKD()
              ? 1
              : 0;
      if (this.MC_METHODXD()) {
        if (!this.MC_METHODdD()
                && !ClientWorldEntitiesAccess.matchesObject4(this.mcCA)
                && intValue != 0
            || !this.MC_METHODtC()) {
          this.MC_METHODxC(false);
        }
      } else if (count2 != 0) {
        this.MC_METHODxC(false);
      }
    }

    if (this.MC_METHODeC().MC_FIELD3A) {
      if (mcIA.MC_FIELDQB.MC_METHODfD()) {
        if (!this.MC_METHODeC().MC_FIELD2A) {
          this.MC_METHODeC().MC_FIELD2A = true;
          this.MC_METHODgD();
        }
      } else if (!wasJumping
          && ClientWorldEntitiesAccess.matchesObject9(this.mcCA)
          && byteValue == 0) {
        if (this.MC_FIELDRB == 0) {
          this.MC_FIELDRB = 7;
        } else if (!this.MC_METHODXD()) {
          this.MC_METHODeC().MC_FIELD2A = (!(this.MC_METHODeC().MC_FIELD2A));
          this.MC_METHODgD();
          this.MC_FIELDRB = 0;
        }
      }
    }

    this.running = this.MC_METHODRD();
    if (this.MC_METHODtC()
        && ClientWorldEntitiesAccess.matchesObject4(this.mcCA)
        && this.MC_METHODhD()) {
      this.MC_METHODiD();
    }

    if (this.MC_METHODeC().MC_FIELD2A && this.isValid()) {
      count2 = 0;
      if (ClientWorldEntitiesAccess.matchesObject4(this.mcCA)) {
        count2 = -1;
      }

      if (ClientWorldEntitiesAccess.matchesObject9(this.mcCA)) {
        count2++;
      }

      if (count2 != 0) {
        this.MC_METHODoC(
            this.MC_METHODnC()
                .MC_METHODjD(0.0, count2 * this.MC_METHODeC().MC_METHODfC() * 3.0F, 0.0));
      }
    }

    this.updateMountJump(wasJumping);

    super.MC_METHODaC();
    if (this.MC_METHODdD() && this.MC_METHODeC().MC_FIELD2A && !mcIA.MC_FIELDQB.MC_METHODfD()) {
      this.MC_METHODeC().MC_FIELD2A = false;
      this.MC_METHODgD();
    }

    if (this.index > 0) {
      this.index--;
    }
  }

  public void MC_METHODgD() {}

  public static MC_CLASSKB createMcKB(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASSKB(
        MC_CLASSwA.MC_METHODmD(doubleValue),
        MC_CLASSwA.MC_METHODmD(doubleValue2),
        MC_CLASSwA.MC_METHODmD(doubleValue3));
  }

  private void applyDouble(double doubleValue, double doubleValue2) {
    if (!OnPushOutOfBlocksHook.isValid()) {
      MC_CLASSKB mcKB = createMcKB(doubleValue, this.MC_METHODnD(), doubleValue2);
      if (MovementInput1_17.minecraftGameBridge.supportsObject(this, mcKB)) {
        double difference = doubleValue - mcKB.MC_METHODoD();
        double difference2 = doubleValue2 - mcKB.MC_METHODpD();
        MC_CLASSTB direction = null;
        double maxValue = Double.MAX_VALUE;
        MC_CLASSTB[] directions =
            new MC_CLASSTB[] {
              MC_CLASSTB.MC_FIELDSB,
              MC_CLASSTB.MC_FIELDTB,
              MC_CLASSTB.MC_FIELDUB,
              MC_CLASSTB.MC_FIELDVB
            };

        for (int directionIndex = 0; directionIndex < 4; directionIndex++) {
          MC_CLASSTB direction2;
          double doubleValue3 =
              (direction2 = directions[directionIndex])
                  .MC_METHODqD().MC_METHODrD(difference, 0.0, difference2);
          double doubleValue4;
          if ((doubleValue4 =
                      direction2.MC_METHODsD() == MC_CLASSVB.MC_FIELDWB
                          ? 1.0 - doubleValue3
                          : doubleValue3)
                  < maxValue
              && !MovementInput1_17.minecraftGameBridge.supportsObject(
                  this, mcKB.MC_METHODtD(direction2))) {
            maxValue = doubleValue4;
            direction = direction2;
          }
        }

        if (direction != null) {
          MC_CLASSYA deltaMovement = this.MC_METHODnC();
          if (direction.MC_METHODqD() == MC_CLASSUB.MC_FIELDXB) {
            this.MC_METHODvD(
                0.1 * direction.MC_METHODuD(), deltaMovement.MC_FIELDKA, deltaMovement.MC_FIELDLA);
            return;
          }

          this.MC_METHODvD(
              deltaMovement.MC_FIELDJA, deltaMovement.MC_FIELDKA, 0.1 * direction.MC_METHODwD());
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
    this.applyMcCA((MC_CLASSCA) clientInput, floatValue, floatValue2);
  }

  @Override
  public Object getObject() {
    return this.MC_METHODnC();
  }

  @Override
  public Object readObject() {
    return this.MC_METHODjC();
  }

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {
    this.moduleManager = moduleManager2;
  }

  private void updateMountJump(boolean wasJumping) {
    MC_CLASSNB mcNB;
    if ((mcNB = this.getMcNB()) != null
        && MovementInput1_17.minecraftGameBridge.getInt11(mcNB) == 0) {
      if (this.count < 0) {
        this.count++;
        if (this.count == 0) {
          this.height = 0.0F;
        }
      }

      if (wasJumping && !ClientWorldEntitiesAccess.matchesObject9(this.mcCA)) {
        this.count = -10;
        mcNB.MC_METHODlD(MC_CLASSwA.MC_METHODkD(this.getHeight() * 100.0F));
        return;
      }

      if (wasJumping || !ClientWorldEntitiesAccess.matchesObject9(this.mcCA)) {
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
