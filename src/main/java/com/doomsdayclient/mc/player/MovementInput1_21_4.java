package com.doomsdayclient.mc.player;

import com.doomsdayclient.event.OnPushOutOfBlocksHook;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.text.StringTable;
import com.mojang.authlib.GameProfile;
import it.unimi.dsi.fastutil.objects.Object2DoubleMap;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSQA;
import net.minecraft.obf.MC_CLASSSA;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSWB;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSaB;
import net.minecraft.obf.MC_CLASSeB;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSnB;
import net.minecraft.obf.MC_CLASSpA;

public class MovementInput1_21_4 extends MC_CLASSGA implements MovementInputAdapter {
  public static MC_CLASSQA mcQA = MC_CLASSQA.MC_METHODDA();
  public MC_CLASSMA mcMA;
  public MC_CLASSMA mcMA2;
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
  public static MinecraftGameBridge minecraftGameBridge;
  public static ClientSessionStateAdapter clientSessionStateAdapter;
  public final ModuleManager moduleManager;
  public Boolean booleanRef;

  @Override
  public Object getMcoB() {
    return this.mcMA;
  }

  public MovementInput1_21_4(
      MC_CLASSQA mcQA2, GameProfile gameProfile, ModuleManager moduleManager2) {
    super(mcQA2.MC_FIELDSB, MC_CLASSaA.MC_FIELDUB, 0.0F, gameProfile, null);
    mcQA = mcQA2;
    this.mcMA = new MC_CLASSMA();
    this.mcMA2 = new MC_CLASSMA();
    this.moduleManager = moduleManager2;
  }

  @Override
  public void tick() {
    this.MC_METHODuC();
  }

  public MC_CLASSnB MC_METHODLE(MC_CLASSVB mobEffect) {
    return mcQA.MC_FIELDVB.MC_METHODME(mobEffect);
  }

  @Override
  public void MC_METHOD3C(double doubleValue, double doubleValue2, double doubleValue3) {
    if (super.MC_METHODQD() == null) {
      clientSessionStateAdapter.memberAccessorBase25.writeObject(this, new HashMap());
      ClientLog.setProtectedCharSeque(StringTable.STR_FIX_ACTIVEEFFECTS);
    }

    super.MC_METHOD3C(doubleValue, doubleValue2, doubleValue3);
  }

  @Override
  public void execute() {
    this.MC_METHOD3C(
        mcQA.MC_FIELDVB.MC_METHODAG(),
        mcQA.MC_FIELDVB.MC_METHODBG(),
        mcQA.MC_FIELDVB.MC_METHODCG());
  }

