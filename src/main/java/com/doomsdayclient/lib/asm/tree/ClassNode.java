package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.lib.asm.AnnotationVisitor;
import com.doomsdayclient.lib.asm.Attribute;
import com.doomsdayclient.lib.asm.ClassVisitor;
import com.doomsdayclient.lib.asm.ClassWriter;
import com.doomsdayclient.lib.asm.FieldVisitor;
import com.doomsdayclient.lib.asm.MethodVisitor;
import com.doomsdayclient.lib.asm.MethodWriter;
import com.doomsdayclient.lib.asm.ModuleVisitor;
import com.doomsdayclient.lib.asm.RecordComponentVisitor;
import com.doomsdayclient.lib.asm.TypePath;
import java.util.ArrayList;
import java.util.List;

public class ClassNode extends ClassVisitor {
  private int index;
  private int count;
  public String string;
  private String string2;
  private String string3;
  private List list = new ArrayList();
  private String string4;
  private String string5;
  private ModuleNode moduleNode;
  private String string6;
  private String string7;
  private String string8;
  private List list2;
  private List list3;
  private List list4;
  private List list5;
  private List list6;
  private List list7 = new ArrayList();
  private String string9;
  private List list8;
  private List list9;
  private List list10;
  private List list11 = new ArrayList();
  public List list12 = new ArrayList();

  public ClassNode() {
    this((byte) 0);
    if (this.getClass() != ClassNode.class) {
      throw new IllegalStateException();
    }
  }

  private ClassNode(byte byteValue) {
    super((byte) 0);
  }

  @Override
  public final void applyInt(
      int index2,
      int count2,
      String string10,
      String string22,
      String string32,
      String[] arguments) {
    this.index = index2;
    this.count = count2;
    this.string = string10;
    this.string2 = string22;
    this.string3 = string32;
    this.list = UnsupportedTreeHelper.getList((Object[]) arguments);
  }

  @Override
  public final void applyString(String string42, String string52) {
    this.string4 = string42;
    this.string5 = string52;
  }

  @Override
  public final ModuleVisitor createModuleVisitor(String text, int intValue, String text2) {
    this.moduleNode = new ModuleNode(text, intValue, text2);
    return this.moduleNode;
  }

  @Override
  public final void setString(String string92) {
    this.string9 = string92;
  }

  @Override
  public final void applyString(String string62, String string72, String string82) {
    this.string6 = string62;
    this.string7 = string72;
    this.string8 = string82;
  }

  @Override
  public final AnnotationVisitor createAnnotationVisitor(String text, boolean flag) {
    AnnotationNode annotationVisitor = new AnnotationNode(text);
    if (flag) {
      this.list2 = UnsupportedTreeHelper.createList(this.list2, annotationVisitor);
    } else {
      this.list3 = UnsupportedTreeHelper.createList(this.list3, annotationVisitor);
    }

    return annotationVisitor;
  }

  @Override
  public final AnnotationVisitor createAnnotationVisitor(
      int intValue, TypePath typePath, String text, boolean flag) {
    TypeAnnotationNode annotationVisitor = new TypeAnnotationNode(intValue, typePath, text);
    if (flag) {
      this.list4 = UnsupportedTreeHelper.createList(this.list4, annotationVisitor);
    } else {
      this.list5 = UnsupportedTreeHelper.createList(this.list5, annotationVisitor);
    }

    return annotationVisitor;
  }

  @Override
  public final void setAttribute(Attribute attribute) {
    this.list6 = UnsupportedTreeHelper.createList(this.list6, attribute);
  }

  @Override
  public final void applyString(String text) {
    this.list8 = UnsupportedTreeHelper.createList(this.list8, text);
  }

  @Override
  public final void onString(String text) {
    this.list9 = UnsupportedTreeHelper.createList(this.list9, text);
  }

  @Override
  public final void applyString(String text, String text2, String text3, int intValue) {
    InnerClassNode innerClassNode = new InnerClassNode(text, text2, text3, intValue);
    this.list7.add(innerClassNode);
  }

  @Override
  public final RecordComponentVisitor createRecordComponentVis(
      String text, String text2, String text3) {
    RecordComponentNode recordComponentVis = new RecordComponentNode(text, text2, text3);
    this.list10 = UnsupportedTreeHelper.createList(this.list10, recordComponentVis);
    return recordComponentVis;
  }

