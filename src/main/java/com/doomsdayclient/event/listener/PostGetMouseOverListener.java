package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PostGetMouseOverHook;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.AimAssist;
import com.doomsdayclient.module.combat.AntiMisclick;
import com.doomsdayclient.module.combat.AutoClicker;
import com.doomsdayclient.module.combat.AutoDrain;
import com.doomsdayclient.module.combat.BlinkReach;
import com.doomsdayclient.module.combat.Cobweb;
import com.doomsdayclient.module.combat.Hitboxes;
import com.doomsdayclient.module.combat.ProjectileAimbot;
import com.doomsdayclient.module.combat.Reach;
import com.doomsdayclient.module.combat.SilentAim;
import com.doomsdayclient.module.combat.TargetPearl;
import com.doomsdayclient.module.combat.TriggerBot;
import com.doomsdayclient.module.misc.NoFriendDamage;
import com.doomsdayclient.module.player.FakeLag;
import com.doomsdayclient.module.player.FreeLook;
import com.doomsdayclient.module.player.Freecam;
import com.doomsdayclient.module.player.NoEntityInteract;
import com.doomsdayclient.module.world.FastPlace;

public class PostGetMouseOverListener extends PostGetMouseOverHook {
  private final EventDispatchGuard eventDispatchGuard;
  public Hitboxes hitboxes;
  public Reach reach;
  public BlinkReach blinkReach;
  public NoEntityInteract noEntityInteract;
  public NoFriendDamage noFriendDamage;
  public TriggerBot triggerBot;
  public AimAssist aimAssist;
  public AutoClicker autoClicker;
  public Cobweb cobweb;
  public FreeLook freeLook;
  public SilentAim silentAim;
  public ProjectileAimbot projectileAimbot;
  public TargetPearl targetPearl;
  public AntiMisclick antiMisclick;
  public AutoDrain autoDrain;
  public FakeLag fakeLag;
  public FastPlace fastPlace;
  public Freecam freecam;
  public static boolean enabled;

