package com.doomsdayclient.jvm;

import com.doomsdayclient.agent.AgentClassVisitor;
import com.doomsdayclient.jvm.classfile.AnnotationAttributeWriter;
import com.doomsdayclient.jvm.classfile.BootstrapMethodsWriter;
import com.doomsdayclient.jvm.classfile.CodeAttributeWriter;
import com.doomsdayclient.jvm.classfile.ConstantPoolReconstructor;
import com.doomsdayclient.jvm.classfile.MethodAttributeWriter;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.FieldMappingResolver;
import com.doomsdayclient.mapping.MethodMappingResolver;
import com.doomsdayclient.reflect.MemberDescriptorPair;
import com.doomsdayclient.reflect.ReflectionBinding;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.io.ConstantPoolWriter;

public final class ClassReflectionUtil {
  private static FastArrayList getFastArrayList(String text) {
    FastArrayList fastArrayList = new FastArrayList();

    for (int textIndex = 0; textIndex < text.length(); textIndex++) {
      if (text.charAt(textIndex) == 'L') {
        int intValue = text.indexOf(59, textIndex + 1);
        String text2 = text.substring(textIndex + 1, intValue);
        fastArrayList.matchesObject(text2);
        textIndex = intValue;
      }
    }

    return fastArrayList;
  }

  public static FastArrayList getFastArrayList(AgentClassVisitor agentClassVisitor) {
    FastArrayList fastArrayList;
    (fastArrayList = new FastArrayList()).matchesObject(agentClassVisitor.string);
    fastArrayList.matchesObject(agentClassVisitor.string2);
    String[] strings = agentClassVisitor.strings;

    for (int stringIndex = 0; stringIndex < strings.length; stringIndex++) {
      String text = strings[stringIndex];
      if (!fastArrayList.supportsObject(text)) {
        fastArrayList.matchesObject(text);
      }
    }

    for (int index = 0; index < agentClassVisitor.fastArrayList4.getIndex(); index++) {
      String string3;
      if ((string3 =
                  ((ConstantPoolWriter) agentClassVisitor.fastArrayList4.getObject(index)).string3)
              .length()
          > 2) {
        FastArrayList fastArrayList2 = getFastArrayList(string3);

        for (int index2 = 0; index2 < fastArrayList2.getIndex(); index2++) {
          if (!fastArrayList.supportsObject(fastArrayList2.getObject(index2))) {
            fastArrayList.matchesObject((String) fastArrayList2.getObject(index2));
          }
        }
      }
    }

    for (int index3 = 0; index3 < agentClassVisitor.fastArrayList3.getIndex(); index3++) {
      String string32;
      ConstantPoolWriter constantPoolWriter;
      if ((string32 =
                  (constantPoolWriter =
                          (ConstantPoolWriter) agentClassVisitor.fastArrayList3.getObject(index3))
                      .string3)
              .length()
          > 2) {
        FastArrayList fastArrayList3 = getFastArrayList(string32);

        for (int index4 = 0; index4 < fastArrayList3.getIndex(); index4++) {
          if (!fastArrayList.supportsObject(fastArrayList3.getObject(index4))) {
            fastArrayList.matchesObject((String) fastArrayList3.getObject(index4));
          }
        }
      }

      if (!fastArrayList.supportsObject(constantPoolWriter.string)) {
        fastArrayList.matchesObject(constantPoolWriter.string);
      }
    }

    for (int index5 = 0; index5 < agentClassVisitor.fastArrayList2.getIndex(); index5++) {
      FastArrayList fastArrayList4 =
          getFastArrayList(
              ((ConstantPoolWriter) agentClassVisitor.fastArrayList2.getObject(index5)).string3);

      for (int index6 = 0; index6 < fastArrayList4.getIndex(); index6++) {
        if (!fastArrayList.supportsObject(fastArrayList4.getObject(index6))) {
          fastArrayList.matchesObject((String) fastArrayList4.getObject(index6));
        }
      }
    }

    for (int index7 = 0; index7 < agentClassVisitor.fastArrayList.getIndex(); index7++) {
      ConstantPoolWriter constantPoolWriter2;
      FastArrayList fastArrayList5 =
          getFastArrayList(
              (constantPoolWriter2 =
                      (ConstantPoolWriter) agentClassVisitor.fastArrayList.getObject(index7))
                  .string3);

      for (int index8 = 0; index8 < fastArrayList5.getIndex(); index8++) {
        if (!fastArrayList.supportsObject(fastArrayList5.getObject(index8))) {
          fastArrayList.matchesObject((String) fastArrayList5.getObject(index8));
        }
      }

      if (!fastArrayList.supportsObject(constantPoolWriter2.string)) {
        fastArrayList.matchesObject(constantPoolWriter2.string);
      }
    }

    return fastArrayList;
  }