  @Override
  public final FieldVisitor createFieldVisitor(
      int intValue, String text, String text2, String text3, Object value) {
    FieldNode fieldVisitor = new FieldNode(intValue, text, text2, text3, value);
    this.list11.add(fieldVisitor);
    return fieldVisitor;
  }

  @Override
  public final MethodVisitor createMethodVisitor(
      int intValue, String text, String text2, String text3, String[] strings) {
    MethodNode methodVisitor = new MethodNode(intValue, text, text2, text3, strings);
    this.list12.add(methodVisitor);
    return methodVisitor;
  }

  public final void setClassWriter(ClassWriter classWriter) {
    String[] texts = new String[this.list.size()];
    this.list.toArray(texts);
    classWriter.applyInt(this.index, this.count, this.string, this.string2, this.string3, texts);
    if (this.string4 != null || this.string5 != null) {
      classWriter.applyString(this.string4, this.string5);
    }

    if (this.moduleNode != null) {
      ModuleNode moduleNode2 = this.moduleNode;
      ModuleVisitor moduleVisitor;
      if ((moduleVisitor =
              classWriter.createModuleVisitor(
                  moduleNode2.string, moduleNode2.index, moduleNode2.string2))
          != null) {
        if (moduleNode2.string3 != null) {
          moduleVisitor.setString(moduleNode2.string3);
        }

        if (moduleNode2.list != null) {
          int count2 = 0;

          for (int index2 = moduleNode2.list.size(); count2 < index2; count2++) {
            moduleVisitor.applyString((String) moduleNode2.list.get(count2));
          }
        }

        if (moduleNode2.list2 != null) {
          int count3 = 0;

          for (int index3 = moduleNode2.list2.size(); count3 < index3; count3++) {
            MultiANewArrayInsnNode multiANewArrayInsnNode =
                (MultiANewArrayInsnNode) moduleNode2.list2.get(count3);
            moduleVisitor.applyString(
                multiANewArrayInsnNode.string,
                multiANewArrayInsnNode.index,
                multiANewArrayInsnNode.string2);
          }
        }

        if (moduleNode2.list3 != null) {
          int count4 = 0;

          for (int index4 = moduleNode2.list3.size(); count4 < index4; count4++) {
            ModuleExportNode moduleExportNode = (ModuleExportNode) moduleNode2.list3.get(count4);
            moduleVisitor.applyString(
                moduleExportNode.string,
                moduleExportNode.index,
                moduleExportNode.list == null
                    ? null
                    : (String[]) moduleExportNode.list.toArray(new String[0]));
          }
        }

        if (moduleNode2.list4 != null) {
          int count5 = 0;

          for (int index5 = moduleNode2.list4.size(); count5 < index5; count5++) {
            ModuleOpenNode moduleOpenNode = (ModuleOpenNode) moduleNode2.list4.get(count5);
            moduleVisitor.updateString(
                moduleOpenNode.string,
                moduleOpenNode.index,
                moduleOpenNode.list == null
                    ? null
                    : (String[]) moduleOpenNode.list.toArray(new String[0]));
          }
        }

        if (moduleNode2.list5 != null) {
          int count6 = 0;

          for (int index6 = moduleNode2.list5.size(); count6 < index6; count6++) {
            moduleVisitor.onString((String) moduleNode2.list5.get(count6));
          }
        }

        if (moduleNode2.list6 != null) {
          int count7 = 0;

          for (int index7 = moduleNode2.list6.size(); count7 < index7; count7++) {
            ModuleProvideNode moduleProvideNode = (ModuleProvideNode) moduleNode2.list6.get(count7);
            moduleVisitor.applyString(
                moduleProvideNode.string, (String[]) moduleProvideNode.list.toArray(new String[0]));
          }
        }
      }
    }

    if (this.string9 != null) {
      classWriter.setString(this.string9);
    }

    if (this.string6 != null) {
      classWriter.applyString(this.string6, this.string7, this.string8);
    }

    if (this.list2 != null) {
      int count8 = 0;

      for (int index8 = this.list2.size(); count8 < index8; count8++) {
        AnnotationNode annotationNode;
        (annotationNode = (AnnotationNode) this.list2.get(count8))
            .setAnnotationVisitor(classWriter.createAnnotationVisitor(annotationNode.string, true));
      }
    }

    if (this.list3 != null) {
      int count9 = 0;

      for (int index9 = this.list3.size(); count9 < index9; count9++) {
        AnnotationNode annotationNode2;
        (annotationNode2 = (AnnotationNode) this.list3.get(count9))
            .setAnnotationVisitor(
                classWriter.createAnnotationVisitor(annotationNode2.string, false));
      }
    }

    if (this.list4 != null) {
      int count10 = 0;

      for (int index10 = this.list4.size(); count10 < index10; count10++) {
        TypeAnnotationNode typeAnnotationNode;
        (typeAnnotationNode = (TypeAnnotationNode) this.list4.get(count10))
            .setAnnotationVisitor(
                classWriter.createAnnotationVisitor(
                    typeAnnotationNode.index,
                    typeAnnotationNode.typePath,
                    typeAnnotationNode.string,
                    true));
      }
    }

    if (this.list5 != null) {
      int count11 = 0;

      for (int index11 = this.list5.size(); count11 < index11; count11++) {
        TypeAnnotationNode typeAnnotationNode2;
        (typeAnnotationNode2 = (TypeAnnotationNode) this.list5.get(count11))
            .setAnnotationVisitor(
                classWriter.createAnnotationVisitor(
                    typeAnnotationNode2.index,
                    typeAnnotationNode2.typePath,
                    typeAnnotationNode2.string,
                    false));
      }
    }

    if (this.list6 != null) {
      int count12 = 0;

      for (int index12 = this.list6.size(); count12 < index12; count12++) {
        classWriter.setAttribute((Attribute) this.list6.get(count12));
      }
    }

    if (this.list8 != null) {
      int count13 = 0;

      for (int index13 = this.list8.size(); count13 < index13; count13++) {
        classWriter.applyString((String) this.list8.get(count13));
      }
    }

    if (this.list9 != null) {
      int count14 = 0;

      for (int index14 = this.list9.size(); count14 < index14; count14++) {
        classWriter.onString((String) this.list9.get(count14));
      }
    }

    int count15 = 0;

    for (int index15 = this.list7.size(); count15 < index15; count15++) {
      InnerClassNode innerClassNode = (InnerClassNode) this.list7.get(count15);
      classWriter.applyString(
          innerClassNode.string,
          innerClassNode.string2,
          innerClassNode.string3,
          innerClassNode.index);
    }

    if (this.list10 != null) {
      int count16 = 0;

      for (int index16 = this.list10.size(); count16 < index16; count16++) {
        RecordComponentNode recordComponentNode = (RecordComponentNode) this.list10.get(count16);
        RecordComponentVisitor recordComponentVis;
        if ((recordComponentVis =
                classWriter.createRecordComponentVis(
                    recordComponentNode.string,
                    recordComponentNode.string2,
                    recordComponentNode.string3))
            != null) {
          if (recordComponentNode.list != null) {
            int count17 = 0;

            for (int index17 = recordComponentNode.list.size(); count17 < index17; count17++) {
              AnnotationNode annotationNode3;
              (annotationNode3 = (AnnotationNode) recordComponentNode.list.get(count17))
                  .setAnnotationVisitor(
                      recordComponentVis.createAnnotationVisitor(annotationNode3.string, true));
            }
          }

          if (recordComponentNode.list2 != null) {
            int count18 = 0;

            for (int index18 = recordComponentNode.list2.size(); count18 < index18; count18++) {
              AnnotationNode annotationNode4;
              (annotationNode4 = (AnnotationNode) recordComponentNode.list2.get(count18))
                  .setAnnotationVisitor(
                      recordComponentVis.createAnnotationVisitor(annotationNode4.string, false));
            }
          }

          if (recordComponentNode.list3 != null) {
            int count19 = 0;

            for (int index19 = recordComponentNode.list3.size(); count19 < index19; count19++) {
              TypeAnnotationNode typeAnnotationNode3;
              (typeAnnotationNode3 = (TypeAnnotationNode) recordComponentNode.list3.get(count19))
                  .setAnnotationVisitor(
                      recordComponentVis.createAnnotationVisitor(
                          typeAnnotationNode3.index,
                          typeAnnotationNode3.typePath,
                          typeAnnotationNode3.string,
                          true));
            }
          }

          if (recordComponentNode.list4 != null) {
            int count20 = 0;

            for (int index20 = recordComponentNode.list4.size(); count20 < index20; count20++) {
              TypeAnnotationNode typeAnnotationNode4;
              (typeAnnotationNode4 = (TypeAnnotationNode) recordComponentNode.list4.get(count20))
                  .setAnnotationVisitor(
                      recordComponentVis.createAnnotationVisitor(
                          typeAnnotationNode4.index,
                          typeAnnotationNode4.typePath,
                          typeAnnotationNode4.string,
                          false));
            }
          }

          if (recordComponentNode.list5 != null) {
            int count21 = 0;

            for (int index21 = recordComponentNode.list5.size(); count21 < index21; count21++) {
              recordComponentVis.setAttribute((Attribute) recordComponentNode.list5.get(count21));
            }
          }
        }
      }
    }

    int count22 = 0;

    for (int index22 = this.list11.size(); count22 < index22; count22++) {
      FieldNode fieldNode = (FieldNode) this.list11.get(count22);
      FieldVisitor fieldVisitor;
      if ((fieldVisitor =
              classWriter.createFieldVisitor(
                  fieldNode.index,
                  fieldNode.string,
                  fieldNode.string2,
                  fieldNode.string3,
                  fieldNode.object))
          != null) {
        if (fieldNode.list != null) {
          int count23 = 0;

          for (int index23 = fieldNode.list.size(); count23 < index23; count23++) {
            AnnotationNode annotationNode5;
            (annotationNode5 = (AnnotationNode) fieldNode.list.get(count23))
                .setAnnotationVisitor(
                    fieldVisitor.createAnnotationVisitor(annotationNode5.string, true));
          }
        }

        if (fieldNode.list2 != null) {
          int count24 = 0;

          for (int index24 = fieldNode.list2.size(); count24 < index24; count24++) {
            AnnotationNode annotationNode6;
            (annotationNode6 = (AnnotationNode) fieldNode.list2.get(count24))
                .setAnnotationVisitor(
                    fieldVisitor.createAnnotationVisitor(annotationNode6.string, false));
          }
        }

        if (fieldNode.list3 != null) {
          int count25 = 0;

          for (int index25 = fieldNode.list3.size(); count25 < index25; count25++) {
            TypeAnnotationNode typeAnnotationNode5;
            (typeAnnotationNode5 = (TypeAnnotationNode) fieldNode.list3.get(count25))
                .setAnnotationVisitor(
                    fieldVisitor.createAnnotationVisitor(
                        typeAnnotationNode5.index,
                        typeAnnotationNode5.typePath,
                        typeAnnotationNode5.string,
                        true));
          }
        }

        if (fieldNode.list4 != null) {
          int count26 = 0;

          for (int index26 = fieldNode.list4.size(); count26 < index26; count26++) {
            TypeAnnotationNode typeAnnotationNode6;
            (typeAnnotationNode6 = (TypeAnnotationNode) fieldNode.list4.get(count26))
                .setAnnotationVisitor(
                    fieldVisitor.createAnnotationVisitor(
                        typeAnnotationNode6.index,
                        typeAnnotationNode6.typePath,
                        typeAnnotationNode6.string,
                        false));
          }
        }

        if (fieldNode.list5 != null) {
          int count27 = 0;

          for (int index27 = fieldNode.list5.size(); count27 < index27; count27++) {
            fieldVisitor.setAttribute((Attribute) fieldNode.list5.get(count27));
          }
        }
      }
    }

    int count28 = 0;

    for (int index28 = this.list12.size(); count28 < index28; count28++) {
      MethodNode methodNode;
      String[] strings =
          (methodNode = (MethodNode) this.list12.get(count28)).list == null
              ? null
              : (String[]) methodNode.list.toArray(new String[0]);
      ClassWriter classWriter2 = classWriter;
      MethodWriter methodWriter;
      if (methodNode.isActive()) {
        int count29 = methodNode.count;
        String string10 = methodNode.string;
        String string22 = methodNode.string2;
        String string32 = methodNode.string3;
        int keyCode = classWriter2.getKeyCode();
        methodWriter =
            classWriter2.createMethodWriter(
                count29, string10, string22, string32, strings, keyCode);
      } else {
        String string33 = methodNode.string3;
        String string23 = methodNode.string2;
        String string11 = methodNode.string;
        int count30 = methodNode.count;
        methodWriter =
            classWriter2.createMethodWriter(count30, string11, string23, string33, strings, 0);
      }

      methodNode.setMethodWriter(methodWriter);
    }
  }
}
