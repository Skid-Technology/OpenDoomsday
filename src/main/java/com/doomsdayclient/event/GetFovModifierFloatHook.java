package com.doomsdayclient.event;

import com.doomsdayclient.bridge.EventMarker;
import java.util.function.Function;

public class GetFovModifierFloatHook implements Function {
  public static GetFovModifierFloatHook getFovModifierFloatHook = new GetFovModifierFloatHook();
  public Float floatRef;

  public static float computeFloat(float floatValue, EventMarker eventMarker, boolean flag) {
    return getFovModifierFloatHook.createFloat(floatValue, eventMarker, flag);
  }

  public float createFloat(float floatValue, EventMarker eventMarker, boolean flag) {
    return floatValue;
  }

  @Override
  public Object apply(Object arguments) {
    Object[] arguments2;
    Float floatValue = (Float) (arguments2 = (Object[]) arguments)[0];
    boolean enabled = (Boolean) arguments2[1];
    float floatRef2;
    if ((floatRef2 = this.createFloat(floatValue, null, enabled)) == floatValue) {
      return floatValue;
    } else {
      if (this.floatRef == null || floatRef2 != this.floatRef) {
        this.floatRef = floatRef2;
      }

      return this.floatRef;
    }
  }
}
