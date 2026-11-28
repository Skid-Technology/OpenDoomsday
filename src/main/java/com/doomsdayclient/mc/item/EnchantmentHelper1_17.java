package com.doomsdayclient.mc.item;

import com.doomsdayclient.mc.MinecraftBridge;
import com.doomsdayclient.mc.block.BlockPosAccess;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.world.WorldChunkBlockAccess;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.helper.ClientSessionStateAdapter;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastHashMap;
import com.doomsdayclient.util.math.MathHelper;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS6C;
import net.minecraft.obf.MC_CLASSND;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASSVF;
import net.minecraft.obf.MC_CLASSWD;
import net.minecraft.obf.MC_CLASSYG;
import net.minecraft.obf.MC_CLASSZG;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASSfE;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSzF;

public class EnchantmentHelper1_17 extends EnchantmentHelper {
  public MinecraftBridge minecraftBridge;
  public ClientSessionStateAdapter clientSessionStateAdapter;
  public FastHashMap fastHashMap = new FastHashMap();
  public FastHashMap fastHashMap2 = new FastHashMap();
  public ArrayList arrayList = new ArrayList(1);

  @Override
  public void setModuleManager(ModuleManager moduleManager) {
    this.minecraftBridge = moduleManager.minecraftBridge;
    this.clientSessionStateAdapter = moduleManager.clientSessionStateAdapter;
  }

  @Override
  public float getFloat(Object player) {
    float total = 0.0F;
    if (player instanceof MC_CLASSkA) {
      MC_CLASSkA mC_CLASSkA = (MC_CLASSkA) player;
      MC_CLASS_A itemStack;
      if (!(itemStack = (MC_CLASS_A) this.minecraftBridge.minecraftGameBridge.getObject(mC_CLASSkA))
              .MC_METHODHC()
          && this.minecraftBridge.minecraftGameBridge.isValidObject(itemStack)) {
        total = 0.0F + BlockPosAccess.lookupFloat(itemStack);
      }

      if (!(itemStack =
                  (MC_CLASS_A) this.minecraftBridge.minecraftGameBridge.findObject(mC_CLASSkA))
              .MC_METHODHC()
          && this.minecraftBridge.minecraftGameBridge.isValidObject(itemStack)) {
        total += BlockPosAccess.lookupFloat(itemStack);
      }

      if (!(itemStack =
                  (MC_CLASS_A) this.minecraftBridge.minecraftGameBridge.fromObject(mC_CLASSkA))
              .MC_METHODHC()
          && this.minecraftBridge.minecraftGameBridge.isValidObject(itemStack)) {
        total += BlockPosAccess.lookupFloat(itemStack);
      }

      if (!(itemStack =
                  (MC_CLASS_A) this.minecraftBridge.minecraftGameBridge.parseObject(mC_CLASSkA))
              .MC_METHODHC()
          && this.minecraftBridge.minecraftGameBridge.isValidObject(itemStack)) {
        total += BlockPosAccess.lookupFloat(itemStack);
      }
    }

    return total;
  }

  @Override
  public boolean matchesObject(Object item) {
    if ((item = ((MC_CLASS_A) item).MC_METHODlB()) instanceof MC_CLASSYG) {
      return true;
    } else {
      return (item instanceof MC_CLASSfE
          && ((MC_CLASSfE) item).MC_METHODTL() == MC_CLASSWD.MC_FIELDYF);
    }
  }

  @Override
  public boolean supportsObject(Object itemStack) {
    MC_CLASS_A itemStack2 = (MC_CLASS_A) itemStack;
    if (this.matchesObject(itemStack2)) {
      return true;
    } else {
      return (itemStack2.MC_METHODlB() == MC_CLASSRD.MC_FIELD2B);
    }
  }

  @Override
  public boolean containsObject(Object item) {
    MC_CLASS6C blockItem = (MC_CLASS6C) item;
    if (this.minecraftBridge.minecraftGameBridge.isValidObject(blockItem)) {
      return (this.minecraftBridge.blockStateLookup.getObject(blockItem) == MC_CLASSVF.MC_FIELDZF);
    } else if (blockItem == MC_CLASSRD.MC_FIELDaF) {
      return true;
    } else if (blockItem == MC_CLASSRD.MC_FIELDbF) {
      return true;
    } else if (blockItem == MC_CLASSRD.MC_FIELDcF) {
      return true;
    } else if (blockItem == MC_CLASSRD.MC_FIELDdF) {
      return true;
    } else if (blockItem == MC_CLASSRD.MC_FIELDeF) {
      return true;
    } else if (blockItem == MC_CLASSRD.MC_FIELDfF) {
      return true;
    } else if (blockItem instanceof MC_CLASSYG) {
      return true;
    } else {
      return (blockItem instanceof MC_CLASSfE
          && ((MC_CLASSfE) blockItem).MC_METHODTL() == MC_CLASSWD.MC_FIELDYF);
    }
  }

