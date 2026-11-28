package com.doomsdayclient.mc.combat;

import com.doomsdayclient.mc.inventory.InventoryClickTransaction;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.mc.render.FramebufferTarget;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS1B;
import net.minecraft.obf.MC_CLASS3B;
import net.minecraft.obf.MC_CLASS4B;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASSCB;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSEA;
import net.minecraft.obf.MC_CLASSFC;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSIC;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSSC;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSaC;
import net.minecraft.obf.MC_CLASSdC;
import net.minecraft.obf.MC_CLASSeC;
import net.minecraft.obf.MC_CLASSfC;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSnB;
import net.minecraft.obf.MC_CLASSoB;
import net.minecraft.obf.MC_CLASSqB;
import net.minecraft.obf.MC_CLASSsB;
import net.minecraft.obf.MC_CLASSuB;
import net.minecraft.obf.MC_CLASSvA;
import net.minecraft.obf.MC_CLASSvB;
import net.minecraft.obf.MC_CLASSwB;
import net.minecraft.obf.MC_CLASSxB;
import org.joml.Matrix4f;

public class DamageSourceAccess1_21_2 extends DamageSourceAccess {
  public MC_CLASSIA mcIA = MC_CLASSIA.MC_METHODMA();
  public MC_CLASSLA mcLA = new MC_CLASSLA(MC_CLASSDB.MC_FIELDcB);
  public MC_CLASSLA mcLA2 = new MC_CLASSLA(MC_CLASSDB.MC_FIELDdB);
  public MC_CLASSlB mclB = new MC_CLASSlB();

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object serverboundContainerClickPacket) {
    MC_CLASSxB serverboundContainerClickPacket2 = (MC_CLASSxB) serverboundContainerClickPacket;
    return new InventoryClickTransaction(
        serverboundContainerClickPacket2.MC_METHODRE(),
        serverboundContainerClickPacket2.MC_METHODSE(),
        serverboundContainerClickPacket2.MC_METHODTE(),
        serverboundContainerClickPacket2.MC_METHODUE().ordinal(),
        this.mcIA.MC_FIELDEA);
  }

  @Override
  public int findInt(Object itemStack2) {
    MC_CLASSLA itemStack;
    if ((itemStack = (MC_CLASSLA) itemStack2).MC_METHOD5B() instanceof MC_CLASShB) {
      MC_CLASSCB item;
      if ((item = itemStack.MC_METHOD5B()) == MC_CLASSDB.MC_FIELDeB
          || item == MC_CLASSDB.MC_FIELDfB
          || item == MC_CLASSDB.MC_FIELDgB
          || item == MC_CLASSDB.MC_FIELDhB) {
        return 5;
      } else if (item == MC_CLASSDB.MC_FIELDiB
          || item == MC_CLASSDB.MC_FIELDjB
          || item == MC_CLASSDB.MC_FIELDkB
          || item == MC_CLASSDB.MC_FIELDlB) {
        return 4;
      } else if (item == MC_CLASSDB.MC_FIELDmB
          || item == MC_CLASSDB.MC_FIELDnB
          || item == MC_CLASSDB.MC_FIELDoB
          || item == MC_CLASSDB.MC_FIELDpB) {
        return 3;
      } else if (item == MC_CLASSDB.MC_FIELDqB
          || item == MC_CLASSDB.MC_FIELDrB
          || item == MC_CLASSDB.MC_FIELDsB
          || item == MC_CLASSDB.MC_FIELDtB) {
        return 2;
      } else {
        return item != MC_CLASSDB.MC_FIELDuB
                && item != MC_CLASSDB.MC_FIELDvB
                && item != MC_CLASSDB.MC_FIELDwB
                && item != MC_CLASSDB.MC_FIELDxB
            ? 0
            : 6;
      }
    } else if (itemStack.MC_METHOD5B() instanceof MC_CLASSnB) {
      return (int)
          super.moduleManager.minecraftBridge.minecraftGameBridge.getDouble(
              itemStack.MC_METHOD5B());
    } else if (itemStack.MC_METHOD5B() instanceof MC_CLASSoB) {
      if (((MC_CLASSoB) itemStack.MC_METHOD5B())
              .MC_METHODJE(itemStack, MC_CLASSqB.MC_FIELDyB.MC_METHODIE())
          > this.mcLA.MC_METHOD5B().MC_METHODKE(this.mcLA, MC_CLASSqB.MC_FIELDyB.MC_METHODIE())) {
        return 6;
      } else if (itemStack.MC_METHOD5B() == MC_CLASSDB.MC_FIELDcB) {
        return 5;
      } else if (itemStack.MC_METHOD5B() == MC_CLASSDB.MC_FIELDzB) {
        return 4;
      } else {
        return itemStack.MC_METHOD5B() == MC_CLASSDB.MC_FIELD1B ? 2 : 1;
      }
    } else if (!(itemStack.MC_METHOD5B() instanceof MC_CLASSsB)) {
      return 0;
    } else if (((MC_CLASSsB) itemStack.MC_METHOD5B())
            .MC_METHODLE(itemStack, MC_CLASSqB.MC_FIELD2B.MC_METHODIE())
        > this.mcLA2.MC_METHOD5B().MC_METHODKE(this.mcLA2, MC_CLASSqB.MC_FIELD2B.MC_METHODIE())) {
      return 6;
    } else if (itemStack.MC_METHOD5B() == MC_CLASSDB.MC_FIELDdB) {
      return 5;
    } else if (itemStack.MC_METHOD5B() == MC_CLASSDB.MC_FIELD3B) {
      return 4;
    } else {
      return itemStack.MC_METHOD5B() == MC_CLASSDB.MC_FIELD4B ? 2 : 1;
    }
  }

  @Override
  public int getInt(Object abstractTexture) {
    return ((MC_CLASSEA) abstractTexture).MC_METHODIA();
  }

  @Override
  public void update() {}

  @Override
  public void execute() {
    this.mcIA.MC_METHODLB().MC_METHODNG(this.mcIA.MC_METHODLB().MC_METHODMG());
  }

  @Override
  public boolean matchesObject2(Object item) {
    if (item instanceof MC_CLASSLA) {
      item = ((MC_CLASSLA) item).MC_METHOD5B();
    }

    return item instanceof MC_CLASSsB;
  }

  @Override
  public boolean containsObject(Object item) {
    if (item instanceof MC_CLASSLA) {
      item = ((MC_CLASSLA) item).MC_METHOD5B();
    }

    return item instanceof MC_CLASSnB;
  }

  @Override
  public boolean isValidObject(Object item) {
    if (item instanceof MC_CLASSLA) {
      item = ((MC_CLASSLA) item).MC_METHOD5B();
    }

    return item instanceof MC_CLASShB;
  }

  @Override
  public boolean checkObject(Object item) {
    if (item instanceof MC_CLASSLA) {
      item = ((MC_CLASSLA) item).MC_METHOD5B();
    }

    return item instanceof MC_CLASSiB;
  }

  @Override
  public Object getObject(Object player) {
    return ((MC_CLASSaA) player).MC_METHODrC().MC_METHODME(3);
  }

  @Override
  public Object findObject(Object player) {
    return ((MC_CLASSaA) player).MC_METHODrC().MC_METHODME(2);
  }

  @Override
  public Object fromObject(Object player) {
    return ((MC_CLASSaA) player).MC_METHODrC().MC_METHODME(1);
  }

  @Override
  public Object parseObject(Object player) {
    return ((MC_CLASSaA) player).MC_METHODrC().MC_METHODME(0);
  }

  @Override
  public int getInt() {
    return this.mcIA.MC_FIELDEA.MC_METHODNE().MC_FIELD5B;
  }

  @Override
  public void setInt(int selected) {
    this.mcIA.MC_FIELDEA.MC_METHODNE().MC_FIELD5B = selected;
  }

  @Override
  public void applyObject(
      Object entity,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      float floatValue,
      float floatValue2,
      int intValue) {
    ((MC_CLASSKA) entity)
        .MC_METHOD_A(doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, intValue);
  }

  @Override
  public void applyObject(Object itemStack, int intValue) {
    ((MC_CLASSLA) itemStack).MC_METHODOE(MC_CLASSuB.MC_FIELD6B, new MC_CLASSvB(intValue, false));
  }

  @Override
  public final boolean supportsObject(Object abstractArrow) {
    ((MC_CLASSwB) abstractArrow).MC_METHODPE(this.mclB);
    return this.mclB.MC_METHODQE("inGround");
  }

  @Override
  public double findDouble(Object item) {
    item = ((MC_CLASSLA) item).MC_METHOD5B();
    double total = this.mcIA.MC_FIELDEA.MC_METHODVE(MC_CLASS1B.MC_FIELD7B);
    Iterator iterator =
        ((MC_CLASS3B) ((MC_CLASSCB) item).MC_METHODWE().MC_METHODXE(MC_CLASSuB.MC_FIELD8B))
            .MC_METHODYE()
            .iterator();

    while (iterator.hasNext()) {
      MC_CLASS4B item2;
      if ((item2 = (MC_CLASS4B) iterator.next()).MC_METHODZE() == MC_CLASS1B.MC_FIELD7B) {
        total += item2.MC_METHODaE().MC_METHODbE();
      }
    }

    return total;
  }

  @Override
  public double getDouble(Object item) {
    if (item instanceof MC_CLASSLA) {
      item = ((MC_CLASSLA) item).MC_METHOD5B();
    }

    return ((MC_CLASS3B) ((MC_CLASSCB) item).MC_METHODWE().MC_METHODXE(MC_CLASSuB.MC_FIELD8B))
        .MC_METHODcE(0.0, MC_CLASS6B.MC_FIELD9B);
  }

  @Override
  public void updateObject(Object uniform, Object matrix4f) {
    ((MC_CLASSXB) uniform).MC_METHOD4E((Matrix4f) matrix4f);
  }

  @Override
  public Object getObject() {
    return new MC_CLASSFC(this.mcIA, this.mcIA.MC_METHODPB().MC_METHODQB());
  }

  @Override
  public void setObject(Object object2) {
    ((MC_CLASSFC) object2).MC_METHODeF();
  }

  @Override
  public void tick() {
    this.mcIA.MC_FIELDDA.MC_METHODfF();
  }

  @Override
  public void writeObject(Object guiGraphics) {
    ((MC_CLASSFC) guiGraphics).MC_METHODaF().MC_METHODgF();
  }

  @Override
  public void onObject(Object guiGraphics) {
    ((MC_CLASSFC) guiGraphics).MC_METHODaF().MC_METHODhF();
  }

  @Override
  public void applyObject(
      Object guiGraphics, float floatValue, float floatValue2, float floatValue3) {
    ((MC_CLASSFC) guiGraphics).MC_METHODaF().MC_METHODiF(floatValue, floatValue2, floatValue3);
  }

  @Override
  public void applyObject(Object guiGraphics, double x, double y, double z) {
    ((MC_CLASSFC) guiGraphics).MC_METHODaF().MC_METHODjF(x, y, z);
  }

  @Override
  public void applyObject(Object poseStack) {
    MC_CLASSmA poseStack2 = (MC_CLASSmA) poseStack;
    MC_CLASSvA mainCamera = MC_CLASSIA.MC_METHODMA().MC_FIELDYA.MC_METHODcB();
    poseStack2.MC_METHOD9D(MC_CLASSIC.MC_FIELDNC.MC_METHODlF(mainCamera.MC_METHODkF()));
    poseStack2.MC_METHOD9D(MC_CLASSIC.MC_FIELDOC.MC_METHODlF(mainCamera.MC_METHODmF() + 180.0F));
  }

  @Override
  public void applyObject(Object framebufferTarget, Object value) {
    int frameBufferId = this.mcIA.MC_METHODOB().MC_FIELDWA;
    if (framebufferTarget instanceof FramebufferTarget) {
      this.mcIA.MC_METHODOB().MC_FIELDWA = ((FramebufferTarget) framebufferTarget).getInt();
    } else if (framebufferTarget instanceof MC_CLASSnA) {
      this.mcIA.MC_METHODOB().MC_FIELDWA = ((MC_CLASSnA) framebufferTarget).MC_FIELDWA;
    }

    if (value instanceof Object[] framebufferState) {
      int[] intValues;
      if (framebufferState[0] != null && framebufferState[0] instanceof int[]) {
        intValues = (int[]) framebufferState[0];
      } else {
        intValues = new int[1];
        framebufferState[0] = intValues;
      }

      intValues[0] = frameBufferId;
    }

    if (framebufferTarget instanceof MC_CLASSnA) {
      ((MC_CLASSnA) framebufferTarget).MC_METHODMC(true);
    } else {
      if (framebufferTarget instanceof FramebufferAdapter) {
        ((FramebufferAdapter) framebufferTarget).applyBoolean(false);
      }
    }
  }

  @Override
  public void updateObject(Object value) {
    if (value instanceof Object[] framebufferState) {
      int[] intValues;
      if (framebufferState[0] != null && framebufferState[0] instanceof int[]) {
        intValues = (int[]) framebufferState[0];
      } else {
        intValues = new int[1];
        framebufferState[0] = intValues;
      }

      this.mcIA.MC_METHODOB().MC_FIELDWA = intValues[0];
      FramebufferAdapter.onBoolean(true);
    }
  }

  @Override
  public Object readObject() {
    return MC_CLASSSC.MC_METHOD9F();
  }

  @Override
  public boolean isActive() {
    return this.mcIA.MC_METHOD0F().MC_METHOD$F();
  }

  @Override
  public Object createObject(Object guiMessage, Object component) {
    MC_CLASSZC guiMessage2 = (MC_CLASSZC) guiMessage;
    MC_CLASSaC component2 = (MC_CLASSaC) component;
    return new MC_CLASSZC(
        guiMessage2.MC_METHODFG(),
        component2,
        guiMessage2.MC_METHODGG(),
        guiMessage2.MC_METHODHG());
  }

  @Override
  public boolean matchesObject(Object serverboundPlayerInputPacket) {
    return ((MC_CLASSdC) serverboundPlayerInputPacket).MC_METHODOG().MC_METHODGA();
  }

  @Override
  public Object getObject3(Object renderTarget) {
    return MC_CLASSfC.MC_METHODPG((MC_CLASSnA) renderTarget);
  }

  @Override
  public void setObject2(Object object2) {
    ((MC_CLASSeC) object2).MC_METHODQG(0, false);
  }
}
