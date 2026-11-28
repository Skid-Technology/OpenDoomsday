package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.lib.asm.AnnotationVisitor;
import com.doomsdayclient.lib.asm.Attribute;
import com.doomsdayclient.lib.asm.Handle;
import com.doomsdayclient.lib.asm.Label;
import com.doomsdayclient.lib.asm.MethodVisitor;
import com.doomsdayclient.lib.asm.MethodWriter;
import com.doomsdayclient.lib.asm.Type;
import com.doomsdayclient.lib.asm.TypePath;
import java.util.ArrayList;
import java.util.List;

public class MethodNode extends MethodVisitor {
  public int count;
  public String string;
  public String string2;
  public String string3;
  public List list;
  private List list2;
  private List list3;
  private List list4;
  private List list5;
  private List list6;
  private List list7;
  public Object object;
  private int size;
  private List[] lists;
  private int length;
  private List[] lists2;
  public InsnList insnList;
  private List list8;
  public int capacity;
  public int offset;
  private List list9;
  private List list10;
  private List list11;
  private boolean enabled;

  public MethodNode() {
    this((byte) 0);
    if (this.getClass() != MethodNode.class) {
      throw new ClientIllegalStateException();
    }
  }

  private MethodNode(byte byteValue) {
    this.insnList = new InsnList();
  }

  public MethodNode(int intValue, String text, String text2, String text3, String[] strings) {
    this(intValue, text, text2, text3, strings, (byte) 0);
    if (this.getClass() != MethodNode.class) {
      throw new ClientIllegalStateException();
    }
  }

  private MethodNode(
      int count2,
      String string4,
      String string22,
      String string32,
      String[] arguments,
      byte byteValue) {
    this.count = count2;
    this.string = string4;
    this.string2 = string22;
    this.string3 = string32;
    this.list = UnsupportedTreeHelper.getList((Object[]) arguments);
    if ((count2 & 1024) == 0) {
      this.list9 = new ArrayList(5);
    }

    this.list8 = new ArrayList();
    this.insnList = new InsnList();
  }

  @Override
  public final void applyString(String text, int intValue) {
    if (this.list2 == null) {
      this.list2 = new ArrayList(5);
    }

    this.list2.add(new ParameterNode(text, intValue));
  }

  @Override
  public final AnnotationVisitor getAnnotationVisitor() {
    return new AnnotationNode(new TreeAnnotationList(this));
  }

  @Override
  public final AnnotationVisitor createAnnotationVisitor(String text, boolean flag) {
    AnnotationNode annotationVisitor = new AnnotationNode(text);
    if (flag) {
      this.list3 = UnsupportedTreeHelper.createList(this.list3, annotationVisitor);
    } else {
      this.list4 = UnsupportedTreeHelper.createList(this.list4, annotationVisitor);
    }

    return annotationVisitor;
  }

  @Override
  public final AnnotationVisitor createAnnotationVisitor(
      int intValue, TypePath typePath, String text, boolean flag) {
    TypeAnnotationNode annotationVisitor = new TypeAnnotationNode(intValue, typePath, text);
    if (flag) {
      this.list5 = UnsupportedTreeHelper.createList(this.list5, annotationVisitor);
    } else {
      this.list6 = UnsupportedTreeHelper.createList(this.list6, annotationVisitor);
    }

    return annotationVisitor;
  }

  @Override
  public final void applyInt(int size2, boolean flag) {
    if (flag) {
      this.size = size2;
    } else {
      this.length = size2;
    }
  }

  @Override
  public final AnnotationVisitor createAnnotationVisitor(int listIndex, String text, boolean flag) {
    AnnotationNode annotationVisitor = new AnnotationNode(text);
    if (flag) {
      if (this.lists == null) {
        this.lists = new List[Type.getTypeArray(this.string2).length];
      }

      this.lists[listIndex] =
          UnsupportedTreeHelper.createList(this.lists[listIndex], annotationVisitor);
    } else {
      if (this.lists2 == null) {
        this.lists2 = new List[Type.getTypeArray(this.string2).length];
      }

      this.lists2[listIndex] =
          UnsupportedTreeHelper.createList(this.lists2[listIndex], annotationVisitor);
    }

    return annotationVisitor;
  }

  @Override
  public final void setAttribute(Attribute attribute) {
    this.list7 = UnsupportedTreeHelper.createList(this.list7, attribute);
  }

