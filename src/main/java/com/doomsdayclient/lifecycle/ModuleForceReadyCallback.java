package com.doomsdayclient.lifecycle;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.MappedClass;
import com.doomsdayclient.mapping.MappingMatchValidator;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.function.Function;

public final class ModuleForceReadyCallback implements Function {
  private final DoomsDay doomsDay;

  private ModuleForceReadyCallback(DoomsDay doomsDay2) {
    super();
    this.doomsDay = doomsDay2;
  }

  @Override
  public final Object apply(Object value) {
    if (this.doomsDay.getClassMappingValidators() != null) {
      String className = value.toString();
      MappingMatchValidator mappingMatchValidator;
      if ((mappingMatchValidator =
              (MappingMatchValidator) this.doomsDay.getClassMappingValidators().get(className))
          != null) {
        if (!mappingMatchValidator.isActive()) {
          ClientLog.setProtectedCharSeque(
              new ProtectedStringBuilder(StringTable.STR_FORCING).appendString(className));
          mappingMatchValidator.execute();
          FastArrayList fastArrayList = mappingMatchValidator.getFastArrayList();

          for (int index = 0; index < fastArrayList.getIndex(); index++) {
            ClientLog.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_FORCE_PROCESS)
                    .appendProtectedCharSeque(
                        ((MappedClass) fastArrayList.getObject(index)).getProtectedString()));
            this.doomsDay.classProcessor.setMappedClass(
                (MappedClass) fastArrayList.getObject(index));
          }

          this.doomsDay.onUpdate();
          return this.doomsDay.getTransformedClasses().get(className);
        }

        if (this.doomsDay.getTransformedClasses().get(className) == null) {
          ClientLog.setProtectedCharSeque(
              new ProtectedStringBuilder(StringTable.STR_FORCING_READY).appendString(className));
          this.doomsDay.onUpdate();
          return this.doomsDay.getTransformedClasses().get(className);
        }
      }
    }

    return null;
  }

  public ModuleForceReadyCallback(DoomsDay doomsDay2, byte byteValue) {
    this(doomsDay2);
  }
}
