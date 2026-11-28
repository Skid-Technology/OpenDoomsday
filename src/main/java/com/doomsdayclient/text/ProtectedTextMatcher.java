package com.doomsdayclient.text;

public final class ProtectedTextMatcher implements CharSequence {
  private final ProtectedCharSequence protectedCharSequence;

  public ProtectedTextMatcher(ProtectedCharSequence protectedCharSequence2) {
    this.protectedCharSequence = protectedCharSequence2;
  }

  @Override
  public final int length() {
    return this.protectedCharSequence.getInt();
  }

  @Override
  public final char charAt(int index) {
    return this.protectedCharSequence.getChar(index);
  }

  @Override
  public final CharSequence subSequence(int startIndex, int endIndex) {
    return startIndex == 0 && endIndex == this.length()
        ? this
        : new ProtectedTextMatcher(
            this.protectedCharSequence.createProtectedCharSeque(startIndex, endIndex));
  }

  @Override
  public final String toString() {
    return this.protectedCharSequence.readString();
  }

  @Override
  public final int hashCode() {
    return 31 + (this.protectedCharSequence == null ? 0 : this.protectedCharSequence.hashCode());
  }

  @Override
  public final boolean equals(Object object) {
    if (this == object) {
      return true;
    }
    if (!(object instanceof ProtectedTextMatcher other)) {
      return false;
    }
    return java.util.Objects.equals(this.protectedCharSequence, other.protectedCharSequence);
  }
}
