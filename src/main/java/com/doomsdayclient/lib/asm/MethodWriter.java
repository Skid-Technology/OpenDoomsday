package com.doomsdayclient.lib.asm;

import com.doomsdayclient.exception.ClientIllegalArgumentException;
import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;

public final class MethodWriter extends MethodVisitor {
  private static final int[] INTS =
      new int[] {
        0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 1, 1, 1, 2, 2, 1, 1, 1, 0, 0, 1, 2, 1, 2, 1, 0, 0, 0, 0, 0,
        0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, -1, 0, -1, -1, -1, -1, -1, -2, -1, -2,
        -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -3, -4, -3, -4, -3, -3, -3,
        -3, -1, -2, 1, 1, 1, 2, 2, 2, 0, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1,
        -2, -1, -2, -1, -2, 0, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1, -2, -1, -2, -1, -2, 0, 1, 0, 1,
        -1, -1, 0, 0, 1, 1, -1, 0, -1, 0, 0, 0, -3, -1, -1, -3, -3, -1, -1, -1, -1, -1, -1, -2, -2,
        -2, -2, -2, -2, -2, -2, 0, 1, 0, -1, -1, -1, -2, -1, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
        1, 0, 0, 0, 0, 0, 0, -1, -1, 0, 0, -1, -1, 0, 0
      };
  private final Symbol symbol;
  private final int count;
  private final int size;
  private final String string;
  private final int length;
  private final String string2;
  private int capacity;
  private int offset;
  private final ByteVector byteVector = new ByteVector();
  private ExceptionHandler exceptionHandler;
  private ExceptionHandler exceptionHandler2;
  private int delay;
  private ByteVector byteVector2;
  private int ticks;
  private ByteVector byteVector3;
  private int color;
  private ByteVector byteVector4;
  private int width;
  private ByteVector byteVector5;
  private AnnotationWriter annotationWriter;
  private AnnotationWriter annotationWriter2;
  private Attribute attribute;
  private final int height;
  private final int[] ints;
  private final int x;
  private AnnotationWriter annotationWriter3;
  private AnnotationWriter annotationWriter4;
  private int y;
  private AnnotationWriter[] annotationWriters;
  private int z;
  private AnnotationWriter[] annotationWriters2;
  private AnnotationWriter annotationWriter5;
  private AnnotationWriter annotationWriter6;
  private ByteVector byteVector6;
  private int keyCode;
  private ByteVector byteVector7;
  private Attribute attribute2;
  private final int button;
  private Label label;
  private Label label2;
  private Label label3;
  private int slot;
  private int mode;
  private int state;
  private int flags;
  private int[] ints2;
  private int[] ints3;
  private boolean enabled;
  private boolean active;
  private int limit;
  private int step;
  private int depth;
  private boolean visible;

  public MethodWriter(
      Symbol symbol2,
      int intValue,
      String string3,
      String string22,
      String text,
      String[] strings,
      int button2,
      boolean visible2) {
    this.symbol = symbol2;
    this.visible = visible2;
    this.count = "<init>".equals(string3) ? intValue | 262144 : intValue;
    this.size = symbol2.getInt(string3);
    this.string = string3;
    this.length = symbol2.getInt(string22);
    this.string2 = string22;
    this.x = text == null ? 0 : symbol2.getInt(text);
    if (strings != null && strings.length > 0) {
      this.height = strings.length;
      this.ints = new int[this.height];

      for (int intIndex = 0; intIndex < this.height; intIndex++) {
        this.ints[intIndex] = symbol2.getSymbolTable(strings[intIndex]).index;
      }
    } else {
      this.height = 0;
      this.ints = null;
    }

    this.button = button2;
    if (button2 != 0) {
      int offset2 = Type.findInt(string22) >> 2;
      if ((intValue & 8) != 0) {
        offset2 += -1;
      }

      this.offset = offset2;
      this.state = offset2;
      this.label = new Label();
      this.setLabel(this.label);
    }
  }

  public final boolean isActive() {
    return (this.width > 0);
  }

  public final boolean hasActive() {
    return this.active;
  }

  @Override
  public final void applyString(String text, int intValue) {
    if (this.byteVector7 == null) {
      this.byteVector7 = new ByteVector();
    }

    this.keyCode++;
    this.byteVector7.withInt(text == null ? 0 : this.symbol.getInt(text)).withInt(intValue);
  }

  @Override
  public final AnnotationVisitor getAnnotationVisitor() {
    this.byteVector6 = new ByteVector();
    return new AnnotationWriter(this.symbol, false, this.byteVector6, null);
  }

  @Override
  public final AnnotationVisitor createAnnotationVisitor(String text, boolean flag) {
    return flag
        ? (this.annotationWriter3 =
            AnnotationWriter.createAnnotationWriter(this.symbol, text, this.annotationWriter3))
        : (this.annotationWriter4 =
            AnnotationWriter.createAnnotationWriter(this.symbol, text, this.annotationWriter4));
  }

  @Override
  public final AnnotationVisitor createAnnotationVisitor(
      int intValue, TypePath typePath, String text, boolean flag) {
    return flag
        ? (this.annotationWriter5 =
            AnnotationWriter.createAnnotationWriter(
                this.symbol, intValue, typePath, text, this.annotationWriter5))
        : (this.annotationWriter6 =
            AnnotationWriter.createAnnotationWriter(
                this.symbol, intValue, typePath, text, this.annotationWriter6));
  }

  @Override
  public final void applyInt(int y2, boolean flag) {
    if (flag) {
      this.y = y2;
    } else {
      this.z = y2;
    }
  }

  @Override
  public final AnnotationVisitor createAnnotationVisitor(
      int annotationWriterIndex, String text, boolean flag) {
    if (flag) {
      if (this.annotationWriters == null) {
        this.annotationWriters = new AnnotationWriter[Type.getTypeArray(this.string2).length];
      }

      return this.annotationWriters[annotationWriterIndex] =
          AnnotationWriter.createAnnotationWriter(
              this.symbol, text, this.annotationWriters[annotationWriterIndex]);
    } else {
      if (this.annotationWriters2 == null) {
        this.annotationWriters2 = new AnnotationWriter[Type.getTypeArray(this.string2).length];
      }

      return this.annotationWriters2[annotationWriterIndex] =
          AnnotationWriter.createAnnotationWriter(
              this.symbol, text, this.annotationWriters2[annotationWriterIndex]);
    }
  }

