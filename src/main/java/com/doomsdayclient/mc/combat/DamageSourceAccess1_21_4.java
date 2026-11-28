package com.doomsdayclient.mc.combat;

import com.doomsdayclient.mc.inventory.InventoryClickTransaction;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.mc.render.FramebufferTarget;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS2B;
import net.minecraft.obf.MC_CLASS6A;
import net.minecraft.obf.MC_CLASS7A;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSIA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSMC;
import net.minecraft.obf.MC_CLASSOC;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSQB;
import net.minecraft.obf.MC_CLASSRB;
import net.minecraft.obf.MC_CLASSXC;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSeC;
import net.minecraft.obf.MC_CLASSfB;
import net.minecraft.obf.MC_CLASSfC;
import net.minecraft.obf.MC_CLASShA;
import net.minecraft.obf.MC_CLASShB;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSiC;
import net.minecraft.obf.MC_CLASSjC;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSkC;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSmB;
import net.minecraft.obf.MC_CLASSnB;
import net.minecraft.obf.MC_CLASSqB;
import net.minecraft.obf.MC_CLASSrB;
import net.minecraft.obf.MC_CLASSsB;
import net.minecraft.obf.MC_CLASStB;
import net.minecraft.obf.MC_CLASSwB;
import net.minecraft.obf.MC_CLASSyB;
import net.minecraft.obf.MC_CLASSzB;
import org.joml.Matrix4f;

