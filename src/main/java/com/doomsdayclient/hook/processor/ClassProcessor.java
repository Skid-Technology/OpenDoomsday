package com.doomsdayclient.hook.processor;

import com.doomsdayclient.BootstrapContext;
import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.hook.ClassTransformer;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.MappedClass;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public abstract class ClassProcessor {
  public volatile boolean enabled;
  public DoomsDay doomsDay;
  private ClientConfig clientConfig;
  public BootstrapContext bootstrapContext;

  public ClassProcessor(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
    this.bootstrapContext = doomsDay2.bootstrapContext;
    this.clientConfig = doomsDay2.clientConfig;
  }

  public final boolean isEnabled() {
    return this.enabled;
  }

  public abstract void update();

  public abstract boolean isActive();

  public abstract void setMappedClass(MappedClass mappedClass);

  public abstract void refresh();

  public abstract void execute();

  public FastArrayList getFastArrayList() {
    FastArrayList fastArrayList = this.bootstrapContext.getFastArrayList();
    FastArrayList fastArrayList2 = this.doomsDay.transformerRegistry.fastArrayList;

    for (int index = 0; index < fastArrayList2.getIndex(); index++) {
      ClassTransformer classTransformer;
      if (!(classTransformer = (ClassTransformer) fastArrayList2.getObject(index)).enabled
          && classTransformer.isActive()) {
        ClientLog.setProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_NOT_PROCESSED_INJECT_FUNCTION_FOR)
                .appendProtectedCharSeque(classTransformer.mappedClass.getProtectedString()));
        if (!fastArrayList.supportsObject(classTransformer.mappedClass)) {
          fastArrayList.matchesObject(classTransformer.mappedClass);
        }
      }
    }

    return fastArrayList;
  }

  public final Class getClassRef(MappedClass mappedClass) {
    if (!mappedClass.isActive()) {
      int protectedStringIndex = this.bootstrapContext.getIndex();
      int protectedStringIndex2 = this.bootstrapContext.getInt();
      String string;
      if (mappedClass.string != null) {
        string = mappedClass.string;
      } else {
        string = mappedClass.protectedStrings[protectedStringIndex].readString();
      }

      if (string != null && string.length() == 0) {
        return null;
      } else {
        String text = string.replace('/', '.');

        try {
          Class classRef = this.doomsDay.clientState.classLoader.loadClass(text);
          mappedClass.string = string;
          return classRef;
        } catch (Throwable exception) {
          ClientLog.applyThrowable(exception);
          if (protectedStringIndex2 != protectedStringIndex) {
            try {
              text =
                  (string = mappedClass.protectedStrings[protectedStringIndex2].readString())
                      .replace('/', '.');
              Class classRef2 = this.doomsDay.clientState.classLoader.loadClass(text);
              mappedClass.string = string;
              return classRef2;
            } catch (Throwable exception2) {
              ClientLog.applyThrowable(exception2);
            }
          }

          return null;
        }
      }
    } else {
      if (mappedClass.string != null) {
        String string2 = mappedClass.string;

        try {
          String text2 = string2.replace('/', '.');
          return this.doomsDay.clientState.classLoader.loadClass(text2);
        } catch (Throwable exception3) {
        }
      }

      for (int protectedStringIndex3 = 0;
          protectedStringIndex3 < mappedClass.protectedStrings.length;
          protectedStringIndex3++) {
        try {
          String string3;
          String text3 =
              (string3 = mappedClass.protectedStrings[protectedStringIndex3].readString())
                  .replace('/', '.');
          Class classRef3 = this.doomsDay.clientState.classLoader.loadClass(text3);
          mappedClass.string = string3;
          return classRef3;
        } catch (Throwable exception4) {
        }
      }

      return null;
    }
  }
}
