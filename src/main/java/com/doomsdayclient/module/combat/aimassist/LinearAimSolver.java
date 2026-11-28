package com.doomsdayclient.module.combat.aimassist;

import com.doomsdayclient.util.math.MathHelper;
import java.util.concurrent.ThreadLocalRandom;

public final class LinearAimSolver extends AimCurveModel {
  private AimRotationStep aimRotationStep;
  public double x = 0.15;

  public final void applyDouble(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    doubleValue *= this.x;
    doubleValue2 *= this.x;
    doubleValue3 *= this.x;
    doubleValue4 *= this.x;
    double difference = doubleValue - doubleValue3;
    double difference2 = doubleValue2 - doubleValue4;
    if (!(MathHelper.getDouble2(difference) < 1.0) || !(MathHelper.getDouble2(difference2) < 1.0)) {
      double product =
          difference
              * (ThreadLocalRandom.current()
                      .nextDouble(doubleValue5 - 1.47328, doubleValue5 + 2.48293)
                  / 100.0);
      double product2 =
          difference2
              * (ThreadLocalRandom.current()
                      .nextDouble(doubleValue5 - 1.47328, doubleValue5 + 2.48293)
                  / 100.0);
      double doubleValue7 =
          (float)
              (-(product
                  + difference
                      / (101.0
                          - (float)
                              ThreadLocalRandom.current()
                                  .nextDouble(doubleValue6 - 4.723847, doubleValue6))));
      double doubleValue8 =
          (float)
              (-(product2
                  + difference2
                      / (101.0
                          - (float)
                              ThreadLocalRandom.current()
                                  .nextDouble(doubleValue6 - 4.723847, doubleValue6))));
      this.aimRotationStep =
          new AimRotationStep(
              (int) MathHelper.getLong((doubleValue + doubleValue7) / this.x),
              (int) MathHelper.getLong((doubleValue2 + doubleValue8) / this.x),
              null);
    }
  }

  @Override
  public final boolean isActive() {
    return (this.aimRotationStep != null);
  }

  @Override
  public final AimRotationStep getAimRotationStep() {
    AimRotationStep aimRotationStep2 = this.aimRotationStep;
    this.aimRotationStep = null;
    return aimRotationStep2;
  }
}
