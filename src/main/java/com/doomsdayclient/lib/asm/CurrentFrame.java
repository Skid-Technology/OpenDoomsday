package com.doomsdayclient.lib.asm;

public final class CurrentFrame extends Frame {
  public CurrentFrame(Label label2) {
    super(label2);
  }

  @Override
  public final void applyInt(
      int intValue, int intValue2, SignatureVisitor signatureVisitor, Symbol symbol) {
    super.applyInt(intValue, intValue2, signatureVisitor, symbol);
    Frame frame = new Frame(null);
    this.matchesSymbol(symbol, frame, 0);
    this.setFrame(frame);
  }
}
