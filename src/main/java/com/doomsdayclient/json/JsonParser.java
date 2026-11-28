package com.doomsdayclient.json;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringWriter;
import com.doomsdayclient.util.collections.CaseInsensitiveMap;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.collections.IndexedArrayList;

public final class JsonParser {
  private IndexedArrayList indexedArrayList;
  private JsonScanner jsonScanner = new JsonScanner();
  private JsonToken jsonToken = null;
  private int index = 0;

  private int getInt(IndexedArrayList indexedArrayList2) {
    return indexedArrayList2.getIndex() == 0 ? -1 : (Integer) indexedArrayList2.getObject();
  }

  private void setProtectedStringWri(ProtectedStringWriter protectedStringWri) {
    this.jsonScanner.setProtectedStringWri(protectedStringWri);
    this.jsonToken = null;
    this.index = 0;
    this.indexedArrayList = null;
  }

  public final Object getObject(ProtectedString text) {
    ProtectedStringWriter protectedStringWriter = new ProtectedStringWriter(text);

    return this.getObject(protectedStringWriter);
  }

  private Object getObject(ProtectedStringWriter protectedStringWriter) {
    try {
      this.setProtectedStringWri(protectedStringWriter);
      IndexedArrayList indexedArrayList2 = new IndexedArrayList();
      IndexedArrayList indexedArrayList3 = new IndexedArrayList();

      do {
        this.jsonToken = this.jsonScanner.getJsonToken();
        if (this.jsonToken == null) {
          this.jsonToken = new JsonToken(-1, null);
        }

        switch (this.index) {
          case -1:
            throw new JsonParseException(this.jsonScanner.getTicks(), this.jsonToken);
          case 0:
            switch (this.jsonToken.index) {
              case 0:
                this.index = 1;
                indexedArrayList2.setObject(this.index);
                indexedArrayList3.setObject(this.jsonToken.object);
                break;
              case 1:
                this.index = 2;
                indexedArrayList2.setObject(this.index);
                indexedArrayList3.setObject(new JsonObject());
                break;
              case 2:
              default:
                this.index = -1;
                break;
              case 3:
                this.index = 3;
                indexedArrayList2.setObject(this.index);
                indexedArrayList3.setObject(new JsonArray());
                break;
            }
            break;
          case 1:
            if (this.jsonToken.index != -1) {
              throw new JsonParseException(this.jsonScanner.getTicks(), this.jsonToken);
            }

            return indexedArrayList3.readObject();
          case 2:
            if (this.jsonToken.index != 5) {
              if (this.jsonToken.index == 0) {
                if (this.jsonToken.object instanceof ProtectedString) {
                  ProtectedString object = (ProtectedString) this.jsonToken.object;
                  indexedArrayList3.setObject(object);
                  this.index = 4;
                  indexedArrayList2.setObject(this.index);
                } else {
                  this.index = -1;
                }
              } else if (this.jsonToken.index == 2) {
                if (indexedArrayList3.getIndex() > 1) {
                  indexedArrayList2.readObject();
                  indexedArrayList3.readObject();
                  this.index = this.getInt(indexedArrayList2);
                } else {
                  this.index = 1;
                }
              } else {
                this.index = -1;
              }
            }
            break;
          case 3:
            if (this.jsonToken.index != 5) {
              if (this.jsonToken.index == 0) {
                ((FastArrayList) indexedArrayList3.getObject())
                    .matchesObject(this.jsonToken.object);
              } else if (this.jsonToken.index == 4) {
                if (indexedArrayList3.getIndex() > 1) {
                  indexedArrayList2.readObject();
                  indexedArrayList3.readObject();
                  this.index = this.getInt(indexedArrayList2);
                } else {
                  this.index = 1;
                }
              } else if (this.jsonToken.index == 1) {
                FastArrayList fastArrayList = (FastArrayList) indexedArrayList3.getObject();
                JsonObject jsonObject = new JsonObject();
                fastArrayList.matchesObject(jsonObject);
                this.index = 2;
                indexedArrayList2.setObject(this.index);
                indexedArrayList3.setObject(jsonObject);
              } else if (this.jsonToken.index == 3) {
                FastArrayList fastArrayList2 = (FastArrayList) indexedArrayList3.getObject();
                JsonArray jsonArray = new JsonArray();
                fastArrayList2.matchesObject(jsonArray);
                this.index = 3;
                indexedArrayList2.setObject(this.index);
                indexedArrayList3.setObject(jsonArray);
              } else {
                this.index = -1;
              }
            }
            break;
          case 4:
            if (this.jsonToken.index != 6) {
              if (this.jsonToken.index == 0) {
                indexedArrayList2.readObject();
                ProtectedString text = (ProtectedString) indexedArrayList3.readObject();
                ((CaseInsensitiveMap) indexedArrayList3.getObject())
                    .createObject(text, this.jsonToken.object);
                this.index = this.getInt(indexedArrayList2);
              } else if (this.jsonToken.index == 3) {
                indexedArrayList2.readObject();
                ProtectedString text2 = (ProtectedString) indexedArrayList3.readObject();
                CaseInsensitiveMap caseInsensitiveMap =
                    (CaseInsensitiveMap) indexedArrayList3.getObject();
                JsonArray jsonArray2 = new JsonArray();
                caseInsensitiveMap.createObject(text2, jsonArray2);
                this.index = 3;
                indexedArrayList2.setObject(this.index);
                indexedArrayList3.setObject(jsonArray2);
              } else if (this.jsonToken.index == 1) {
                indexedArrayList2.readObject();
                ProtectedString text3 = (ProtectedString) indexedArrayList3.readObject();
                CaseInsensitiveMap caseInsensitiveMap2 =
                    (CaseInsensitiveMap) indexedArrayList3.getObject();
                JsonObject jsonObject2 = new JsonObject();
                caseInsensitiveMap2.createObject(text3, jsonObject2);
                this.index = 2;
                indexedArrayList2.setObject(this.index);
                indexedArrayList3.setObject(jsonObject2);
              } else {
                this.index = -1;
              }
            }
        }

        if (this.index == -1) {
          throw new JsonParseException(this.jsonScanner.getTicks(), this.jsonToken);
        }
      } while (this.jsonToken.index != -1);

      throw new JsonParseException(this.jsonScanner.getTicks(), this.jsonToken);
    } finally {
      this.setProtectedStringWri(protectedStringWriter);
    }
  }
}
