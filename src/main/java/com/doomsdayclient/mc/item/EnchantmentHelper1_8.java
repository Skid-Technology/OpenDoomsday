package com.doomsdayclient.mc.item;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.mc.MinecraftBridge;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.CombatStateAdapter;
import com.doomsdayclient.util.math.MathHelper;
import java.util.ArrayList;
import net.minecraft.obf.MC_CLASSAB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSNA;
import net.minecraft.obf.MC_CLASSYC;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSbA;
import net.minecraft.obf.MC_CLASScC;
import net.minecraft.obf.MC_CLASSdC;
import net.minecraft.obf.MC_CLASSqC;
import net.minecraft.obf.MC_CLASSrC;
import net.minecraft.obf.MC_CLASSsA;
import net.minecraft.obf.MC_CLASStA;
import net.minecraft.obf.MC_CLASStC;

public class EnchantmentHelper1_8 extends EnchantmentHelper {
  public static final int INDEX = 6;
  public static final int COUNT = 5;
  public static final int SIZE = 8;
  public static final int LENGTH = 2;
  public static final int CAPACITY = 9;
  public static final int OFFSET = 3;
  public static final int DELAY = 71;
  public static final int TICKS = 10;
  public static final int COLOR = 1;
  public static final int WIDTH = 70;
  public static final int HEIGHT = 4;
  public static final int X = 0;
  public static final int Y = 7;
  public static final int Z = 34;
  public MinecraftBridge minecraftBridge;
  public CombatStateAdapter combatStateAdapter;
  public boolean enabled;
  public ArrayList arrayList = new ArrayList(1);
  public MC_CLASSbA mcbA;

