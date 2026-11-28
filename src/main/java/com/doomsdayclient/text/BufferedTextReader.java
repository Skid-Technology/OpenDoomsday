package com.doomsdayclient.text;

import com.doomsdayclient.util.io.UtfReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

public final class BufferedTextReader extends Reader {
  private UtfReader utfReader;
  private char[] chars;
  private int index;
  private int count;
  private int size = -1;
  private int length = 0;
  private boolean enabled = false;
  private boolean active = false;
  private static int capacity = 8192;
  private static int offset = 80;

  private BufferedTextReader(UtfReader utfReader2, int length2) {
    super(utfReader2);
    if (length2 <= 0) {
      throw new IllegalArgumentException("Buffer size <= 0");
    } else {
      this.utfReader = utfReader2;
      this.chars = new char[length2];
      this.count = this.index = 0;
    }
  }

  public BufferedTextReader(InputStream input) {
    this(new UtfReader(input), capacity);
  }

  private void execute() throws IOException {
    if (this.utfReader == null) {
      throw new IOException("Stream closed");
    }
  }

  private void update() throws IOException {
    int count2;
    if (this.size < 0) {
      count2 = 0;
    } else {
      int index2;
      if ((index2 = this.count - this.size) >= this.length) {
        this.size = -2;
        this.length = 0;
        count2 = 0;
      } else {
        if (this.length <= this.chars.length) {
          System.arraycopy(this.chars, this.size, this.chars, 0, index2);
          this.size = 0;
          count2 = index2;
        } else {
          char[] chars2 = new char[this.length];
          System.arraycopy(this.chars, this.size, chars2, 0, index2);

          for (int charIndex = 0; charIndex < this.chars.length; charIndex++) {
            this.chars[charIndex] = 0;
          }

          this.chars = chars2;
          this.size = 0;
          count2 = index2;
        }

        this.count = this.index = index2;
      }
    }

    int intValue;
    while ((intValue = this.utfReader.read(this.chars, count2, this.chars.length - count2)) == 0) {}

    if (intValue > 0) {
      this.index = count2 + intValue;
      this.count = count2;
    }
  }

  @Override
  public final int read() throws IOException {
    synchronized (this.lock) {
      this.execute();

      while (true) {
        if (this.count >= this.index) {
          this.update();
          if (this.count >= this.index) {
            return -1;
          }
        }

        if (!this.enabled) {
          break;
        }

        this.enabled = false;
        if (this.chars[this.count] != '\n') {
          break;
        }

        this.count++;
      }

      return this.chars[this.count++];
    }
  }

  private int createInt(char[] characters, int intValue, int charIndex) throws IOException {
    if (this.count >= this.index) {
      if (charIndex >= this.chars.length && this.size < 0 && !this.enabled) {
        return this.utfReader.read(characters, intValue, charIndex);
      }

      this.update();
    }

    if (this.count >= this.index) {
      return -1;
    } else {
      if (this.enabled) {
        this.enabled = false;
        if (this.chars[this.count] == '\n') {
          this.count++;
          if (this.count >= this.index) {
            this.update();
          }

          if (this.count >= this.index) {
            return -1;
          }
        }
      }

      charIndex = Math.min(charIndex, this.index - this.count);
      System.arraycopy(this.chars, this.count, characters, intValue, charIndex);
      this.count += charIndex;
      return charIndex;
    }
  }

  @Override
  public final int read(char[] characters, int characterIndex, int intValue) throws IOException {
    synchronized (this.lock) {
      this.execute();
      if (characterIndex < 0
          || characterIndex > characters.length
          || intValue < 0
          || characterIndex + intValue > characters.length
          || characterIndex + intValue < 0) {
        throw new IndexOutOfBoundsException();
      } else if (intValue == 0) {
        return 0;
      } else {
        int total;
        if ((total = this.createInt(characters, characterIndex, intValue)) <= 0) {
          return total;
        } else {
          int intValue2;
          while (total < intValue
              && this.utfReader.ready()
              && (intValue2 = this.createInt(characters, characterIndex + total, intValue - total))
                  > 0) {
            total += intValue2;
          }

          return total;
        }
      }
    }
  }

