package com.doomsdayclient.mc.item;

import com.doomsdayclient.mc.MinecraftBridge;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.MovementStateAdapter;
import com.doomsdayclient.util.math.MathHelper;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASS0C;
import net.minecraft.obf.MC_CLASS5C;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASS8C;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSFB;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASS_C;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSoC;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSpC;
import net.minecraft.obf.MC_CLASSrD;
import net.minecraft.obf.MC_CLASSyB;

public class EnchantmentHelper1_13 extends EnchantmentHelper {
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
  public MovementStateAdapter movementStateAdapter;
  public ArrayList arrayList = new ArrayList(1);

  @Override
  public void setModuleManager(ModuleManager moduleManager) {
    this.minecraftBridge = moduleManager.minecraftBridge;
    this.movementStateAdapter = moduleManager.movementStateAdapter;
  }

  @Override
  public boolean matchesObject(Object item) {
    if ((item = ((MC_CLASSmA) item).MC_METHODXB()) instanceof MC_CLASS0C) {
      return true;
    } else {
      return (item instanceof MC_CLASSCB
          && ((MC_CLASSCB) item).MC_METHODJG() == MC_CLASSFB.MC_FIELDPE);
    }
  }

  @Override
  public float getFloat(Object entityLiving) {
    return (float) ((MC_CLASSRD) entityLiving).MC_METHODxH(MC_CLASSrD.MC_FIELDTG).MC_METHODyH();
  }

  @Override
  public boolean supportsObject(Object itemStack) {
    MC_CLASSmA itemStack2 = (MC_CLASSmA) itemStack;
    if (this.matchesObject(itemStack2)) {
      return true;
    } else {
      return (itemStack2.MC_METHODXB() instanceof MC_CLASS8C);
    }
  }

  @Override
  public boolean containsObject(Object itemArmor) {
    if (itemArmor instanceof MC_CLASS5C) {
      return (((MC_CLASS5C) itemArmor).MC_METHODKG() == C.MC_FIELDQE);
    } else if (itemArmor == MC_CLASSyB.MC_FIELDRE) {
      return true;
    } else if (itemArmor == MC_CLASSyB.MC_FIELDSE) {
      return true;
    } else if (itemArmor == MC_CLASSyB.MC_FIELDTE) {
      return true;
    } else if (itemArmor == MC_CLASSyB.MC_FIELDUE) {
      return true;
    } else if (itemArmor == MC_CLASSyB.MC_FIELDVE) {
      return true;
    } else if (itemArmor == MC_CLASSyB.MC_FIELDWE) {
      return true;
    } else if (itemArmor instanceof MC_CLASS0C) {
      return true;
    } else {
      return (itemArmor instanceof MC_CLASSCB
          && ((MC_CLASSCB) itemArmor).MC_METHODJG() == MC_CLASSFB.MC_FIELDPE);
    }
  }

  @Override
  public boolean checkObject(Object itemArmor) {
    if (itemArmor instanceof MC_CLASS5C) {
      return (((MC_CLASS5C) itemArmor).MC_METHODKG() == C.MC_FIELDXE);
    } else if (itemArmor == MC_CLASSyB.MC_FIELDYE) {
      return true;
    } else if (itemArmor == MC_CLASSyB.MC_FIELDZE) {
      return true;
    } else if (itemArmor == MC_CLASSyB.MC_FIELDaE) {
      return true;
    } else if (itemArmor == MC_CLASSyB.MC_FIELDbE) {
      return true;
    } else if (itemArmor == MC_CLASSyB.MC_FIELDcE) {
      return true;
    } else {
      return (itemArmor instanceof MC_CLASS8C);
    }
  }

