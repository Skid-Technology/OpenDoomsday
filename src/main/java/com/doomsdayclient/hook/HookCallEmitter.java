package com.doomsdayclient.hook;

import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.bridge.EventMarker;
import com.doomsdayclient.reflect.MemberDescriptorPair;
import com.doomsdayclient.reflect.ReflectionBinding;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.IdentifierParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class HookCallEmitter {
  public volatile boolean enabled;
  public final ProtectedString protectedString;
  public final String string;
  public final String string2;
  public final String string3;
  private String string4;
  private String string5;
  private String string6;
  public Class classRef;
  public final MinecraftVersion minecraftVersion;
  public final MinecraftVersion minecraftVersion2;
  public final boolean active;
  public String string7;
  public int index;
  public int count;
  public int size;

  public HookCallEmitter(
      Class classRef2,
      ProtectedString protectedString2,
      MinecraftVersion minecraftVersion3,
      MinecraftVersion minecraftVersion22) {
    this.string = Reflector.constructorInvoker.findString(classRef2);
    this.minecraftVersion = minecraftVersion3;
    this.minecraftVersion2 = minecraftVersion22;
    ReflectionBinding[] reflectionBindingArray =
        Reflector.constructorInvoker.getReflectionBindingArray(classRef2);
    ReflectionBinding reflectionBinding = null;
    ReflectionBinding reflectionBinding2 = null;

    for (int reflectionBindingIndex = 0;
        reflectionBindingIndex < reflectionBindingArray.length;
        reflectionBindingIndex++) {
      if (reflectionBindingArray[reflectionBindingIndex].enabled) {
        if (reflectionBindingArray[reflectionBindingIndex].protectedString.getChar(0) != '<') {
          reflectionBinding = reflectionBindingArray[reflectionBindingIndex];
        }
      } else if (reflectionBindingArray[reflectionBindingIndex].protectedString
              .matchesProtectedCharSeque(StringTable.STR_APPLY)
          || reflectionBindingArray[reflectionBindingIndex].protectedString
              .matchesProtectedCharSeque(StringTable.STR_ACCEPT)
          || reflectionBindingArray[reflectionBindingIndex].protectedString
              .matchesProtectedCharSeque(StringTable.STR_RUN)
          || reflectionBindingArray[reflectionBindingIndex].protectedString
              .matchesProtectedCharSeque(StringTable.STR_TEST)) {
        reflectionBinding2 = reflectionBindingArray[reflectionBindingIndex];
      }
    }

    if (reflectionBinding == null) {
      throw new NullPointerException();
    } else {
      this.protectedString = protectedString2;
      this.string2 = reflectionBinding.protectedString.readString();
      this.string3 = reflectionBinding.protectedString2.readString();
      if (reflectionBinding2 != null) {
        this.string4 = reflectionBinding2.protectedString.readString().intern();
        this.string5 = reflectionBinding2.protectedString2.readString().intern();
      } else {
        this.string4 = null;
        this.string5 = null;
      }

      MemberDescriptorPair[] memberDescriptorPaArray =
          Reflector.constructorInvoker.getMemberDescriptorPaArray(classRef2);
      String string62 = null;

      for (int memberDescriptorPaIndex = 0;
          memberDescriptorPaIndex < memberDescriptorPaArray.length;
          memberDescriptorPaIndex++) {
        if (memberDescriptorPaArray[memberDescriptorPaIndex].enabled) {
          string62 = memberDescriptorPaArray[memberDescriptorPaIndex].protectedString.readString();
          break;
        }
      }

      this.string6 = string62;
      ProtectedStringBuilder builder;
      (builder = new ProtectedStringBuilder()).appendChar('(');
      builder.appendChar('L');
      Class<EventMarker> classValue = EventMarker.class;
      builder.appendString(Reflector.constructorInvoker.findString(classValue));
      builder.appendChar(';');
      if (IdentifierParser.matchesString(this.string3, builder)) {
        this.active = true;
      } else {
        this.active = false;
      }

      this.classRef = classRef2;
    }
  }

  public final void update() {
    this.enabled = true;
  }

  public final boolean isActive() {
    return (this.count != 0);
  }
}
