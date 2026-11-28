package com.doomsdayclient.agent;

import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lib.asm.ClassVisitor;
import com.doomsdayclient.lib.asm.FieldVisitor;
import com.doomsdayclient.lib.asm.MethodVisitor;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.io.ConstantPoolWriter;

public final class AgentClassVisitor extends ClassVisitor {
  public String string;
  public String string2;
  public String[] strings;
  public FastArrayList fastArrayList = new FastArrayList();
  public FastArrayList fastArrayList2 = new FastArrayList();
  public FastArrayList fastArrayList3 = new FastArrayList();
  public FastArrayList fastArrayList4 = new FastArrayList();

  public AgentClassVisitor() {
    super((byte) 0);
  }

  @Override
  public final MethodVisitor createMethodVisitor(
      int intValue, String text, String text2, String text3, String[] strings2) {
    ConstantPoolWriter constantPoolWriter = new ConstantPoolWriter(this.string, text, text2);
    this.fastArrayList.matchesObject(constantPoolWriter);
    MethodVisitor methodVisitor = super.createMethodVisitor(intValue, text, text2, text3, strings2);
    return new AgentMethodVisitor(this, methodVisitor);
  }

  @Override
  public final FieldVisitor createFieldVisitor(
      int intValue, String text, String text2, String text3, Object value) {
    ConstantPoolWriter constantPoolWriter = new ConstantPoolWriter(this.string, text, text2);
    this.fastArrayList4.matchesObject(constantPoolWriter);
    return super.createFieldVisitor(intValue, text, text2, text3, value);
  }

  public static AgentClassVisitor getAgentClassVisitor(ClassReader classReader) {
    AgentClassVisitor agentClassVisitor;
    (agentClassVisitor = new AgentClassVisitor()).string = classReader.getString();
    agentClassVisitor.string2 = classReader.readString();
    agentClassVisitor.strings = classReader.getStringArray();
    classReader.applyClassVisitor(agentClassVisitor, 4);
    return agentClassVisitor;
  }
}