  @Override
  public boolean isValidObject(Object itemArmor) {
    if (itemArmor instanceof MC_CLASS5C) {
      return (((MC_CLASS5C) itemArmor).MC_METHODKG() == C.MC_FIELDdE);
    } else if (itemArmor == MC_CLASSyB.MC_FIELDeE) {
      return true;
    } else if (itemArmor == MC_CLASSyB.MC_FIELDfE) {
      return true;
    } else if (itemArmor == MC_CLASSyB.MC_FIELDgE) {
      return true;
    } else if (itemArmor == MC_CLASSyB.MC_FIELDhE) {
      return true;
    } else {
      return (itemArmor == MC_CLASSyB.MC_FIELDiE);
    }
  }

  @Override
  public boolean matchesObject2(Object itemArmor) {
    if (itemArmor instanceof MC_CLASS5C) {
      return (((MC_CLASS5C) itemArmor).MC_METHODKG() == C.MC_FIELDjE);
    } else if (itemArmor == MC_CLASSyB.MC_FIELDkE) {
      return true;
    } else if (itemArmor == MC_CLASSyB.MC_FIELDlE) {
      return true;
    } else if (itemArmor == MC_CLASSyB.MC_FIELDmE) {
      return true;
    } else if (itemArmor == MC_CLASSyB.MC_FIELDnE) {
      return true;
    } else {
      return (itemArmor == MC_CLASSyB.MC_FIELDoE);
    }
  }

  @Override
  public boolean matchesObject3(Object value) {
    return (value == MC_CLASSyB.MC_FIELD7F);
  }

  @Override
  public float createFloat(Object itemStack, Object enchantment) {
    MC_CLASSmA itemStack2 = (MC_CLASSmA) itemStack;
    MC_CLASSoA enchantment2 = (MC_CLASSoA) enchantment;
    if (this.containsObject(itemStack2.MC_METHODXB())) {
      if (enchantment2 == MC_CLASSnA.MC_FIELDpE) {
        return 1.0F;
      }

      if (enchantment2 == MC_CLASSnA.MC_FIELDqE) {
        return 1.9F;
      }
    }

    if (this.matchesObject2(itemStack2.MC_METHODXB())) {
      if (enchantment2 == MC_CLASSnA.MC_FIELDrE) {
        return 1.5F;
      }

      if (enchantment2 == MC_CLASSnA.MC_FIELDsE) {
        return 2.5F;
      }

      if (enchantment2 == MC_CLASSnA.MC_FIELDtE) {
        return 1.15F;
      }
    }

    this.isValidObject(itemStack2.MC_METHODXB());
    if (enchantment2 == MC_CLASSnA.MC_FIELDuE) {
      return 1.05F;
    } else if (enchantment2 == MC_CLASSnA.MC_FIELDvE) {
      return 0.1F;
    } else if (enchantment2 == MC_CLASSnA.MC_FIELDwE) {
      return 0.05F;
    } else if (enchantment2 == MC_CLASSnA.MC_FIELDxE) {
      return 1.0F;
    } else if (enchantment2 == MC_CLASSnA.MC_FIELDyE) {
      return 15.0F;
    } else if (enchantment2 == MC_CLASSnA.MC_FIELDzE) {
      return 1.0F;
    } else if (enchantment2 == MC_CLASSnA.MC_FIELD1E) {
      return 1.1F;
    } else if (enchantment2 == MC_CLASSnA.MC_FIELD2E) {
      return 1.2F;
    } else {
      return enchantment2 == MC_CLASSnA.MC_FIELD3E ? 7.0F : 0.0F;
    }
  }

  @Override
  public float getFloat(Iterable items) {
    float total = 0.0F;

    for (Object item : items) {
      MC_CLASSmA item2 = (MC_CLASSmA) item;
      total += this.findFloat(item2);
    }

    return total;
  }

