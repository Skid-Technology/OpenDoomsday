package com.doomsdayclient.setting;

import com.doomsdayclient.setting.visitor.NumberSettingVisitor;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;

public abstract class NumberSetting extends Setting {
  public boolean active;
  public final FastArrayList fastArrayList2 = new FastArrayList(2);
  public ProtectedString protectedString4 = StringTable.STR_OFF3;

  public NumberSetting(ProtectedString text) {
    super(text);
  }

  public abstract double getDouble();

  public abstract double readDouble();

  public abstract double buildDouble();

  public abstract void applyDouble(double doubleValue, NumberSettingVisitor numberSettingVisitor);

  public abstract boolean isActive();

  public static double createDouble(double doubleValue, int intValue) {
    if (intValue <= 0) {
      return doubleValue;
    } else {
      int count = intValue - 1;
      byte byteValue = 10;

      for (int index = 0; index < count; index++) {
        byteValue *= 10;
      }

      return (double) MathHelper.getLong(doubleValue * byteValue) / byteValue;
    }
  }
}
