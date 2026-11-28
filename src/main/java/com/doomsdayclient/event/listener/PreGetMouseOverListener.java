package com.doomsdayclient.event.listener;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.event.EventDispatchGuard;
import com.doomsdayclient.event.HookProfiler;
import com.doomsdayclient.event.PreGetMouseOverHook;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.combat.AimAssist;
import com.doomsdayclient.module.combat.AutoDrain;
import com.doomsdayclient.module.combat.Backtrack;
import com.doomsdayclient.module.combat.Cobweb;
import com.doomsdayclient.module.combat.Hitboxes;
import com.doomsdayclient.module.combat.ProjectileAimbot;
import com.doomsdayclient.module.combat.SilentAim;
import com.doomsdayclient.module.combat.TargetPearl;
import com.doomsdayclient.module.helper.ParticleSpawnHelper;
import com.doomsdayclient.module.misc.LegitCrosshair;
import com.doomsdayclient.module.misc.NoFriendDamage;
import com.doomsdayclient.module.misc.PingSpoof;
import com.doomsdayclient.module.player.FakeLag;
import com.doomsdayclient.module.player.Freecam;
import com.doomsdayclient.module.render.AntiInvis;

public class PreGetMouseOverListener extends PreGetMouseOverHook {
  private final EventDispatchGuard eventDispatchGuard;
  public Hitboxes hitboxes;
  public NoFriendDamage noFriendDamage;
  public LegitCrosshair legitCrosshair;
  public AimAssist aimAssist;
  public AimAssist aimAssist2;
  public FakeLag fakeLag;
  public ProjectileAimbot projectileAimbot;
  public SilentAim silentAim;
  public Backtrack backtrack;
  public PingSpoof pingSpoof;
  public TargetPearl targetPearl;
  public AutoDrain autoDrain;
  public Cobweb cobweb;
  public AntiInvis antiInvis;
  public Freecam freecam;
  public static boolean enabled;

  public PreGetMouseOverListener(DoomsDay doomsDay) {
    this.eventDispatchGuard = doomsDay.eventDispatchGuard;
    ModuleManager moduleManager = doomsDay.moduleManager;
    this.hitboxes = moduleManager.hitboxes;
    this.noFriendDamage = moduleManager.noFriendDamage;
    this.legitCrosshair = moduleManager.legitCrosshair;
    this.aimAssist = moduleManager.aimAssist;
    this.aimAssist2 = moduleManager.aimAssist2;
    this.fakeLag = moduleManager.fakeLag;
    this.silentAim = moduleManager.silentAim;
    this.backtrack = moduleManager.backtrack;
    this.pingSpoof = moduleManager.pingSpoof;
    this.projectileAimbot = moduleManager.projectileAimbot;
    this.targetPearl = moduleManager.targetPearl;
    this.autoDrain = moduleManager.autoDrain;
    this.cobweb = moduleManager.cobweb;
    this.antiInvis = moduleManager.antiInvis;
    this.freecam = moduleManager.freecam;
    preGetMouseOverHook = this;
  }

  @Override
  public void execute() {
    HookProfiler.setObject(this);

    try {
      ParticleSpawnHelper.PARTICLE_SPAWN_HELPER.update();
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    if (this.freecam != null && this.freecam.initialized) {
      try {
        this.freecam.applyBoolean(enabled);
      } catch (Throwable exception2) {
        this.eventDispatchGuard.applyModuleFactory(this.freecam, exception2);
      }
    }

    if (this.antiInvis != null && this.antiInvis.initialized) {
      try {
        this.antiInvis.applyBoolean(enabled);
      } catch (Throwable exception3) {
        this.eventDispatchGuard.applyModuleFactory(this.antiInvis, exception3);
      }
    }

    if (this.backtrack != null && this.backtrack.initialized) {
      try {
        this.backtrack.applyBoolean(enabled);
      } catch (Throwable exception4) {
        this.eventDispatchGuard.applyModuleFactory(this.backtrack, exception4);
      }
    }

    if (this.pingSpoof != null && this.pingSpoof.initialized) {
      try {
        this.pingSpoof.applyBoolean(enabled);
      } catch (Throwable exception5) {
        this.eventDispatchGuard.applyModuleFactory(this.pingSpoof, exception5);
      }
    }

    if (this.legitCrosshair != null && this.legitCrosshair.initialized) {
      try {
        this.legitCrosshair.applyBoolean(enabled);
      } catch (Throwable exception6) {
        this.eventDispatchGuard.applyModuleFactory(this.legitCrosshair, exception6);
      }
    }

    if (this.autoDrain != null && this.autoDrain.initialized) {
      try {
        this.autoDrain.applyBoolean(enabled);
      } catch (Throwable exception7) {
        this.eventDispatchGuard.applyModuleFactory(this.autoDrain, exception7);
      }
    }

    if (this.targetPearl != null && this.targetPearl.initialized) {
      try {
        this.targetPearl.applyBoolean(enabled);
      } catch (Throwable exception8) {
        this.eventDispatchGuard.applyModuleFactory(this.targetPearl, exception8);
      }
    }

    if (this.hitboxes != null && this.hitboxes.initialized) {
      try {
        this.hitboxes.applyBoolean(enabled);
      } catch (Throwable exception9) {
        this.eventDispatchGuard.applyModuleFactory(this.hitboxes, exception9);
      }
    }

    if (this.projectileAimbot != null && this.projectileAimbot.initialized) {
      try {
        this.projectileAimbot.applyBoolean(enabled);
      } catch (Throwable exception10) {
        this.eventDispatchGuard.applyModuleFactory(this.projectileAimbot, exception10);
      }
    }

    if (this.silentAim != null && this.silentAim.initialized) {
      try {
        this.silentAim.applyBoolean(enabled);
      } catch (Throwable exception11) {
        this.eventDispatchGuard.applyModuleFactory(this.silentAim, exception11);
      }
    }

    if (this.noFriendDamage != null && this.noFriendDamage.initialized) {
      try {
        this.noFriendDamage.applyBoolean(enabled);
      } catch (Throwable exception12) {
        this.eventDispatchGuard.applyModuleFactory(this.noFriendDamage, exception12);
      }
    }

    if (this.fakeLag != null && this.fakeLag.initialized) {
      try {
        this.fakeLag.applyBoolean(enabled);
      } catch (Throwable exception13) {
        this.eventDispatchGuard.applyModuleFactory(this.fakeLag, exception13);
      }
    }

    if (this.aimAssist != null && this.aimAssist.initialized) {
      try {
        this.aimAssist.applyBoolean(enabled);
      } catch (Throwable exception14) {
        this.eventDispatchGuard.applyModuleFactory(this.aimAssist, exception14);
      }
    }

    if (this.aimAssist2 != null && this.aimAssist2.initialized) {
      try {
        this.aimAssist2.applyBoolean(enabled);
      } catch (Throwable exception15) {
        this.eventDispatchGuard.applyModuleFactory(this.aimAssist2, exception15);
      }
    }

    if (this.cobweb != null && this.cobweb.initialized) {
      try {
        this.cobweb.applyBoolean(enabled);
      } catch (Throwable exception16) {
        this.eventDispatchGuard.applyModuleFactory(this.cobweb, exception16);
      }
    }

    enabled = false;
  }
}