public class DamageSourceAccess1_21_4 extends DamageSourceAccess {
  public MC_CLASSIA mcIA = MC_CLASSIA.MC_METHODDA();
  public MC_CLASS6A mc6A = new MC_CLASS6A(MC_CLASS8A.MC_FIELD6A);
  public MC_CLASS6A mc6A2 = new MC_CLASS6A(MC_CLASS8A.MC_FIELD7A);
  public MC_CLASSfB mcfB = new MC_CLASSfB();

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object serverboundContainerClickPacket) {
    MC_CLASStB serverboundContainerClickPacket2 = (MC_CLASStB) serverboundContainerClickPacket;
    return new InventoryClickTransaction(
        serverboundContainerClickPacket2.MC_METHODID(),
        serverboundContainerClickPacket2.MC_METHODJD(),
        serverboundContainerClickPacket2.MC_METHODKD(),
        serverboundContainerClickPacket2.MC_METHODLD().ordinal(),
        this.mcIA.MC_FIELDCA);
  }

  @Override
  public int findInt(Object itemStack2) {
    MC_CLASS6A itemStack;
    if ((itemStack = (MC_CLASS6A) itemStack2).MC_METHODoB() instanceof MC_CLASSQB) {
      MC_CLASS7A item;
      if ((item = itemStack.MC_METHODoB()) == MC_CLASS8A.MC_FIELD8A
          || item == MC_CLASS8A.MC_FIELD9A
          || item == MC_CLASS8A.MC_FIELD0A
          || item == MC_CLASS8A.MC_FIELD$A) {
        return 5;
      } else if (item == MC_CLASS8A.MC_FIELD_A
          || item == MC_CLASS8A.MC_FIELDAB
          || item == MC_CLASS8A.MC_FIELDBB
          || item == MC_CLASS8A.MC_FIELDCB) {
        return 4;
      } else if (item == MC_CLASS8A.MC_FIELDDB
          || item == MC_CLASS8A.MC_FIELDEB
          || item == MC_CLASS8A.MC_FIELDFB
          || item == MC_CLASS8A.MC_FIELDGB) {
        return 3;
      } else if (item == MC_CLASS8A.MC_FIELDHB
          || item == MC_CLASS8A.MC_FIELDIB
          || item == MC_CLASS8A.MC_FIELDJB
          || item == MC_CLASS8A.MC_FIELDKB) {
        return 2;
      } else {
        return item != MC_CLASS8A.MC_FIELDLB
                && item != MC_CLASS8A.MC_FIELDMB
                && item != MC_CLASS8A.MC_FIELDNB
                && item != MC_CLASS8A.MC_FIELDOB
            ? 0
            : 6;
      }
    } else if (itemStack.MC_METHODoB() instanceof MC_CLASShB) {
      return (int)
          super.moduleManager.minecraftBridge.minecraftGameBridge.getDouble(
              itemStack.MC_METHODoB());
    } else if (itemStack.MC_METHODoB() instanceof MC_CLASSiB) {
      if (((MC_CLASSiB) itemStack.MC_METHODoB())
              .MC_METHOD$C(itemStack, MC_CLASSkB.MC_FIELDPB.MC_METHOD0C())
          > this.mc6A.MC_METHODoB().MC_METHOD_C(this.mc6A, MC_CLASSkB.MC_FIELDPB.MC_METHOD0C())) {
        return 6;
      } else if (itemStack.MC_METHODoB() == MC_CLASS8A.MC_FIELD6A) {
        return 5;
      } else if (itemStack.MC_METHODoB() == MC_CLASS8A.MC_FIELDQB) {
        return 4;
      } else {
        return itemStack.MC_METHODoB() == MC_CLASS8A.MC_FIELDRB ? 2 : 1;
      }
    } else if (!(itemStack.MC_METHODoB() instanceof MC_CLASSmB)) {
      return 0;
    } else if (((MC_CLASSmB) itemStack.MC_METHODoB())
            .MC_METHODAD(itemStack, MC_CLASSkB.MC_FIELDSB.MC_METHOD0C())
        > this.mc6A2.MC_METHODoB().MC_METHOD_C(this.mc6A2, MC_CLASSkB.MC_FIELDSB.MC_METHOD0C())) {
      return 6;
    } else if (itemStack.MC_METHODoB() == MC_CLASS8A.MC_FIELD7A) {
      return 5;
    } else if (itemStack.MC_METHODoB() == MC_CLASS8A.MC_FIELDTB) {
      return 4;
    } else {
      return itemStack.MC_METHODoB() == MC_CLASS8A.MC_FIELDUB ? 2 : 1;
    }
  }

  @Override
  public int getInt(Object abstractTexture) {
    return ((MC_CLASSnB) abstractTexture).MC_METHODBD();
  }

  @Override
  public void update() {}

  @Override
  public boolean matchesObject2(Object item) {
    if (item instanceof MC_CLASS6A) {
      item = ((MC_CLASS6A) item).MC_METHODoB();
    }

    return item instanceof MC_CLASSmB;
  }

  @Override
  public boolean containsObject(Object item) {
    if (item instanceof MC_CLASS6A) {
      item = ((MC_CLASS6A) item).MC_METHODoB();
    }

    return item instanceof MC_CLASShB;
  }

  @Override
  public boolean isValidObject(Object item) {
    if (item instanceof MC_CLASS6A) {
      item = ((MC_CLASS6A) item).MC_METHODoB();
    }

    return item instanceof MC_CLASSQB;
  }

  @Override
  public boolean checkObject(Object item) {
    if (item instanceof MC_CLASS6A) {
      item = ((MC_CLASS6A) item).MC_METHODoB();
    }

    return item instanceof MC_CLASSRB;
  }

  @Override
  public Object getObject(Object player) {
    return ((MC_CLASSPA) player).MC_METHODCD().MC_METHODDD(3);
  }

  @Override
  public Object findObject(Object player) {
    return ((MC_CLASSPA) player).MC_METHODCD().MC_METHODDD(2);
  }

  @Override
  public Object fromObject(Object player) {
    return ((MC_CLASSPA) player).MC_METHODCD().MC_METHODDD(1);
  }

  @Override
  public Object parseObject(Object player) {
    return ((MC_CLASSPA) player).MC_METHODCD().MC_METHODDD(0);
  }

  @Override
  public int getInt() {
    return this.mcIA.MC_FIELDCA.MC_METHODED().MC_FIELDVB;
  }

  @Override
  public void execute() {
    this.mcIA.MC_METHOD8A().MC_METHODeG(this.mcIA.MC_METHOD8A().MC_METHODdG());
  }

  @Override
  public void setInt(int selected) {
    this.mcIA.MC_FIELDCA.MC_METHODED().MC_FIELDVB = selected;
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
    ((MC_CLASSLA) entity)
        .MC_METHODvA(doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, intValue);
  }

  @Override
  public void applyObject(Object itemStack, int intValue) {
    ((MC_CLASS6A) itemStack).MC_METHODFD(MC_CLASSqB.MC_FIELDWB, new MC_CLASSrB(intValue, false));
  }

  @Override
  public final boolean supportsObject(Object abstractArrow) {
    ((MC_CLASSsB) abstractArrow).MC_METHODGD(this.mcfB);
    return this.mcfB.MC_METHODHD("inGround");
  }

  @Override
  public double findDouble(Object item) {
    item = ((MC_CLASS6A) item).MC_METHODoB();
    double total = this.mcIA.MC_FIELDCA.MC_METHODMD(MC_CLASSwB.MC_FIELDXB);
    Iterator iterator =
        ((MC_CLASSyB) ((MC_CLASS7A) item).MC_METHODND().MC_METHODOD(MC_CLASSqB.MC_FIELDYB))
            .MC_METHODPD()
            .iterator();

    while (iterator.hasNext()) {
      MC_CLASSzB item2;
      if ((item2 = (MC_CLASSzB) iterator.next()).MC_METHODQD() == MC_CLASSwB.MC_FIELDXB) {
        total += item2.MC_METHODRD().MC_METHODSD();
      }
    }

    return total;
  }

  @Override
  public double getDouble(Object item) {
    if (item instanceof MC_CLASS6A) {
      item = ((MC_CLASS6A) item).MC_METHODoB();
    }

    return ((MC_CLASSyB) ((MC_CLASS7A) item).MC_METHODND().MC_METHODOD(MC_CLASSqB.MC_FIELDYB))
        .MC_METHODTD(0.0, MC_CLASS2B.MC_FIELDZB);
  }

  @Override
  public void updateObject(Object uniform, Object matrix4f) {
    ((MC_CLASSDB) uniform).MC_METHODvD((Matrix4f) matrix4f);
  }

  @Override
  public Object getObject() {
    return new MC_CLASSMC(this.mcIA, this.mcIA.MC_METHOD_A().MC_METHODAB());
  }

  @Override
  public void setObject(Object object2) {
    ((MC_CLASSMC) object2).MC_METHODuF();
    this.mcIA
        .MC_METHOD_A()
        .MC_METHODAB()
        .MC_METHODDB(MC_CLASSiA.MC_METHODCB(MC_CLASShA.MC_FIELDSA));
  }

  @Override
  public void tick() {
    this.mcIA.MC_FIELDBA.MC_METHODvF();
  }

  @Override
  public void writeObject(Object guiGraphics) {
    ((MC_CLASSMC) guiGraphics).MC_METHODqF().MC_METHODwF();
  }

  @Override
  public void onObject(Object guiGraphics) {
    ((MC_CLASSMC) guiGraphics).MC_METHODqF().MC_METHODxF();
  }

  @Override
  public void applyObject(
      Object guiGraphics, float floatValue, float floatValue2, float floatValue3) {
    ((MC_CLASSMC) guiGraphics).MC_METHODqF().MC_METHODyF(floatValue, floatValue2, floatValue3);
  }

  @Override
  public void applyObject(Object guiGraphics, double x, double y, double z) {
    ((MC_CLASSMC) guiGraphics).MC_METHODqF().MC_METHODzF(x, y, z);
  }

  @Override
  public void applyObject(Object poseStack) {
    MC_CLASScA poseStack2 = (MC_CLASScA) poseStack;
    MC_CLASSmA mainCamera = MC_CLASSIA.MC_METHODDA().MC_FIELDTA.MC_METHODMB();
    poseStack2.MC_METHODaC(MC_CLASSOC.MC_FIELDQC.MC_METHOD2F(mainCamera.MC_METHOD1F()));
    poseStack2.MC_METHODaC(MC_CLASSOC.MC_FIELDRC.MC_METHOD2F(mainCamera.MC_METHOD3F() + 180.0F));
  }

  @Override
  public void applyObject(Object framebufferTarget, Object value) {
    int frameBufferId = this.mcIA.MC_METHOD$A().MC_FIELDRA;
    if (framebufferTarget instanceof FramebufferTarget) {
      this.mcIA.MC_METHOD$A().MC_FIELDRA = ((FramebufferTarget) framebufferTarget).getInt();
    } else if (framebufferTarget instanceof MC_CLASSdA) {
      this.mcIA.MC_METHOD$A().MC_FIELDRA = ((MC_CLASSdA) framebufferTarget).MC_FIELDRA;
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

    if (framebufferTarget instanceof MC_CLASSdA) {
      ((MC_CLASSdA) framebufferTarget).MC_METHOD9B(true);
    } else {
      if (framebufferTarget instanceof FramebufferAdapter) {
        ((FramebufferAdapter) framebufferTarget).applyBoolean(false);
      }
    }
  }

  public static void setDouble(double doubleValue) {
    MC_CLASSIA.MC_METHODDA().MC_METHOD8A().MC_METHODeG(doubleValue);
  }

  public static double readDouble() {
    return MC_CLASSIA.MC_METHODDA().MC_METHOD8A().MC_METHODdG();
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

      this.mcIA.MC_METHOD$A().MC_FIELDRA = intValues[0];
      FramebufferAdapter.onBoolean(true);
    }
  }

  @Override
  public Object readObject() {
    return MC_CLASSXC.MC_METHODNG();
  }

  @Override
  public boolean isActive() {
    return this.mcIA.MC_METHODOG().MC_METHODPG();
  }

  @Override
  public Object createObject(Object guiMessage, Object component) {
    MC_CLASSeC guiMessage2 = (MC_CLASSeC) guiMessage;
    MC_CLASSfC component2 = (MC_CLASSfC) component;
    return new MC_CLASSeC(
        guiMessage2.MC_METHODWG(),
        component2,
        guiMessage2.MC_METHODXG(),
        guiMessage2.MC_METHODYG());
  }

  @Override
  public boolean matchesObject(Object serverboundPlayerInputPacket) {
    return ((MC_CLASSiC) serverboundPlayerInputPacket).MC_METHODfG().MC_METHODXC();
  }

  @Override
  public Object getObject3(Object framebufferAdapter) {
    FramebufferAdapter framebufferAdapter2;
    return framebufferAdapter instanceof FramebufferAdapter
            && (framebufferAdapter2 = (FramebufferAdapter) framebufferAdapter).getObject() != null
        ? MC_CLASSkC.MC_METHODgG((MC_CLASSdA) framebufferAdapter2.getObject())
        : null;
  }

  @Override
  public void setObject2(Object object2) {
    ((MC_CLASSjC) object2).MC_METHODhG(0, false);
  }
}
