package com.doomsdayclient.module.player;

import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ClientModule;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.player.timer.TimerMode;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.text.StringTable;

public class Timer extends ClientModule {
  public final FloatSetting timer;

  public Timer(ModuleManager moduleManager2) {
    super(moduleManager2, StringTable.STR_TIMER, (byte) 1);
    FloatSetting timer2;
    (timer2 = this.getFloatSetting(StringTable.STR_SPEED).appendFloat(1.05F)).z = 0.05F;
    timer2.width = 5.0F;
    this.timer = timer2;
  }

  public Timer(Timer timer2) {
    super(timer2);
    FloatSetting timer3;
    (timer3 = this.getFloatSetting(StringTable.STR_SPEED).appendFloat(1.05F)).z = 0.05F;
    timer3.width = 5.0F;
    this.timer = timer3;
  }

  public static Timer getTimer(ModuleManager moduleManager2) {
    return new Timer(moduleManager2);
  }

  @Override
  public boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return super.moduleManager.matchesConstantTimeEquals(constantTimeEquals);
  }

  @Override
  public ModuleFactory getModuleFactory() {
    try {
      return (ModuleFactory) createObject(TimerMode.class, this);
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(Timer.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  @Override
  public void execute6() {
    Timer timer2;
    if ((timer2 = this.append()) != null) {
      timer2.execute6();
    }
  }

  @Override
  public void update() {
    Timer timer2;
    if ((timer2 = this.append()) != null) {
      timer2.update();
    }
  }

  public Timer append() {
    return (Timer) super.append();
  }

  @Override
  public ModuleFactory getModuleFactory2() {
    return this.append();
  }
}
