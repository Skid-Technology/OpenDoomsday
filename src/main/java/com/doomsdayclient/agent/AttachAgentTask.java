package com.doomsdayclient.agent;

import com.doomsdayclient.BootstrapContext;
import com.doomsdayclient.ClientState;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.jvm.ClassReflectionUtil;
import com.doomsdayclient.lib.asm.ClassReader;
import com.doomsdayclient.lifecycle.FabricModDetector;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.concurrent.Callable;

public final class AttachAgentTask implements Callable {
  private Object[] objects;
  private ClientState clientState;
  private BootstrapContext bootstrapContext;
  private DoomsDay doomsDay;
  private BytecodePatchBuffer bytecodePatchBuffer;

  public AttachAgentTask(Object[] objects2, DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
    this.bootstrapContext = doomsDay2.bootstrapContext;
    this.clientState = doomsDay2.clientState;
    this.objects = objects2;
    this.bytecodePatchBuffer = new BytecodePatchBuffer();
    DoomsDay.bytecodePatchBuffer = this.bytecodePatchBuffer;
  }

  @Override
  public final Object call() {
    byte[] bytes;
    if ((bytes = (byte[]) this.objects[2]) == null) {
      return bytes;
    } else {
      try {
        AgentClassVisitor agentClassVisitor;
        String string =
            (agentClassVisitor = AgentClassVisitor.getAgentClassVisitor(new ClassReader(bytes)))
                .string;
        this.bytecodePatchBuffer.applyString(
            agentClassVisitor.string, agentClassVisitor.string2, agentClassVisitor.strings);
        this.bootstrapContext.setString(string);
        FastArrayList fastArrayList = ClassReflectionUtil.getFastArrayList(agentClassVisitor);
        if (!this.bootstrapContext.matchesFastArrayList(fastArrayList)) {
          return bytes;
        }

        FabricModDetector fabricModDetector;
        if ((fabricModDetector =
                this.bootstrapContext.createFabricModDetector(fastArrayList, string))
            .active) {
          int intValue =
              this.bootstrapContext.getInt(
                  ClassReflectionUtil.fromAgentClassVisitor(agentClassVisitor));
          int intValue2 =
              this.bootstrapContext.findInt(
                  ClassReflectionUtil.findFastArrayList(agentClassVisitor));
          if (fabricModDetector.visible || intValue > 0 || intValue2 > 0) {
            this.bootstrapContext.update();
          }
        }

        byte[] bytes2;
        if ((bytes2 = this.doomsDay.transformerRegistry.createByteArray(string, bytes, true))
            != null) {
          return bytes2;
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }

      return bytes;
    }
  }
}
