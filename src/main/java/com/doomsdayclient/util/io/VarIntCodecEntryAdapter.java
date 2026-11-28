package com.doomsdayclient.util.io;

import com.doomsdayclient.gui.atlas.AtlasDrawQuadAdapter;
import com.doomsdayclient.gui.atlas.GlyphAtlas;

public final class VarIntCodecEntryAdapter extends VarIntCodecEntry {
  public Object[] objects = new Object[16];
  public Object[] objects2 = new Object[16];

  public final AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(int objectIndex, int intValue) {
    return this.createAtlasDrawQuadAdapt(
        (AtlasDrawQuadAdapter[]) this.objects[objectIndex], intValue);
  }

  public final AtlasDrawQuadAdapter buildAtlasDrawQuadAdapt(int objects2Index, int intValue) {
    return this.createAtlasDrawQuadAdapt(
        (AtlasDrawQuadAdapter[]) this.objects2[objects2Index], intValue);
  }

  @Override
  public final void setGlyphAtlas(GlyphAtlas atlas) {
    super.setGlyphAtlas(atlas);
    this.applyGlyphAtlas(atlas, this.objects);
    this.applyGlyphAtlas(atlas, this.objects2);

    for (int objectIndex = 0; objectIndex < this.objects.length; objectIndex++) {
      this.objects[objectIndex] = null;
    }

    for (int objects2Index = 0; objects2Index < this.objects2.length; objects2Index++) {
      this.objects2[objects2Index] = null;
    }
  }
}
