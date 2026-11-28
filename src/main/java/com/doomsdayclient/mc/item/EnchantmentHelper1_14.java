package com.doomsdayclient.mc.item;

import com.doomsdayclient.mc.MinecraftBridge;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.WorldStateAdapter;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.math.MathHelper;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS1C;
import net.minecraft.obf.MC_CLASS2C;
import net.minecraft.obf.MC_CLASS5B;
import net.minecraft.obf.MC_CLASSEB;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSVB;
import net.minecraft.obf.MC_CLASSWD;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSXD;
import net.minecraft.obf.MC_CLASSZD;
import net.minecraft.obf.MC_CLASSbD;
import net.minecraft.obf.MC_CLASScD;
import net.minecraft.obf.MC_CLASSdD;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSsA;

public class EnchantmentHelper1_14 extends EnchantmentHelper {
  public MinecraftBridge minecraftBridge;
  public WorldStateAdapter worldStateAdapter;
  public FastHashMap fastHashMap = new FastHashMap();
  public ArrayList arrayList = new ArrayList(1);

  @Override
  public void setModuleManager(ModuleManager moduleManager) {
    this.minecraftBridge = moduleManager.minecraftBridge;
    this.worldStateAdapter = moduleManager.worldStateAdapter;
  }

  @Override
  public boolean matchesObject(Object item) {
    if ((item = ((MC_CLASSpA) item).MC_METHODVB()) instanceof MC_CLASSbD) {
      return true;
    } else {
      return (item instanceof MC_CLASSEB
          && ((MC_CLASSEB) item).MC_METHODOH() == MC_CLASS0A.MC_FIELDqE);
    }
  }

  @Override
  public float getFloat(Object playerEntity) {
    float total = 0.0F;
    if (playerEntity instanceof MC_CLASSGA) {
      MC_CLASSGA mcClassga = (MC_CLASSGA) playerEntity;

      for (int index = 0; index <= 4; index++) {
        MC_CLASSpA itemStack;
        if (!(itemStack = mcClassga.MC_FIELDZD.MC_METHODIH(index)).MC_METHODZF()
            && itemStack.MC_METHODVB() instanceof MC_CLASSWD) {
          MC_CLASSWD item = (MC_CLASSWD) itemStack.MC_METHODVB();
          total += this.worldStateAdapter.memberAccessorBase57.readFloat(item);
        }
      }
    }

    return total;
  }

  @Override
  public boolean supportsObject(Object itemStack) {
    MC_CLASSpA itemStack2 = (MC_CLASSpA) itemStack;
    if (this.matchesObject(itemStack2)) {
      return true;
    } else {
      return (itemStack2.MC_METHODVB() instanceof MC_CLASSZD);
    }
  }

  @Override
  public boolean containsObject(Object armorItem) {
    if (armorItem instanceof MC_CLASSWD) {
      return (((MC_CLASSWD) armorItem).MC_METHODPH() == MC_CLASScD.MC_FIELDrE);
    } else if (armorItem == MC_CLASS5B.MC_FIELDsE) {
      return true;
    } else if (armorItem == MC_CLASS5B.MC_FIELDtE) {
      return true;
    } else if (armorItem == MC_CLASS5B.MC_FIELDuE) {
      return true;
    } else if (armorItem == MC_CLASS5B.MC_FIELDvE) {
      return true;
    } else if (armorItem == MC_CLASS5B.MC_FIELDwE) {
      return true;
    } else if (armorItem == MC_CLASS5B.MC_FIELDxE) {
      return true;
    } else if (armorItem instanceof MC_CLASSbD) {
      return true;
    } else {
      return (armorItem instanceof MC_CLASSEB
          && ((MC_CLASSEB) armorItem).MC_METHODOH() == MC_CLASS0A.MC_FIELDqE);
    }
  }

  @Override
  public boolean checkObject(Object armorItem) {
    if (armorItem instanceof MC_CLASSWD) {
      return (((MC_CLASSWD) armorItem).MC_METHODPH() == MC_CLASScD.MC_FIELDyE);
    } else if (armorItem == MC_CLASS5B.MC_FIELDzE) {
      return true;
    } else if (armorItem == MC_CLASS5B.MC_FIELD1E) {
      return true;
    } else if (armorItem == MC_CLASS5B.MC_FIELD2E) {
      return true;
    } else if (armorItem == MC_CLASS5B.MC_FIELD3E) {
      return true;
    } else if (armorItem == MC_CLASS5B.MC_FIELD4E) {
      return true;
    } else {
      return (armorItem instanceof MC_CLASSZD);
    }
  }

