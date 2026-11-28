package com.doomsdayclient.jvm;

import java.util.Comparator;

public final class VmTypeOffsetComparator implements Comparator {
  private final VmTypeRegistry vmTypeRegistry;

  public VmTypeOffsetComparator(VmTypeRegistry vmTypeRegistry2) {
    super();
    this.vmTypeRegistry = vmTypeRegistry2;
  }

  @Override
  public final int compare(Object leftField2, Object vmStructField) {
    VmStructField leftField = (VmStructField) leftField2;
    VmStructField vmStructField2 = (VmStructField) vmStructField;
    return Long.compare(leftField.address, vmStructField2.address);
  }
}
