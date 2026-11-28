package com.doomsdayclient.mc.combat;

import java.util.function.Function;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASSDB;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSjA;
import net.minecraft.obf.MC_CLASSkA;

public class AttackDamageEvaluatorFunction1_14 implements Function {
  public MC_CLASSjA getMcjA(MC_CLASS6B rayTraceContext) {
    MC_CLASSMA vector3d = rayTraceContext.MC_METHOD1J().MC_METHOD6J(rayTraceContext.MC_METHOD2J());
    return MC_CLASSjA.MC_METHOD8J(
        rayTraceContext.MC_METHOD2J(),
        MC_CLASSDB.MC_METHOD7J(vector3d.MC_FIELDSA, vector3d.MC_FIELDTA, vector3d.MC_FIELDUA),
        new MC_CLASSkA(rayTraceContext.MC_METHOD2J()));
  }

  @Override
  public Object apply(Object rayTraceContext) {
    return this.getMcjA((MC_CLASS6B) rayTraceContext);
  }
}