  public void applyMcMA(MC_CLASSMA input, float floatValue, float floatValue2) {
    this.booleanRef = null;
    MC_CLASSaB abilities = this.MC_METHODvC();
    MC_CLASSaB abilities2 = mcQA.MC_FIELDVB.MC_METHODwC();
    abilities.MC_FIELDWB = abilities2.MC_FIELDWB;
    abilities.MC_FIELDXB = abilities2.MC_FIELDXB;
    abilities.MC_FIELDYB = abilities2.MC_FIELDYB;
    abilities.MC_FIELDZB = abilities2.MC_FIELDZB;
    abilities.MC_FIELDaB = abilities2.MC_FIELDaB;
    abilities.MC_METHODyC(abilities2.MC_METHODxC());
    abilities.MC_METHOD1C(abilities2.MC_METHODzC());
    MC_CLASSZA position = mcQA.MC_FIELDVB.MC_METHOD2C();
    this.MC_METHOD3C(position.MC_FIELDNA, position.MC_FIELDOA, position.MC_FIELDPA);
    this.MC_FIELDcB = mcQA.MC_FIELDVB.MC_FIELDbB;
    this.MC_FIELDeB = mcQA.MC_FIELDVB.MC_FIELDdB;
    this.MC_FIELDgB = mcQA.MC_FIELDVB.MC_FIELDfB;
    this.MC_FIELDiB = mcQA.MC_FIELDVB.MC_FIELDhB;
    this.MC_FIELDkB = mcQA.MC_FIELDVB.MC_FIELDjB;
    this.MC_FIELDmB = mcQA.MC_FIELDVB.MC_FIELDlB;
    this.enabled = mcQA.MC_FIELDVB.MC_METHOD4C();
    this.MC_METHOD5C(floatValue);
    this.MC_METHOD6C(floatValue2);
    this.MC_FIELDoB = mcQA.MC_FIELDVB.MC_FIELDnB;
    this.MC_FIELDqB = mcQA.MC_FIELDVB.MC_FIELDpB;
    this.MC_METHOD8C(mcQA.MC_FIELDVB.MC_METHOD7C());
    this.applyMcMA(this.mcMA, this.mcMA2);
    this.applyMcMA(input, this.mcMA);
    this.MC_METHOD0C(mcQA.MC_FIELDVB.MC_METHOD9C());
    this.MC_FIELDsB = mcQA.MC_FIELDVB.MC_FIELDrB;
    minecraftGameBridge.applyObject(this, minecraftGameBridge.getFloat(mcQA.MC_FIELDVB));
    this.MC_METHOD$C().MC_METHODOA(mcQA.MC_FIELDVB.MC_METHODNA());
    this.MC_FIELDuB = mcQA.MC_FIELDVB.MC_FIELDtB;
    this.MC_FIELDwB = mcQA.MC_FIELDVB.MC_FIELDvB;
    minecraftGameBridge.updateObject(this, minecraftGameBridge.matchesObject13(mcQA.MC_FIELDVB));
    this.MC_FIELDyB = mcQA.MC_FIELDVB.MC_FIELDxB;
    this.MC_FIELD1B = mcQA.MC_FIELDVB.MC_FIELDzB;
    this.MC_FIELD2B = mcQA.MC_FIELDVB.MC_METHOD_C();
    this.MC_METHODBD(mcQA.MC_FIELDVB.MC_METHODAD());
    this.MC_METHODDD(mcQA.MC_FIELDVB.MC_METHODCD());
    this.MC_FIELD3B = false;
    this.MC_FIELD4B.clear();
    this.height = mcQA.MC_FIELDVB.MC_METHODED();

    try {
      Object2DoubleMap object2DoubleMap =
          (Object2DoubleMap)
              clientSessionStateAdapter.memberAccessorBase34.readObject(mcQA.MC_FIELDVB);
      this.MC_FIELD4B.putAll(object2DoubleMap);
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public boolean MC_METHODFD() {
    return mcQA.MC_FIELDVB.MC_METHODGD();
  }

  private void applyMcMA(MC_CLASSMA input, MC_CLASSMA input2) {
    input2.MC_FIELDDA = input.MC_FIELDDA;
    input2.MC_FIELDCA = input.MC_FIELDCA;
    input2.MC_FIELD5B = input.MC_FIELD5B;
    input2.MC_FIELD6B = input.MC_FIELD6B;
    input2.MC_FIELD7B = input.MC_FIELD7B;
    input2.MC_FIELD8B = input.MC_FIELD8B;
    input2.MC_FIELDEA = input.MC_FIELDEA;
    input2.MC_FIELDFA = input.MC_FIELDFA;
  }

  public boolean MC_METHODHD() {
    return mcQA.MC_FIELDVB.MC_METHODID();
  }

  public boolean MC_METHODJD(int shift) {
    return ((mcQA.MC_FIELDVB.MC_METHODKD().MC_METHODLD(MC_FIELD9B) & 1 << shift) != 0);
  }

  public boolean MC_METHODMD(MC_CLASSVB mobEffect) {
    return mcQA.MC_FIELDVB.MC_METHODND(mobEffect);
  }

  public Collection MC_METHODOD() {
    return mcQA.MC_FIELDVB.MC_METHODPD();
  }

  @Override
  public Map MC_METHODQD() {
    return mcQA.MC_FIELDVB.MC_METHODRD();
  }

  public boolean MC_METHODSD() {
    return mcQA.MC_FIELDVB.MC_METHODTD();
  }

  public boolean MC_METHODUD() {
    return mcQA.MC_FIELDVB.MC_METHODVD();
  }

  public MC_CLASSXB getMcXB() {
    MC_CLASSSA playerRideableJumping;
    if ((playerRideableJumping = (MC_CLASSSA) minecraftGameBridge.getObject6(mcQA.MC_FIELDVB))
        instanceof MC_CLASSXB) {
      MC_CLASSXB mcXB = (MC_CLASSXB) playerRideableJumping;
      if (minecraftGameBridge.matchesObject(mcXB, mcQA.MC_FIELDVB)) {
        return mcXB;
      }
    }

    return null;
  }

  public boolean MC_METHODWD() {
    return this.booleanRef != null ? this.booleanRef : mcQA.MC_FIELDVB.MC_METHODCD();
  }

  public boolean MC_METHODXD() {
    return this.enabled;
  }

  @Override
  public void MC_METHODDD(boolean booleanRef2) {
    if (this.moduleManager != null
        && this.moduleManager.sprint != null
        && this.moduleManager.sprint.initialized) {
      booleanRef2 = this.moduleManager.sprint.matchesObject(this, booleanRef2);
      this.booleanRef = booleanRef2;
    }

    super.MC_METHODDD(booleanRef2);
  }

  public boolean MC_METHODYD() {
    return true;
  }

  public boolean MC_METHODZD() {
    return true;
  }

  public boolean isActive() {
    return (!(!this.MC_METHODXD() && !this.MC_METHODaD()));
  }

  @Override
  public void MC_METHODbD() {
    super.MC_METHODbD();
    if (this.isValid()) {
      this.MC_FIELD0B = this.mcMA.MC_FIELDCA;
      this.MC_FIELD$B = this.mcMA.MC_FIELDDA;
      this.MC_FIELD_B = this.mcMA.MC_FIELDEA;
      this.z = this.x;
      this.width = this.y;
      this.y = this.y + (this.MC_METHODcD() - this.y) * 0.5F;
      this.x = this.x + (this.MC_METHODdD() - this.x) * 0.5F;
    }
  }

  public boolean isValid() {
    return (mcQA.MC_METHODdA() == mcQA.MC_FIELDVB);
  }

  public float MC_METHODeD() {
    boolean sprinting = mcQA.MC_FIELDVB.MC_METHODCD();
    mcQA.MC_FIELDVB.MC_METHODfD(this.MC_METHODWD());
    float speed = mcQA.MC_FIELDVB.MC_METHODgD();
    mcQA.MC_FIELDVB.MC_METHODfD(sprinting);
    return speed;
  }

  public boolean MC_METHODhD() {
    return mcQA.MC_FIELDVB.MC_METHODiD();
  }

  private boolean isReady() {
    if (this.MC_METHODhD()) {
      return this.mcMA2.MC_METHODjD();
    } else {
      return (this.mcMA2.MC_FIELDDA >= 0.8);
    }
  }

  private boolean isSupported() {
    if (this.MC_METHODhD()) {
      return this.mcMA.MC_METHODjD();
    } else {
      return (this.mcMA.MC_FIELDDA >= 0.8);
    }
  }

  private boolean canRun() {
    return (!(!this.MC_METHODSD()
        && !(mcQA.MC_FIELDVB.MC_METHODkD().MC_METHODlD() > 6.0F)
        && !this.MC_METHODvC().MC_FIELDYB));
  }

  public void MC_METHODmD() {}

  private boolean matchesMcSA(MC_CLASSSA entity) {
    if (minecraftGameBridge.isActive6()) {
      return true;
    } else {
      return (minecraftGameBridge.matchesObject21(entity) && entity.MC_METHODnD());
    }
  }

  private boolean isActive2() {
    return (!this.MC_METHODWD()
        && this.isSupported()
        && this.canRun()
        && !this.MC_METHODUD()
        && !this.MC_METHODMD(MC_CLASSWB.MC_FIELDAC)
        && (!this.MC_METHODSD() || this.matchesMcSA(this.MC_METHODoD()))
        && !this.MC_METHODpD());
  }

  public MC_CLASSSA MC_METHODoD() {
    return mcQA.MC_FIELDVB.MC_METHODqD();
  }

  public boolean matchesMceB(MC_CLASSeB pose) {
    return mcQA.MC_FIELDSB.MC_METHODuD(
        this, this.MC_METHODrD(pose).MC_METHODtD(this.MC_METHODsD()).MC_METHODsC(1.0E-7));
  }

  @Override
  public void MC_METHODuC() {
    boolean wasJumping = this.mcMA2.MC_FIELDEA;
    boolean wasSneaking = this.mcMA2.MC_FIELDFA;
    int intValue;
    boolean hadForwardMovement = this.isReady();
    int count2;
    this.enabled =
        (!(this.MC_METHODvC().MC_FIELDXB
            || this.MC_METHODvD()
            || this.MC_METHODSD()
            || !this.matchesMceB(MC_CLASSeB.MC_FIELDBC)
            || !this.MC_METHODwD()
                && (this.MC_METHODxD() || this.matchesMceB(MC_CLASSeB.MC_FIELDCC))));
    this.MC_METHODbD();
    if (this.MC_METHODUD() && !this.MC_METHODSD()) {
      this.mcMA.MC_FIELDCA *= 0.2F;
      this.mcMA.MC_FIELDDA *= 0.2F;
      this.index = 0;
    }

    byte byteValue = 0;
    if (this.size > 0) {
      this.size--;
      byteValue = 1;
      this.mcMA.MC_FIELDEA = true;
    }

    if (!this.MC_FIELD1B) {
      this.applyDouble(
          this.MC_METHODyD() - this.MC_METHODzD() * 0.35,
          this.MC_METHOD1D() + this.MC_METHODzD() * 0.35);
      this.applyDouble(
          this.MC_METHODyD() - this.MC_METHODzD() * 0.35,
          this.MC_METHOD1D() - this.MC_METHODzD() * 0.35);
      this.applyDouble(
          this.MC_METHODyD() + this.MC_METHODzD() * 0.35,
          this.MC_METHOD1D() - this.MC_METHODzD() * 0.35);
      this.applyDouble(
          this.MC_METHODyD() + this.MC_METHODzD() * 0.35,
          this.MC_METHOD1D() + this.MC_METHODzD() * 0.35);
    }

    if (wasSneaking) {
      this.index = 0;
    }

    boolean active2 = this.isActive2();
    boolean flag = this.MC_METHODSD() ? this.MC_METHODoD().MC_METHOD2D() : this.MC_METHOD2D();
    intValue = !wasSneaking && !hadForwardMovement ? 1 : 0;
    if ((flag || this.MC_METHODhD()) && intValue != 0 && active2) {
      if (this.index <= 0 && !mcQA.MC_FIELDBA.MC_FIELDDC.MC_METHOD3D()) {
        this.index = 7;
      } else {
        this.MC_METHODDD(true);
      }
    }

    if ((!this.MC_METHOD4D() || this.MC_METHODhD())
        && active2
        && mcQA.MC_FIELDBA.MC_FIELDDC.MC_METHOD3D()) {
      this.MC_METHODDD(true);
    }

    if (this.MC_METHODWD()) {
      count2 =
          (intValue = this.mcMA.MC_METHODjD() && this.canRun() ? 0 : 1) != 0
                  || this.MC_FIELDuB && !minecraftGameBridge.matchesObject13(this)
                  || this.MC_METHOD4D() && !this.MC_METHODhD()
              ? 1
              : 0;
      if (this.MC_METHODvD()) {
        if (!this.MC_METHOD2D() && !this.mcMA.MC_FIELDFA && intValue != 0 || !this.MC_METHOD4D()) {
          this.MC_METHODDD(false);
        }
      } else if (count2 != 0) {
        this.MC_METHODDD(false);
      }
    }

    if (this.MC_METHODvC().MC_FIELDYB) {
      if (mcQA.MC_FIELDEC.MC_METHOD5D()) {
        if (!this.MC_METHODvC().MC_FIELDXB) {
          this.MC_METHODvC().MC_FIELDXB = true;
          this.MC_METHOD6D();
        }
      } else if (!wasJumping && this.mcMA.MC_FIELDEA && byteValue == 0) {
        if (this.MC_FIELDFC == 0) {
          this.MC_FIELDFC = 7;
        } else if (!this.MC_METHODvD()) {
          this.MC_METHODvC().MC_FIELDXB = (!(this.MC_METHODvC().MC_FIELDXB));
          this.MC_METHOD6D();
          this.MC_FIELDFC = 0;
        }
      }
    }

    this.running = this.MC_METHODpD();
    if (this.MC_METHOD4D() && this.mcMA.MC_FIELDFA && this.MC_METHOD7D()) {
      this.MC_METHOD8D();
    }

    if (this.MC_METHODvC().MC_FIELDXB && this.isValid()) {
      count2 = 0;
      if (this.mcMA.MC_FIELDFA) {
        count2 = -1;
      }

      if (this.mcMA.MC_FIELDEA) {
        count2++;
      }

      if (count2 != 0) {
        this.MC_METHOD8C(
            this.MC_METHOD9D()
                .MC_METHOD0D(0.0, count2 * this.MC_METHODvC().MC_METHODxC() * 3.0F, 0.0));
      }
    }

    this.updateMountJump(wasJumping);

    super.MC_METHODuC();
    if (this.MC_METHOD2D() && this.MC_METHODvC().MC_FIELDXB && !mcQA.MC_FIELDEC.MC_METHOD5D()) {
      this.MC_METHODvC().MC_FIELDXB = false;
      this.MC_METHOD6D();
    }

    if (this.index > 0) {
      this.index--;
    }
  }

  public void MC_METHOD6D() {}

  public static MC_CLASSaA createMcaA(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASSaA(
        MC_CLASSpA.MC_METHODAE(doubleValue),
        MC_CLASSpA.MC_METHODAE(doubleValue2),
        MC_CLASSpA.MC_METHODAE(doubleValue3));
  }

  private void applyDouble(double doubleValue, double doubleValue2) {
    if (!OnPushOutOfBlocksHook.isValid()) {
      MC_CLASSaA mcaA = createMcaA(doubleValue, this.MC_METHODBE(), doubleValue2);
      if (minecraftGameBridge.supportsObject(this, mcaA)) {
        double difference = doubleValue - mcaA.MC_METHODaA();
        double difference2 = doubleValue2 - mcaA.MC_METHODcA();
        MC_CLASSiB direction = null;
        double maxValue = Double.MAX_VALUE;
        MC_CLASSiB[] directions =
            new MC_CLASSiB[] {
              MC_CLASSiB.MC_FIELDGC,
              MC_CLASSiB.MC_FIELDHC,
              MC_CLASSiB.MC_FIELDIC,
              MC_CLASSiB.MC_FIELDJC
            };

        for (int directionIndex = 0; directionIndex < 4; directionIndex++) {
          MC_CLASSiB direction2;
          double doubleValue3 =
              (direction2 = directions[directionIndex])
                  .MC_METHODCE()
                  .MC_METHODDE(difference, 0.0, difference2);
          double doubleValue4;
          if ((doubleValue4 =
                      direction2.MC_METHODEE() == MC_CLASSkB.MC_FIELDKC
                          ? 1.0 - doubleValue3
                          : doubleValue3)
                  < maxValue
              && !minecraftGameBridge.supportsObject(this, mcaA.MC_METHODFE(direction2))) {
            maxValue = doubleValue4;
            direction = direction2;
          }
        }

        if (direction != null) {
          MC_CLASSZA deltaMovement = this.MC_METHOD9D();
          if (direction.MC_METHODCE() == MC_CLASSjB.MC_FIELDLC) {
            this.MC_METHODHE(
                0.1 * direction.MC_METHODGE(), deltaMovement.MC_FIELDOA, deltaMovement.MC_FIELDPA);
            return;
          }

          this.MC_METHODHE(
              deltaMovement.MC_FIELDNA, deltaMovement.MC_FIELDOA, 0.1 * direction.MC_METHODIE());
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
    this.applyMcMA((MC_CLASSMA) input, floatValue, floatValue2);
  }

  @Override
  public Object getObject() {
    return this.MC_METHOD9D();
  }

  @Override
  public Object readObject() {
    return this.MC_METHODsD();
  }

  @Override
  public void setModuleManager(ModuleManager moduleManager2) {}

  private void updateMountJump(boolean wasJumping) {
    MC_CLASSXB mcXB;
    if ((mcXB = this.getMcXB()) != null && minecraftGameBridge.getInt11(mcXB) == 0) {
      if (this.count < 0) {
        this.count++;
        if (this.count == 0) {
          this.height = 0.0F;
        }
      }

      if (wasJumping && !this.mcMA.MC_FIELDEA) {
        this.count = -10;
        mcXB.MC_METHOD_D(MC_CLASSpA.MC_METHOD$D(this.getHeight() * 100.0F));
        return;
      }

      if (wasJumping || !this.mcMA.MC_FIELDEA) {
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