  @Override
  public final void applyInt(
      int intValue, int intValue2, Object[] arguments, int intValue3, Object[] arguments2) {
    this.insnList.setAbstractInsnNode(
        new FrameNode(
            intValue,
            intValue2,
            arguments == null ? null : this.getObjectArray(arguments),
            intValue3,
            arguments2 == null ? null : this.getObjectArray(arguments2)));
  }

  @Override
  public final void setInt(int intValue) {
    this.insnList.setAbstractInsnNode(new InsnNode(intValue));
  }

  @Override
  public final void applyInt(int intValue, int intValue2) {
    this.insnList.setAbstractInsnNode(new IntInsnNode(intValue, intValue2));
  }

  @Override
  public final void updateInt(int intValue, int intValue2) {
    this.insnList.setAbstractInsnNode(new VarInsnNode(intValue, intValue2));
  }

  @Override
  public final void applyInt(int intValue, String text) {
    this.insnList.setAbstractInsnNode(new TypeInsnNode(intValue, text));
  }

  @Override
  public final void applyInt(int intValue, String text, String text2, String text3) {
    this.insnList.setAbstractInsnNode(new FieldInsnNode(intValue, text, text2, text3));
  }

  @Override
  public final void applyInt(int intValue, String text, String text2, String text3, boolean flag) {
    if (super.index < 327680 && (intValue & 256) == 0) {
      super.applyInt(intValue, text, text2, text3, flag);
    } else {
      intValue &= -257;
      this.insnList.setAbstractInsnNode(new MethodInsnNode(intValue, text, text2, text3, flag));
    }
  }

  @Override
  public final void applyString(
      String text, String text2, Handle handle, Object[] arguments, int[] integers) {
    this.insnList.setAbstractInsnNode(
        new InvokeDynamicInsnNode(text, text2, handle, arguments, integers));
  }

  @Override
  public final void applyInt(int intValue, Label label) {
    this.insnList.setAbstractInsnNode(new JumpInsnNode(intValue, this.getLabelNode(label)));
  }

  @Override
  public final void setLabel(Label label) {
    this.insnList.setAbstractInsnNode(this.getLabelNode(label));
  }

  @Override
  public final void setObject(Object object2) {
    this.insnList.setAbstractInsnNode(new LdcInsnNode(object2));
  }

  @Override
  public final void writeInt(int intValue, int intValue2) {
    this.insnList.setAbstractInsnNode(new IincInsnNode(intValue, intValue2));
  }

  @Override
  public final void applyInt(int intValue, int intValue2, Label label, Label... labels) {
    this.insnList.setAbstractInsnNode(
        new TableSwitchInsnNode(
            intValue, intValue2, this.getLabelNode(label), this.getLabelNodeArray(labels)));
  }

  @Override
  public final void applyLabel(Label label, int[] integers, Label[] labels) {
    this.insnList.setAbstractInsnNode(
        new LookupSwitchInsnNode(
            this.getLabelNode(label), integers, this.getLabelNodeArray(labels)));
  }

  @Override
  public final void updateString(String text, int intValue) {
    this.insnList.setAbstractInsnNode(new ModuleRequireNode(text, intValue));
  }

  @Override
  public final AnnotationVisitor computeAnnotationVisitor(
      int intValue, TypePath typePath, String text, boolean flag) {
    AbstractInsnNode abstractInsnNode = this.insnList.getAbstractInsnNode2();

    while (abstractInsnNode.getIndex() == -1) {
      abstractInsnNode = abstractInsnNode.abstractInsnNode;
    }

    TypeAnnotationNode annotationVisitor = new TypeAnnotationNode(intValue, typePath, text);
    if (flag) {
      abstractInsnNode.list =
          UnsupportedTreeHelper.createList(abstractInsnNode.list, annotationVisitor);
    } else {
      abstractInsnNode.list2 =
          UnsupportedTreeHelper.createList(abstractInsnNode.list2, annotationVisitor);
    }

    return annotationVisitor;
  }

  @Override
  public final void applyLabel(Label label, Label label2, Label label3, String text) {
    TryCatchBlockNode tryCatchBlockNode =
        new TryCatchBlockNode(
            this.getLabelNode(label), this.getLabelNode(label2), this.getLabelNode(label3), text);
    this.list8 = UnsupportedTreeHelper.createList(this.list8, tryCatchBlockNode);
  }

