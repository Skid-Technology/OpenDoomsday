package com.doomsdayclient.mc.effect;

public final class StatusEffectAppearanceAdapter implements StatusEffectConsumer {
  private StringBuilder stringBuilder = new StringBuilder();
  private int index;
  private int count;
  private int size;
  private PotionEffectAccess potionEffectAccess;
  private Object object;
  private Object object2;

  public StatusEffectAppearanceAdapter(
      PotionEffectAccess potionEffectAccess2,
      Object object3,
      Object object22,
      int index2,
      int count2) {
    this.object = object3;
    this.potionEffectAccess = potionEffectAccess2;
    this.object2 = object22;
    this.index = index2;
    this.count = count2;
  }

  @Override
  public final void applyString(String text, StatusEffectAppearance statusEffectAppearance) {
    int count2;
    if ((count2 = text.length()) != 0) {
      this.stringBuilder.delete(0, this.stringBuilder.length());

      for (int index2 = 0; index2 < count2; index2++) {
        char character;
        if ((character = text.charAt(index2)) == 167 && index2 + 1 < text.length()) {
          if (this.size < this.index
              || this.size >= this.index + this.count
              || this.size == 0 && this.index == 0) {
            this.stringBuilder.append(character);
            this.stringBuilder.append(text.charAt(index2 + 1));
          }

          index2++;
        } else {
          if (this.size < this.index || this.size >= this.index + this.count) {
            this.stringBuilder.append(character);
          }

          if (this.size == this.index) {
            if (this.stringBuilder.length() > 0) {
              if (this.object instanceof StringBuilder) {
                ((StringBuilder) this.object).append((CharSequence) this.stringBuilder);
              } else {
                this.potionEffectAccess.applyObject(
                    this.object, statusEffectAppearance, this.stringBuilder.toString());
              }

              this.stringBuilder.delete(0, this.stringBuilder.length());
            }

            if (this.object instanceof StringBuilder) {
              if (this.object2 instanceof CharSequence) {
                ((StringBuilder) this.object).append(this.object2);
              } else {
                ((StringBuilder) this.object)
                    .append(this.potionEffectAccess.getString(this.object2));
              }
            } else {
              this.potionEffectAccess.applyObject(
                  this.object, statusEffectAppearance, this.object2);
            }
          }

          this.size++;
        }
      }

      if (this.stringBuilder.length() > 0) {
        if (this.object instanceof StringBuilder) {
          ((StringBuilder) this.object).append((CharSequence) this.stringBuilder);
        } else {
          this.potionEffectAccess.applyObject(
              this.object, statusEffectAppearance, this.stringBuilder.toString());
        }

        this.stringBuilder.delete(0, this.stringBuilder.length());
      }
    }
  }
}