  @Override
  public void setModuleManager(ModuleManager moduleManager) {
    this.minecraftBridge = moduleManager.minecraftBridge;
    this.combatStateAdapter = moduleManager.combatStateAdapter;
    this.enabled =
        MinecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_8,
            moduleManager.doomsDay.clientState.minecraftVersion,
            MinecraftVersion.V1_8_9);
  }

  @Override
  public float createFloat(Object itemStack, Object value) {
    MC_CLASSaA itemStack2 = (MC_CLASSaA) itemStack;

    int intValue = this.minecraftBridge.itemCooldownQuery.getInt(value);
    if (this.containsObject(itemStack2.MC_METHODvA())) {
      if (intValue == 6) {
        return 1.0F;
      }

      if (intValue == 5) {
        return 1.9F;
      }
    }

    if (this.matchesObject2(itemStack2.MC_METHODvA())) {
      if (intValue == 8) {
        return 1.5F;
      }

      if (intValue == 2) {
        return 2.5F;
      }

      if (intValue == 9) {
        return 1.15F;
      }
    }

    this.isValidObject(itemStack2.MC_METHODvA());
    if (intValue == 3) {
      return 1.05F;
    } else if (intValue == 71) {
      return 0.1F;
    } else if (intValue == 10) {
      return 0.05F;
    } else if (intValue == 1) {
      return 1.0F;
    } else if (intValue == 70) {
      return 15.0F;
    } else if (intValue == 4) {
      return 1.0F;
    } else if (intValue == 0) {
      return 1.1F;
    } else if (intValue == 7) {
      return 1.2F;
    } else {
      return intValue == 34 ? 7.0F : 0.0F;
    }
  }

  @Override
  public float getFloat(Iterable items) {
    float total = 0.0F;

    for (Object item : items) {
      MC_CLASSaA item2 = (MC_CLASSaA) item;
      total += this.findFloat(item2);
    }

    return total;
  }

  @Override
  public String getString(Object itemStack) {
    MC_CLASSaA itemStack2 = (MC_CLASSaA) itemStack;
    StringBuilder builder = new StringBuilder();
    MC_CLASScC tagCompound;
    MC_CLASSdC tagList;
    if ((tagCompound = itemStack2.MC_METHODtE()) != null
        && (tagList = tagCompound.MC_METHODuE("ench", 10)) != null) {
      for (int index = 0; index < tagList.MC_METHODyE(); index++) {
        MC_CLASScC compoundTagAt;
        short shortValue = (compoundTagAt = tagList.MC_METHODvE(index)).MC_METHODwE("id");
        MC_CLASSsA enchantment;
        if ((enchantment =
                    (MC_CLASSsA) this.minecraftBridge.itemCooldownQuery.getObject(shortValue))
                != null
            && enchantment.MC_METHODxE(itemStack2)) {
          short shortValue2 = compoundTagAt.MC_METHODwE("lvl");
          builder.append(enchantment.MC_METHODzE().substring(12) + " " + shortValue2 + "; ");
        }
      }
    }

    return builder.toString();
  }

  @Override
  public float findFloat(Object itemStack) {
    MC_CLASSaA itemStack2 = (MC_CLASSaA) itemStack;
    if (this.matchesObject4(itemStack2)) {
      return 0.0F;
    } else {
      float total = 0.0F;
      MC_CLASScC tagCompound;
      MC_CLASSdC tagList;
      if ((tagCompound = itemStack2.MC_METHODtE()) != null
          && (tagList = tagCompound.MC_METHODuE("ench", 10)) != null) {
        for (int index = 0; index < tagList.MC_METHODyE(); index++) {
          MC_CLASScC compoundTagAt;
          short shortValue = (compoundTagAt = tagList.MC_METHODvE(index)).MC_METHODwE("id");
          MC_CLASSsA enchantment;
          if ((enchantment =
                      (MC_CLASSsA) this.minecraftBridge.itemCooldownQuery.getObject(shortValue))
                  != null
              && enchantment.MC_METHODxE(itemStack2)) {
            short floatValue = compoundTagAt.MC_METHODwE("lvl");
            total +=
                MathHelper.createFloat((float) floatValue / enchantment.MC_METHOD1F(), 5.0F)
                    * this.createFloat(itemStack2, enchantment);
          }
        }
      }

      return total;
    }
  }

  @Override
  public float getFloat(Object entityPlayer) {
    float total = 0.0F;
    if (entityPlayer instanceof MC_CLASSNA) {
      MC_CLASSNA mcClassna = (MC_CLASSNA) entityPlayer;

      for (int index = 0; index < 4; index++) {
        MC_CLASSaA itemStack = mcClassna.MC_FIELDID.MC_METHODwF(index);
        if (!this.matchesObject4(itemStack) && itemStack.MC_METHODvA() instanceof MC_CLASSrC) {
          MC_CLASSrC item = (MC_CLASSrC) itemStack.MC_METHODvA();
          total += this.getFloat(item);
        }
      }
    }

    return total;
  }

  @Override
  public float createFloat(Iterable items, float floatValue, Object damageSource) {
    MC_CLASSqC damageSource2 = (MC_CLASSqC) damageSource;
    int total = 0;
    float total2 = 0.0F;

    for (Object item : items) {
      MC_CLASSaA item2 = (MC_CLASSaA) item;
      if (!this.matchesObject4(item2) && item2.MC_METHODvA() instanceof MC_CLASSrC) {
        MC_CLASSrC item3 = (MC_CLASSrC) item2.MC_METHODvA();
        total += item3.MC_FIELDbE;
        total2 += this.getFloat(item3);
      }
    }

    floatValue = this.createFloat(floatValue, total, total2);
    int intValue;
    if ((intValue = this.createInt(items, damageSource2)) > 0) {
      if (this.enabled) {
        Object value = this.combatStateAdapter.memberAccessorBase24.readObject(MC_CLASStA.class);
        intValue =
            ((intValue = this.combatStateAdapter.memberAccessorBase25.readInt(value)) + 1) / 2
                + intValue / 4
                + 1;
      }

      floatValue = this.createFloat(floatValue, intValue);
    }

    return floatValue;
  }

  @Override
  public float createFloat(Object minecraftValue2, float floatValue, Object damageSource) {
    MC_CLASSaA minecraftValue = (MC_CLASSaA) minecraftValue2;
    MC_CLASSqC damageSource2 = (MC_CLASSqC) damageSource;
    if (!this.matchesObject4(minecraftValue)
        && minecraftValue.MC_METHODvA() instanceof MC_CLASSrC) {
      MC_CLASSrC item;
      int damageReduceAmount = (item = (MC_CLASSrC) minecraftValue.MC_METHODvA()).MC_FIELDbE;
      floatValue = this.createFloat(floatValue, damageReduceAmount, this.getFloat(item));
    }

    this.arrayList.clear();
    this.arrayList.add(minecraftValue);
    int intValue;
    if ((intValue = this.createInt(this.arrayList, damageSource2)) > 0) {
      if (this.enabled) {
        Object value = this.combatStateAdapter.memberAccessorBase24.readObject(MC_CLASStA.class);
        int intValue2;
        intValue =
            ((intValue2 = this.combatStateAdapter.memberAccessorBase25.readInt(value)) + 1) / 2
                + intValue2 / 4
                + 1;
      }

      floatValue = this.createFloat(floatValue, intValue);
    }

    return floatValue;
  }

  @Override
  public boolean matchesObject(Object minecraftValue2) {
    MC_CLASSaA minecraftValue = (MC_CLASSaA) minecraftValue2;
    if (this.matchesObject4(minecraftValue)) {
      return false;
    } else {
      MC_CLASSbA item;
      if ((item = minecraftValue.MC_METHODvA()) instanceof MC_CLASStC) {
        return true;
      } else {
        return (item instanceof MC_CLASSAB
            && ((MC_CLASSAB) item).MC_METHODzF() == MC_CLASSDB.MC_FIELDGE);
      }
    }
  }

  @Override
  public boolean supportsObject(Object minecraftValue2) {
    MC_CLASSaA minecraftValue = (MC_CLASSaA) minecraftValue2;
    if (this.matchesObject4(minecraftValue)) {
      return false;
    } else if (this.matchesObject(minecraftValue)) {
      return true;
    } else {
      MC_CLASSbA item = minecraftValue.MC_METHODvA();
      return (this.matchesObject3(item));
    }
  }

  @Override
  public boolean containsObject(Object item) {
    MC_CLASSbA itemBlock = (MC_CLASSbA) item;
    if (this.minecraftBridge.attackCooldownCalculator.matchesObject(itemBlock)) {
      return true;
    } else if (itemBlock == MC_CLASSYC.MC_FIELDHE) {
      return true;
    } else if (itemBlock == MC_CLASSYC.MC_FIELDIE) {
      return true;
    } else if (itemBlock == MC_CLASSYC.MC_FIELDJE) {
      return true;
    } else if (itemBlock == MC_CLASSYC.MC_FIELDKE) {
      return true;
    } else if (itemBlock == MC_CLASSYC.MC_FIELDLE) {
      return true;
    } else if (itemBlock instanceof MC_CLASStC) {
      return true;
    } else {
      return (itemBlock instanceof MC_CLASSAB
          && ((MC_CLASSAB) itemBlock).MC_METHODzF() == MC_CLASSDB.MC_FIELDGE);
    }
  }

  @Override
  public boolean checkObject(Object item) {
    MC_CLASSbA item2 = (MC_CLASSbA) item;
    if (this.minecraftBridge.attackCooldownCalculator.supportsObject(item2)) {
      return true;
    } else if (item2 == MC_CLASSYC.MC_FIELDME) {
      return true;
    } else if (item2 == MC_CLASSYC.MC_FIELDNE) {
      return true;
    } else if (item2 == MC_CLASSYC.MC_FIELDOE) {
      return true;
    } else if (item2 == MC_CLASSYC.MC_FIELDPE) {
      return true;
    } else if (item2 == MC_CLASSYC.MC_FIELDQE) {
      return true;
    } else {
      return (this.matchesObject3(item2));
    }
  }

  @Override
  public boolean isValidObject(Object item) {
    MC_CLASSbA item2 = (MC_CLASSbA) item;
    if (this.minecraftBridge.attackCooldownCalculator.containsObject(item2)) {
      return true;
    } else if (item2 == MC_CLASSYC.MC_FIELDRE) {
      return true;
    } else if (item2 == MC_CLASSYC.MC_FIELDSE) {
      return true;
    } else if (item2 == MC_CLASSYC.MC_FIELDTE) {
      return true;
    } else if (item2 == MC_CLASSYC.MC_FIELDUE) {
      return true;
    } else {
      return (item2 == MC_CLASSYC.MC_FIELDVE);
    }
  }

  @Override
  public boolean matchesObject2(Object item) {
    MC_CLASSbA item2 = (MC_CLASSbA) item;
    if (this.minecraftBridge.attackCooldownCalculator.checkObject(item2)) {
      return true;
    } else if (item2 == MC_CLASSYC.MC_FIELDWE) {
      return true;
    } else if (item2 == MC_CLASSYC.MC_FIELDXE) {
      return true;
    } else if (item2 == MC_CLASSYC.MC_FIELDYE) {
      return true;
    } else if (item2 == MC_CLASSYC.MC_FIELDZE) {
      return true;
    } else {
      return (item2 == MC_CLASSYC.MC_FIELDaE);
    }
  }

  @Override
  public boolean matchesObject3(Object item) {
    MC_CLASSbA mcbA2 = (MC_CLASSbA) item;
    if (this.mcbA != null) {
      return (this.mcbA == mcbA2);
    } else if (MC_CLASSbA.MC_METHOD2F(mcbA2) == 443) {
      this.mcbA = mcbA2;
      return true;
    } else {
      return false;
    }
  }

  public float createFloat(float floatValue, float floatValue2, float floatValue3) {
    return this.minecraftBridge.weaponSwingSpeedHelper.createFloat(
        floatValue, floatValue2, floatValue3);
  }

  public float createFloat(float floatValue, float floatValue2) {
    return this.minecraftBridge.weaponSwingSpeedHelper.createFloat(floatValue, floatValue2);
  }

  public int createInt(Iterable items, MC_CLASSqC damageSource) {
    return this.minecraftBridge.itemCooldownQuery.createInt(items, damageSource);
  }

  public float getFloat(MC_CLASSrC itemArmor) {
    return this.minecraftBridge.attackCooldownCalculator.getFloat(itemArmor);
  }

  public boolean matchesObject4(Object value) {
    return this.minecraftBridge.minecraftGameBridge.matchesObject8(value);
  }
}