  @Override
  public final void setAttribute(Attribute attribute22) {
    attribute22.attribute = this.attribute2;
    this.attribute2 = attribute22;
  }

  @Override
  public final void applyInt(
      int intValue, int state2, Object[] arguments, int slot2, Object[] arguments2) {
    if (this.button != 4) {
      if (this.button == 3) {
        if (this.label3.frame == null) {
          this.label3.frame = new CurrentFrame(this.label3);
          this.label3.frame.applySymbol(this.symbol, this.count, this.string2, state2);
          this.label3.frame.setMethodWriter(this);
        } else {
          if (intValue == -1) {
            Symbol symbol2 = this.symbol;
            this.label3.frame.applySymbol(symbol2, state2, arguments, slot2, arguments2);
          }

          this.label3.frame.setMethodWriter(this);
        }
      } else if (intValue == -1) {
        if (this.ints2 == null) {
          int intValue2 = Type.findInt(this.string2) >> 2;
          Frame frame;
          (frame = new Frame(new Label()))
              .applySymbol(this.symbol, this.count, this.string2, intValue2);
          frame.setMethodWriter(this);
        }

        this.state = state2;
        int count2 = this.createInt(this.byteVector.index, state2, slot2);

        for (int argumentIndex = 0; argumentIndex < state2; argumentIndex++) {
          this.ints3[count2++] = Frame.createInt(this.symbol, arguments[argumentIndex]);
        }

        for (int argumentIndex2 = 0; argumentIndex2 < slot2; argumentIndex2++) {
          this.ints3[count2++] = Frame.createInt(this.symbol, arguments2[argumentIndex2]);
        }

        this.refresh();
      } else {
        if (this.symbol.getIndex() < 50) {
          throw new ClientIllegalArgumentException(
              StringTable.STR_CLASS_VERSIONS_V1_5_OR_LESS_MUST_U);
        }

        int index2;
        if (this.byteVector5 == null) {
          this.byteVector5 = new ByteVector();
          index2 = this.byteVector.index;
        } else if ((index2 = this.byteVector.index - this.flags - 1) < 0) {
          if (intValue == 3) {
            return;
          }

          throw new ClientIllegalStateException();
        }

        if (intValue == 0) {
          this.state = state2;
          this.byteVector5.appendInt(255).withInt(index2).withInt(state2);

          for (int argumentIndex3 = 0; argumentIndex3 < state2; argumentIndex3++) {
            this.applyObject(arguments[argumentIndex3]);
          }

          this.byteVector5.withInt(slot2);

          for (int argumentIndex4 = 0; argumentIndex4 < slot2; argumentIndex4++) {
            this.applyObject(arguments2[argumentIndex4]);
          }
        } else if (intValue == 1) {
          this.state += state2;
          this.byteVector5.appendInt(state2 + 251).withInt(index2);

          for (int argumentIndex5 = 0; argumentIndex5 < state2; argumentIndex5++) {
            this.applyObject(arguments[argumentIndex5]);
          }
        } else if (intValue == 2) {
          this.state -= state2;
          this.byteVector5.appendInt(251 - state2).withInt(index2);
        } else if (intValue == 3) {
          if (index2 < 64 && !this.visible) {
            this.byteVector5.appendInt(index2);
          } else {
            this.byteVector5.appendInt(251).withInt(index2);
          }
        } else {
          if (intValue != 4) {
            throw new ClientIllegalArgumentException();
          }

          if (index2 < 64 && !this.visible) {
            this.byteVector5.appendInt(index2 + 64);
          } else {
            this.byteVector5.appendInt(247).withInt(index2);
          }

          this.applyObject(arguments2[0]);
        }

        this.flags = this.byteVector.index;
        this.width++;
      }

      if (this.button == 2) {
        this.slot = slot2;

        for (int argumentIndex6 = 0; argumentIndex6 < slot2; argumentIndex6++) {
          if (arguments2[argumentIndex6] == Opcodes.INTEGER5
              || arguments2[argumentIndex6] == Opcodes.INTEGER4) {
            this.slot++;
          }
        }

        if (this.slot > this.mode) {
          this.mode = this.slot;
        }
      }

      this.capacity = createInt(this.capacity, slot2);
      this.offset = createInt(this.offset, this.state);
    }
  }

  private static int createInt(int intValue, int intValue2) {
    return intValue >= intValue2 ? intValue : intValue2;
  }

  @Override
  public final void setInt(int iNTSIndex) {
    this.limit = this.byteVector.index;
    this.byteVector.appendInt(iNTSIndex);
    if (this.label3 != null) {
      if (this.button != 4 && this.button != 3) {
        int mode2;
        if ((mode2 = this.slot + INTS[iNTSIndex]) > this.mode) {
          this.mode = mode2;
        }

        this.slot = mode2;
      } else {
        this.label3.frame.applyInt(iNTSIndex, 0, null, null);
      }

      if (iNTSIndex >= 172 && iNTSIndex <= 177 || iNTSIndex == 191) {
        this.update();
      }
    }
  }

  @Override
  public final void applyInt(int mode2, int intValue) {
    this.limit = this.byteVector.index;
    if (mode2 == 17) {
      this.byteVector.configure(mode2, intValue);
    } else {
      this.byteVector.append(mode2, intValue);
    }

    if (this.label3 != null) {
      if (this.button == 4 || this.button == 3) {
        this.label3.frame.applyInt(mode2, intValue, null, null);
        return;
      }

      if (mode2 != 188) {
        if ((mode2 = this.slot + 1) > this.mode) {
          this.mode = mode2;
        }

        this.slot = mode2;
      }
    }
  }

