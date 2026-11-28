package com.doomsdayclient.render.matrix;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.reflect.Reflector;

public abstract class PoseStackProvider {
  private static final PoseStackProvider POSE_STACK_PROVIDER = getPoseStackProvider();
  private static PoseStackOps poseStackOps;

  private static final PoseStackProvider getPoseStackProvider() {
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V1_17_1)) {
      return (PoseStackProvider) Reflector.getObject(PoseStack1_17.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_18, MinecraftVersion.V1_18_2)) {
      return (PoseStackProvider) Reflector.getObject(PoseStack1_18.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_19, MinecraftVersion.V1_19_2)) {
      return (PoseStackProvider) Reflector.getObject(PoseStack1_19.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_19_3, MinecraftVersion.V1_19_3)) {
      return (PoseStackProvider) Reflector.getObject(PoseStack1_19_3.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_19_4, MinecraftVersion.V1_19_4)) {
      return (PoseStackProvider) Reflector.getObject(PoseStack1_19_4.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_20, MinecraftVersion.V1_20_1)) {
      return (PoseStackProvider) Reflector.getObject(PoseStack1_20.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_20_2, MinecraftVersion.V1_20_2)) {
      return (PoseStackProvider) Reflector.getObject(PoseStack1_20_2.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_20_3, MinecraftVersion.V1_20_4)) {
      return (PoseStackProvider) Reflector.getObject(PoseStack1_20_3.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_20_5, MinecraftVersion.V1_20_6)) {
      return (PoseStackProvider) Reflector.getObject(PoseStack1_20_5.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21, MinecraftVersion.V1_21_1)) {
      return (PoseStackProvider) Reflector.getObject(PoseStack1_21.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
      return (PoseStackProvider) Reflector.getObject(PoseStack1_21_2.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)) {
      return (PoseStackProvider) Reflector.getObject(PoseStack1_21_4.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_5, MinecraftVersion.V1_21_5)) {
      return (PoseStackProvider) Reflector.getObject(PoseStack1_21_5.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_6, MinecraftVersion.V1_21_8)) {
      return (PoseStackProvider) Reflector.getObject(PoseStackAdapter1_21_6.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_6, MinecraftVersion.V1_21_10)) {
      return (PoseStackProvider) Reflector.getObject(PoseStack1_21_6.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_11, MinecraftVersion.V1_21_11)) {
      return (PoseStackProvider) Reflector.getObject(PoseStack1_21_11.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V26_1, MinecraftVersion.V26_1_2)) {
      return (PoseStackProvider) Reflector.getObject(PoseStack26_1.class);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V26_2, MinecraftVersion.V26_2)) {
      return (PoseStackProvider) Reflector.getObject(PoseStack26_2.class);
    } else {
      return MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V26_3, MinecraftVersion.V26_3)
          ? (PoseStackProvider) Reflector.getObject(PoseStack26_3.class)
          : null;
    }
  }

  public static PoseStackOps getPoseStackOps() {
    return poseStackOps;
  }

  public static PoseStackOps computePoseStackOps(Object value, Object value2) {
    return poseStackOps = POSE_STACK_PROVIDER.createPoseStackOps(value, value2);
  }

  public Object getObject() {
    return null;
  }

  public Object readObject() {
    return null;
  }

  public Object buildObject() {
    return null;
  }

  public Object createObject() {
    return null;
  }

  public Object computeObject() {
    return null;
  }

  public Object getObject2() {
    return null;
  }

  public Object getObject3() {
    return null;
  }

  public Object getObject4() {
    return null;
  }

  public static Object getObject5() {
    return POSE_STACK_PROVIDER.readObject();
  }

  public static Object getObject6() {
    return POSE_STACK_PROVIDER.getObject();
  }

  public static Object getObject7() {
    return POSE_STACK_PROVIDER.createObject();
  }

  public static Object getObject8() {
    return POSE_STACK_PROVIDER.buildObject();
  }

  public static Object getObject9() {
    return POSE_STACK_PROVIDER.computeObject();
  }

  public static Object getObject10() {
    return POSE_STACK_PROVIDER.getObject2();
  }

  public static Object getObject11() {
    return POSE_STACK_PROVIDER.getObject3();
  }

  public static Object getObject12() {
    return POSE_STACK_PROVIDER.getObject4();
  }

  public static void initialize() {
    POSE_STACK_PROVIDER.tick();
  }

  public static void resetState() {
    POSE_STACK_PROVIDER.execute();
  }

  public static void cleanup() {
    POSE_STACK_PROVIDER.update();
  }

  public abstract PoseStackOps createPoseStackOps(Object value, Object value2);

  public abstract void execute();

  public abstract void tick();

  public abstract void update();
}
