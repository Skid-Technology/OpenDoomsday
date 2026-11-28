package com.doomsdayclient.mc.combat;

import com.doomsdayclient.mc.inventory.InventoryClickTransaction;
import com.doomsdayclient.mc.render.FramebufferAdapter;
import com.doomsdayclient.mc.render.FramebufferTarget;
import com.doomsdayclient.text.StringTable;
import java.util.Iterator;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS0C;
import net.minecraft.obf.MC_CLASS2A;
import net.minecraft.obf.MC_CLASS3A;
import net.minecraft.obf.MC_CLASS3C;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS4C;
import net.minecraft.obf.MC_CLASS8C;
import net.minecraft.obf.MC_CLASS9C;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSNC;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSPC;
import net.minecraft.obf.MC_CLASSQC;
import net.minecraft.obf.MC_CLASSRC;
import net.minecraft.obf.MC_CLASSSB;
import net.minecraft.obf.MC_CLASSSC;
import net.minecraft.obf.MC_CLASSTB;
import net.minecraft.obf.MC_CLASSTC;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSWC;
import net.minecraft.obf.MC_CLASSXA;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSYC;
import net.minecraft.obf.MC_CLASSZC;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSdB;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSiC;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSjC;
import net.minecraft.obf.MC_CLASSkC;
import net.minecraft.obf.MC_CLASSmA;
import net.minecraft.obf.MC_CLASSnA;
import net.minecraft.obf.MC_CLASSoA;
import net.minecraft.obf.MC_CLASSpA;
import net.minecraft.obf.MC_CLASSqA;
import net.minecraft.obf.MC_CLASSrA;
import net.minecraft.obf.MC_CLASSsC;
import net.minecraft.obf.MC_CLASStC;
import org.joml.Matrix4f;

public class DamageSourceAccess1_21 extends DamageSourceAccess {
  public MC_CLASSLA mcLA = MC_CLASSLA.MC_METHODBA();
  public MC_CLASSaA mcaA = new MC_CLASSaA(MC_CLASSjA.MC_FIELDRA);
  public MC_CLASSaA mcaA2 = new MC_CLASSaA(MC_CLASSjA.MC_FIELDSA);
  public MC_CLASSNC mcNC = new MC_CLASSNC();
  public Object object2;

  @Override
  public InventoryClickTransaction getInventoryClickTran(Object serverboundContainerClickPacket) {
    MC_CLASSTC serverboundContainerClickPacket2 = (MC_CLASSTC) serverboundContainerClickPacket;
    return new InventoryClickTransaction(
        serverboundContainerClickPacket2.MC_METHOD9E(),
        serverboundContainerClickPacket2.MC_METHOD0E(),
        serverboundContainerClickPacket2.MC_METHOD$E(),
        serverboundContainerClickPacket2.MC_METHOD_E().ordinal(),
        this.mcLA.MC_FIELDLA);
  }

  @Override
  public int findInt(Object itemStack2) {
    MC_CLASSaA itemStack;
    if ((itemStack = (MC_CLASSaA) itemStack2).MC_METHODUA() instanceof MC_CLASSVA) {
      MC_CLASSVA item;
      if ((item = (MC_CLASSVA) itemStack.MC_METHODUA()).MC_METHODVA() == MC_CLASSmA.MC_FIELDTA) {
        return 5;
      }

      if (item.MC_METHODVA() == MC_CLASSmA.MC_FIELDUA
          || item.MC_METHODVA() == MC_CLASSmA.MC_FIELDVA) {
        return 4;
      }

      if (item.MC_METHODVA() == MC_CLASSmA.MC_FIELDWA) {
        return 3;
      }

      if (item.MC_METHODVA() == MC_CLASSmA.MC_FIELDXA) {
        return 2;
      }

      if (item.MC_METHODVA() == MC_CLASSmA.MC_FIELDYA) {
        return 6;
      }
    } else {
      if (itemStack.MC_METHODUA() instanceof MC_CLASSnA) {
        return (int)
            super.moduleManager.minecraftBridge.minecraftGameBridge.getDouble(
                itemStack.MC_METHODUA());
      }

      if (itemStack.MC_METHODUA() instanceof MC_CLASSoA) {
        if (((MC_CLASSoA) itemStack.MC_METHODUA())
                .MC_METHODXA(itemStack, MC_CLASSpA.MC_FIELDZA.MC_METHODWA())
            > this.mcaA.MC_METHODUA().MC_METHODYA(this.mcaA, MC_CLASSpA.MC_FIELDZA.MC_METHODWA())) {
          return 6;
        }

        if (itemStack.MC_METHODUA() == MC_CLASSjA.MC_FIELDRA) {
          return 5;
        }

        if (itemStack.MC_METHODUA() == MC_CLASSjA.MC_FIELDaA) {
          return 4;
        }

        if (itemStack.MC_METHODUA() == MC_CLASSjA.MC_FIELDbA) {
          return 2;
        }

        return 1;
      }

      if (itemStack.MC_METHODUA() instanceof MC_CLASSqA) {
        if (((MC_CLASSqA) itemStack.MC_METHODUA())
                .MC_METHODZA(itemStack, MC_CLASSpA.MC_FIELDcA.MC_METHODWA())
            > this.mcaA2
                .MC_METHODUA()
                .MC_METHODYA(this.mcaA2, MC_CLASSpA.MC_FIELDcA.MC_METHODWA())) {
          return 6;
        }

        if (itemStack.MC_METHODUA() == MC_CLASSjA.MC_FIELDSA) {
          return 5;
        }

        if (itemStack.MC_METHODUA() == MC_CLASSjA.MC_FIELDdA) {
          return 4;
        }

        if (itemStack.MC_METHODUA() == MC_CLASSjA.MC_FIELDeA) {
          return 2;
        }

        return 1;
      }
    }

    return 0;
  }