  @Override
  public boolean checkObject(Object item) {
    MC_CLASS6C item2 = (MC_CLASS6C) item;
    if (this.minecraftBridge.minecraftGameBridge.isValidObject(item2)) {
      return (this.minecraftBridge.blockStateLookup.getObject(item2) == MC_CLASSVF.MC_FIELDgF);
    } else if (item2 == MC_CLASSRD.MC_FIELDhF) {
      return true;
    } else if (item2 == MC_CLASSRD.MC_FIELDiF) {
      return true;
    } else if (item2 == MC_CLASSRD.MC_FIELDjF) {
      return true;
    } else if (item2 == MC_CLASSRD.MC_FIELDkF) {
      return true;
    } else if (item2 == MC_CLASSRD.MC_FIELDlF) {
      return true;
    } else {
      return (item2 == MC_CLASSRD.MC_FIELD2B);
    }
  }

  @Override
  public boolean isValidObject(Object item) {
    MC_CLASS6C item2 = (MC_CLASS6C) item;
    if (this.minecraftBridge.minecraftGameBridge.isValidObject(item2)) {
      return (this.minecraftBridge.blockStateLookup.getObject(item2) == MC_CLASSVF.MC_FIELDmF);
    } else if (item2 == MC_CLASSRD.MC_FIELDnF) {
      return true;
    } else if (item2 == MC_CLASSRD.MC_FIELDoF) {
      return true;
    } else if (item2 == MC_CLASSRD.MC_FIELDpF) {
      return true;
    } else if (item2 == MC_CLASSRD.MC_FIELDqF) {
      return true;
    } else {
      return (item2 == MC_CLASSRD.MC_FIELDrF);
    }
  }

  @Override
  public boolean matchesObject2(Object item) {
    MC_CLASS6C item2 = (MC_CLASS6C) item;
    if (this.minecraftBridge.minecraftGameBridge.isValidObject(item2)) {
      return (this.minecraftBridge.blockStateLookup.getObject(item2) == MC_CLASSVF.MC_FIELDsF);
    } else if (item2 == MC_CLASSRD.MC_FIELDtF) {
      return true;
    } else if (item2 == MC_CLASSRD.MC_FIELDuF) {
      return true;
    } else if (item2 == MC_CLASSRD.MC_FIELDvF) {
      return true;
    } else if (item2 == MC_CLASSRD.MC_FIELDwF) {
      return true;
    } else {
      return (item2 == MC_CLASSRD.MC_FIELDxF);
    }
  }

  @Override
  public boolean matchesObject3(Object value) {
    return (value == MC_CLASSRD.MC_FIELD2B);
  }

  @Override
  public float createFloat(Object itemStack, Object enchantment) {
    MC_CLASS_A itemStack2 = (MC_CLASS_A) itemStack;
    MC_CLASSzF enchantment2 = (MC_CLASSzF) enchantment;
    if (this.containsObject(itemStack2.MC_METHODlB())) {
      if (MinecraftGameBridge.supportsObject(enchantment2, 6)) {
        return 1.0F;
      }

      if (MinecraftGameBridge.supportsObject(enchantment2, 5)) {
        return 1.9F;
      }
    }

    if (this.matchesObject2(itemStack2.MC_METHODlB())) {
      if (MinecraftGameBridge.supportsObject(enchantment2, 8)) {
        return 1.5F;
      }

      if (MinecraftGameBridge.supportsObject(enchantment2, 2)) {
        return 2.5F;
      }

      if (MinecraftGameBridge.supportsObject(enchantment2, 9)) {
        return 1.15F;
      }

      MC_CLASSkB identifier =
          (MC_CLASSkB) this.minecraftBridge.worldChunkBlockAccess.lookupObject(enchantment2);
      if (StringTable.STR_SOUL_SPEED2.checkString(identifier.MC_METHODsK())) {
        return 1.2F;
      }
    }

    if (this.isValidObject(itemStack2.MC_METHODlB())) {
      MC_CLASSkB identifier2 =
          (MC_CLASSkB) this.minecraftBridge.worldChunkBlockAccess.lookupObject(enchantment2);
      if (StringTable.STR_SWIFT_SNEAK2.checkString(identifier2.MC_METHODsK())) {
        return 2.0F;
      }
    }

    if (MinecraftGameBridge.supportsObject(enchantment2, 3)) {
      return 1.05F;
    } else if (MinecraftGameBridge.supportsObject(enchantment2, 41)) {
      return 0.1F;
    } else if (MinecraftGameBridge.supportsObject(enchantment2, 10)) {
      return 0.05F;
    } else if (MinecraftGameBridge.supportsObject(enchantment2, 1)) {
      return 1.0F;
    } else if (MinecraftGameBridge.supportsObject(enchantment2, 40)) {
      return 15.0F;
    } else if (MinecraftGameBridge.supportsObject(enchantment2, 4)) {
      return 1.0F;
    } else if (MinecraftGameBridge.supportsObject(enchantment2, 0)) {
      return 1.1F;
    } else if (MinecraftGameBridge.supportsObject(enchantment2, 7)) {
      return 1.2F;
    } else {
      return MinecraftGameBridge.supportsObject(enchantment2, 22) ? 7.0F : 0.0F;
    }
  }

