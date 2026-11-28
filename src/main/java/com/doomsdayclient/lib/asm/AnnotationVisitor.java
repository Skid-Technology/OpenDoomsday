package com.doomsdayclient.lib.asm;

public abstract class AnnotationVisitor {
  private int index = 589824;
  private AnnotationVisitor annotationVisitor = null;

  public AnnotationVisitor(byte byteValue) {
    this();
  }

  private AnnotationVisitor() {}

  public void applyString(String text, Object value) {}

  public void applyString(String text, String text2, String text3) {}

  public AnnotationVisitor append(String text, String text2) {
    return null;
  }

  public AnnotationVisitor appendString(String text) {
    return null;
  }

  public void execute() {}
}