  @Override
  public final void updateInt(int iNTSIndex, int intValue) {
    this.limit = this.byteVector.index;
    if (intValue < 4 && iNTSIndex != 169) {
      int intValue2;
      if (iNTSIndex < 54) {
        intValue2 = 26 + (iNTSIndex - 21 << 2) + intValue;
      } else {
        intValue2 = 59 + (iNTSIndex - 54 << 2) + intValue;
      }

      this.byteVector.appendInt(intValue2);
    } else if (intValue >= 256) {
      this.byteVector.appendInt(196).configure(iNTSIndex, intValue);
    } else {
      this.byteVector.append(iNTSIndex, intValue);
    }

    if (this.label3 != null) {
      if (this.button == 4 || this.button == 3) {
        this.label3.frame.applyInt(iNTSIndex, intValue, null, null);
      } else if (iNTSIndex == 169) {
        this.label3.port = (short) (this.label3.port | 64);
        this.label3.offset = (short) this.slot;
        this.update();
      } else {
        int mode2;
        if ((mode2 = this.slot + INTS[iNTSIndex]) > this.mode) {
          this.mode = mode2;
        }

        this.slot = mode2;
      }
    }

    if (this.button != 0) {
      int offset2;
      if (iNTSIndex != 22 && iNTSIndex != 24 && iNTSIndex != 55 && iNTSIndex != 57) {
        offset2 = intValue + 1;
      } else {
        offset2 = intValue + 2;
      }

      if (offset2 > this.offset) {
        this.offset = offset2;
      }
    }

    if (iNTSIndex >= 54 && this.button == 4 && this.exceptionHandler != null) {
      this.setLabel(new Label());
    }
  }

  @Override
  public final void applyInt(int mode2, String text) {
    this.limit = this.byteVector.index;
    SymbolTable symbolTable = this.symbol.getSymbolTable(text);
    this.byteVector.configure(mode2, symbolTable.index);
    if (this.label3 != null) {
      if (this.button == 4 || this.button == 3) {
        this.label3.frame.applyInt(mode2, this.limit, symbolTable, this.symbol);
        return;
      }

      if (mode2 == 187) {
        if ((mode2 = this.slot + 1) > this.mode) {
          this.mode = mode2;
        }

        this.slot = mode2;
      }
    }
  }

  @Override
  public final void applyInt(int mode2, String text, String text2, String text3) {
    this.limit = this.byteVector.index;
    SymbolTable symbolTable = this.symbol.createSymbolTable(text, text2, text3);
    this.byteVector.configure(mode2, symbolTable.index);
    if (this.label3 != null) {
      if (this.button == 4 || this.button == 3) {
        this.label3.frame.applyInt(mode2, 0, symbolTable, this.symbol);
        return;
      }

      char character = text3.charAt(0);
      if (mode2 == 178) {
        mode2 = this.slot + (character != 'D' && character != 'J' ? 1 : 2);
      } else if (mode2 == 179) {
        mode2 = this.slot + (character != 'D' && character != 'J' ? -1 : -2);
      } else if (mode2 == 180) {
        mode2 = this.slot + (character != 'D' && character != 'J' ? 0 : 1);
      } else {
        mode2 = this.slot + (character != 'D' && character != 'J' ? -2 : -3);
      }

      if (mode2 > this.mode) {
        this.mode = mode2;
      }

      this.slot = mode2;
    }
  }

  @Override
  public final void applyInt(int mode2, String text, String text2, String text3, boolean flag) {
    this.limit = this.byteVector.index;
    SymbolTable symbolTable = this.symbol.createSymbolTable(text, text2, text3, flag);
    if (mode2 == 185) {
      this.byteVector.configure(185, symbolTable.index).append(symbolTable.getInt() >> 2, 0);
    } else {
      this.byteVector.configure(mode2, symbolTable.index);
    }

    if (this.label3 != null) {
      if (this.button == 4 || this.button == 3) {
        this.label3.frame.applyInt(mode2, 0, symbolTable, this.symbol);
        return;
      }

      int intValue;
      int difference = ((intValue = symbolTable.getInt()) & 3) - (intValue >> 2);
      if (mode2 == 184) {
        mode2 = this.slot + difference + 1;
      } else {
        mode2 = this.slot + difference;
      }

      if (mode2 > this.mode) {
        this.mode = mode2;
      }

      this.slot = mode2;
    }
  }

  @Override
  public final void applyString(
      String text, String text2, Handle handle, Object[] arguments, int[] integers) {
    this.limit = this.byteVector.index;
    SymbolTable symbolTable =
        this.symbol.createSymbolTable(text, text2, handle, arguments, integers);
    this.byteVector.configure(186, symbolTable.index);
    this.byteVector.withInt(0);
    if (this.label3 != null) {
      if (this.button == 4 || this.button == 3) {
        this.label3.frame.applyInt(186, 0, symbolTable, this.symbol);
        return;
      }

      int intValue;
      int sum = ((intValue = symbolTable.getInt()) & 3) - (intValue >> 2) + 1;
      int mode2;
      if ((mode2 = this.slot + sum) > this.mode) {
        this.mode = mode2;
      }

      this.slot = mode2;
    }
  }

  @Override
  public final void applyInt(int intValue, Label label4) {
    this.limit = this.byteVector.index;
    int iNTSIndex = intValue >= 200 ? intValue - 33 : intValue;
    byte byteValue = 0;
    if ((label4.port & 4) != 0 && label4.index - this.byteVector.index < -32768) {
      if (iNTSIndex == 167) {
        this.byteVector.appendInt(200);
      } else if (iNTSIndex == 168) {
        this.byteVector.appendInt(201);
      } else {
        this.byteVector.appendInt(iNTSIndex >= 198 ? iNTSIndex ^ 1 : (iNTSIndex + 1 ^ 1) - 1);
        this.byteVector.withInt(8);
        this.byteVector.appendInt(220);
        this.active = true;
        byteValue = 1;
      }

      label4.applyByteVector(this.byteVector, this.byteVector.index - 1, true);
    } else if (iNTSIndex != intValue) {
      this.byteVector.appendInt(intValue);
      label4.applyByteVector(this.byteVector, this.byteVector.index - 1, true);
    } else {
      this.byteVector.appendInt(iNTSIndex);
      label4.applyByteVector(this.byteVector, this.byteVector.index - 1, false);
    }

    if (this.label3 != null) {
      Label label5 = null;
      if (this.button == 4) {
        this.label3.frame.applyInt(iNTSIndex, 0, null, null);
        Label targetLabel = label4.append();
        targetLabel.port = (short) (targetLabel.port | 2);
        this.writeInt(0, label4);
        if (iNTSIndex != 167) {
          label5 = new Label();
        }
      } else if (this.button == 3) {
        this.label3.frame.applyInt(iNTSIndex, 0, null, null);
      } else if (this.button == 2) {
        this.slot = this.slot + INTS[iNTSIndex];
      } else if (iNTSIndex == 168) {
        if ((label4.port & 32) == 0) {
          label4.port = (short) (label4.port | 32);
          this.enabled = true;
        }

        this.label3.port = (short) (this.label3.port | 16);
        this.writeInt(this.slot + 1, label4);
        label5 = new Label();
      } else {
        this.slot = this.slot + INTS[iNTSIndex];
        this.writeInt(this.slot, label4);
      }

      if (label5 != null) {
        if (byteValue != 0) {
          label5.port = (short) (label5.port | 2);
        }

        this.setLabel(label5);
      }

      if (iNTSIndex == 167) {
        this.update();
      }
    }
  }