  @Override
  public final AnnotationVisitor findAnnotationVisitor(
      int intValue, TypePath typePath, String text, boolean flag) {
    TryCatchBlockNode tryCatchBlockNode =
        (TryCatchBlockNode) this.list8.get((intValue & 16776960) >> 8);
    TypeAnnotationNode annotationVisitor = new TypeAnnotationNode(intValue, typePath, text);
    if (flag) {
      tryCatchBlockNode.list =
          UnsupportedTreeHelper.createList(tryCatchBlockNode.list, annotationVisitor);
    } else {
      tryCatchBlockNode.list2 =
          UnsupportedTreeHelper.createList(tryCatchBlockNode.list2, annotationVisitor);
    }

    return annotationVisitor;
  }

  @Override
  public final void applyString(
      String text, String text2, String text3, Label label, Label label2, int intValue) {
    LocalVariableNode localVariableNode =
        new LocalVariableNode(
            text, text2, text3, this.getLabelNode(label), this.getLabelNode(label2), intValue);
    this.list9 = UnsupportedTreeHelper.createList(this.list9, localVariableNode);
  }

  @Override
  public final AnnotationVisitor createAnnotationVisitor(
      int intValue,
      TypePath typePath,
      Label[] labels,
      Label[] labels2,
      int[] integers,
      String text,
      boolean flag) {
    LabelNode[] labelNodeArray = this.getLabelNodeArray(labels);
    LabelNode[] labelNodeArray2 = this.getLabelNodeArray(labels2);
    LocalVariableAnnotationNode annotationVisitor =
        new LocalVariableAnnotationNode(
            intValue, typePath, labelNodeArray, labelNodeArray2, integers, text);
    if (flag) {
      this.list10 = UnsupportedTreeHelper.createList(this.list10, annotationVisitor);
    } else {
      this.list11 = UnsupportedTreeHelper.createList(this.list11, annotationVisitor);
    }

    return annotationVisitor;
  }

  @Override
  public final void updateInt(int intValue, Label label) {
    this.insnList.setAbstractInsnNode(new LineNumberNode(intValue, this.getLabelNode(label)));
  }

  @Override
  public final void processInt(int capacity2, int offset2) {
    this.capacity = capacity2;
    this.offset = offset2;
  }

  @Override
  public final void execute() {
    this.insnList.enabled = false;
  }

  public final boolean isActive() {
    return this.insnList.enabled;
  }

  private LabelNode getLabelNode(Label label) {
    if (!(label.labelNode instanceof LabelNode)) {
      label.labelNode = new LabelNode();
    }

    return label.labelNode;
  }

  private LabelNode[] getLabelNodeArray(Label[] labels) {
    LabelNode[] labelNodeArray = new LabelNode[labels.length];
    int labelNodeIndex = 0;

    for (int index2 = labels.length; labelNodeIndex < index2; labelNodeIndex++) {
      labelNodeArray[labelNodeIndex] = this.getLabelNode(labels[labelNodeIndex]);
    }

    return labelNodeArray;
  }

  private Object[] getObjectArray(Object[] arguments) {
    Object[] objectArray = new Object[arguments.length];
    int argumentIndex = 0;

    for (int index2 = arguments.length; argumentIndex < index2; argumentIndex++) {
      Object labelNode;
      if ((labelNode = arguments[argumentIndex]) instanceof Label) {
        labelNode = this.getLabelNode((Label) labelNode);
      }

      objectArray[argumentIndex] = labelNode;
    }

    return objectArray;
  }

