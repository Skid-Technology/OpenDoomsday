package com.doomsdayclient.crypto;

public final class Curve25519ExtendedPoint extends Curve25519Point {
  public int index = 1;

  public Curve25519ExtendedPoint() {}

  public Curve25519ExtendedPoint(byte byteValue) {
    super(1);
  }

  public final void setCurve25519Extended(Curve25519ExtendedPoint curve25519Extended) {
    if (this.index == curve25519Extended.index) {
      this.setCurve25519Point(curve25519Extended);
    } else {
      this.index = this.index * this.findInt(curve25519Extended);
    }
  }

  public final void applyCurve25519Point(Curve25519Point curve25519Point) {
    if (this.index == 1) {
      this.setCurve25519Point(curve25519Point);
    } else {
      this.index = this.index * this.findInt(curve25519Point);
    }
  }

  public final void applyCurve25519Extended(Curve25519ExtendedPoint curve25519ExtendedPoint) {
    if (this.index == curve25519ExtendedPoint.index) {
      this.index = this.index * this.findInt(curve25519ExtendedPoint);
    } else {
      this.setCurve25519Point(curve25519ExtendedPoint);
    }
  }

  @Override
  public final String toString() {
    return this.getCurve25519Field(this.index).toString();
  }
}
