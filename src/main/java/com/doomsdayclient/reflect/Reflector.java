package com.doomsdayclient.reflect;

import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.lib.asm.Type;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.MethodMappingResolver;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import java.lang.reflect.Method;

public final class Reflector {
  public static NativeBridge nativeBridge;
  public static ConstructorInvoker constructorInvoker;

  public static MemberDescriptorPair createMemberDescriptorPa(Class type, String text) {
    return constructorInvoker.createMemberDescriptorPa(type, text);
  }

  public static MemberDescriptorPair createMemberDescriptorPa(Object type, String text) {
    return constructorInvoker.createMemberDescriptorPa((Class) type, text);
  }

  public static JvmMemberAccessor createJvmMemberAccessor(Class type, ProtectedString text) {
    MemberDescriptorPair memberDescriptorPa;
    return (memberDescriptorPa = createMemberDescriptorPa(type, text.readString())) == null
        ? null
        : getJvmMemberAccessor(memberDescriptorPa);
  }

  public static MemberDescriptorPair createMemberDescriptorPa(
      Class type, ProtectedString text, ProtectedString text2) {
    try {
      return createMemberDescriptorPa(type, text, text2, false);
    } catch (Throwable exception) {
      return createMemberDescriptorPa(type, text, text2, true);
    }
  }

  public static MemberDescriptorPair createMemberDescriptorPa(
      Class classRef, ProtectedString text, ProtectedString text2, boolean enabled) {
    try {
      long address = nativeBridge.createLong(classRef, text, text2, enabled);
      MemberDescriptorPair memberDescriptorPa;
      (memberDescriptorPa = new MemberDescriptorPair(text, text2)).address = address;
      memberDescriptorPa.classRef = classRef;
      memberDescriptorPa.enabled = enabled;
      return memberDescriptorPa;
    } catch (Throwable exception) {
      return null;
    }
  }

  public static Object getObject(ProtectedString text) {
    try {
      return constructorInvoker.getObject(text);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return null;
    }
  }

  public static Object createObject(ProtectedString text, Object value) {
    try {
      return constructorInvoker.createObject(text, value);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return null;
    }
  }

  public static MemberDescriptorPair createMemberDescriptorPa(Class type, ProtectedString text) {
    return constructorInvoker.createMemberDescriptorPa(type, text);
  }

  public static ReflectionBinding createReflectionBinding(Class type, ProtectedString text) {
    return constructorInvoker.createReflectionBinding(type, text);
  }

  public static String getString(Class type) {
    return type == null ? null : constructorInvoker.getString(type);
  }

  public static ReflectionBinding computeReflectionBinding(Class classRef, ProtectedString text) {
    try {
      long address = nativeBridge.createLong((Object) classRef, StringTable.STR_INIT, text, false);
      ReflectionBinding reflectionBinding;
      (reflectionBinding = new ReflectionBinding(StringTable.STR_INIT, text)).address = address;
      reflectionBinding.classRef = classRef;
      reflectionBinding.enabled = false;
      return reflectionBinding;
    } catch (Throwable exception) {
      return null;
    }
  }

  public static ReflectionBinding createReflectionBinding(
      Class type, ProtectedString text, ProtectedString text2) {
    try {
      return createReflectionBinding(type, text, text2, false);
    } catch (Throwable exception) {
      return createReflectionBinding(type, text, text2, true);
    }
  }

  public static ReflectionBinding createReflectionBinding(
      Object value, ProtectedString text, ProtectedString text2) {
    try {
      return createReflectionBinding(value, text, text2, false);
    } catch (Throwable exception) {
      return createReflectionBinding(value, text, text2, true);
    }
  }

  public static ReflectionBinding createReflectionBinding(
      Object classRef, ProtectedString text, ProtectedString text2, boolean enabled) {
    try {
      long address = nativeBridge.createLong(classRef, text, text2, enabled);
      ReflectionBinding reflectionBinding;
      (reflectionBinding = new ReflectionBinding(text, text2)).address = address;
      reflectionBinding.classRef = (Class) classRef;
      reflectionBinding.enabled = enabled;
      return reflectionBinding;
    } catch (Throwable exception) {
      return null;
    }
  }

  public static ReflectionBinding createReflectionBinding(
      Class classRef, ProtectedString text, ProtectedString text2, boolean enabled) {
    try {
      long address = nativeBridge.createLong((Object) classRef, text, text2, enabled);
      ReflectionBinding reflectionBinding;
      (reflectionBinding = new ReflectionBinding(text, text2)).address = address;
      reflectionBinding.classRef = classRef;
      reflectionBinding.enabled = enabled;
      return reflectionBinding;
    } catch (Throwable exception) {
      return null;
    }
  }

  public static JvmMethodInvoker getJvmMethodInvoker(ReflectionBinding reflectionBinding) {
    return new JvmMethodInvoker(
        nativeBridge,
        reflectionBinding.classRef,
        reflectionBinding.protectedString,
        reflectionBinding.protectedString2,
        reflectionBinding.enabled);
  }

  public static JvmMemberAccessor createJvmMemberAccessor(Class type, String text) {
    MemberDescriptorPair memberDescriptorPa;
    return (memberDescriptorPa = createMemberDescriptorPa(type, text)) == null
        ? null
        : getJvmMemberAccessor(memberDescriptorPa);
  }

