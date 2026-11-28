package com.doomsdayclient.jvm;

import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastHashSet;
import java.util.Arrays;

public final class VmTypeRegistry {
  private static final VmStructField[] VM_STRUCT_FIELDS = new VmStructField[0];
  private ProtectedString protectedString;
  private ProtectedString protectedString2;
  public final int index;
  private boolean enabled;
  private boolean active;
  private boolean visible;
  private VmStructField[] vmStructFields;

  public VmTypeRegistry(
      ProtectedString protectedString3,
      ProtectedString protectedString22,
      int index2,
      boolean enabled2,
      boolean active2,
      boolean visible2,
      FastHashSet fastHashSet) {
    this.protectedString = protectedString3;
    this.protectedString2 = protectedString22;
    this.index = index2;
    this.enabled = enabled2;
    this.active = active2;
    this.visible = visible2;
    if (fastHashSet == null) {
      this.vmStructFields = VM_STRUCT_FIELDS;
    } else {
      this.vmStructFields = new VmStructField[fastHashSet.getInt()];
      int count = 0;

      for (Object entry : fastHashSet) {
        this.vmStructFields[count++] = (VmStructField) entry;
      }
    }

    Arrays.sort(this.vmStructFields, new VmTypeOffsetComparator(this));
  }

  public final VmStructField getVmStructField(ProtectedString text) {
    VmStructField[] vmStructFields2 = this.vmStructFields;
    int count = this.vmStructFields.length;

    for (int vmStructFieldIndex = 0; vmStructFieldIndex < count; vmStructFieldIndex++) {
      VmStructField vmStructField;
      if ((vmStructField = vmStructFields2[vmStructFieldIndex])
          .protectedString.matchesProtectedCharSeque(text)) {
        return vmStructField;
      }
    }

    return null;
  }

  public final long getLong(ProtectedString text) {
    VmStructField vmStructField;
    if ((vmStructField = this.getVmStructField(text)).enabled) {
      return vmStructField.address;
    } else {
      throw new ClientIllegalArgumentException(StringTable.STR_STATIC_FIELD_EXPECTED);
    }
  }

  @Override
  public final String toString() {
    ProtectedStringBuilder builder = new ProtectedStringBuilder(this.protectedString);
    if (this.protectedString2 != null) {
      builder.appendString(" extends ").appendProtectedCharSeque(this.protectedString2);
    }

    builder.appendString(" @ ").appendInt(this.index).appendChar('\n');

    for (VmStructField vmStructField : this.vmStructFields) {
      builder.appendString("  ").withObject(vmStructField).appendChar('\n');
    }

    return builder.readString();
  }
}
