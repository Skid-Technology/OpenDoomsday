package com.doomsdayclient.mc.block;

import com.doomsdayclient.mc.effect.PotionEffectAccess;

public final class EffectColorQuery {
  public String string;
  public String string2;
  public Object object;
  public Object object2;
  public Object object3;
  public String string3;
  public String string4;

  @Override
  public final int hashCode() {
    int hash =
        31
            + (PotionEffectAccess.supportsObject(this.object)
                ? PotionEffectAccess.findInt(this.object)
                : java.util.Objects.hashCode(this.object));
    hash =
        31 * hash
            + (PotionEffectAccess.supportsObject(this.object2)
                ? PotionEffectAccess.findInt(this.object2)
                : java.util.Objects.hashCode(this.object2));
    hash = 31 * hash + java.util.Objects.hashCode(this.object3);
    hash = 31 * hash + java.util.Objects.hashCode(this.string);
    hash = 31 * hash + java.util.Objects.hashCode(this.string3);
    hash = 31 * hash + java.util.Objects.hashCode(this.string4);
    return 31 * hash + java.util.Objects.hashCode(this.string2);
  }

  @Override
  public final boolean equals(Object other2) {
    if (this == other2) {
      return true;
    } else if (other2 == null) {
      return false;
    } else if (this.getClass() != other2.getClass()) {
      return false;
    } else {
      EffectColorQuery other = (EffectColorQuery) other2;
      if (this.object == null) {
        if (other.object != null) {
          return false;
        }
      } else if (!this.object.equals(other.object)) {
        return false;
      }

      if (this.object2 == null) {
        if (other.object2 != null) {
          return false;
        }
      } else if (!this.object2.equals(other.object2)) {
        return false;
      }

      if (this.object3 == null) {
        if (other.object3 != null) {
          return false;
        }
      } else if (!this.object3.equals(other.object3)) {
        return false;
      }

      if (this.string == null) {
        if (other.string != null) {
          return false;
        }
      } else if (!this.string.equals(other.string)) {
        return false;
      }

      if (this.string3 == null) {
        if (other.string3 != null) {
          return false;
        }
      } else if (!this.string3.equals(other.string3)) {
        return false;
      }

      if (this.string4 == null) {
        if (other.string4 != null) {
          return false;
        }
      } else if (!this.string4.equals(other.string4)) {
        return false;
      }

      if (this.string2 == null) {
        if (other.string2 != null) {
          return false;
        }
      } else if (!this.string2.equals(other.string2)) {
        return false;
      }

      return true;
    }
  }
}
