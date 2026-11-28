package com.doomsdayclient.render.mesh;

public enum VertexAttributeMode {
  FLOAT(1, 4, false),
  VEC2(2, 4, false),
  VEC2UV(2, 4, false),
  VEC3(3, 4, false),
  COLOR(4, 1, true);

  public final int index;
  public final int count;
  public final boolean enabled;
  public static final VertexAttributeMode[] VALUES = new VertexAttributeMode[] {VEC3, COLOR};
  public static final VertexAttributeMode[] VALUES2 = new VertexAttributeMode[] {VEC2, VEC2UV};
  public static final VertexAttributeMode[] VALUES3 = new VertexAttributeMode[] {VEC2, COLOR};
  public static final VertexAttributeMode[] VALUES4 = new VertexAttributeMode[] {VEC3, VEC2UV};
  public static final VertexAttributeMode[] VALUES5 =
      new VertexAttributeMode[] {VEC2, VEC2UV, COLOR};
  public static final VertexAttributeMode[] VALUES6 =
      new VertexAttributeMode[] {VEC3, VEC2UV, COLOR};

  private VertexAttributeMode(int index2, int intValue, boolean enabled2) {
    this.index = index2;
    this.count = index2 * intValue;
    this.enabled = enabled2;
  }

  public final int getInt() {
    return this == COLOR ? 5121 : 5126;
  }

  public static VertexAttributeMode[] getVertexAttributeModArray() {
    return values();
  }
}
