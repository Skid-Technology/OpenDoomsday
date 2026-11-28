package com.doomsdayclient.mc.input;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.MemberDescriptorPair;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.HashMap;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSdA;
import net.minecraft.obf.MC_CLASSpD;

public class KeyBindingQuery1_13 extends KeyBindingQuery {
  public HashMap hashMap = new HashMap();

  @Override
  public boolean isActive() {
    try {
      MC_CLASSaA currentScreen;
      if ((currentScreen = MC_CLASSAA.MC_METHODAA().MC_FIELDRA) instanceof MC_CLASSdA) {
        return true;
      }

      MemberAccessorBase[] objectArray;
      if ((objectArray = (MemberAccessorBase[]) this.hashMap.get(currentScreen.getClass()))
          == null) {
        FastArrayList fastArrayList = new FastArrayList();
        this.applyClassRef(currentScreen.getClass(), fastArrayList);
        this.applyClassRef(currentScreen.getClass().getSuperclass(), fastArrayList);
        objectArray =
            (MemberAccessorBase[])
                fastArrayList.getObjectArray(new MemberAccessorBase[fastArrayList.getIndex()]);
        this.hashMap.put(currentScreen.getClass(), objectArray);
      }

      for (int objectIndex = 0; objectIndex < objectArray.length; objectIndex++) {
        MC_CLASSpD guiTextField;
        if ((guiTextField = (MC_CLASSpD) objectArray[objectIndex].readObject(currentScreen)) != null
            && guiTextField.MC_METHODqH()) {
          return true;
        }
      }
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
    }

    return false;
  }

  private void applyClassRef(Class type, FastArrayList fastArrayList) {
    MemberDescriptorPair[] memberDescriptorPaArray;
    if ((memberDescriptorPaArray = Reflector.constructorInvoker.getMemberDescriptorPaArray(type))
        != null) {
      for (int memberDescriptorPaIndex = 0;
          memberDescriptorPaIndex < memberDescriptorPaArray.length;
          memberDescriptorPaIndex++) {
        if (memberDescriptorPaArray[memberDescriptorPaIndex].protectedString2.getChar(0) == 'L') {
          String text =
              memberDescriptorPaArray[memberDescriptorPaIndex]
                  .protectedString2
                  .append(
                      1,
                      memberDescriptorPaArray[memberDescriptorPaIndex].protectedString2.getInt()
                          - 1)
                  .append('/', '.')
                  .readString();

          try {
            Class type2 = this.getClass().getClassLoader().loadClass(text);
            if (MC_CLASSpD.class.isAssignableFrom(type2)) {
              fastArrayList.matchesObject(
                  Reflector.getJvmMemberAccessor(memberDescriptorPaArray[memberDescriptorPaIndex]));
            }
          } catch (Throwable exception) {
            ClientLog.applyThrowable(exception);
          }
        }
      }
    }
  }
}
