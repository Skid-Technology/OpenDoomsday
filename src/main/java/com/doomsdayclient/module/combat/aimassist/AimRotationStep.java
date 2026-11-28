package com.doomsdayclient.module.combat.aimassist;

import com.doomsdayclient.util.math.MathHelper;

public class AimRotationStep {
  public final int index;
  public final int count;
  public final AimVelocityState aimVelocityState;

  public AimRotationStep(int index2, int count2, AimVelocityState aimVelocityState2) {
    this.index = index2;
    this.count = count2;
    this.aimVelocityState = aimVelocityState2;
  }

  public static double createDouble(
      AimRotationStep aimRotationStep,
      AimRotationStep aimRotationStep2,
      double doubleValue,
      double doubleValue2) {
    if (aimRotationStep.index == aimRotationStep2.index
        && aimRotationStep.count == aimRotationStep2.count
        && aimRotationStep.index == doubleValue
        && aimRotationStep.count == doubleValue2) {
      return 0.0;
    } else {
      double difference = aimRotationStep2.index - aimRotationStep.index;
      double difference2 = aimRotationStep2.count - aimRotationStep.count;
      double difference3 = doubleValue - aimRotationStep2.index;
      double difference4 = doubleValue2 - aimRotationStep2.count;
      double difference5 = doubleValue - aimRotationStep.index;
      double difference6 = doubleValue2 - aimRotationStep.count;
      double sum = difference * difference3 + difference2 * difference4;
      double sum2 = difference * difference5 + difference2 * difference6;
      double doubleValue3;
      if (sum > 0.0) {
        double difference7 = doubleValue2 - aimRotationStep2.count;
        doubleValue3 =
            MathHelper.getDouble7(
                (doubleValue - aimRotationStep2.index) * (doubleValue - aimRotationStep2.index)
                    + difference7 * difference7);
      } else if (sum2 < 0.0) {
        double difference8 = doubleValue2 - aimRotationStep.count;
        doubleValue3 =
            MathHelper.getDouble7(
                (doubleValue - aimRotationStep.index) * (doubleValue - aimRotationStep.index)
                    + difference8 * difference8);
      } else {
        double doubleValue4 =
            MathHelper.getDouble7(difference * difference + difference2 * difference2);
        doubleValue3 =
            MathHelper.getDouble2(difference * difference6 - difference2 * difference5)
                / doubleValue4;
      }

      return doubleValue3;
    }
  }
}
