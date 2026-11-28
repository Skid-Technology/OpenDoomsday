package com.doomsdayclient.util.collections;

import com.doomsdayclient.module.ModuleManager;
import java.util.function.BiFunction;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSYA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSnA;

public class FastArrayListFunction implements BiFunction {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public ModuleManager moduleManager;
  public FastArrayList fastArrayList;
  public FastArrayList fastArrayList2;

  public FastArrayListFunction(
      ModuleManager moduleManager2, FastArrayList fastArrayList3, FastArrayList fastArrayList22) {
    this.moduleManager = moduleManager2;
    this.fastArrayList = fastArrayList3;
    this.fastArrayList2 = fastArrayList22;
  }

  public MC_CLASSjA createMcjA(MC_CLASS6B rayTraceContext, MC_CLASSkA blockPos) {
    MC_CLASSnA defaultState = this.mcAA.MC_FIELDjA.MC_METHOD4A(blockPos);
    if (this.fastArrayList != null
        && this.fastArrayList.supportsObject(defaultState.MC_METHODuB().getClass())) {
      defaultState = MC_CLASS0A.MC_FIELDPB.MC_METHODJD();
    }

    if (this.fastArrayList2 != null
        && !this.fastArrayList2.supportsObject(defaultState.MC_METHODuB())) {
      defaultState = MC_CLASS0A.MC_FIELDPB.MC_METHODJD();
    }

    Object value = this.moduleManager.minecraftBridge.minecraftGameBridge.getObject11(blockPos);
    MC_CLASSMA startVec = rayTraceContext.MC_METHOD1J();
    MC_CLASSMA endVec = rayTraceContext.MC_METHOD2J();
    MC_CLASSYA blockShape =
        rayTraceContext.MC_METHOD3J(defaultState, this.mcAA.MC_FIELDjA, blockPos);
    MC_CLASSjA blockRayTraceResult =
        this.mcAA.MC_FIELDjA.MC_METHOD4J(startVec, endVec, blockPos, blockShape, defaultState);
    MC_CLASSjA blockRayTraceResult2 =
        ((MC_CLASSYA)
                this.moduleManager.minecraftBridge.minecraftGameBridge.createObject(
                    rayTraceContext, value, this.mcAA.MC_FIELDjA, blockPos))
            .MC_METHOD5J(startVec, endVec, blockPos);
    double doubleValue =
        blockRayTraceResult == null
            ? Double.MAX_VALUE
            : rayTraceContext.MC_METHOD1J().MC_METHODNE(blockRayTraceResult.MC_METHODYD());
    double doubleValue2 =
        blockRayTraceResult2 == null
            ? Double.MAX_VALUE
            : rayTraceContext.MC_METHOD1J().MC_METHODNE(blockRayTraceResult2.MC_METHODYD());
    return doubleValue <= doubleValue2 ? blockRayTraceResult : blockRayTraceResult2;
  }

  @Override
  public Object apply(Object rayTraceContext, Object blockPos) {
    return this.createMcjA((MC_CLASS6B) rayTraceContext, (MC_CLASSkA) blockPos);
  }
}
