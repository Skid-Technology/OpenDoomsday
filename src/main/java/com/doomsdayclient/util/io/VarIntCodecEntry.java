package com.doomsdayclient.util.io;

import com.doomsdayclient.gui.atlas.AtlasDrawQuadAdapter;
import com.doomsdayclient.gui.atlas.GlyphAtlas;
import com.doomsdayclient.gui.render.UiItemRenderer;
import java.util.HashMap;
import java.util.Map;

public class VarIntCodecEntry {
  public HashMap hashMap = new HashMap();
  public HashMap hashMap2 = new HashMap();
  public HashMap hashMap3 = new HashMap();
  public HashMap hashMap4 = new HashMap();
  public HashMap hashMap5 = new HashMap();
  private final VarIntCodec varIntCodec = new VarIntCodec(0);

  public final void applyGlyphAtlas(GlyphAtlas atlas, Object value) {
    if (value instanceof AtlasDrawQuadAdapter quad) {
      if (quad.hasActive() && !quad.isEnabled()) {
        atlas.matchesAtlasDrawQuad(quad);
      }
    } else if (value instanceof Map<?, ?> entries) {
      for (Object entry : entries.values()) {
        this.applyGlyphAtlas(atlas, entry);
      }
    } else if (value instanceof Object[] values) {
      for (Object entry : values) {
        this.applyGlyphAtlas(atlas, entry);
      }
    }
  }

  public final boolean matchesObject(Object value, AtlasDrawQuadAdapter atlasDrawQuadAdapter) {
    if (value == null) {
      return false;
    } else {
      this.hashMap.put(value, atlasDrawQuadAdapter);
      return true;
    }
  }

  public final boolean matchesObject(
      Object value, Object value2, VarIntCodecEntry1_21_6 varIntCodecEntry1_21_6, Object value3) {
    AtlasDrawQuadAdapter atlasDrawQuadAdapter = null;
    HashMap entries;
    if ((entries = (HashMap) this.hashMap.get(value)) == null) {
      entries = new HashMap(2);
      this.hashMap.put(value, entries);
      atlasDrawQuadAdapter = (AtlasDrawQuadAdapter) varIntCodecEntry1_21_6.getObject(value3);
      entries.put(value, atlasDrawQuadAdapter);
    }

    if (entries.size() < 64) {
      if (value2 == null) {
        return false;
      }

      if (atlasDrawQuadAdapter == null) {
        atlasDrawQuadAdapter = (AtlasDrawQuadAdapter) varIntCodecEntry1_21_6.getObject(value3);
      }

      entries.put(value2, atlasDrawQuadAdapter);
    }

    return true;
  }

  public final boolean matchesInt(int intValue, AtlasDrawQuadAdapter atlasDrawQuadAdapter) {
    this.hashMap2.put(new VarIntCodec(intValue), atlasDrawQuadAdapter);
    return true;
  }

  public final boolean supportsInt(int intValue, AtlasDrawQuadAdapter atlasDrawQuadAdapter) {
    this.hashMap3.put(new VarIntCodec(intValue), atlasDrawQuadAdapter);
    return true;
  }

  public final boolean containsInt(int intValue, AtlasDrawQuadAdapter atlasDrawQuadAdapter) {
    this.hashMap4.put(new VarIntCodec(intValue), atlasDrawQuadAdapter);
    return true;
  }

  public final boolean checkInt(int intValue, AtlasDrawQuadAdapter atlasDrawQuadAdapter) {
    this.hashMap5.put(new VarIntCodec(intValue), atlasDrawQuadAdapter);
    return true;
  }

