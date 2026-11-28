package com.doomsdayclient.mc.effect;

public final class PotionEffectAccessAdapter extends PotionEffectAccess {
  private final PotionEffectAccess potionEffectAccess;

  public PotionEffectAccessAdapter(PotionEffectAccess potionEffectAccess2) {
    this.potionEffectAccess = potionEffectAccess2;
  }

  @Override
  public final synchronized String findString(Object value) {
    return this.potionEffectAccess.findString(value);
  }

  @Override
  public final Object getObject(String text) {
    return this.potionEffectAccess.getObject(text);
  }

  @Override
  public final synchronized PotionEffectAccess getPotionEffectAccess(Object value) {
    return this.potionEffectAccess.getPotionEffectAccess(value);
  }

  @Override
  public final synchronized void setStatusEffectConsum(StatusEffectConsumer statusEffectConsum) {
    this.potionEffectAccess.setStatusEffectConsum(statusEffectConsum);
  }

  @Override
  public final synchronized void applyObject(Object value, int intValue, String text) {
    this.potionEffectAccess.applyObject(value, intValue, text);
  }

  @Override
  public final synchronized void applyObject(
      Object value, StatusEffectAppearance statusEffectAppearance2, String text) {
    this.potionEffectAccess.applyObject(value, statusEffectAppearance2, text);
  }

  @Override
  public final synchronized void applyObject(
      Object value, StatusEffectAppearance statusEffectAppearance2, Object value2) {
    this.potionEffectAccess.applyObject(value, statusEffectAppearance2, value2);
  }

  @Override
  public final synchronized String getString() {
    return this.potionEffectAccess.getString();
  }

  @Override
  public final synchronized Object createObject(String text, Object value) {
    return this.potionEffectAccess.createObject(text, value);
  }

  @Override
  public final synchronized Object createObject(Object value, String text, Object value2) {
    return this.potionEffectAccess.createObject(value, text, value2);
  }

  @Override
  public final Object getObject(Object value) {
    return this.potionEffectAccess.getObject(value);
  }

  @Override
  public final boolean matchesObject(Object value, Object value2) {
    return this.potionEffectAccess.matchesObject(value, value2);
  }

  @Override
  public final boolean matchesObject(Object value) {
    return this.potionEffectAccess.matchesObject(value);
  }

  @Override
  public final int getInt(Object value) {
    return this.potionEffectAccess.getInt(value);
  }
}
