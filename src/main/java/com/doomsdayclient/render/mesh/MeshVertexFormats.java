package com.doomsdayclient.render.mesh;

public class MeshVertexFormats {
  public static final MeshVertexFormats MESH_VERTEX_FORMATS = new MeshVertexFormats(2);
  public static final MeshVertexFormats MESH_VERTEX_FORMATS2 = new MeshVertexFormats(3);
  public final int index;

  private MeshVertexFormats(int index2) {
    this.index = index2;
  }

  public final int getInt() {
    return this == MESH_VERTEX_FORMATS ? 1 : 4;
  }
}
