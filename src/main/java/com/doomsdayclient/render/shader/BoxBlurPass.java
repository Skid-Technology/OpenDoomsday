package com.doomsdayclient.render.shader;

import com.doomsdayclient.text.StringTable;
import java.io.IOException;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSLA;

public class BoxBlurPass {
  private static String string;

  private static String getString() {
    if (string == null) {
      string = StringTable.STR_BOX_BLUR.readString();
    }

    return string;
  }

  public Object getObject() throws IOException {
    return new MC_CLASSAA(MC_CLASSLA.MC_METHODBA().MC_METHOD9G(), getString());
  }
}