  @Override
  public final void setLabel(Label label4) {
    this.active =
        this.active | label4.matchesByteArray(this.byteVector.bytes, this.byteVector.index);
    if ((label4.port & 1) == 0) {
      if (this.button == 4) {
        if (this.label3 != null) {
          if (label4.index == this.label3.index) {
            this.label3.port = (short) (this.label3.port | label4.port & 2);
            label4.frame = this.label3.frame;
            return;
          }

          this.writeInt(0, label4);
        }

        if (this.label2 != null) {
          if (label4.index == this.label2.index) {
            this.label2.port = (short) (this.label2.port | label4.port & 2);
            label4.frame = this.label2.frame;
            this.label3 = this.label2;
            return;
          }

          this.label2.label = label4;
        }

        this.label2 = label4;
        this.label3 = label4;
        label4.frame = new Frame(label4);
      } else if (this.button == 3) {
        if (this.label3 == null) {
          this.label3 = label4;
        } else {
          this.label3.frame.label = label4;
        }
      } else if (this.button == 1) {
        if (this.label3 != null) {
          this.label3.length = (short) this.mode;
          this.writeInt(this.slot, label4);
        }

        this.label3 = label4;
        this.slot = 0;
        this.mode = 0;
        if (this.label2 != null) {
          this.label2.label = label4;
        }

        this.label2 = label4;
      } else {
        if (this.button == 2 && this.label3 == null) {
          this.label3 = label4;
        }
      }
    }
  }

  @Override
  public final void setObject(Object object) {
    this.limit = this.byteVector.index;
    SymbolTable symbolTable;
    int index2 = (symbolTable = this.symbol.getSymbolTable(object)).index;
    boolean takesTwoSlots =
        symbolTable.count == 5
            || symbolTable.count == 6
            || symbolTable.count == 17
                && (symbolTable.string3.charAt(0) == 'J' || symbolTable.string3.charAt(0) == 'D');
    if (takesTwoSlots) {
      this.byteVector.configure(20, index2);
    } else if (index2 >= 256) {
      this.byteVector.configure(19, index2);
    } else {
      this.byteVector.append(18, index2);
    }

    if (this.label3 != null) {
      if (this.button == 4 || this.button == 3) {
        this.label3.frame.applyInt(18, 0, symbolTable, this.symbol);
        return;
      }

      int mode2;
      if ((mode2 = this.slot + (takesTwoSlots ? 2 : 1)) > this.mode) {
        this.mode = mode2;
      }

      this.slot = mode2;
    }
  }

  @Override
  public final void writeInt(int offset2, int intValue) {
    this.limit = this.byteVector.index;
    if (offset2 <= 255 && intValue <= 127 && intValue >= -128) {
      this.byteVector.appendInt(132).append(offset2, intValue);
    } else {
      this.byteVector.appendInt(196).configure(132, offset2).withInt(intValue);
    }

    if (this.label3 != null && (this.button == 4 || this.button == 3)) {
      this.label3.frame.applyInt(132, offset2, null, null);
    }

    if (this.button != 0 && ++offset2 > this.offset) {
      this.offset = offset2;
    }
  }

  @Override
  public final void applyInt(int count2, int intValue, Label label4, Label... labels) {
    this.limit = this.byteVector.index;
    this.byteVector.appendInt(170).append((byte[]) null, 0, (4 - this.byteVector.index % 4) % 4);
    label4.applyByteVector(this.byteVector, this.limit, true);
    this.byteVector.appendInt2(count2).appendInt2(intValue);
    Label[] labels2 = labels;
    count2 = labels.length;

    for (int labelIndex = 0; labelIndex < count2; labelIndex++) {
      labels2[labelIndex].applyByteVector(this.byteVector, this.limit, true);
    }

    this.applyLabel(label4, labels);
  }

  @Override
  public final void applyLabel(Label label4, int[] integers, Label[] labels) {
    this.limit = this.byteVector.index;
    this.byteVector.appendInt(171).append((byte[]) null, 0, (4 - this.byteVector.index % 4) % 4);
    label4.applyByteVector(this.byteVector, this.limit, true);
    this.byteVector.appendInt2(labels.length);

    for (int labelIndex = 0; labelIndex < labels.length; labelIndex++) {
      this.byteVector.appendInt2(integers[labelIndex]);
      labels[labelIndex].applyByteVector(this.byteVector, this.limit, true);
    }

    this.applyLabel(label4, labels);
  }

  private void applyLabel(Label label4, Label[] labels) {
    if (this.label3 != null) {
      if (this.button == 4) {
        this.label3.frame.applyInt(171, 0, null, null);
        this.writeInt(0, label4);
        Label targetLabel = label4.append();
        targetLabel.port = (short) (targetLabel.port | 2);

        for (Label label5 : labels) {
          this.writeInt(0, label5);
          targetLabel = label5.append();
          targetLabel.port = (short) (targetLabel.port | 2);
        }
      } else if (this.button == 1) {
        this.slot--;
        this.writeInt(this.slot, label4);

        for (Label label6 : labels) {
          this.writeInt(this.slot, label6);
        }
      }

      this.update();
    }
  }

  @Override
  public final void updateString(String text, int intValue) {
    this.limit = this.byteVector.index;
    SymbolTable symbolTable = this.symbol.getSymbolTable(text);
    this.byteVector.configure(197, symbolTable.index).appendInt(intValue);
    if (this.label3 != null) {
      if (this.button == 4 || this.button == 3) {
        this.label3.frame.applyInt(197, intValue, symbolTable, this.symbol);
        return;
      }

      this.slot += 1 - intValue;
    }
  }

