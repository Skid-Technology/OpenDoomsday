package com.doomsdayclient.util.io;

import java.io.DataOutputStream;
import java.io.OutputStream;

public class FilteredDataOutput extends DataOutputStream {
  public FilteredDataOutput(OutputStream output) {
    super(output);
  }
}