  @Override
  public int getInt(Object abstractTexture) {
    return ((MC_CLASSdB) abstractTexture).MC_METHODJC();
  }

  @Override
  public void applyObject(Object itemStack, int intValue) {
    ((MC_CLASSaA) itemStack).MC_METHOD5E(MC_CLASSPC.MC_FIELD$B, new MC_CLASSQC(intValue, false));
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
    ((MC_CLASSrA) entity)
        .MC_METHOD6E(doubleValue, doubleValue2, doubleValue3, floatValue, floatValue2, intValue);
  }

  @Override
  public void update() {
    MC_CLASS2A.MC_METHODoA();
  }

  @Override
  public boolean matchesObject2(Object item) {
    if (item instanceof MC_CLASSaA) {
      item = ((MC_CLASSaA) item).MC_METHODUA();
    }

    return item instanceof MC_CLASSqA;
  }

  @Override
  public boolean matchesObject16(Object value) {
    return value instanceof MC_CLASS3A;
  }

  @Override
  public boolean containsObject(Object item) {
    if (item instanceof MC_CLASSaA) {
      item = ((MC_CLASSaA) item).MC_METHODUA();
    }

    return item instanceof MC_CLASSnA;
  }

  @Override
  public boolean isValidObject(Object item) {
    if (item instanceof MC_CLASSaA) {
      item = ((MC_CLASSaA) item).MC_METHODUA();
    }

    return item instanceof MC_CLASSVA;
  }

  @Override
  public boolean checkObject(Object item) {
    if (item instanceof MC_CLASSaA) {
      item = ((MC_CLASSaA) item).MC_METHODUA();
    }

    return item instanceof MC_CLASSRC;
  }

  @Override
  public Object getObject(Object player) {
    return ((MC_CLASSYA) player).MC_METHODUC().MC_METHODVC(3);
  }

  @Override
  public Object findObject(Object player) {
    return ((MC_CLASSYA) player).MC_METHODUC().MC_METHODVC(2);
  }

  @Override
  public void execute() {
    this.mcLA.MC_METHODgC().MC_METHODqG(this.mcLA.MC_METHODgC().MC_METHODpG());
  }

  @Override
  public Object fromObject(Object player) {
    return ((MC_CLASSYA) player).MC_METHODUC().MC_METHODVC(1);
  }

  @Override
  public Object parseObject(Object player) {
    return ((MC_CLASSYA) player).MC_METHODUC().MC_METHODVC(0);
  }

  @Override
  public int getInt() {
    return this.mcLA.MC_FIELDLA.MC_METHODTA().MC_FIELDQA;
  }

  @Override
  public void setInt(int selected) {
    this.mcLA.MC_FIELDLA.MC_METHODTA().MC_FIELDQA = selected;
  }

  @Override
  public final boolean supportsObject(Object abstractArrow) {
    ((MC_CLASSSC) abstractArrow).MC_METHOD7E(this.mcNC);
    return this.mcNC.MC_METHOD8E("inGround");
  }

  @Override
  public double findDouble(Object item) {
    item = ((MC_CLASSaA) item).MC_METHODUA();
    double total = this.mcLA.MC_FIELDLA.MC_METHODAF(MC_CLASSWC.MC_FIELD_B);
    Iterator iterator =
        ((MC_CLASSYC) ((MC_CLASSiA) item).MC_METHODBF().MC_METHODCF(MC_CLASSPC.MC_FIELDAC))
            .MC_METHODDF()
            .iterator();

    while (iterator.hasNext()) {
      MC_CLASSZC item2;
      if ((item2 = (MC_CLASSZC) iterator.next()).MC_METHODEF() == MC_CLASSWC.MC_FIELD_B) {
        total += item2.MC_METHODFF().MC_METHODGF();
      }
    }

    return total;
  }

  @Override
  public double getDouble(Object item) {
    if (item instanceof MC_CLASSaA) {
      item = ((MC_CLASSaA) item).MC_METHODUA();
    }

    return ((MC_CLASSYC) ((MC_CLASSiA) item).MC_METHODBF().MC_METHODCF(MC_CLASSPC.MC_FIELDAC))
        .MC_METHODHF(0.0, MC_CLASSXA.MC_FIELDBC);
  }

  @Override
  public void updateObject(Object uniform, Object matrix4f) {
    ((MC_CLASS0A) uniform).MC_METHODUF((Matrix4f) matrix4f);
  }