  @Override
  public String getString(Object itemStack) {
    MC_CLASSmA itemStack2 = (MC_CLASSmA) itemStack;
    StringBuilder builder = new StringBuilder();
    MC_CLASSpC list;
    if (itemStack2.MC_METHODzE() != null
        && (list = itemStack2.MC_METHODzE().MC_METHOD1E("Enchantments", 10)) != null) {
      for (int index = 0; index < list.MC_METHOD6E(); index++) {
        MC_CLASSoC compound;
        MC_CLASSoA enchantmentByID;
        if ((enchantmentByID =
                    MC_CLASSoA.MC_METHOD4E((compound = list.MC_METHOD2E(index)).MC_METHOD3E("id")))
                != null
            && enchantmentByID.MC_METHOD5E(itemStack2)) {
          short shortValue = compound.MC_METHOD3E("lvl");
          builder.append(enchantmentByID.MC_METHODLG().substring(12) + " " + shortValue + "; ");
        }
      }
    }

    return builder.toString();
  }

  @Override
  public float findFloat(Object itemStack) {
    MC_CLASSmA itemStack2 = (MC_CLASSmA) itemStack;
    float total = 0.0F;
    MC_CLASSpC list;
    if (itemStack2.MC_METHODzE() != null
        && (list = itemStack2.MC_METHODzE().MC_METHOD1E("Enchantments", 10)) != null) {
      for (int index = 0; index < list.MC_METHOD6E(); index++) {
        MC_CLASSoC compound;
        MC_CLASSoA enchantmentByID;
        if ((enchantmentByID =
                    MC_CLASSoA.MC_METHOD4E((compound = list.MC_METHOD2E(index)).MC_METHOD3E("id")))
                != null
            && enchantmentByID.MC_METHOD5E(itemStack2)) {
          short floatValue = compound.MC_METHOD3E("lvl");
          total +=
              MathHelper.createFloat((float) floatValue / enchantmentByID.MC_METHODMG(), 5.0F)
                  * this.createFloat(itemStack2, enchantmentByID);
        }
      }
    }

    return total;
  }

  @Override
  public float createFloat(Iterable items, float damageAfterAbsorb, Object damageSource) {
    MC_CLASS6C damageSource2 = (MC_CLASS6C) damageSource;
    int total = 0;
    float total2 = 0.0F;
    Iterator iterator = items.iterator();

    while (iterator.hasNext()) {
      MC_CLASSmA item;
      if ((item = (MC_CLASSmA) iterator.next()).MC_METHODXB() instanceof MC_CLASS5C) {
        MC_CLASS5C item2 = (MC_CLASS5C) item.MC_METHODXB();
        total += item2.MC_METHODNG();
        total2 += this.movementStateAdapter.memberAccessorBase20.readFloat(item2);
      }
    }

    damageAfterAbsorb = MC_CLASS_C.MC_METHODOG(damageAfterAbsorb, total, total2);
    int enchantmentModifierDamage;
    if ((enchantmentModifierDamage = MC_CLASSpA.MC_METHODPG(items, damageSource2)) > 0) {
      damageAfterAbsorb = MC_CLASS_C.MC_METHODQG(damageAfterAbsorb, enchantmentModifierDamage);
    }

    return damageAfterAbsorb;
  }

  @Override
  public float createFloat(Object itemStack, float damageAfterAbsorb, Object damageSource) {
    MC_CLASSmA itemStack2 = (MC_CLASSmA) itemStack;
    MC_CLASS6C damageSource2 = (MC_CLASS6C) damageSource;
    if (itemStack2.MC_METHODXB() instanceof MC_CLASS5C) {
      MC_CLASS5C item;
      int damageReduceAmount = (item = (MC_CLASS5C) itemStack2.MC_METHODXB()).MC_METHODNG();
      damageAfterAbsorb =
          MC_CLASS_C.MC_METHODOG(
              damageAfterAbsorb,
              damageReduceAmount,
              this.movementStateAdapter.memberAccessorBase20.readFloat(item));
    }

    this.arrayList.clear();
    this.arrayList.add(itemStack2);
    int enchantmentModifierDamage;
    if ((enchantmentModifierDamage = MC_CLASSpA.MC_METHODPG(this.arrayList, damageSource2)) > 0) {
      damageAfterAbsorb = MC_CLASS_C.MC_METHODQG(damageAfterAbsorb, enchantmentModifierDamage);
    }

    return damageAfterAbsorb;
  }
}
