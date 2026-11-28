package com.doomsdayclient.module.helper;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.FieldMappingResolver;
import com.doomsdayclient.mapping.MappedField;
import com.doomsdayclient.mapping.MappedMethod;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.MethodInvoker;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.reflect.UnsafeFieldAccessor;
import com.doomsdayclient.text.ProtectedString;

public abstract class ModuleSessionAdapter {
  public ModuleManager moduleManager;
  private DoomsDay doomsDay;

  public ModuleSessionAdapter(ModuleManager moduleManager2) {
    this.moduleManager = moduleManager2;
    this.doomsDay = this.moduleManager.doomsDay;
  }

  public final MethodInvoker getMethodInvoker(MappedMethod mappedMethod) {
    try {
      return createMethodInvoker(this.doomsDay, mappedMethod);
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
      return null;
    }
  }

  public static MethodInvoker createMethodInvoker(DoomsDay doomsDay2, MappedMethod mappedMethod) {
    try {
      String string = mappedMethod.mappedClass2.string;
      byte byteValue = 0;
      if (string == null) {
        string =
            mappedMethod.mappedClass2.protectedStrings[doomsDay2.bootstrapContext.getIndex()]
                .readString();
        byteValue = 1;
      }

      Class owner = doomsDay2.clientState.classLoader.loadClass(string.replace('/', '.'));
      if (byteValue != 0) {
        doomsDay2.bootstrapContext.setClassRef(owner);
      }

      return Reflector.createMethodInvoker(owner, mappedMethod.methodMappingResolver);
    } catch (ClassNotFoundException classNotFoundException) {
      return null;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      return null;
    }
  }

  public final MemberAccessorBase getMemberAccessorBase(MappedField mappedField) {
    return this.createMemberAccessorBase(mappedField, true);
  }

  public final MemberAccessorBase findMemberAccessorBase(MappedField mappedField) {
    return this.createMemberAccessorBase(mappedField, false);
  }

  private MemberAccessorBase createMemberAccessorBase(MappedField mappedField, boolean flag) {
    if (mappedField == null) {
      return null;
    } else {
      try {
        return createMemberAccessorBase(this.doomsDay, mappedField, flag);
      } catch (Exception exception) {
        ClientLog.applyThrowable(exception);
        return null;
      }
    }
  }

  public static MemberAccessorBase createMemberAccessorBase(
      DoomsDay doomsDay2, MappedField mappedField, boolean flag) {
    try {
      Class classRef = createClassRef(doomsDay2, mappedField);
      return MemberAccessorBase.createMemberAccessorBase(
          doomsDay2.nativeBridge, classRef, mappedField.fieldMappingResolver, flag);
    } catch (ClassNotFoundException classNotFoundException) {
      return null;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      return null;
    }
  }

  public final UnsafeFieldAccessor getUnsafeFieldAccesso(MappedField mappedField) {
    return createUnsafeFieldAccesso(this.doomsDay, mappedField);
  }

  private static UnsafeFieldAccessor createUnsafeFieldAccesso(
      DoomsDay doomsDay2, MappedField mappedField) {
    try {
      Class classRef = createClassRef(doomsDay2, mappedField);
      FieldMappingResolver fieldMappingResolver = mappedField.fieldMappingResolver;
      return new UnsafeFieldAccessor(
          classRef,
          new ProtectedString(fieldMappingResolver.string),
          new ProtectedString(fieldMappingResolver.string2));
    } catch (ClassNotFoundException classNotFoundException) {
      return null;
    } catch (NoClassDefFoundError noClassDefFoundError) {
      return null;
    }
  }

  private static Class createClassRef(DoomsDay doomsDay2, MappedField mappedField)
      throws ClassNotFoundException {
    String string = mappedField.mappedClass2.string;
    byte byteValue = 0;
    if (string == null) {
      string =
          mappedField.mappedClass2.protectedStrings[doomsDay2.bootstrapContext.getIndex()]
              .readString();
      byteValue = 1;
    }

    Class classRef = doomsDay2.clientState.classLoader.loadClass(string.replace('/', '.'));
    if (byteValue != 0) {
      doomsDay2.bootstrapContext.setClassRef(classRef);
    }

    return classRef;
  }
}