  @Override
  public boolean isValidObject(Object armorItem) {
    if (armorItem instanceof MC_CLASSWD) {
      return (((MC_CLASSWD) armorItem).MC_METHODPH() == MC_CLASScD.MC_FIELD5E);
    } else if (armorItem == MC_CLASS5B.MC_FIELD6E) {
      return true;
    } else if (armorItem == MC_CLASS5B.MC_FIELD7E) {
      return true;
    } else if (armorItem == MC_CLASS5B.MC_FIELD8E) {
      return true;
    } else if (armorItem == MC_CLASS5B.MC_FIELD9E) {
      return true;
    } else {
      return (armorItem == MC_CLASS5B.MC_FIELD0E);
    }
  }

  @Override
  public boolean matchesObject2(Object armorItem) {
    if (armorItem instanceof MC_CLASSWD) {
      return (((MC_CLASSWD) armorItem).MC_METHODPH() == MC_CLASScD.MC_FIELD$E);
    } else if (armorItem == MC_CLASS5B.MC_FIELD_E) {
      return true;
    } else if (armorItem == MC_CLASS5B.MC_FIELDAF) {
      return true;
    } else if (armorItem == MC_CLASS5B.MC_FIELDBF) {
      return true;
    } else if (armorItem == MC_CLASS5B.MC_FIELDCF) {
      return true;
    } else {
      return (armorItem == MC_CLASS5B.MC_FIELDDF);
    }
  }

  @Override
  public boolean matchesObject3(Object value) {
    return (value == MC_CLASS5B.MC_FIELD3G);
  }

  @Override
  public float createFloat(Object itemStack, Object enchantment) {
    MC_CLASSpA itemStack2 = (MC_CLASSpA) itemStack;
    MC_CLASSrA enchantment2 = (MC_CLASSrA) enchantment;
    if (this.containsObject(itemStack2.MC_METHODVB())) {
      if (enchantment2 == MC_CLASSqA.MC_FIELDEF) {
        return 1.0F;
      }

      if (enchantment2 == MC_CLASSqA.MC_FIELDFF) {
        return 1.9F;
      }
    }

    if (this.matchesObject2(itemStack2.MC_METHODVB())) {
      if (enchantment2 == MC_CLASSqA.MC_FIELDGF) {
        return 1.5F;
      }

      if (enchantment2 == MC_CLASSqA.MC_FIELDHF) {
        return 2.5F;
      }

      if (enchantment2 == MC_CLASSqA.MC_FIELDIF) {
        return 1.15F;
      }

      if (StringTable.STR_SOUL_SPEED2.matchesString(
          MC_CLASSVB.MC_FIELDTD.MC_METHODFG(enchantment2).MC_METHOD9B())) {
        return 1.2F;
      }
    }

    this.isValidObject(itemStack2.MC_METHODVB());
    if (enchantment2 == MC_CLASSqA.MC_FIELDJF) {
      return 1.05F;
    } else if (enchantment2 == MC_CLASSqA.MC_FIELDKF) {
      return 0.1F;
    } else if (enchantment2 == MC_CLASSqA.MC_FIELDLF) {
      return 0.05F;
    } else if (enchantment2 == MC_CLASSqA.MC_FIELDMF) {
      return 1.0F;
    } else if (enchantment2 == MC_CLASSqA.MC_FIELDNF) {
      return 15.0F;
    } else if (enchantment2 == MC_CLASSqA.MC_FIELDOF) {
      return 1.0F;
    } else if (enchantment2 == MC_CLASSqA.MC_FIELDPF) {
      return 1.1F;
    } else if (enchantment2 == MC_CLASSqA.MC_FIELDQF) {
      return 1.2F;
    } else {
      return enchantment2 == MC_CLASSqA.MC_FIELDRF ? 7.0F : 0.0F;
    }
  }

  @Override
  public float getFloat(Iterable items) {
    float total = 0.0F;

    for (Object item : items) {
      MC_CLASSpA item2 = (MC_CLASSpA) item;
      total += this.findFloat(item2);
    }

    return total;
  }