  @Override
  public Object getObject() {
    return new MC_CLASSkC(this.mcLA, this.mcLA.MC_METHODAC().MC_METHODBC());
  }

  @Override
  public void setObject(Object object3) {
    ((MC_CLASSkC) object3).MC_METHOD7F();
  }

  @Override
  public void tick() {
    this.mcLA.MC_FIELDIA.MC_METHOD8F();
  }

  @Override
  public void writeObject(Object guiGraphics) {
    ((MC_CLASSkC) guiGraphics).MC_METHOD3F().MC_METHOD9F();
  }

  @Override
  public void onObject(Object guiGraphics) {
    ((MC_CLASSkC) guiGraphics).MC_METHOD3F().MC_METHOD0F();
  }

  @Override
  public void applyObject(
      Object guiGraphics, float floatValue, float floatValue2, float floatValue3) {
    ((MC_CLASSkC) guiGraphics).MC_METHOD3F().MC_METHOD$F(floatValue, floatValue2, floatValue3);
  }

  @Override
  public void applyObject(Object guiGraphics, double x, double y, double z) {
    ((MC_CLASSkC) guiGraphics).MC_METHOD3F().MC_METHOD_F(x, y, z);
  }

  @Override
  public void applyObject(Object poseStack) {
    MC_CLASSBB poseStack2 = (MC_CLASSBB) poseStack;
    MC_CLASSSB mainCamera = MC_CLASSLA.MC_METHODBA().MC_FIELD9A.MC_METHOD8B();
    poseStack2.MC_METHOD$B(MC_CLASSTB.MC_FIELD0A.MC_METHOD0B(mainCamera.MC_METHOD9B()));
    poseStack2.MC_METHOD$B(MC_CLASSTB.MC_FIELD$A.MC_METHOD0B(mainCamera.MC_METHOD_B() + 180.0F));
  }

  @Override
  public void applyObject(Object framebufferTarget, Object value) {
    int frameBufferId = this.mcLA.MC_METHOD2A().MC_FIELDHB;
    if (framebufferTarget instanceof FramebufferTarget) {
      this.mcLA.MC_METHOD2A().MC_FIELDHB = ((FramebufferTarget) framebufferTarget).getInt();
    } else if (framebufferTarget instanceof MC_CLASS4A) {
      this.mcLA.MC_METHOD2A().MC_FIELDHB = ((MC_CLASS4A) framebufferTarget).MC_FIELDHB;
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

    if (framebufferTarget instanceof MC_CLASS4A) {
      ((MC_CLASS4A) framebufferTarget).MC_METHOD3A(true);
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

      this.mcLA.MC_METHOD2A().MC_FIELDHB = intValues[0];
      FramebufferAdapter.onBoolean(true);
    }
  }

  @Override
  public Object readObject() {
    if (this.object2 == null) {
      this.object2 =
          createMctC(
              StringTable.STR_TEXTURES_ENTITY_PLAYER_SLIM_STEVE.readString(),
              MC_CLASSsC.MC_FIELDfC);
    }

    return this.object2;
  }

  private static MC_CLASStC createMctC(String text, MC_CLASSsC model) {
    return new MC_CLASStC(MC_CLASSOA.MC_METHODMA(text), null, null, null, model, true);
  }

  @Override
  public boolean isActive() {
    return this.mcLA.MC_METHODTG().MC_METHODUG();
  }

  @Override
  public Object createObject(Object guiMessage, Object component) {
    MC_CLASS3C guiMessage2 = (MC_CLASS3C) guiMessage;
    MC_CLASS4C component2 = (MC_CLASS4C) component;
    return new MC_CLASS3C(
        guiMessage2.MC_METHODkG(),
        component2,
        guiMessage2.MC_METHODlG(),
        guiMessage2.MC_METHODmG());
  }

  @Override
  public boolean matchesObject(Object itemStack2) {
    MC_CLASSiC itemStack;
    if (itemStack2 instanceof MC_CLASSiC) {
      return ((itemStack = (MC_CLASSiC) itemStack2).MC_METHODrG() == MC_CLASSjC.MC_FIELDOC);
    } else {
      return ((MC_CLASS8C) itemStack2).MC_METHODsG();
    }
  }

  @Override
  public boolean matchesObject3(Object serverboundPlayerCommandPacket) {
    if (serverboundPlayerCommandPacket instanceof MC_CLASSiC) {
      MC_CLASSiC serverboundPlayerCommandPacket2;
      return (!((serverboundPlayerCommandPacket2 = (MC_CLASSiC) serverboundPlayerCommandPacket)
                  .MC_METHODrG()
              != MC_CLASSjC.MC_FIELDOC
          && serverboundPlayerCommandPacket2.MC_METHODrG() != MC_CLASSjC.MC_FIELDNC));
    } else {
      return super.matchesObject3(serverboundPlayerCommandPacket);
    }
  }

  @Override
  public Object getObject3(Object renderTarget) {
    return MC_CLASS0C.MC_METHODtG((MC_CLASS4A) renderTarget);
  }

  @Override
  public void setObject2(Object object22) {
    ((MC_CLASS9C) object22).MC_METHODuG(0, false);
  }
}
