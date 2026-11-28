package com.doomsdayclient.jvm;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.JvmMemberAccessor;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.StringTable;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class JvmArgsCleaner implements Runnable {
  @Override
  public final void run() {
    try {
      ManagementFactory.getRuntimeMXBean().getInputArguments();
      Class type = null;

      try {
        type = Class.forName(StringTable.STR_SUN_MANAGEMENT_RUNTIMEIMPL.readString());
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
        ClientLog.setProtectedCharSeque(StringTable.STR_OPENJ9);
      }

      if (type != null) {
        JvmMemberAccessor jvmMemberAccessor =
            Reflector.getJvmMemberAccessor(
                Reflector.createMemberDescriptorPa(type, StringTable.STR_JVM.readString()));
        JvmMemberAccessor jvmMemberAccessor2 =
            Reflector.getJvmMemberAccessor(
                Reflector.createMemberDescriptorPa(
                    Class.forName(StringTable.STR_SUN_MANAGEMENT_VMMANAGEMENTIMPL.readString()),
                    StringTable.STR_VMARGS.readString()));
        type = (Class) jvmMemberAccessor.readObject(ManagementFactory.getRuntimeMXBean());
        List items = (List) jvmMemberAccessor2.readObject(type);
        String text = StringTable.STR_JAVAAGENT.readString();
        String text2 = StringTable.STR_AGENTLIB.readString();
        ArrayList items2 = new ArrayList();

        for (int index = 0; index < items.size(); index++) {
          if (!((String) items.get(index)).startsWith(text)
              && !((String) items.get(index)).startsWith(text2)) {
            items2.add((String) items.get(index));
          }
        }

        List items3 = Collections.unmodifiableList(items2);
        jvmMemberAccessor2.writeObject(type, items3);
        ClientLog.setProtectedCharSeque(StringTable.STR_ARGUMENTS_PATCHED);
      }
    } catch (Throwable exception2) {
      ClientLog.applyThrowable(exception2);
    }
  }
}
