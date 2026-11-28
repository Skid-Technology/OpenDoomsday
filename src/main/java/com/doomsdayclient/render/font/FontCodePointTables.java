package com.doomsdayclient.render.font;

public final class FontCodePointTables {
  public static final FontCodePointTables FONT_CODE_POINT_TABLES = new FontCodePointTables(1, true);
  public static final FontCodePointTables FONT_CODE_POINT_TABLES2 =
      new FontCodePointTables(1, false);
  public static final FontCodePointTables FONT_CODE_POINT_TABLES3 =
      new FontCodePointTables(2, true);
  public static final FontCodePointTables FONT_CODE_POINT_TABLES4 =
      new FontCodePointTables(3, false);
  public static final FontCodePointTables FONT_CODE_POINT_TABLES5 =
      new FontCodePointTables(4, true);
  public static final FontCodePointTables FONT_CODE_POINT_TABLES6 =
      new FontCodePointTables(4, true);
  public static final FontCodePointTables FONT_CODE_POINT_TABLES7 =
      new FontCodePointTables(4, true);
  private int index;
  private boolean enabled;

  private FontCodePointTables(int index2, boolean enabled2) {
    this.index = index2;
    this.enabled = enabled2;
  }
}