  public static JvmMemberAccessor getJvmMemberAccessor(MemberDescriptorPair memberDescriptorPair) {
    return new JvmMemberAccessor(
        nativeBridge,
        memberDescriptorPair.classRef,
        memberDescriptorPair.protectedString,
        memberDescriptorPair.protectedString2,
        memberDescriptorPair.enabled);
  }

  public static void setClassRef(Class classRef) {
    try {
      nativeBridge.createLong(
          (Object) classRef, StringTable.STR_HASHCODE, StringTable.STR_I, false);
    } catch (Throwable exception) {
    }
  }

  public static MethodInvoker createMethodInvoker(Class owner, MethodMappingResolver mapping) {
    Method matchingMethod = null;
    for (Method method : owner.getDeclaredMethods()) {
      if (method.getName().equals(mapping.string)
          && Type.getString(method).equals(mapping.string2)) {
        matchingMethod = method;
        break;
      }
    }
    return new JdkMethodInvoker(matchingMethod);
  }

  public static JvmMethodInvoker createJvmMethodInvoker(
      Object type, ProtectedString text, ProtectedString text2) {
    return new JvmMethodInvoker(nativeBridge, createReflectionBinding((Class) type, text, text2));
  }

  public static JvmMethodInvoker findJvmMethodInvoker(ReflectionBinding reflectionBinding) {
    return new JvmMethodInvoker(nativeBridge, reflectionBinding);
  }

  public static JvmFieldAccessor getJvmFieldAccessor(ReflectionBinding reflectionBinding) {
    return new JvmFieldAccessor(nativeBridge, reflectionBinding);
  }

  public static JvmFieldAccessor createJvmFieldAccessor(Object type, ProtectedString text) {
    ReflectionBinding reflectionBinding;
    if ((reflectionBinding = computeReflectionBinding((Class) type, text)) == null) {
      throw new ClientRuntimeException(
          new ProtectedStringBuilder(StringTable.STR_FAILED_TO_FIND_CONSTRUCTOR_IN)
              .withObject(type));
    } else {
      return new JvmFieldAccessor(nativeBridge, reflectionBinding);
    }
  }

  public static JvmFieldAccessor createJvmFieldAccessor(Object type, Object... arguments) {
    Object[] arguments2 = arguments;
    ProtectedStringBuilder builder;
    (builder = new ProtectedStringBuilder()).appendChar('(');

    for (int argumentIndex = 0; argumentIndex < arguments2.length; argumentIndex++) {
      if (arguments2[argumentIndex] == byte.class) {
        builder.appendChar('B');
      } else if (arguments2[argumentIndex] == short.class) {
        builder.appendChar('S');
      } else if (arguments2[argumentIndex] == int.class) {
        builder.appendChar('I');
      } else if (arguments2[argumentIndex] == long.class) {
        builder.appendChar('J');
      } else if (arguments2[argumentIndex] == char.class) {
        builder.appendChar('C');
      } else if (arguments2[argumentIndex] == boolean.class) {
        builder.appendChar('Z');
      } else if (arguments2[argumentIndex] == float.class) {
        builder.appendChar('F');
      } else if (arguments2[argumentIndex] == double.class) {
        builder.appendChar('D');
      } else {
        Class type2 = (Class) arguments2[argumentIndex];
        builder.appendProtectedCharSeque(constructorInvoker.getProtectedString(type2));
      }
    }

    builder.appendChar(')');
    builder.appendChar('V');
    ReflectionBinding reflectionBinding;
    if ((reflectionBinding =
            createReflectionBinding(
                (Class) type, StringTable.STR_INIT, builder.getProtectedString()))
        == null) {
      throw new ClientRuntimeException(
          new ProtectedStringBuilder(StringTable.STR_FAILED_TO_FIND_CONSTRUCTOR_IN)
              .withObject(type));
    } else {
      return new JvmFieldAccessor(nativeBridge, reflectionBinding);
    }
  }

  public static Object createObject(Class value, ProtectedString text, Object value2) {
    long longValue;
    if ((longValue = nativeBridge.createLong((Object) value, StringTable.STR_INIT, text, false))
        == 0L) {
      throw new ClientRuntimeException(
          new ProtectedStringBuilder(StringTable.STR_FAILED_TO_FIND_CONSTRUCTOR_IN)
              .appendClassRef(value));
    } else {
      Object value3;
      if ((value3 = nativeBridge.createObject(value, longValue, value2)) == null) {
        throw new ClientRuntimeException(
            new ProtectedStringBuilder(StringTable.STR_FAILED_TO_CREATE_INSTANCE_OF)
                .appendClassRef(value));
      } else {
        return value3;
      }
    }
  }

  public static Object getObject(Class value) {
    long longValue;
    if ((longValue =
            nativeBridge.createLong(
                (Object) value, StringTable.STR_INIT, StringTable.protectedString2, false))
        == 0L) {
      throw new ClientRuntimeException(
          new ProtectedStringBuilder(StringTable.STR_FAILED_TO_FIND_CONSTRUCTOR_IN)
              .appendClassRef(value));
    } else {
      Object value2;
      if ((value2 = nativeBridge.computeObject(value, longValue)) == null) {
        throw new ClientRuntimeException(
            new ProtectedStringBuilder(StringTable.STR_FAILED_TO_CREATE_INSTANCE_OF)
                .appendClassRef(value));
      } else {
        return value2;
      }
    }
  }
}
