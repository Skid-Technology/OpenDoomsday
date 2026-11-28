package com.doomsdayclient.mc.effect;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.StringTable;

public abstract class PotionEffectAccess {
  private static final PotionEffectAccess POTION_EFFECT_ACCESS = getPotionEffectAccess();
  private static StatusEffectAppearanceHandler statusEffectAppearanceHand =
      new StatusEffectAppearanceHandler((byte) 0);
  public final StatusEffectAppearance statusEffectAppearance = new StatusEffectAppearance();

  public static PotionEffectAccess getPotionEffectAccess() {
    try {
      MinecraftVersion minecraftVersion = MinecraftVersion.minecraftVersion;
      PotionEffectAccess potionEffectAccess = null;
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_8, minecraftVersion, MinecraftVersion.V1_8_9)) {
        potionEffectAccess =
            (PotionEffectAccess) Reflector.getObject(PotionEffectAccess1_8_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_9, minecraftVersion, MinecraftVersion.V1_12_2)) {
        potionEffectAccess = (PotionEffectAccess) Reflector.getObject(PotionEffectAccess1_9.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_13, minecraftVersion, MinecraftVersion.V1_13_2)) {
        potionEffectAccess = (PotionEffectAccess) Reflector.getObject(PotionEffectAccess1_13.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_14, minecraftVersion, MinecraftVersion.V1_14_4)) {
        potionEffectAccess = (PotionEffectAccess) Reflector.getObject(PotionEffectAccess1_14.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_15, minecraftVersion, MinecraftVersion.V1_15_2)) {
        potionEffectAccess = (PotionEffectAccess) Reflector.getObject(PotionEffectAccess1_15.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16, minecraftVersion, MinecraftVersion.V1_16_1)) {
        potionEffectAccess = (PotionEffectAccess) Reflector.getObject(PotionEffectAccess1_16.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_16_2, minecraftVersion, MinecraftVersion.V1_16_5)) {
        potionEffectAccess =
            (PotionEffectAccess) Reflector.getObject(PotionEffectAccess1_16_2.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17, minecraftVersion, MinecraftVersion.V1_17_1)) {
        potionEffectAccess = (PotionEffectAccess) Reflector.getObject(PotionEffectAccess1_17.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18, minecraftVersion, MinecraftVersion.V1_18_2)) {
        potionEffectAccess = (PotionEffectAccess) Reflector.getObject(PotionEffectAccess1_18.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19, minecraftVersion, MinecraftVersion.V1_19_2)) {
        potionEffectAccess = (PotionEffectAccess) Reflector.getObject(PotionEffectAccess1_19.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_3, minecraftVersion, MinecraftVersion.V1_19_3)) {
        potionEffectAccess =
            (PotionEffectAccess) Reflector.getObject(PotionEffectAccess1_19_3.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19_4, minecraftVersion, MinecraftVersion.V1_19_4)) {
        potionEffectAccess =
            (PotionEffectAccess) Reflector.getObject(PotionEffectAccess1_19_4.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20, minecraftVersion, MinecraftVersion.V1_20_1)) {
        potionEffectAccess = (PotionEffectAccess) Reflector.getObject(PotionEffectAccess1_20.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_2, minecraftVersion, MinecraftVersion.V1_20_2)) {
        potionEffectAccess =
            (PotionEffectAccess) Reflector.getObject(PotionEffectAccess1_20_2.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_20_3, minecraftVersion, MinecraftVersion.V1_21_8)) {
        potionEffectAccess =
            (PotionEffectAccess) Reflector.getObject(PotionEffectAccess1_20_3.class);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_9, minecraftVersion, MinecraftVersion.V26_3)) {
        potionEffectAccess =
            (PotionEffectAccess) Reflector.getObject(PotionEffectAccess1_21_9.class);
      }

      return potionEffectAccess;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      ClientLog.setClassRef(PotionEffectAccess.class);
      ClientLog.applyThrowable(noClassDefFoundError);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  public abstract Object getObject(String text);

  public abstract PotionEffectAccess getPotionEffectAccess(Object value);

  public abstract void setStatusEffectConsum(StatusEffectConsumer statusEffectConsum);

  public abstract Object getObject(Object value);

  public abstract void applyObject(Object value, int intValue, String text);

  public abstract void applyObject(
      Object value, StatusEffectAppearance statusEffectAppearance2, String text);

  public abstract void applyObject(
      Object value, StatusEffectAppearance statusEffectAppearance2, Object value2);

  public abstract boolean matchesObject(Object value, Object value2);

  public abstract boolean matchesObject(Object value);

  public abstract int getInt(Object value);

  public static boolean supportsObject(Object value, Object value2) {
    return POTION_EFFECT_ACCESS.matchesObject(value, value2);
  }

  public static boolean supportsObject(Object value) {
    return POTION_EFFECT_ACCESS.matchesObject(value);
  }

  public static int findInt(Object value) {
    return POTION_EFFECT_ACCESS.getInt(value);
  }

  public String getString(Object value) {
    throw new ClientRuntimeException(StringTable.STR_NOT_IMPLEMENTED);
  }

  public String findString(Object string2) {
    if (!(string2 instanceof String)) {
      this.getPotionEffectAccess(string2);
      return this.getString();
    } else {
      String string = (String) string2;
      StringBuilder builder = new StringBuilder();
      int count;
      if ((count = string.length()) == 0) {
        return string;
      } else {
        for (int index = 0; index < count; index++) {
          char character;
          if ((character = string.charAt(index)) == 167 && index + 1 < string.length()) {
            index++;
          } else {
            builder.append(character);
          }
        }

        return builder.toString();
      }
    }
  }

  public String getString() {
    statusEffectAppearanceHand.stringBuilder = new StringBuilder();
    this.setStatusEffectConsum(statusEffectAppearanceHand);
    return statusEffectAppearanceHand.stringBuilder.toString();
  }

  public Object createObject(Object text, String text2, Object value) {
    if (text instanceof String) {
      int intValue;
      if ((intValue = this.findString(text).indexOf(text2)) < 0) {
        return null;
      } else {
        StringBuilder builder = new StringBuilder();
        new StatusEffectAppearanceAdapter(this, builder, value, intValue, text2.length())
            .applyString((String) text, this.statusEffectAppearance);
        return builder.toString();
      }
    } else {
      this.getPotionEffectAccess(text);
      return this.createObject(text2, value);
    }
  }

  public Object createObject(String text, Object value) {
    int intValue;
    if ((intValue = this.getString().indexOf(text)) < 0) {
      return null;
    } else {
      Object value2 = this.getObject("");
      StatusEffectAppearanceAdapter statusEffectAppearanceAdapter =
          new StatusEffectAppearanceAdapter(this, value2, value, intValue, text.length());
      this.setStatusEffectConsum(statusEffectAppearanceAdapter);
      return value2;
    }
  }
}