  @Override
  public final AnnotationVisitor computeAnnotationVisitor(
      int intValue, TypePath typePath, String text, boolean flag) {
    return flag
        ? (this.annotationWriter =
            AnnotationWriter.createAnnotationWriter(
                this.symbol,
                intValue & -16776961 | this.limit << 8,
                typePath,
                text,
                this.annotationWriter))
        : (this.annotationWriter2 =
            AnnotationWriter.createAnnotationWriter(
                this.symbol,
                intValue & -16776961 | this.limit << 8,
                typePath,
                text,
                this.annotationWriter2));
  }

  @Override
  public final void applyLabel(Label label4, Label label5, Label label6, String text) {
    ExceptionHandler exceptionHandler3 =
        new ExceptionHandler(
            label4,
            label5,
            label6,
            text != null ? this.symbol.getSymbolTable(text).index : 0,
            text);
    if (this.exceptionHandler == null) {
      this.exceptionHandler = exceptionHandler3;
    } else {
      this.exceptionHandler2.exceptionHandler = exceptionHandler3;
    }

    this.exceptionHandler2 = exceptionHandler3;
  }

  @Override
  public final AnnotationVisitor findAnnotationVisitor(
      int intValue, TypePath typePath, String text, boolean flag) {
    return flag
        ? (this.annotationWriter =
            AnnotationWriter.createAnnotationWriter(
                this.symbol, intValue, typePath, text, this.annotationWriter))
        : (this.annotationWriter2 =
            AnnotationWriter.createAnnotationWriter(
                this.symbol, intValue, typePath, text, this.annotationWriter2));
  }

  @Override
  public final void applyString(
      String text, String text2, String text3, Label label4, Label label5, int intValue) {
    if (text3 != null) {
      if (this.byteVector4 == null) {
        this.byteVector4 = new ByteVector();
      }

      this.color++;
      this.byteVector4
          .withInt(label4.index)
          .withInt(label5.index - label4.index)
          .withInt(this.symbol.getInt(text))
          .withInt(this.symbol.getInt(text3))
          .withInt(intValue);
    }

    if (this.byteVector3 == null) {
      this.byteVector3 = new ByteVector();
    }

    this.ticks++;
    this.byteVector3
        .withInt(label4.index)
        .withInt(label5.index - label4.index)
        .withInt(this.symbol.getInt(text))
        .withInt(this.symbol.getInt(text2))
        .withInt(intValue);
    if (this.button != 0) {
      char character = text2.charAt(0);
      int offset2;
      if ((offset2 = intValue + (character != 'J' && character != 'D' ? 1 : 2)) > this.offset) {
        this.offset = offset2;
      }
    }
  }

  @Override
  public final AnnotationVisitor createAnnotationVisitor(
      int intValue,
      TypePath typePath,
      Label[] labels,
      Label[] labels2,
      int[] integers,
      String text,
      boolean flag) {
    ByteVector byteVector8;
    (byteVector8 = new ByteVector()).appendInt(intValue >>> 24).withInt(labels.length);

    for (int labelIndex = 0; labelIndex < labels.length; labelIndex++) {
      byteVector8
          .withInt(labels[labelIndex].index)
          .withInt(labels2[labelIndex].index - labels[labelIndex].index)
          .withInt(integers[labelIndex]);
    }

    TypePath.applyTypePath(typePath, byteVector8);
    byteVector8.withInt(this.symbol.getInt(text)).withInt(0);
    return flag
        ? (this.annotationWriter =
            new AnnotationWriter(this.symbol, true, byteVector8, this.annotationWriter))
        : (this.annotationWriter2 =
            new AnnotationWriter(this.symbol, true, byteVector8, this.annotationWriter2));
  }

  @Override
  public final void updateInt(int intValue, Label label4) {
    if (this.byteVector2 == null) {
      this.byteVector2 = new ByteVector();
    }

    this.delay++;
    this.byteVector2.withInt(label4.index);
    this.byteVector2.withInt(intValue);
  }

