package com.doomsdayclient.render.shader;

import java.util.function.Supplier;

public class ProjectionMatrixSupplier1_17 extends ProjectionMatrixAccessor implements Supplier {
  private Object object;

  @Override
  public Object get() {
    return this.object;
  }

  @Override
  public final Object getObject(Object object2) {
    this.object = object2;
    return this;
  }
}