  public static FastArrayList getFastArrayList(Class type) {
    FastArrayList fastArrayList = new FastArrayList();

    try {
      applyFastArrayList(fastArrayList, Reflector.getString(type));
      applyFastArrayList(fastArrayList, Reflector.getString(type.getSuperclass()));
      Class[] interfaces = type.getInterfaces();

      for (int interfaceIndex = 0; interfaceIndex < interfaces.length; interfaceIndex++) {
        applyFastArrayList(fastArrayList, Reflector.getString(interfaces[interfaceIndex]));
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return fastArrayList;
  }

  private static FastArrayList createFastArrayList(Class type, FastArrayList fastArrayList) {
    try {
      applyFastArrayList(fastArrayList, Reflector.getString(type));
      applyFastArrayList(fastArrayList, Reflector.getString(type.getSuperclass()));
      Class[] interfaces = type.getInterfaces();

      for (int interfaceIndex = 0; interfaceIndex < interfaces.length; interfaceIndex++) {
        applyFastArrayList(fastArrayList, Reflector.getString(interfaces[interfaceIndex]));
      }

      ReflectionBinding[] reflectionBindingArray;
      if ((reflectionBindingArray = Reflector.constructorInvoker.getReflectionBindingArray(type))
          != null) {
        for (int reflectionBindingIndex = 0;
            reflectionBindingIndex < reflectionBindingArray.length;
            reflectionBindingIndex++) {
          applyFastArrayList(
              fastArrayList,
              reflectionBindingArray[reflectionBindingIndex].protectedString2.readString());
        }
      }

      MemberDescriptorPair[] memberDescriptorPaArray;
      if ((memberDescriptorPaArray = Reflector.constructorInvoker.getMemberDescriptorPaArray(type))
          != null) {
        for (int memberDescriptorPaIndex = 0;
            memberDescriptorPaIndex < memberDescriptorPaArray.length;
            memberDescriptorPaIndex++) {
          applyFastArrayList(
              fastArrayList,
              memberDescriptorPaArray[memberDescriptorPaIndex].protectedString2.readString());
        }
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return fastArrayList;
  }

  public static void applyClassRef(
      Class type,
      FastArrayList fastArrayList,
      FastArrayList fastArrayList2,
      FastArrayList fastArrayList3) {
    try {
      String text = Reflector.constructorInvoker.findString(type);
      fastArrayList.matchesObject(text);
      applyFastArrayList(fastArrayList, Reflector.getString(type.getSuperclass()));
      Class[] interfaces = type.getInterfaces();

      for (int interfaceIndex = 0; interfaceIndex < interfaces.length; interfaceIndex++) {
        applyFastArrayList(fastArrayList, Reflector.getString(interfaces[interfaceIndex]));
      }

      MethodMappingResolver[] methodMappingResolArray;
      if ((methodMappingResolArray = Reflector.constructorInvoker.getMethodMappingResolArray(type))
          != null) {
        for (int methodMappingResolIndex = 0;
            methodMappingResolIndex < methodMappingResolArray.length;
            methodMappingResolIndex++) {
          applyFastArrayList(
              fastArrayList, methodMappingResolArray[methodMappingResolIndex].string2);
        }

        fastArrayList3.setInt(methodMappingResolArray.length);

        for (int methodMappingResolIndex2 = 0;
            methodMappingResolIndex2 < methodMappingResolArray.length;
            methodMappingResolIndex2++) {
          fastArrayList3.matchesObject(
              new ConstantPoolWriter(
                  text,
                  methodMappingResolArray[methodMappingResolIndex2].string,
                  methodMappingResolArray[methodMappingResolIndex2].string2));
        }
      }

      FieldMappingResolver[] fieldMappingResolvArray;
      if ((fieldMappingResolvArray = Reflector.constructorInvoker.getFieldMappingResolvArray(type))
          != null) {
        for (int fieldMappingResolvIndex = 0;
            fieldMappingResolvIndex < fieldMappingResolvArray.length;
            fieldMappingResolvIndex++) {
          applyFastArrayList(
              fastArrayList, fieldMappingResolvArray[fieldMappingResolvIndex].string2);
        }

        fastArrayList2.setInt(fieldMappingResolvArray.length);

        for (int fieldMappingResolvIndex2 = 0;
            fieldMappingResolvIndex2 < fieldMappingResolvArray.length;
            fieldMappingResolvIndex2++) {
          fastArrayList2.matchesObject(
              new ConstantPoolWriter(
                  text,
                  fieldMappingResolvArray[fieldMappingResolvIndex2].string,
                  fieldMappingResolvArray[fieldMappingResolvIndex2].string2));
        }

        return;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public static FastArrayList findFastArrayList(Class type) {
    FastArrayList fastArrayList = new FastArrayList();
    return createFastArrayList(type, fastArrayList);
  }

  public static FastArrayList getFastArrayList(
      AnnotationAttributeWriter annotationAttributeWriter) {
    FastArrayList fastArrayList = new FastArrayList();

    try {
      String text = annotationAttributeWriter.readClassDumpWriter().toString();
      if (!fastArrayList.supportsObject(text)) {
        fastArrayList.matchesObject(text);
      }

      text = annotationAttributeWriter.readClassDumpWriter().toString();
      if (!fastArrayList.supportsObject(text)) {
        fastArrayList.matchesObject(text);
      }

      BootstrapMethodsWriter bootstrapMethodsWr =
          annotationAttributeWriter.readBootstrapMethodsWr();
      int count = 0;

      for (int index = bootstrapMethodsWr.readInt(); count < index; count++) {
        String text2 =
            bootstrapMethodsWr.readClassFileReconstru(count).readClassDumpWriter().toString();
        if (!fastArrayList.supportsObject(text2)) {
          fastArrayList.matchesObject(text2);
        }
      }

      CodeAttributeWriter codeAttributeWrite;
      if ((codeAttributeWrite = annotationAttributeWriter.readCodeAttributeWrite()) != null) {
        int count2 = 0;

        for (int index2 = codeAttributeWrite.readInt(); count2 < index2; count2++) {
          MethodAttributeWriter methodAttributeWri =
              codeAttributeWrite.readMethodAttributeWri(count2);
          applyFastArrayList(fastArrayList, methodAttributeWri.readString());
        }
      }

      ConstantPoolReconstructor constantPoolRecons =
          annotationAttributeWriter.readConstantPoolRecons();
      int count3 = annotationAttributeWriter.getInt();

      for (int index3 = 0; index3 < count3; index3++) {
        short shortValue = annotationAttributeWriter.fromInt(index3);
        applyFastArrayList(fastArrayList, constantPoolRecons.getString(shortValue));
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }

    return fastArrayList;
  }

  private static void applyFastArrayList(FastArrayList fastArrayList, String text) {
    if (text != null) {
      for (int textIndex = 0; textIndex < text.length(); textIndex++) {
        if (text.charAt(textIndex) == 'L') {
          int intValue = text.indexOf(59, textIndex + 1);
          String text2 = text.substring(textIndex + 1, intValue);
          if (!fastArrayList.supportsObject(text2)) {
            fastArrayList.matchesObject(text2);
          }

          textIndex = intValue;
        }
      }
    }
  }

  public static FastArrayList findFastArrayList(AgentClassVisitor agentClassVisitor) {
    FastArrayList fastArrayList;
    (fastArrayList = new FastArrayList()).matchesFastArrayList(agentClassVisitor.fastArrayList2);
    fastArrayList.matchesFastArrayList(agentClassVisitor.fastArrayList);
    return fastArrayList;
  }

  public static FastArrayList fromAgentClassVisitor(AgentClassVisitor agentClassVisitor) {
    FastArrayList fastArrayList;
    (fastArrayList = new FastArrayList()).matchesFastArrayList(agentClassVisitor.fastArrayList4);
    fastArrayList.matchesFastArrayList(agentClassVisitor.fastArrayList3);
    return fastArrayList;
  }

  public static FastArrayList findFastArrayList(
      AnnotationAttributeWriter annotationAttributeWriter) {
    try {
      int count;
      if ((count = annotationAttributeWriter.getInt()) == 0) {
        return null;
      } else {
        ConstantPoolReconstructor constantPoolRecons =
            annotationAttributeWriter.readConstantPoolRecons();
        String text = annotationAttributeWriter.readClassDumpWriter().toString();
        FastArrayList fastArrayList = new FastArrayList(count);

        for (int index = 0; index < count; index++) {
          short shortValue = annotationAttributeWriter.findShort(index);
          short shortValue2 = annotationAttributeWriter.fromInt(index);
          String text2 = constantPoolRecons.getString(shortValue);
          String text3 = constantPoolRecons.getString(shortValue2);
          fastArrayList.matchesObject(new ConstantPoolWriter(text, text2, text3));
        }

        return fastArrayList;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return null;
    }
  }

  public static FastArrayList fromAnnotationAttribut(
      AnnotationAttributeWriter annotationAttributeWriter) {
    try {
      CodeAttributeWriter codeAttributeWrite;
      if ((codeAttributeWrite = annotationAttributeWriter.readCodeAttributeWrite()) == null) {
        return null;
      } else {
        String text = annotationAttributeWriter.readClassDumpWriter().toString();
        int count = codeAttributeWrite.readInt();
        FastArrayList fastArrayList = new FastArrayList(count);

        for (int index = 0; index < count; index++) {
          MethodAttributeWriter methodAttributeWri =
              codeAttributeWrite.readMethodAttributeWri(index);
          fastArrayList.matchesObject(
              new ConstantPoolWriter(
                  text, methodAttributeWri.getString(), methodAttributeWri.readString()));
        }

        return fastArrayList;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
      return null;
    }
  }

  public static FastArrayList fromClassRef(Class type) {
    MemberDescriptorPair[] memberDescriptorPaArray;
    if ((memberDescriptorPaArray = Reflector.constructorInvoker.getMemberDescriptorPaArray(type))
        == null) {
      return null;
    } else {
      FastArrayList fastArrayList = new FastArrayList(memberDescriptorPaArray.length);
      String text = Reflector.constructorInvoker.findString(type);

      for (int memberDescriptorPaIndex = 0;
          memberDescriptorPaIndex < memberDescriptorPaArray.length;
          memberDescriptorPaIndex++) {
        fastArrayList.matchesObject(
            new ConstantPoolWriter(
                text,
                memberDescriptorPaArray[memberDescriptorPaIndex].protectedString.readString(),
                memberDescriptorPaArray[memberDescriptorPaIndex].protectedString2.readString()));
      }

      return fastArrayList;
    }
  }

  public static FastArrayList parseFastArrayList(Class type) {
    ReflectionBinding[] reflectionBindingArray;
    if ((reflectionBindingArray = Reflector.constructorInvoker.getReflectionBindingArray(type))
        == null) {
      return null;
    } else {
      FastArrayList fastArrayList = new FastArrayList(reflectionBindingArray.length);
      String text = Reflector.constructorInvoker.findString(type);

      for (int reflectionBindingIndex = 0;
          reflectionBindingIndex < reflectionBindingArray.length;
          reflectionBindingIndex++) {
        fastArrayList.matchesObject(
            new ConstantPoolWriter(
                text,
                reflectionBindingArray[reflectionBindingIndex].protectedString.readString(),
                reflectionBindingArray[reflectionBindingIndex].protectedString2.readString()));
      }

      return fastArrayList;
    }
  }
}