  @Override
  public final void processInt(int capacity2, int offset2) {
    if (this.button == 4) {
      MethodWriter methodWriter = this;

      for (ExceptionHandler index2 = this.exceptionHandler;
          index2 != null;
          index2 = index2.exceptionHandler) {
        String text = index2.string == null ? "java/lang/Throwable" : index2.string;
        int intValue = Frame.createInt(methodWriter.symbol, text);
        Label label4;
        label4 = index2.label3.append();
        label4.port = (short) (label4.port | 2);
        Label label5 = index2.label.append();

        for (Label index3 = index2.label2.append(); label5 != index3; label5 = label5.label) {
          label5.controlFlowEdge = new ControlFlowEdge(intValue, label4, label5.controlFlowEdge);
        }
      }

      Frame frame = methodWriter.label.frame;
      methodWriter.label.frame.applySymbol(
          methodWriter.symbol, methodWriter.count, methodWriter.string2, methodWriter.offset);
      frame.setMethodWriter(methodWriter);
      Label label22 = methodWriter.label;
      methodWriter.label.label2 = Label.LABEL;
      int capacity3 = 0;

      while (label22 != Label.LABEL) {
        Label label6 = label22;
        label22 = label22.label2;
        label6.label2 = null;
        label6.port = (short) (label6.port | 8);
        int intValue2;
        if ((intValue2 = label6.frame.getInt() + label6.length) > capacity3) {
          capacity3 = intValue2;
        }

        for (ControlFlowEdge index4 = label6.controlFlowEdge;
            index4 != null;
            index4 = index4.controlFlowEdge) {
          Label label7 = index4.label.append();
          boolean frameChanged = false;

          try {
            frameChanged =
                label6.frame.matchesSymbol(methodWriter.symbol, label7.frame, index4.index);
          } catch (Throwable exception) {
            ClientLog.setProtectedCharSeque(
                new ProtectedStringBuilder(StringTable.STR_ERROR_IN_METHOD)
                    .appendString(methodWriter.symbol.getString())
                    .appendChar('.')
                    .appendString(methodWriter.string)
                    .appendChar(':')
                    .appendString(methodWriter.string2));
            UnsafeMemory.setThrowable(exception);
          }

          if (frameChanged && label7.label2 == null) {
            label7.label2 = label22;
            label22 = label7;
          }
        }
      }

      for (Label index5 = methodWriter.label; index5 != null; index5 = index5.label) {
        if ((index5.port & 10) == 10) {
          index5.frame.setMethodWriter(methodWriter);
        }

        if ((index5.port & 8) == 0) {
          Label label8 = index5.label;
          offset2 = index5.index;
          int byteIndex;
          if ((byteIndex = (label8 == null ? methodWriter.byteVector.index : label8.index) - 1)
              >= offset2) {
            for (int byteIndex2 = offset2; byteIndex2 < byteIndex; byteIndex2++) {
              methodWriter.byteVector.bytes[byteIndex2] = 0;
            }

            methodWriter.byteVector.bytes[byteIndex] = -65;
            methodWriter.createInt(offset2, 0, 1);
            methodWriter.ints3[3] = Frame.createInt(methodWriter.symbol, "java/lang/Throwable");
            methodWriter.refresh();
            methodWriter.exceptionHandler =
                ExceptionHandler.createExceptionHandler(
                    methodWriter.exceptionHandler, index5, label8);
            capacity3 = createInt(capacity3, 1);
          }
        }
      }

      methodWriter.capacity = capacity3;
    } else if (this.button != 1) {
      if (this.button == 2) {
        this.capacity = this.mode;
      } else {
        this.capacity = capacity2;
        this.offset = offset2;
      }
    } else {
      MethodWriter methodWriter2 = this;

      for (ExceptionHandler index6 = this.exceptionHandler;
          index6 != null;
          index6 = index6.exceptionHandler) {
        Label label32 = index6.label3;
        Label label9 = index6.label;

        for (Label index7 = index6.label2; label9 != index7; label9 = label9.label) {
          if ((label9.port & 16) == 0) {
            label9.controlFlowEdge =
                new ControlFlowEdge(Integer.MAX_VALUE, label32, label9.controlFlowEdge);
          } else {
            label9.controlFlowEdge.controlFlowEdge.controlFlowEdge =
                new ControlFlowEdge(
                    Integer.MAX_VALUE,
                    label32,
                    label9.controlFlowEdge.controlFlowEdge.controlFlowEdge);
          }
        }
      }

      if (this.enabled) {
        short count2 = 1;
        this.label.setShort((short) 1);

        for (short index8 = 1; index8 <= count2; index8++) {
          for (Label index9 = methodWriter2.label; index9 != null; index9 = index9.label) {
            if ((index9.port & 16) != 0 && index9.count == index8) {
              Label label10 = index9.controlFlowEdge.controlFlowEdge.label;
              if (index9.controlFlowEdge.controlFlowEdge.label.count == 0) {
                label10.setShort(++count2);
              }
            }
          }
        }

        for (Label index10 = methodWriter2.label; index10 != null; index10 = index10.label) {
          if ((index10.port & 16) != 0) {
            index10.controlFlowEdge.controlFlowEdge.label.setLabel(index10);
          }
        }
      }

      Label label23 = methodWriter2.label;
      methodWriter2.label.label2 = Label.LABEL;
      int capacity4 = methodWriter2.capacity;

      while (label23 != Label.LABEL) {
        Label label11 = label23;
        label23 = label23.label2;
        short flags2 = label11.flags;
        int intValue3;
        if ((intValue3 = label11.flags + label11.length) > capacity4) {
          capacity4 = intValue3;
        }

        ControlFlowEdge controlFlowEdge = label11.controlFlowEdge;
        if ((label11.port & 16) != 0) {
          controlFlowEdge = controlFlowEdge.controlFlowEdge;
        }

        for (; controlFlowEdge != null; controlFlowEdge = controlFlowEdge.controlFlowEdge) {
          Label label12 = controlFlowEdge.label;
          if (controlFlowEdge.label.label2 == null) {
            label12.flags =
                (short)
                    (controlFlowEdge.index == Integer.MAX_VALUE
                        ? 1
                        : flags2 + controlFlowEdge.index);
            label12.label2 = label23;
            label23 = label12;
          }
        }
      }

      methodWriter2.capacity = capacity4;
    }
  }

  @Override
  public final void execute() {}

  private void writeInt(int intValue, Label label4) {
    this.label3.controlFlowEdge =
        new ControlFlowEdge(intValue, label4, this.label3.controlFlowEdge);
  }

  private void update() {
    if (this.button == 4) {
      Label label4;
      (label4 = new Label()).frame = new Frame(label4);
      label4.matchesByteArray(this.byteVector.bytes, this.byteVector.index);
      this.label2.label = label4;
      this.label2 = label4;
      this.label3 = null;
    } else {
      if (this.button == 1) {
        this.label3.length = (short) this.mode;
        this.label3 = null;
      }
    }
  }

  public final int createInt(int intValue, int intValue2, int intValue3) {
    int length2 = intValue2 + 3 + intValue3;
    if (this.ints3 == null || this.ints3.length < length2) {
      this.ints3 = new int[length2];
    }

    this.ints3[0] = intValue;
    this.ints3[1] = intValue2;
    this.ints3[2] = intValue3;
    return 3;
  }

  public final void dispatch(int ints3Index, int intValue) {
    this.ints3[ints3Index] = intValue;
  }

  public final void refresh() {
    if (this.ints2 != null) {
      if (this.byteVector5 == null) {
        this.byteVector5 = new ByteVector();
      }

      this.tick();
      this.width++;
    }

    this.ints2 = this.ints3;
    this.ints3 = null;
  }

