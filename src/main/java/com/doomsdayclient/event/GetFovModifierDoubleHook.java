package com.doomsdayclient.event;

import com.doomsdayclient.bridge.EventMarker;
import java.util.function.Function;

public class GetFovModifierDoubleHook implements Function {
  public static GetFovModifierDoubleHook getFovModifierDoubleHook = new GetFovModifierDoubleHook();
  public Double doubleRef;

  public static double computeDouble(double doubleValue, EventMarker eventMarker, boolean flag) {
    return getFovModifierDoubleHook.createDouble(doubleValue, eventMarker, flag);
  }

  public double createDouble(double doubleValue, EventMarker eventMarker, boolean flag) {
    return doubleValue;
  }

  @Override
  public Object apply(Object arguments) {
    Object[] arguments2;
    Double doubleValue = (Double) (arguments2 = (Object[]) arguments)[0];
    Boolean flag = (Boolean) arguments2[1];
    double doubleRef2;
    if ((doubleRef2 = this.createDouble(doubleValue, null, flag)) == doubleValue) {
      return doubleValue;
    } else {
      if (this.doubleRef == null || doubleRef2 != this.doubleRef) {
        this.doubleRef = doubleRef2;
      }

      return this.doubleRef;
    }
  }
}