  @Override
  public String getString(Object itemStack) {
    MC_CLASSpA itemStack2 = (MC_CLASSpA) itemStack;
    StringBuilder builder = new StringBuilder();
    MC_CLASS2C list;
    if (itemStack2.MC_METHODkF() != null
        && (list = itemStack2.MC_METHODkF().MC_METHODlF("Enchantments", 10)) != null) {
      for (int index = 0; index < list.MC_METHODrF(); index++) {
        MC_CLASS1C compound = list.MC_METHODmF(index);
        MC_CLASSrA mcrA;
        if ((mcrA = this.getMcrA(compound.MC_METHODnF("id"))) != null
            && mcrA.MC_METHODpF(itemStack2)) {
          short shortValue = compound.MC_METHODqF("lvl");
          builder.append(mcrA.MC_METHODQH().substring(12) + " " + shortValue + "; ");
        }
      }
    }

    return builder.toString();
  }

  public MC_CLASSrA getMcrA(String text) {
    MC_CLASSrA mcrA;
    if ((mcrA = (MC_CLASSrA) this.fastHashMap.getObject(text)) == null) {
      mcrA = (MC_CLASSrA) MC_CLASSVB.MC_FIELDTD.MC_METHODoF(new MC_CLASSXB(text));
      this.fastHashMap.createObject(text, mcrA);
    }

    return mcrA;
  }

  @Override
  public float findFloat(Object itemStack) {
    MC_CLASSpA itemStack2 = (MC_CLASSpA) itemStack;
    float total = 0.0F;
    MC_CLASS2C list;
    if (itemStack2.MC_METHODkF() != null
        && (list = itemStack2.MC_METHODkF().MC_METHODlF("Enchantments", 10)) != null) {
      for (int index = 0; index < list.MC_METHODrF(); index++) {
        MC_CLASS1C compound = list.MC_METHODmF(index);
        MC_CLASSrA mcrA;
        if ((mcrA = this.getMcrA(compound.MC_METHODnF("id"))) != null
            && mcrA.MC_METHODpF(itemStack2)) {
          short floatValue = compound.MC_METHODqF("lvl");
          total +=
              MathHelper.createFloat((float) floatValue / mcrA.MC_METHODRH(), 5.0F)
                  * this.createFloat(itemStack2, mcrA);
        }
      }
    }

    return total;
  }

  @Override
  public float createFloat(Iterable items, float damageAfterAbsorb, Object damageSource) {
    MC_CLASSXD damageSource2 = (MC_CLASSXD) damageSource;
    int total = 0;
    float total2 = 0.0F;
    Iterator iterator = items.iterator();

    while (iterator.hasNext()) {
      MC_CLASSpA item;
      if ((item = (MC_CLASSpA) iterator.next()).MC_METHODVB() instanceof MC_CLASSWD) {
        MC_CLASSWD item2 = (MC_CLASSWD) item.MC_METHODVB();
        total += item2.MC_METHODSH();
        total2 += this.worldStateAdapter.memberAccessorBase57.readFloat(item2);
      }
    }

    damageAfterAbsorb = MC_CLASSdD.MC_METHODTH(damageAfterAbsorb, total, total2);
    int enchantmentModifierDamage;
    if ((enchantmentModifierDamage = MC_CLASSsA.MC_METHODUH(items, damageSource2)) > 0) {
      damageAfterAbsorb = MC_CLASSdD.MC_METHODVH(damageAfterAbsorb, enchantmentModifierDamage);
    }

    return damageAfterAbsorb;
  }

  @Override
  public float createFloat(Object itemStack, float damageAfterAbsorb, Object damageSource) {
    MC_CLASSpA itemStack2 = (MC_CLASSpA) itemStack;
    MC_CLASSXD damageSource2 = (MC_CLASSXD) damageSource;
    if (itemStack2.MC_METHODVB() instanceof MC_CLASSWD) {
      MC_CLASSWD item;
      int damageReduceAmount = (item = (MC_CLASSWD) itemStack2.MC_METHODVB()).MC_METHODSH();
      damageAfterAbsorb =
          MC_CLASSdD.MC_METHODTH(
              damageAfterAbsorb,
              damageReduceAmount,
              this.worldStateAdapter.memberAccessorBase57.readFloat(item));
    }

    this.arrayList.clear();
    this.arrayList.add(itemStack2);
    int enchantmentModifierDamage;
    if ((enchantmentModifierDamage = MC_CLASSsA.MC_METHODUH(this.arrayList, damageSource2)) > 0) {
      damageAfterAbsorb = MC_CLASSdD.MC_METHODVH(damageAfterAbsorb, enchantmentModifierDamage);
    }

    return damageAfterAbsorb;
  }
}