  private void tick() {
    int count2 = this.ints3[1];
    int intValue = this.ints3[2];
    if (this.symbol.getIndex() < 50) {
      this.byteVector5.withInt(this.ints3[0]).withInt(count2);
      this.applyInt2(3, count2 + 3);
      this.byteVector5.withInt(intValue);
      this.applyInt2(count2 + 3, count2 + 3 + intValue);
    } else {
      int intValue2 = this.width == 0 ? this.ints3[0] : this.ints3[0] - this.ints2[0] - 1;
      int count3 = this.ints2[1];
      int difference = count2 - count3;
      int intValue3 = 255;
      if (intValue == 0) {
        if (difference >= -3 && difference <= -1) {
          intValue3 = 248;
        } else if (difference == 0) {
          intValue3 = intValue2 < 64 ? 0 : 251;
        } else if (difference >= 1 && difference <= 3) {
          intValue3 = 252;
        }
      } else if (difference == 0 && intValue == 1) {
        intValue3 = intValue2 < 63 ? 64 : 247;
      }

      if (intValue3 != 255) {
        int ints3Index = 3;

        for (int index2 = 0; index2 < count3 && index2 < count2; index2++) {
          if (this.ints3[ints3Index] != this.ints2[ints3Index]) {
            intValue3 = 255;
            break;
          }

          ints3Index++;
        }
      }

      if (intValue3 == 0) {
        this.byteVector5.appendInt(intValue2);
      } else if (intValue3 == 64) {
        this.byteVector5.appendInt(intValue2 + 64);
        this.applyInt2(count2 + 3, count2 + 4);
      } else if (intValue3 == 247) {
        this.byteVector5.appendInt(247).withInt(intValue2);
        this.applyInt2(count2 + 3, count2 + 4);
      } else if (intValue3 == 251) {
        this.byteVector5.appendInt(251).withInt(intValue2);
      } else if (intValue3 == 248) {
        this.byteVector5.appendInt(difference + 251).withInt(intValue2);
      } else if (intValue3 == 252) {
        this.byteVector5.appendInt(difference + 251).withInt(intValue2);
        this.applyInt2(count3 + 3, count2 + 3);
      } else {
        this.byteVector5.appendInt(255).withInt(intValue2).withInt(count2);
        this.applyInt2(3, count2 + 3);
        this.byteVector5.withInt(intValue);
        this.applyInt2(count2 + 3, count2 + 3 + intValue);
      }
    }
  }

  private void applyInt2(int ints3Index, int intValue) {
    while (ints3Index < intValue) {
      Frame.applySymbol(this.symbol, this.ints3[ints3Index], this.byteVector5);
      ints3Index++;
    }
  }

  private void applyObject(Object intValue) {
    if (intValue instanceof Integer) {
      this.byteVector5.appendInt((Integer) intValue);
    } else if (intValue instanceof String) {
      this.byteVector5.appendInt(7).withInt(this.symbol.getSymbolTable((String) intValue).index);
    } else {
      this.byteVector5.appendInt(8).withInt(((Label) intValue).index);
    }
  }

  public final boolean matchesClassReader(
      ClassReader reader,
      boolean hasSyntheticAttribute,
      boolean deprecated,
      int descriptorIndex,
      int signatureIndex,
      int exceptionsOffset) {
    if (reader != this.symbol.getClassReader()
        || descriptorIndex != this.length
        || signatureIndex != this.x
        || deprecated != ((this.count & 131072) != 0)) {
      return false;
    }
    boolean requiresSyntheticAttribute = this.symbol.getIndex() < 49 && (this.count & 4096) != 0;
    if (hasSyntheticAttribute != requiresSyntheticAttribute) {
      return false;
    }
    if (exceptionsOffset == 0) {
      return this.height == 0;
    }
    if (reader.fromInt(exceptionsOffset) != this.height) {
      return false;
    }
    int offset = exceptionsOffset + 2;
    for (int index = 0; index < this.height; index++, offset += 2) {
      if (reader.fromInt(offset) != this.ints[index]) {
        return false;
      }
    }
    return true;
  }

  public final void applyInt3(int intValue, int intValue2) {
    this.step = intValue + 6;
    this.depth = intValue2 - 6;
  }

  public final int getInt() {
    if (this.step != 0) {
      return 6 + this.depth;
    } else {
      int total = 8;
      if (this.byteVector.index > 0) {
        if (this.byteVector.index > 65535) {
          throw new MethodTooLargeException(
              this.symbol.getString(), this.string, this.string2, this.byteVector.index);
        }

        this.symbol.getInt("Code");
        total = 8 + 16 + this.byteVector.index + ExceptionHandler.findInt(this.exceptionHandler);
        if (this.byteVector5 != null) {
          int intValue = this.symbol.getIndex() >= 50 ? 1 : 0;
          this.symbol.getInt(intValue != 0 ? "StackMapTable" : "StackMap");
          total += 8 + this.byteVector5.index;
        }

        if (this.byteVector2 != null) {
          this.symbol.getInt("LineNumberTable");
          total += 8 + this.byteVector2.index;
        }

        if (this.byteVector3 != null) {
          this.symbol.getInt("LocalVariableTable");
          total += 8 + this.byteVector3.index;
        }

        if (this.byteVector4 != null) {
          this.symbol.getInt("LocalVariableTypeTable");
          total += 8 + this.byteVector4.index;
        }

        if (this.annotationWriter != null) {
          total += this.annotationWriter.getInt("RuntimeVisibleTypeAnnotations");
        }

        if (this.annotationWriter2 != null) {
          total += this.annotationWriter2.getInt("RuntimeInvisibleTypeAnnotations");
        }
      }

      if (this.height > 0) {
        this.symbol.getInt("Exceptions");
        total += 8 + 2 * this.height;
      }

      total =
          total
              + Attribute.createInt(this.symbol, this.count, this.x)
              + AnnotationWriter.createInt(
                  this.annotationWriter3,
                  this.annotationWriter4,
                  this.annotationWriter5,
                  this.annotationWriter6);
      if (this.annotationWriters != null) {
        total +=
            AnnotationWriter.createInt(
                "RuntimeVisibleParameterAnnotations",
                this.annotationWriters,
                this.y == 0 ? this.annotationWriters.length : this.y);
      }

      if (this.annotationWriters2 != null) {
        total +=
            AnnotationWriter.createInt(
                "RuntimeInvisibleParameterAnnotations",
                this.annotationWriters2,
                this.z == 0 ? this.annotationWriters2.length : this.z);
      }

      if (this.byteVector6 != null) {
        this.symbol.getInt(Constants.getString6());
        total += 6 + this.byteVector6.index;
      }

      if (this.byteVector7 != null) {
        this.symbol.getInt(Constants.getString4());
        total += 7 + this.byteVector7.index;
      }

      if (this.attribute2 != null) {
        total += this.attribute2.getInt(this.symbol);
      }

      return total;
    }
  }

