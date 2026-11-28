package com.doomsdayclient.mc.combat;

import java.util.function.Function;
import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASS8C;
import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSUD;
import net.minecraft.obf.MC_CLASSaA;

public class AttackDamageEvaluatorFunction1_17 implements Function {
  public C getC(MC_CLASS8C clipContext) {
    MC_CLASSDA vec3 = clipContext.MC_METHOD1L().MC_METHOD0L(clipContext.MC_METHOD2L());
    return C.MC_METHODUE(
        clipContext.MC_METHOD2L(),
        MC_CLASSaA.MC_METHODXF(vec3.MC_FIELDlA, vec3.MC_FIELDmA, vec3.MC_FIELDnA),
        getMcMA(clipContext.MC_METHOD2L()));
  }

  public static MC_CLASSMA createMcMA(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return new MC_CLASSMA(
        MC_CLASSBD.MC_METHODXC(doubleValue),
        MC_CLASSBD.MC_METHODXC(doubleValue2),
        MC_CLASSBD.MC_METHODXC(doubleValue3));
  }

  public static MC_CLASSMA getMcMA(MC_CLASSUD position) {
    return createMcMA(position.MC_METHODYC(), position.MC_METHODZC(), position.MC_METHODaC());
  }

  @Override
  public Object apply(Object clipContext) {
    return this.getC((MC_CLASS8C) clipContext);
  }
}
