package com.doomsdayclient.mc.render;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.versions.MethodMappings_1_16_5;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.MemberDescriptorPair;
import com.doomsdayclient.reflect.MethodInvoker;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import io.netty.buffer.UnpooledByteBufAllocator;
import java.util.function.BiConsumer;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS8A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSBA;
import net.minecraft.obf.MC_CLASSCG;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASShG;
import net.minecraft.obf.MC_CLASSmF;
import net.minecraft.obf.MC_CLASSnA;

public class PostChainEffectAccess1_16 extends PostChainEffectAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public MemberAccessorBase memberAccessorBase;
  public MethodInvoker methodInvoker;
  public boolean enabled;
  public MC_CLASS8A mc8A;

  public PostChainEffectAccess1_16() {
    ProtectedString[] texts =
        new ProtectedString[] {
          StringTable.STR_AG,
          StringTable.STR_FIELD_74320_O,
          StringTable.STR_THIRDPERSONVIEW,
          StringTable.STR_FIELD_1850,
          StringTable.STR_PERSPECTIVE
        };
    Class<MC_CLASSBA> classValue = MC_CLASSBA.class;
    MemberDescriptorPair memberDescriptorPa;
    if ((memberDescriptorPa =
            Reflector.constructorInvoker.createMemberDescriptorPa(classValue, texts))
        != null) {
      this.memberAccessorBase = Reflector.getJvmMemberAccessor(memberDescriptorPa);
    }
  }

  @Override
  public void execute() {
    MC_CLASSRD bufferSource;
    (bufferSource = this.mcAA.MC_METHODiG().MC_METHODtG()).MC_METHODAP(MC_CLASSCG.MC_METHODiP());
    bufferSource.MC_METHODAP(MC_CLASSCG.MC_METHODjP());
  }

  @Override
  public boolean isActive() {
    return (this.memberAccessorBase.readInt(this.mcAA.MC_FIELDAA) == 0);
  }

  @Override
  public boolean isValid() {
    return (this.memberAccessorBase.readInt(this.mcAA.MC_FIELDAA) == 1);
  }

  @Override
  public boolean isReady() {
    return (this.memberAccessorBase.readInt(this.mcAA.MC_FIELDAA) == 2);
  }

  @Override
  public void applyObject(Object value, int intValue) {
    try {
      if (this.methodInvoker != null && !this.enabled) {
        MethodMappings_1_16_5 methodMappings_1_1 =
            super.moduleManager.doomsDay.bootstrapContext.buildMethodMappings_1_1();
        this.methodInvoker =
            super.moduleManager.worldStateAdapter.getMethodInvoker(
                methodMappings_1_1.mappedMethod111);
      }
    } catch (Throwable exception) {
      this.enabled = true;
    }

    if (this.methodInvoker != null) {
      this.methodInvoker.createObject(value, intValue);
    }
  }

  @Override
  public void applyObject(Object packet2, BiConsumer biConsumer) {
    if (this.mc8A == null) {
      this.mc8A = new MC_CLASS8A(UnpooledByteBufAllocator.DEFAULT.directBuffer(8192));
    }

    this.mc8A.MC_METHOD6Q();
    this.mc8A.MC_METHOD7Q();
    MC_CLASShG packet = (MC_CLASShG) packet2;

    try {
      packet.MC_METHOD5Q(this.mc8A);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    MC_CLASSmF chunkPos = new MC_CLASSmF(this.mc8A.MC_METHOD8Q(), this.mc8A.MC_METHOD8Q());
    int count = this.mc8A.MC_METHODlB();

    for (int index = 0; index < count; index++) {
      PerspectiveViewAccess perspectiveViewAccess =
          new PerspectiveViewAccess(
              chunkPos,
              this.mc8A.MC_METHOD9Q(),
              (MC_CLASSnA) A.MC_FIELDaK.MC_METHOD0Q(this.mc8A.MC_METHODlB()));
      biConsumer.accept(perspectiveViewAccess.getMckA(), perspectiveViewAccess.getMcnA());
    }
  }
}