  public final boolean matchesObject(
      Object value, int atlasDrawQuadAdapterIndex, AtlasDrawQuadAdapter atlasDrawQuadAdapter) {
    if (value == null) {
      return false;
    } else {
      AtlasDrawQuadAdapter[] atlasDrawQuadAdapters;
      if ((atlasDrawQuadAdapters = (AtlasDrawQuadAdapter[]) this.hashMap.get(value)) == null) {
        atlasDrawQuadAdapters = new AtlasDrawQuadAdapter[UiItemRenderer.capacity];
        this.hashMap.put(value, atlasDrawQuadAdapters);
      }

      atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex] = atlasDrawQuadAdapter;
      return true;
    }
  }

  public final boolean matchesObject(
      Object value,
      Object value2,
      int atlasDrawQuadAdapterIndex,
      VarIntCodecEntry1_21_6 varIntCodecEntry1_21_6,
      Object value3) {
    AtlasDrawQuadAdapter[] atlasDrawQuadAdapters = null;
    HashMap entries;
    if ((entries = (HashMap) this.hashMap.get(value)) == null) {
      entries = new HashMap(2);
      this.hashMap.put(value, entries);
      atlasDrawQuadAdapters = new AtlasDrawQuadAdapter[UiItemRenderer.capacity];
      entries.put(value, atlasDrawQuadAdapters);
      this.hashMap.put(value, entries);
    }

    if (entries.size() < 64) {
      if (value2 == null) {
        return false;
      }

      if (atlasDrawQuadAdapters == null) {
        if ((atlasDrawQuadAdapters = (AtlasDrawQuadAdapter[]) entries.get(value2)) == null) {
          atlasDrawQuadAdapters = new AtlasDrawQuadAdapter[UiItemRenderer.capacity];
          entries.put(value2, atlasDrawQuadAdapters);
        }
      } else {
        entries.put(value2, atlasDrawQuadAdapters);
      }

      atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex] =
          (AtlasDrawQuadAdapter) varIntCodecEntry1_21_6.getObject(value3);
    }

    return true;
  }

  public final boolean matchesInt(
      int intValue, int atlasDrawQuadAdapterIndex, AtlasDrawQuadAdapter atlasDrawQuadAdapter) {
    VarIntCodec varIntCodec2 = new VarIntCodec(intValue);
    AtlasDrawQuadAdapter[] atlasDrawQuadAdapters;
    if ((atlasDrawQuadAdapters = (AtlasDrawQuadAdapter[]) this.hashMap2.get(varIntCodec2))
        == null) {
      atlasDrawQuadAdapters = new AtlasDrawQuadAdapter[UiItemRenderer.capacity];
      this.hashMap2.put(varIntCodec2, atlasDrawQuadAdapters);
    }

    atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex] = atlasDrawQuadAdapter;
    return true;
  }

  public final boolean supportsInt(
      int intValue, int atlasDrawQuadAdapterIndex, AtlasDrawQuadAdapter atlasDrawQuadAdapter) {
    VarIntCodec varIntCodec2 = new VarIntCodec(intValue);
    AtlasDrawQuadAdapter[] atlasDrawQuadAdapters;
    if ((atlasDrawQuadAdapters = (AtlasDrawQuadAdapter[]) this.hashMap3.get(varIntCodec2))
        == null) {
      atlasDrawQuadAdapters = new AtlasDrawQuadAdapter[UiItemRenderer.capacity];
      this.hashMap3.put(varIntCodec2, atlasDrawQuadAdapters);
    }

    atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex] = atlasDrawQuadAdapter;
    return true;
  }

  public final boolean containsInt(
      int intValue, int atlasDrawQuadAdapterIndex, AtlasDrawQuadAdapter atlasDrawQuadAdapter) {
    VarIntCodec varIntCodec2 = new VarIntCodec(intValue);
    AtlasDrawQuadAdapter[] atlasDrawQuadAdapters;
    if ((atlasDrawQuadAdapters = (AtlasDrawQuadAdapter[]) this.hashMap4.get(varIntCodec2))
        == null) {
      atlasDrawQuadAdapters = new AtlasDrawQuadAdapter[UiItemRenderer.capacity];
      this.hashMap4.put(varIntCodec2, atlasDrawQuadAdapters);
    }

    atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex] = atlasDrawQuadAdapter;
    return true;
  }

  public final boolean checkInt(
      int intValue, int atlasDrawQuadAdapterIndex, AtlasDrawQuadAdapter atlasDrawQuadAdapter) {
    VarIntCodec varIntCodec2 = new VarIntCodec(intValue);
    AtlasDrawQuadAdapter[] atlasDrawQuadAdapters;
    if ((atlasDrawQuadAdapters = (AtlasDrawQuadAdapter[]) this.hashMap5.get(varIntCodec2))
        == null) {
      atlasDrawQuadAdapters = new AtlasDrawQuadAdapter[UiItemRenderer.capacity];
      this.hashMap5.put(varIntCodec2, atlasDrawQuadAdapters);
    }

    atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex] = atlasDrawQuadAdapter;
    return true;
  }

  public final AtlasDrawQuadAdapter createAtlasDrawQuadAdapt(
      AtlasDrawQuadAdapter[] atlasDrawQuadAdapters, int atlasDrawQuadAdapterIndex) {
    if (atlasDrawQuadAdapters == null) {
      return null;
    } else if (atlasDrawQuadAdapterIndex < 0) {
      for (int atlasDrawQuadAdapterIndex2 = 0;
          atlasDrawQuadAdapterIndex2 < atlasDrawQuadAdapters.length;
          atlasDrawQuadAdapterIndex2++) {
        if (atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex2] != null
            && !atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex2].isValid()) {
          if (atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex2].isEnabled()) {
            atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex2] = null;
          }

          return atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex2];
        }
      }

      return null;
    } else if (atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex] != null
        && atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex].isEnabled()) {
      atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex] = null;
      return null;
    } else {
      return atlasDrawQuadAdapters[atlasDrawQuadAdapterIndex];
    }
  }

  public final Object getObject(int key) {
    this.varIntCodec.index = key;
    Object value = this.hashMap2.get(this.varIntCodec);
    if (value instanceof AtlasDrawQuadAdapter quad && quad.isEnabled()) {
      this.hashMap2.remove(this.varIntCodec);
      return null;
    }
    return value;
  }

  public final AtlasDrawQuadAdapter createAtlasDrawQuadAdapt(int index, int intValue) {
    HashMap cache = this.hashMap2;
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index;
    AtlasDrawQuadAdapter[] atlasDrawQuadAdapters = (AtlasDrawQuadAdapter[]) cache.get(varIntCodec2);
    return this.createAtlasDrawQuadAdapt(atlasDrawQuadAdapters, intValue);
  }

  public final AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(int index) {
    HashMap cache = this.hashMap3;
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index;
    AtlasDrawQuadAdapter atlasDrawQuadAdapt;
    if ((atlasDrawQuadAdapt = (AtlasDrawQuadAdapter) cache.get(varIntCodec2)) != null
        && atlasDrawQuadAdapt.isEnabled()) {
      cache = this.hashMap3;
      varIntCodec2 = this.varIntCodec;
      this.varIntCodec.index = index;
      cache.remove(varIntCodec2);
      return null;
    } else {
      return atlasDrawQuadAdapt;
    }
  }

  public final AtlasDrawQuadAdapter computeAtlasDrawQuadAdapt(int index, int intValue) {
    HashMap cache = this.hashMap3;
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index;
    AtlasDrawQuadAdapter[] atlasDrawQuadAdapters = (AtlasDrawQuadAdapter[]) cache.get(varIntCodec2);
    return this.createAtlasDrawQuadAdapt(atlasDrawQuadAdapters, intValue);
  }

  public final AtlasDrawQuadAdapter findAtlasDrawQuadAdapt(int index) {
    HashMap cache = this.hashMap4;
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index;
    AtlasDrawQuadAdapter atlasDrawQuadAdapt;
    if ((atlasDrawQuadAdapt = (AtlasDrawQuadAdapter) cache.get(varIntCodec2)) != null
        && atlasDrawQuadAdapt.isEnabled()) {
      cache = this.hashMap4;
      varIntCodec2 = this.varIntCodec;
      this.varIntCodec.index = index;
      cache.remove(varIntCodec2);
      return null;
    } else {
      return atlasDrawQuadAdapt;
    }
  }

  public final AtlasDrawQuadAdapter findAtlasDrawQuadAdapt(int index, int intValue) {
    HashMap cache = this.hashMap4;
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index;
    AtlasDrawQuadAdapter[] atlasDrawQuadAdapters = (AtlasDrawQuadAdapter[]) cache.get(varIntCodec2);
    return this.createAtlasDrawQuadAdapt(atlasDrawQuadAdapters, intValue);
  }

  public final AtlasDrawQuadAdapter fromInt(int index) {
    HashMap cache = this.hashMap5;
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index;
    AtlasDrawQuadAdapter atlasDrawQuadAdapter;
    if ((atlasDrawQuadAdapter = (AtlasDrawQuadAdapter) cache.get(varIntCodec2)) != null
        && atlasDrawQuadAdapter.isEnabled()) {
      cache = this.hashMap5;
      varIntCodec2 = this.varIntCodec;
      this.varIntCodec.index = index;
      cache.remove(varIntCodec2);
      return null;
    } else {
      return atlasDrawQuadAdapter;
    }
  }

  public final AtlasDrawQuadAdapter readAtlasDrawQuadAdapt(int index, int intValue) {
    HashMap cache = this.hashMap5;
    VarIntCodec varIntCodec2 = this.varIntCodec;
    this.varIntCodec.index = index;
    AtlasDrawQuadAdapter[] atlasDrawQuadAdapters = (AtlasDrawQuadAdapter[]) cache.get(varIntCodec2);
    return this.createAtlasDrawQuadAdapt(atlasDrawQuadAdapters, intValue);
  }

  public final AtlasDrawQuadAdapter getAtlasDrawQuadAdapt(Object value) {
    Object atlasDrawQuadAdapt;
    if ((atlasDrawQuadAdapt = this.hashMap.get(value)) instanceof AtlasDrawQuadAdapter) {
      if (((AtlasDrawQuadAdapter) atlasDrawQuadAdapt).isEnabled()) {
        this.hashMap.remove(value);
        return null;
      } else {
        return (AtlasDrawQuadAdapter) atlasDrawQuadAdapt;
      }
    } else {
      return null;
    }
  }

  public final AtlasDrawQuadAdapter createAtlasDrawQuadAdapt(Object key, int index) {
    Object value = this.hashMap.get(key);
    if (value instanceof AtlasDrawQuadAdapter quad) {
      if (quad.isEnabled()) {
        this.hashMap.remove(key);
        return null;
      }
      return quad;
    }
    return value instanceof AtlasDrawQuadAdapter[] quads
        ? this.createAtlasDrawQuadAdapt(quads, index)
        : null;
  }

  public final AtlasDrawQuadAdapter createAtlasDrawQuadAdapt(Object key, Object variant) {
    Object value = this.hashMap.get(key);
    if (value instanceof Map<?, ?> variants) {
      if (variant == null) {
        return null;
      }
      Object candidate = variants.get(variant);
      Object candidateKey = variant;
      if (!(candidate instanceof AtlasDrawQuadAdapter) && variants.size() >= 64) {
        candidate = variants.get(key);
        candidateKey = key;
      }
      if (candidate instanceof AtlasDrawQuadAdapter quad) {
        if (quad.isEnabled()) {
          variants.remove(candidateKey);
          return null;
        }
        return quad;
      }
    } else if (value instanceof AtlasDrawQuadAdapter quad) {
      if (quad.isEnabled()) {
        this.hashMap.remove(key);
        return null;
      }
      return quad;
    }
    return null;
  }

  public final AtlasDrawQuadAdapter createAtlasDrawQuadAdapt(
      Object key, Object variant, int index) {
    Object value = this.hashMap.get(key);
    if (value instanceof AtlasDrawQuadAdapter[] quads) {
      return this.createAtlasDrawQuadAdapt(quads, index);
    }
    if (value instanceof Map<?, ?> variants) {
      if (variant == null) {
        return null;
      }
      Object candidate = variants.get(variant);
      if (candidate instanceof AtlasDrawQuadAdapter[] quads) {
        return this.createAtlasDrawQuadAdapt(quads, index);
      }
      if (candidate instanceof AtlasDrawQuadAdapter quad) {
        if (quad.isEnabled()) {
          variants.remove(variant);
          return null;
        }
        return quad;
      }
      if (variants.size() >= 64 && variants.get(key) instanceof AtlasDrawQuadAdapter[] quads) {
        return this.createAtlasDrawQuadAdapt(quads, index);
      }
    } else if (value instanceof AtlasDrawQuadAdapter quad) {
      if (quad.isEnabled()) {
        this.hashMap.remove(key);
        return null;
      }
      return quad;
    }
    return null;
  }

  public void setGlyphAtlas(GlyphAtlas atlas) {
    this.applyGlyphAtlas(atlas, this.hashMap);
    this.applyGlyphAtlas(atlas, this.hashMap2);
    this.applyGlyphAtlas(atlas, this.hashMap3);
    this.applyGlyphAtlas(atlas, this.hashMap4);
    this.applyGlyphAtlas(atlas, this.hashMap5);
    this.hashMap.clear();
    this.hashMap2.clear();
    this.hashMap3.clear();
    this.hashMap4.clear();
    this.hashMap5.clear();
  }
}