  @Override
  public float getFloat(Iterable items) {
    float total = 0.0F;

    for (Object item : items) {
      MC_CLASS_A item2 = (MC_CLASS_A) item;
      total += this.findFloat(item2);
    }

    return total;
  }

  @Override
  public String getString(Object itemStack) {
    MC_CLASS_A itemStack2 = (MC_CLASS_A) itemStack;
    StringBuilder builder = new StringBuilder();
    this.fastHashMap.execute();
    MinecraftGameBridge.updateObject(itemStack2, this.fastHashMap);
    Iterator iterator = this.fastHashMap.iterator();

    while (iterator.hasNext()) {
      CollectionPredicate item;
      MC_CLASSzF object;
      if ((object = (MC_CLASSzF) (item = (CollectionPredicate) iterator.next()).object) != null
          && object.MC_METHODfK(itemStack2)) {
        short shortValue = (short) ((Number) item.object2).intValue();
        builder.append(object.toString() + " " + shortValue + "; ");
      }
    }

    return builder.toString();
  }

  public MC_CLASSzF getMczF(String text) {
    MC_CLASSzF mczF;
    if ((mczF = (MC_CLASSzF) this.fastHashMap2.getObject(text)) == null) {
      mczF =
          (MC_CLASSzF)
              this.minecraftBridge.worldChunkBlockAccess.createObject(
                  WorldChunkBlockAccess.findObject(text));
      this.fastHashMap2.createObject(text, mczF);
    }

    return mczF;
  }

  @Override
  public float findFloat(Object itemStack) {
    MC_CLASS_A itemStack2 = (MC_CLASS_A) itemStack;
    float total = 0.0F;
    this.fastHashMap.execute();
    MinecraftGameBridge.updateObject(itemStack2, this.fastHashMap);
    Iterator iterator = this.fastHashMap.iterator();

    while (iterator.hasNext()) {
      CollectionPredicate item;
      MC_CLASSzF object;
      if ((object = (MC_CLASSzF) (item = (CollectionPredicate) iterator.next()).object) != null
          && object.MC_METHODfK(itemStack2)) {
        short floatValue = (short) ((Number) item.object2).intValue();
        total +=
            MathHelper.createFloat((float) floatValue / object.MC_METHODUL(), 5.0F)
                * this.createFloat(itemStack2, object);
      }
    }

    return total;
  }

  @Override
  public float createFloat(Iterable items, float damageAfterMagicAbsorb, Object damageSource) {
    MC_CLASSND damageSource2 = (MC_CLASSND) damageSource;
    int intValue = 0;
    float total = 0.0F;

    for (Object item : items) {
      MC_CLASS_A item2 = (MC_CLASS_A) item;
      if (this.minecraftBridge.minecraftGameBridge.isValidObject(item2)) {
        intValue = (int) (intValue + BlockPosAccess.getFloat2(item2));
        total += BlockPosAccess.lookupFloat(item2);
      }
    }

    float floatValue = intValue;
    damageAfterMagicAbsorb =
        (float)
            MinecraftGameBridge.computeDouble(
                damageAfterMagicAbsorb, damageSource, floatValue, total);
    int intValue2;
    if ((intValue2 = MinecraftGameBridge.computeInt(items, damageSource2)) > 0) {
      damageAfterMagicAbsorb = MC_CLASSZG.MC_METHODVL(damageAfterMagicAbsorb, intValue2);
    }

    return damageAfterMagicAbsorb;
  }

  @Override
  public float createFloat(Object itemStack, float damageAfterMagicAbsorb, Object damageSource) {
    MC_CLASS_A itemStack2 = (MC_CLASS_A) itemStack;
    MC_CLASSND damageSource2 = (MC_CLASSND) damageSource;
    if (this.minecraftBridge.minecraftGameBridge.isValidObject(itemStack2)) {
      int intValue = (int) BlockPosAccess.getFloat2(itemStack2);
      float floatValue = intValue;
      float floatValue2 = BlockPosAccess.lookupFloat(itemStack2);

      damageAfterMagicAbsorb =
          (float)
              MinecraftGameBridge.computeDouble(
                  damageAfterMagicAbsorb, damageSource, floatValue, floatValue2);
    }

    this.arrayList.clear();
    this.arrayList.add(itemStack2);
    int intValue2;
    if ((intValue2 = MinecraftGameBridge.computeInt(this.arrayList, damageSource2)) > 0) {
      damageAfterMagicAbsorb = MC_CLASSZG.MC_METHODVL(damageAfterMagicAbsorb, intValue2);
    }

    return damageAfterMagicAbsorb;
  }
}