  public final void setMethodWriter(MethodWriter methodWriter) {
    if (this.list2 != null) {
      int count2 = 0;

      for (int index2 = this.list2.size(); count2 < index2; count2++) {
        ((ParameterNode) this.list2.get(count2)).setMethodWriter(methodWriter);
      }
    }

    if (this.object != null) {
      AnnotationVisitor annotationVisitor;
      AnnotationNode.applyAnnotationVisitor(
          annotationVisitor = methodWriter.getAnnotationVisitor(), null, this.object);
      if (annotationVisitor != null) {
        annotationVisitor.execute();
      }
    }

    if (this.list3 != null) {
      int count3 = 0;

      for (int index3 = this.list3.size(); count3 < index3; count3++) {
        AnnotationNode annotationNode;
        (annotationNode = (AnnotationNode) this.list3.get(count3))
            .setAnnotationVisitor(
                methodWriter.createAnnotationVisitor(annotationNode.string, true));
      }
    }

    if (this.list4 != null) {
      int count4 = 0;

      for (int index4 = this.list4.size(); count4 < index4; count4++) {
        AnnotationNode annotationNode2;
        (annotationNode2 = (AnnotationNode) this.list4.get(count4))
            .setAnnotationVisitor(
                methodWriter.createAnnotationVisitor(annotationNode2.string, false));
      }
    }

    if (this.list5 != null) {
      int count5 = 0;

      for (int index5 = this.list5.size(); count5 < index5; count5++) {
        TypeAnnotationNode typeAnnotationNode;
        (typeAnnotationNode = (TypeAnnotationNode) this.list5.get(count5))
            .setAnnotationVisitor(
                methodWriter.createAnnotationVisitor(
                    typeAnnotationNode.index,
                    typeAnnotationNode.typePath,
                    typeAnnotationNode.string,
                    true));
      }
    }

    if (this.list6 != null) {
      int count6 = 0;

      for (int index6 = this.list6.size(); count6 < index6; count6++) {
        TypeAnnotationNode typeAnnotationNode2;
        (typeAnnotationNode2 = (TypeAnnotationNode) this.list6.get(count6))
            .setAnnotationVisitor(
                methodWriter.createAnnotationVisitor(
                    typeAnnotationNode2.index,
                    typeAnnotationNode2.typePath,
                    typeAnnotationNode2.string,
                    false));
      }
    }

    if (this.size > 0) {
      methodWriter.applyInt(this.size, true);
    }

    if (this.lists != null) {
      int listIndex = 0;

      for (int index7 = this.lists.length; listIndex < index7; listIndex++) {
        List items;
        if ((items = this.lists[listIndex]) != null) {
          int count7 = 0;

          for (int index8 = items.size(); count7 < index8; count7++) {
            AnnotationNode annotationNode3;
            (annotationNode3 = (AnnotationNode) items.get(count7))
                .setAnnotationVisitor(
                    methodWriter.createAnnotationVisitor(listIndex, annotationNode3.string, true));
          }
        }
      }
    }

    if (this.length > 0) {
      methodWriter.applyInt(this.length, false);
    }

    if (this.lists2 != null) {
      int lists2Index = 0;

      for (int index9 = this.lists2.length; lists2Index < index9; lists2Index++) {
        List items2;
        if ((items2 = this.lists2[lists2Index]) != null) {
          int count8 = 0;

          for (int index10 = items2.size(); count8 < index10; count8++) {
            AnnotationNode annotationNode4;
            (annotationNode4 = (AnnotationNode) items2.get(count8))
                .setAnnotationVisitor(
                    methodWriter.createAnnotationVisitor(
                        lists2Index, annotationNode4.string, false));
          }
        }
      }
    }

    if (this.enabled) {
      this.insnList.execute();
    }

    if (this.list7 != null) {
      int count9 = 0;

      for (int index11 = this.list7.size(); count9 < index11; count9++) {
        methodWriter.setAttribute((Attribute) this.list7.get(count9));
      }
    }

    if (this.insnList.getIndex() > 0) {
      if (this.list8 != null) {
        int count10 = 0;

        for (int index12 = this.list8.size(); count10 < index12; count10++) {
          TryCatchBlockNode tryCatchBlockNode = (TryCatchBlockNode) this.list8.get(count10);
          int index13 = 1107296256 | count10 << 8;
          if (tryCatchBlockNode.list != null) {
            int count11 = 0;

            for (int index14 = tryCatchBlockNode.list.size(); count11 < index14; count11++) {
              ((TypeAnnotationNode) tryCatchBlockNode.list.get(count11)).index = index13;
            }
          }

          if (tryCatchBlockNode.list2 != null) {
            int count12 = 0;

            for (int index15 = tryCatchBlockNode.list2.size(); count12 < index15; count12++) {
              ((TypeAnnotationNode) tryCatchBlockNode.list2.get(count12)).index = index13;
            }
          }

          ((TryCatchBlockNode) this.list8.get(count10)).setMethodWriter(methodWriter);
        }
      }

      this.insnList.setMethodWriter(methodWriter);
      if (this.list9 != null) {
        int count13 = 0;

        for (int index16 = this.list9.size(); count13 < index16; count13++) {
          ((LocalVariableNode) this.list9.get(count13)).setMethodWriter(methodWriter);
        }
      }

      if (this.list10 != null) {
        int count14 = 0;

        for (int index17 = this.list10.size(); count14 < index17; count14++) {
          ((LocalVariableAnnotationNode) this.list10.get(count14))
              .applyMethodWriter(methodWriter, true);
        }
      }

      if (this.list11 != null) {
        int count15 = 0;

        for (int index18 = this.list11.size(); count15 < index18; count15++) {
          ((LocalVariableAnnotationNode) this.list11.get(count15))
              .applyMethodWriter(methodWriter, false);
        }
      }

      methodWriter.processInt(this.capacity, this.offset);
      this.enabled = true;
    }

    methodWriter.execute();
  }
}
