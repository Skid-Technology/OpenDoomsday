package com.doomsdayclient.agent;

import com.doomsdayclient.BootstrapContext;
import com.doomsdayclient.ClientState;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.hook.processor.ClassProcessor;
import com.doomsdayclient.jvm.ClassReflectionUtil;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lifecycle.FabricModDetector;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.lang.instrument.ClassFileTransformer;
import java.security.ProtectionDomain;

public class JvmtiTransformerAdapter implements ClassFileTransformer {
  private ClientState clientState;
  private BootstrapContext bootstrapContext;
  private DoomsDay doomsDay;
  private boolean enabled = true;
  private BytecodePatchBuffer bytecodePatchBuffer;

  public JvmtiTransformerAdapter(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
    this.bootstrapContext = doomsDay2.bootstrapContext;
    this.clientState = doomsDay2.clientState;
    this.bytecodePatchBuffer = new BytecodePatchBuffer();
    if (doomsDay2.ticks == DoomsDay.count
        || doomsDay2.ticks == DoomsDay.size
        || doomsDay2.ticks == DoomsDay.index) {
      this.bytecodePatchBuffer = new BytecodePatchBuffer();
      DoomsDay.bytecodePatchBuffer = this.bytecodePatchBuffer;
    }

    AgentClassVisitor agentClassVisitor =
        AgentClassVisitor.getAgentClassVisitor(
            new ClassReader(UnsafeMemory.getByteArray(String.class)));
    this.bootstrapContext.getInt(ClassReflectionUtil.fromAgentClassVisitor(agentClassVisitor));
    this.bootstrapContext.findInt(ClassReflectionUtil.findFastArrayList(agentClassVisitor));
  }

  @Override
  public synchronized byte[] transform(
      ClassLoader classLoader,
      String string,
      Class type,
      ProtectionDomain protectionDomain,
      byte[] bytes) {
    try {
      if (classLoader == this.doomsDay.getClass().getClassLoader()) {
        return null;
      }

      AgentClassVisitor agentClassVisitor;
      string =
          (agentClassVisitor = AgentClassVisitor.getAgentClassVisitor(new ClassReader(bytes)))
              .string;
      if (this.bytecodePatchBuffer != null) {
        this.bytecodePatchBuffer.applyString(
            agentClassVisitor.string, agentClassVisitor.string2, agentClassVisitor.strings);
      }

      this.bootstrapContext.setString(string);
      FastArrayList fastArrayList = ClassReflectionUtil.getFastArrayList(agentClassVisitor);
      if (!this.bootstrapContext.matchesFastArrayList(fastArrayList)) {
        return null;
      }

      FabricModDetector fabricModDetector;
      if ((fabricModDetector = this.bootstrapContext.createFabricModDetector(fastArrayList, string))
          .active) {
        DoomsDay.buildLong();
        int intValue =
            this.bootstrapContext.getInt(
                ClassReflectionUtil.fromAgentClassVisitor(agentClassVisitor));
        int intValue2 =
            this.bootstrapContext.findInt(ClassReflectionUtil.findFastArrayList(agentClassVisitor));
        DoomsDay.buildLong();
        if (fabricModDetector.enabled) {
          if (ClientState.staticMember) {
            ;
          }

          if (this.clientState.classLoader == null) {
            this.clientState.classLoader = classLoader;
            this.doomsDay.applyClassLoader(classLoader, string);
          } else if (this.clientState.classLoader != classLoader) {
            this.clientState.active = true;
            ClientLog.onProtectedCharSeque(StringTable.STR_WTF_DIFFERENT_MINECRAFT_LOADER_CLA);
            ClientLog.onProtectedCharSeque(
                new ProtectedStringBuilder()
                    .withObject(this.clientState.classLoader)
                    .appendProtectedCharSeque(StringTable.STR_SPACE)
                    .withObject(classLoader));
          }
        }

        ClassProcessor classProcessor = this.doomsDay.classProcessor;
        if ((this.doomsDay.classProcessor == null || !classProcessor.isEnabled())
            && (fabricModDetector.visible || intValue > 0 || intValue2 > 0)) {
          this.bootstrapContext.update();
        }
      }

      if (this.doomsDay.transformerRegistry != null) {
        boolean enabled2 = this.enabled;
        return this.doomsDay.transformerRegistry.createByteArray(string, bytes, enabled2);
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return null;
  }

  @Override
  public boolean equals(Object enabled2) {
    if (enabled2 != null && enabled2.getClass() == Boolean.class) {
      this.enabled = (Boolean) enabled2;
      return true;
    } else {
      return false;
    }
  }
}
