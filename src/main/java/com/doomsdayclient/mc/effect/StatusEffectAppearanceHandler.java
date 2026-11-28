package com.doomsdayclient.mc.effect;

public class StatusEffectAppearanceHandler implements StatusEffectConsumer {
  public StringBuilder stringBuilder;

  private StatusEffectAppearanceHandler() {}

  @Override
  public final void applyString(String text, StatusEffectAppearance statusEffectAppearance) {
    int count;
    if ((count = text.length()) != 0) {
      for (int index = 0; index < count; index++) {
        char character;
        if ((character = text.charAt(index)) == 167 && index + 1 < text.length()) {
          index++;
        } else {
          this.stringBuilder.append(character);
        }
      }
    }
  }

  public StatusEffectAppearanceHandler(byte byteValue) {
    this();
  }
}
