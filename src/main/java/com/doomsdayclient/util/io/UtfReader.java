package com.doomsdayclient.util.io;

import java.io.InputStream;
import java.io.InputStreamReader;

public final class UtfReader extends InputStreamReader {
  public UtfReader(InputStream input) {
    super(input);
  }
}
