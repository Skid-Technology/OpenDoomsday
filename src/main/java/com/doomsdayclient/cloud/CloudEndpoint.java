package com.doomsdayclient.cloud;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;

public class CloudEndpoint {
  public static int index = 0;
  public static int count = 1;
  public static int size = 2;
  public final ProtectedString protectedString;
  public final int length;
  public final int capacity;
  private int offset;

  public CloudEndpoint(ProtectedString protectedString2, int length2) {
    this.protectedString = protectedString2;
    this.length = length2;
    if (length2 == 0) {
      this.capacity = 443;
    } else if (length2 == count) {
      this.capacity = 80;
    } else {
      throw new ClientRuntimeException(StringTable.STR_NO_PORT);
    }
  }

  public final CloudEndpoint appendInt(int offset2) {
    this.offset = offset2;
    return this;
  }

  public final int getOffset() {
    return this.offset;
  }

  public CloudEndpoint(ProtectedString protectedString2, int length2, int capacity2) {
    this.protectedString = protectedString2;
    this.length = length2;
    this.capacity = capacity2;
  }
}
