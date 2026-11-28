package com.doomsdayclient.util.collections;

import com.doomsdayclient.module.ModuleManager;
import java.util.function.BiFunction;
import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASS8C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSWD;
import net.minecraft.obf.MC_CLASSZA;

public class FastArrayListFunctionAdapter implements BiFunction {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public ModuleManager moduleManager;
  public FastArrayList fastArrayList;
  public FastArrayList fastArrayList2;

  public FastArrayListFunctionAdapter(
      ModuleManager moduleManager2, FastArrayList fastArrayList3, FastArrayList fastArrayList22) {
    this.moduleManager = moduleManager2;
    this.fastArrayList = fastArrayList3;
    this.fastArrayList2 = fastArrayList22;
  }

  public C createC(MC_CLASS8C clipContext, MC_CLASSMA blockPos) {
    MC_CLASSKA blockState = this.mcAA.MC_FIELDiB.MC_METHODqC(blockPos);
    if (this.fastArrayList != null
        && this.fastArrayList.supportsObject(blockState.MC_METHODiC().getClass())) {
      blockState = MC_CLASSWD.MC_FIELD$C.MC_METHODVG();
    }

    if (this.fastArrayList2 != null
        && !this.fastArrayList2.supportsObject(blockState.MC_METHODiC())) {
      blockState = MC_CLASSWD.MC_FIELD$C.MC_METHODVG();
    }

    MC_CLASSZA fluidState = this.mcAA.MC_FIELDiB.MC_METHODvE(blockPos);
    MC_CLASSDA from = clipContext.MC_METHOD1L();
    MC_CLASSDA to = clipContext.MC_METHOD2L();
    MC_CLASSOA blockShape = clipContext.MC_METHOD3L(blockState, this.mcAA.MC_FIELDiB, blockPos);
    C c = this.mcAA.MC_FIELDiB.MC_METHOD4L(from, to, blockPos, blockShape, blockState);
    C c2 =
        clipContext
            .MC_METHOD5L(fluidState, this.mcAA.MC_FIELDiB, blockPos)
            .MC_METHOD6L(from, to, blockPos);
    double doubleValue =
        c == null ? Double.MAX_VALUE : clipContext.MC_METHOD1L().MC_METHODyE(c.MC_METHOD7C());
    double doubleValue2 =
        c2 == null ? Double.MAX_VALUE : clipContext.MC_METHOD1L().MC_METHODyE(c2.MC_METHOD7C());
    return doubleValue <= doubleValue2 ? c : c2;
  }

  @Override
  public Object apply(Object clipContext, Object blockPos) {
    return this.createC((MC_CLASS8C) clipContext, (MC_CLASSMA) blockPos);
  }
}
