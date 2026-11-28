package com.doomsdayclient.hook.transformer.mod;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.hook.ClassTransformer;
import com.doomsdayclient.hook.HookRegistry;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lib.asm.ClassWriter;
import com.doomsdayclient.lib.asm.tree.AbstractInsnNode;
import com.doomsdayclient.lib.asm.tree.ClassNode;
import com.doomsdayclient.lib.asm.tree.InsnNode;
import com.doomsdayclient.lib.asm.tree.MethodInsnNode;
import com.doomsdayclient.lib.asm.tree.MethodNode;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import java.util.Iterator;

public final class SalwyrrCheatDetectTransformer extends ClassTransformer {
  public SalwyrrCheatDetectTransformer(HookRegistry hookRegistry2, DoomsDay doomsDay2) {
    super(
        resolveClassMapping(
            false, StringTable.STR_FR_SALWYRR_CLIENT_CHEATDETECT_A, StringTable.STR_LLLIII),
        hookRegistry2,
        doomsDay2);
  }

  @Override
  public final byte[] getByteArray(byte[] bytes) {
    ClassReader classReader = new ClassReader(bytes);
    ClassNode classNode = new ClassNode();
    classReader.applyClassVisitor(classNode, 0);

    for (int list12Index = 0; list12Index < classNode.list12.size(); list12Index++) {
      MethodNode methodNode = (MethodNode) classNode.list12.get(list12Index);
      MethodNode methodNode2 = null;
      Iterator iterator = methodNode.insnList.iterator();

      while (iterator.hasNext()) {
        AbstractInsnNode item;
        MethodInsnNode methodInsnNode;
        if ((item = (AbstractInsnNode) iterator.next()) instanceof MethodInsnNode
            && (methodInsnNode = (MethodInsnNode) item).string.startsWith("java")
            && methodInsnNode.string2.equals("exit")
            && methodInsnNode.string3.equals("(I)V")) {
          methodNode2 = methodNode;
          break;
        }
      }

      if (methodNode2 != null) {
        methodNode.insnList.writeAbstractInsnNode(
            methodNode.insnList.getAbstractInsnNode(), new InsnNode(177));
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_SALWYRR_PATCHED)
                .appendString(methodNode2.string)
                .appendString(methodNode2.string2));
      }
    }

    ClassWriter classWriter = new ClassWriter(classReader, 2);
    classNode.setClassWriter(classWriter);
    return classWriter.getByteArray();
  }

  @Override
  public final boolean isActive() {
    return super.doomsDay.clientState.initialized;
  }
}