  public final void setByteVector(ByteVector byteVector8) {
    int total;
    int total2 = (total = this.symbol.getIndex() < 49 ? 1 : 0) != 0 ? 4096 : 0;
    byteVector8.withInt(this.count & ~total2).withInt(this.size).withInt(this.length);
    if (this.step != 0) {
      byteVector8.append(this.symbol.getClassReader().bytes2, this.step, this.depth);
    } else {
      total2 = 0;
      if (this.byteVector.index > 0) {
        total2 = 1;
      }

      if (this.height > 0) {
        total2++;
      }

      if ((this.count & 4096) != 0 && total != 0) {
        total2++;
      }

      if (this.x != 0) {
        total2++;
      }

      if ((this.count & 131072) != 0) {
        total2++;
      }

      if (this.annotationWriter3 != null) {
        total2++;
      }

      if (this.annotationWriter4 != null) {
        total2++;
      }

      if (this.annotationWriters != null) {
        total2++;
      }

      if (this.annotationWriters2 != null) {
        total2++;
      }

      if (this.annotationWriter5 != null) {
        total2++;
      }

      if (this.annotationWriter6 != null) {
        total2++;
      }

      if (this.byteVector6 != null) {
        total2++;
      }

      if (this.byteVector7 != null) {
        total2++;
      }

      if (this.attribute2 != null) {
        total2 += this.attribute2.getInt();
      }

      byteVector8.withInt(total2);
      if (this.byteVector.index > 0) {
        total = 10 + this.byteVector.index + ExceptionHandler.findInt(this.exceptionHandler);
        total2 = 0;
        if (this.byteVector5 != null) {
          total += 8 + this.byteVector5.index;
          total2 = 1;
        }

        if (this.byteVector2 != null) {
          total += 8 + this.byteVector2.index;
          total2++;
        }

        if (this.byteVector3 != null) {
          total += 8 + this.byteVector3.index;
          total2++;
        }

        if (this.byteVector4 != null) {
          total += 8 + this.byteVector4.index;
          total2++;
        }

        if (this.annotationWriter != null) {
          total += this.annotationWriter.getInt("RuntimeVisibleTypeAnnotations");
          total2++;
        }

        if (this.annotationWriter2 != null) {
          total += this.annotationWriter2.getInt("RuntimeInvisibleTypeAnnotations");
          total2++;
        }

        byteVector8
            .withInt(this.symbol.getInt("Code"))
            .appendInt2(total)
            .withInt(this.capacity)
            .withInt(this.offset)
            .appendInt2(this.byteVector.index)
            .append(this.byteVector.bytes, 0, this.byteVector.index);
        ByteVector byteVector9 = byteVector8;
        ExceptionHandler exceptionHandler3 = this.exceptionHandler;
        byteVector8.withInt(ExceptionHandler.getInt(exceptionHandler3));

        while (exceptionHandler3 != null) {
          byteVector9
              .withInt(exceptionHandler3.label.index)
              .withInt(exceptionHandler3.label2.index)
              .withInt(exceptionHandler3.label3.index)
              .withInt(exceptionHandler3.index);
          exceptionHandler3 = exceptionHandler3.exceptionHandler;
        }

        byteVector8.withInt(total2);
        if (this.byteVector5 != null) {
          int intValue = this.symbol.getIndex() >= 50 ? 1 : 0;
          byteVector8
              .withInt(this.symbol.getInt(intValue != 0 ? "StackMapTable" : "StackMap"))
              .appendInt2(2 + this.byteVector5.index)
              .withInt(this.width)
              .append(this.byteVector5.bytes, 0, this.byteVector5.index);
        }

        if (this.byteVector2 != null) {
          byteVector8
              .withInt(this.symbol.getInt("LineNumberTable"))
              .appendInt2(2 + this.byteVector2.index)
              .withInt(this.delay)
              .append(this.byteVector2.bytes, 0, this.byteVector2.index);
        }

        if (this.byteVector3 != null) {
          byteVector8
              .withInt(this.symbol.getInt("LocalVariableTable"))
              .appendInt2(2 + this.byteVector3.index)
              .withInt(this.ticks)
              .append(this.byteVector3.bytes, 0, this.byteVector3.index);
        }

        if (this.byteVector4 != null) {
          byteVector8
              .withInt(this.symbol.getInt("LocalVariableTypeTable"))
              .appendInt2(2 + this.byteVector4.index)
              .withInt(this.color)
              .append(this.byteVector4.bytes, 0, this.byteVector4.index);
        }

        if (this.annotationWriter != null) {
          this.annotationWriter.applyInt(
              this.symbol.getInt("RuntimeVisibleTypeAnnotations"), byteVector8);
        }

        if (this.annotationWriter2 != null) {
          this.annotationWriter2.applyInt(
              this.symbol.getInt("RuntimeInvisibleTypeAnnotations"), byteVector8);
        }
      }

      if (this.height > 0) {
        byteVector8
            .withInt(this.symbol.getInt("Exceptions"))
            .appendInt2(2 + 2 * this.height)
            .withInt(this.height);

        for (int intValue2 : this.ints) {
          byteVector8.withInt(intValue2);
        }
      }

      Attribute.applySymbol(this.symbol, this.count, this.x, byteVector8);
      AnnotationWriter.applySymbol(
          this.symbol,
          this.annotationWriter3,
          this.annotationWriter4,
          this.annotationWriter5,
          this.annotationWriter6,
          byteVector8);
      if (this.annotationWriters != null) {
        AnnotationWriter.applyInt(
            this.symbol.getInt("RuntimeVisibleParameterAnnotations"),
            this.annotationWriters,
            this.y == 0 ? this.annotationWriters.length : this.y,
            byteVector8);
      }

      if (this.annotationWriters2 != null) {
        AnnotationWriter.applyInt(
            this.symbol.getInt("RuntimeInvisibleParameterAnnotations"),
            this.annotationWriters2,
            this.z == 0 ? this.annotationWriters2.length : this.z,
            byteVector8);
      }

      if (this.byteVector6 != null) {
        byteVector8
            .withInt(this.symbol.getInt(Constants.getString6()))
            .appendInt2(this.byteVector6.index)
            .append(this.byteVector6.bytes, 0, this.byteVector6.index);
      }

      if (this.byteVector7 != null) {
        byteVector8
            .withInt(this.symbol.getInt(Constants.getString4()))
            .appendInt2(1 + this.byteVector7.index)
            .appendInt(this.keyCode)
            .append(this.byteVector7.bytes, 0, this.byteVector7.index);
      }

      if (this.attribute2 != null) {
        this.attribute2.applySymbol(this.symbol, byteVector8);
      }
    }
  }

  public final void setAttributeSet(AttributeSet attributeSet) {
    attributeSet.setAttribute(this.attribute2);
    attributeSet.setAttribute(this.attribute);
  }
}
