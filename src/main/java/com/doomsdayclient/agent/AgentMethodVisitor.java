package com.doomsdayclient.agent;

import com.doomsdayclient.lib.asm.Handle;
import com.doomsdayclient.lib.asm.MethodVisitor;
import com.doomsdayclient.util.io.ConstantPoolWriter;

public final class AgentMethodVisitor extends MethodVisitor {
  private AgentClassVisitor agentClassVisitor;

  public AgentMethodVisitor(AgentClassVisitor agentClassVisitor2, MethodVisitor methodVisitor2) {
    super(methodVisitor2);
    this.agentClassVisitor = agentClassVisitor2;
  }

  @Override
  public final void applyInt(int intValue, String text, String text2, String text3) {
    ConstantPoolWriter constantPoolWriter = new ConstantPoolWriter(text, text2, text3);
    if (!this.agentClassVisitor.fastArrayList3.supportsObject(constantPoolWriter)) {
      this.agentClassVisitor.fastArrayList3.matchesObject(constantPoolWriter);
    }

    super.applyInt(intValue, text, text2, text3);
  }

  @Override
  public final void applyString(
      String text, String text2, Handle handle, Object[] arguments, int[] integers) {
    super.applyString(text, text2, handle, arguments, integers);
  }

  @Override
  public final void applyInt(int intValue, String text, String text2, String text3, boolean flag) {
    ConstantPoolWriter constantPoolWriter = new ConstantPoolWriter(text, text2, text3);
    if (!this.agentClassVisitor.fastArrayList.supportsObject(constantPoolWriter)) {
      this.agentClassVisitor.fastArrayList.matchesObject(constantPoolWriter);
    }

    super.applyInt(intValue, text, text2, text3, flag);
  }
}
