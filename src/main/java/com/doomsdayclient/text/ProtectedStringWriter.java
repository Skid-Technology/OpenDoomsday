package com.doomsdayclient.text;

import com.doomsdayclient.exception.ClientRuntimeException;

public final class ProtectedStringWriter {
  private ProtectedAppendable protectedAppendable = new ProtectedAppendable();
  private ProtectedString protectedString;
  private int index;
  private int count = 0;
  private int size = 0;

  public ProtectedStringWriter(ProtectedString protectedString2) {
    this.protectedString = protectedString2;
    this.index = protectedString2.getInt();
  }

  private void execute() {
    if (this.protectedString == null) {
      ProtectedStringBuilder builder;
      (builder = new ProtectedStringBuilder()).appendChar('S');
      builder.appendChar('t');
      builder.appendChar('r');
      builder.appendChar('e');
      builder.appendChar('a');
      builder.appendChar('m');
      builder.appendChar(' ');
      builder.appendChar('c');
      builder.appendChar('l');
      builder.appendChar('o');
      builder.appendChar('s');
      builder.appendChar('e');
      builder.appendChar('d');
      throw new ClientRuntimeException(builder);
    }
  }

  public final int getInt() {
    synchronized (this.protectedAppendable) {
      this.execute();
      return this.count >= this.index ? -1 : this.protectedString.getChar(this.count++);
    }
  }

  public final int createInt(char[] characters, int characterIndex, int count2) {
    synchronized (this.protectedAppendable) {
      this.execute();
      if (characterIndex < 0
          || characterIndex > characters.length
          || count2 < 0
          || characterIndex + count2 > characters.length
          || characterIndex + count2 < 0) {
        throw new IndexOutOfBoundsException();
      } else if (count2 == 0) {
        return 0;
      } else if (this.count >= this.index) {
        return -1;
      } else {
        count2 = Math.min(this.index - this.count, count2);

        for (int index2 = 0; index2 < count2; index2++) {
          characters[characterIndex + index2] = this.protectedString.getChar(this.count + index2);
        }

        this.count += count2;
        return count2;
      }
    }
  }
}
