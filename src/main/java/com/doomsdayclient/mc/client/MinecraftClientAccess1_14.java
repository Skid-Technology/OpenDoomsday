package com.doomsdayclient.mc.client;

import com.doomsdayclient.ClientState;
import com.doomsdayclient.mapping.MappedField;
import com.doomsdayclient.mapping.MappedMethod;
import com.doomsdayclient.platform.probe.StringCharProbe;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.MemberDescriptorPair;
import com.doomsdayclient.reflect.MethodInvoker;
import com.doomsdayclient.reflect.ReflectionBinding;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import net.minecraft.obf.MC_CLASSAA;

public class MinecraftClientAccess1_14 extends MinecraftClientAccess {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public boolean enabled;
  public boolean active;
  public MemberAccessorBase memberAccessorBase;
  public MethodInvoker methodInvoker;

  @Override
  public Object readObject() {
    return this.mcAA.MC_FIELDFA;
  }

  @Override
  public Object getMcAA() {
    return this.mcAA;
  }

  @Override
  public Object getObject() {
    this.update();
    return this.memberAccessorBase != null && this.methodInvoker != null
        ? this.methodInvoker.getObject(this.mcAA)
        : null;
  }

  @Override
  public ProtectedString getProtectedString() {
    this.update();
    if (this.memberAccessorBase != null && this.methodInvoker != null) {
      Object stringCharProbe = this.methodInvoker.getObject(this.mcAA);
      if ((stringCharProbe = this.memberAccessorBase.readObject(stringCharProbe)) == null) {
        return null;
      } else {
        stringCharProbe = new StringCharProbe(stringCharProbe);
        return new ProtectedString((StringCharProbe) stringCharProbe);
      }
    } else {
      return null;
    }
  }

  @Override
  public void setProtectedCharSeque(ProtectedCharSequence protectedCharSeque) {
    this.update();
    if (this.memberAccessorBase != null && this.methodInvoker != null) {
      Object value = this.methodInvoker.getObject(this.mcAA);
      this.memberAccessorBase.writeObject(value, protectedCharSeque.readString());
    }
  }

  private void update() {
    if (this.methodInvoker == null && !this.active) {
      try {
        MappedMethod mappedMethod116;
        if ((mappedMethod116 =
                    super.moduleManager2.doomsDay.bootstrapContext.buildMethodMappings_1_1()
                        .mappedMethod116)
                .methodMappingResolver
            != null) {
          ReflectionBinding reflectionBinding;
          if ((reflectionBinding =
                  Reflector.createReflectionBinding(
                      Reflector.createObject(
                          new ProtectedString(mappedMethod116.mappedClass2.string),
                          ClientState.clientState.classLoader),
                      new ProtectedString(mappedMethod116.methodMappingResolver.string),
                      new ProtectedString(mappedMethod116.methodMappingResolver.string2)))
              != null) {
            this.methodInvoker = Reflector.getJvmMethodInvoker(reflectionBinding);
          } else {
            this.active = true;
          }
        }
      } catch (Throwable exception) {
        this.active = true;
      }
    }

    if (this.memberAccessorBase == null && !this.enabled) {
      try {
        MappedField mappedField97 =
            super.moduleManager2.doomsDay.bootstrapContext.getFieldMappings_1_16().mappedField97;
        MemberDescriptorPair memberDescriptorPa;
        if ((memberDescriptorPa =
                Reflector.createMemberDescriptorPa(
                    Reflector.createObject(
                        new ProtectedString(mappedField97.mappedClass2.string),
                        ClientState.clientState.classLoader),
                    mappedField97.fieldMappingResolver.string))
            != null) {
          this.memberAccessorBase = Reflector.getJvmMemberAccessor(memberDescriptorPa);
          return;
        }

        this.enabled = true;
        return;
      } catch (Throwable exception2) {
        this.enabled = true;
      }
    }
  }
}