  private ProtectedString getProtectedString() throws IOException {
    ProtectedStringBuilder builder = null;
    synchronized (this.lock) {
      this.execute();
      int intValue = !this.enabled ? 0 : 1;

      while (true) {
        if (this.count >= this.index) {
          this.update();
        }

        if (this.count >= this.index) {
          if (builder != null && builder.getInt() > 0) {
            return builder.getProtectedString();
          }

          return null;
        }

        byte byteValue = 0;
        char character = 0;
        if (intValue != 0 && this.chars[this.count] == '\n') {
          this.count++;
        }

        this.enabled = false;
        intValue = 0;
        int count2 = this.count;

        while (count2 < this.index) {
          if ((character = this.chars[count2]) != '\n' && character != '\r') {
            count2++;
            continue;
          }

          byteValue = 1;
          break;
        }
        int count3 = this.count;
        this.count = count2;
        if (byteValue != 0) {
          ProtectedString text;
          if (builder == null) {
            text = new ProtectedString(this.chars, count3, count2 - count3);
          } else {
            builder.append(this.chars, count3, count2 - count3);
            text = builder.getProtectedString();
          }

          this.count++;
          if (character == '\r') {
            this.enabled = true;
          }

          return text;
        }

        if (builder == null) {
          builder = new ProtectedStringBuilder(offset);
        }

        builder.append(this.chars, count3, count2 - count3);
      }
    }
  }

  public final ProtectedString readProtectedString() throws IOException {
    return this.getProtectedString();
  }

  @Override
  public final long skip(long longValue) throws IOException {
    if (longValue < 0L) {
      throw new IllegalArgumentException("skip value is negative");
    } else {
      synchronized (this.lock) {
        this.execute();

        long longValue2;
        for (longValue2 = longValue; longValue2 > 0L; this.count = this.index) {
          if (this.count >= this.index) {
            this.update();
          }

          if (this.count >= this.index) {
            break;
          }

          if (this.enabled) {
            this.enabled = false;
            if (this.chars[this.count] == '\n') {
              this.count++;
            }
          }

          long difference = this.index - this.count;
          if (longValue2 <= difference) {
            this.count = (int) (this.count + longValue2);
            longValue2 = 0L;
            break;
          }

          longValue2 -= difference;
        }

        return longValue - longValue2;
      }
    }
  }

  @Override
  public final boolean ready() throws IOException {
    synchronized (this.lock) {
      this.execute();
      if (this.enabled) {
        if (this.count >= this.index && this.utfReader.ready()) {
          this.update();
        }

        if (this.count < this.index) {
          if (this.chars[this.count] == '\n') {
            this.count++;
          }

          this.enabled = false;
        }
      }

      return !(this.count >= this.index && !this.utfReader.ready());
    }
  }

  @Override
  public final boolean markSupported() {
    return true;
  }

  @Override
  public final void mark(int length2) throws IOException {
    if (length2 < 0) {
      throw new IllegalArgumentException("Read-ahead limit < 0");
    } else {
      synchronized (this.lock) {
        this.execute();
        this.length = length2;
        this.size = this.count;
        this.active = this.enabled;
      }
    }
  }

  @Override
  public final void reset() throws IOException {
    synchronized (this.lock) {
      this.execute();
      if (this.size < 0) {
        throw new IOException(this.size == -2 ? "Mark invalid" : "Stream not marked");
      } else {
        this.count = this.size;
        this.enabled = this.active;
      }
    }
  }

  @Override
  public final void close() throws IOException {
    synchronized (this.lock) {
      if (this.chars != null) {
        for (int charIndex = 0; charIndex < this.chars.length; charIndex++) {
          this.chars[charIndex] = 0;
        }
      }

      if (this.utfReader != null) {
        try {
          this.utfReader.close();
        } finally {
          this.utfReader = null;
          this.chars = null;
        }
      }
    }
  }
}