  public PostGetMouseOverListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.hitboxes = moduleManager.hitboxes;
    this.reach = moduleManager.reach;
    this.blinkReach = moduleManager.blinkReach;
    this.noEntityInteract = moduleManager.noEntityInteract;
    this.noFriendDamage = moduleManager.noFriendDamage;
    this.triggerBot = moduleManager.triggerBot;
    this.aimAssist = moduleManager.aimAssist2;
    this.autoClicker = moduleManager.autoClicker;
    this.cobweb = moduleManager.cobweb;
    this.freeLook = moduleManager.freeLook;
    this.silentAim = moduleManager.silentAim;
    this.antiMisclick = moduleManager.antiMisclick;
    this.projectileAimbot = moduleManager.projectileAimbot;
    this.targetPearl = moduleManager.targetPearl;
    this.autoDrain = moduleManager.autoDrain;
    this.fakeLag = moduleManager.fakeLag;
    this.fastPlace = moduleManager.fastPlace;
    this.freecam = moduleManager.freecam;
    postGetMouseOverHook = this;
  }

  @Override
  public void execute() {
    HookProfiler.setObject(this);
    if (this.reach != null && this.reach.initialized) {
      try {
        this.reach.execute18();
      } catch (Throwable exception) {
        this.eventDispatchGuard.applyModuleFactory(this.reach, exception);
      }
    }

    if (this.blinkReach != null && this.blinkReach.initialized) {
      try {
        this.blinkReach.execute18();
      } catch (Throwable exception2) {
        this.eventDispatchGuard.applyModuleFactory(this.blinkReach, exception2);
      }
    }

    if (this.freeLook != null && this.freeLook.initialized) {
      try {
        this.freeLook.execute18();
      } catch (Throwable exception3) {
        this.eventDispatchGuard.applyModuleFactory(this.freeLook, exception3);
      }
    }

    if (this.hitboxes != null && this.hitboxes.initialized) {
      try {
        this.hitboxes.execute2();
      } catch (Throwable exception4) {
        this.eventDispatchGuard.applyModuleFactory(this.hitboxes, exception4);
      }
    }

    if (this.triggerBot != null && this.triggerBot.initialized) {
      try {
        this.triggerBot.execute18();
      } catch (Throwable exception5) {
        this.eventDispatchGuard.applyModuleFactory(this.triggerBot, exception5);
      }
    }

    if (this.hitboxes != null && this.hitboxes.initialized) {
      try {
        this.hitboxes.execute18();
      } catch (Throwable exception6) {
        this.eventDispatchGuard.applyModuleFactory(this.hitboxes, exception6);
      }
    }

    if (this.cobweb != null && this.cobweb.initialized) {
      try {
        this.cobweb.execute18();
      } catch (Throwable exception7) {
        this.eventDispatchGuard.applyModuleFactory(this.cobweb, exception7);
      }
    }

    if (this.noEntityInteract != null && this.noEntityInteract.initialized) {
      try {
        this.noEntityInteract.execute18();
      } catch (Throwable exception8) {
        this.eventDispatchGuard.applyModuleFactory(this.noEntityInteract, exception8);
      }
    }

    if (this.noFriendDamage != null && this.noFriendDamage.initialized) {
      try {
        this.noFriendDamage.execute18();
      } catch (Throwable exception9) {
        this.eventDispatchGuard.applyModuleFactory(this.noFriendDamage, exception9);
      }
    }

    if (this.fakeLag != null && this.fakeLag.initialized) {
      try {
        this.fakeLag.execute18();
      } catch (Throwable exception10) {
        this.eventDispatchGuard.applyModuleFactory(this.fakeLag, exception10);
      }
    }

    if (this.silentAim != null && this.silentAim.initialized) {
      try {
        this.silentAim.execute18();
      } catch (Throwable exception11) {
        this.eventDispatchGuard.applyModuleFactory(this.silentAim, exception11);
      }
    }

    if (this.projectileAimbot != null && this.projectileAimbot.initialized) {
      try {
        this.projectileAimbot.execute18();
      } catch (Throwable exception12) {
        this.eventDispatchGuard.applyModuleFactory(this.projectileAimbot, exception12);
      }
    }

    if (this.targetPearl != null && this.targetPearl.initialized) {
      try {
        this.targetPearl.execute18();
      } catch (Throwable exception13) {
        this.eventDispatchGuard.applyModuleFactory(this.targetPearl, exception13);
      }
    }

    if (this.autoDrain != null && this.autoDrain.initialized) {
      try {
        this.autoDrain.execute18();
      } catch (Throwable exception14) {
        this.eventDispatchGuard.applyModuleFactory(this.autoDrain, exception14);
      }
    }

    if (this.triggerBot != null && this.triggerBot.initialized) {
      try {
        this.triggerBot.onBoolean(enabled);
      } catch (Throwable exception15) {
        this.eventDispatchGuard.applyModuleFactory(this.triggerBot, exception15);
      }
    }

    if (this.aimAssist != null && this.aimAssist.initialized) {
      try {
        this.aimAssist.onBoolean(enabled);
      } catch (Throwable exception16) {
        this.eventDispatchGuard.applyModuleFactory(this.aimAssist, exception16);
      }
    }

    if (this.autoClicker != null && this.autoClicker.initialized) {
      try {
        this.autoClicker.onBoolean(enabled);
      } catch (Throwable exception17) {
        this.eventDispatchGuard.applyModuleFactory(this.autoClicker, exception17);
      }
    }

    if (this.antiMisclick != null && this.antiMisclick.initialized) {
      try {
        this.antiMisclick.onBoolean(enabled);
      } catch (Throwable exception18) {
        this.eventDispatchGuard.applyModuleFactory(this.antiMisclick, exception18);
      }
    }

    if (this.fastPlace != null && this.fastPlace.initialized) {
      try {
        this.fastPlace.onBoolean(enabled);
      } catch (Throwable exception19) {
        this.eventDispatchGuard.applyModuleFactory(this.fastPlace, exception19);
      }
    }

    if (this.freecam != null && this.freecam.initialized) {
      try {
        this.freecam.execute18();
      } catch (Throwable exception20) {
        this.eventDispatchGuard.applyModuleFactory(this.freecam, exception20);
      }
    }

    enabled = false;
  }
}
