package com.doomsdayclient.mc.input;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mc.physics.Vec3dAccess;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.MemberDescriptorPair;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.util.collections.FastArrayList;
import java.util.HashMap;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSXB;
import net.minecraft.obf.MC_CLASScA;
import net.minecraft.obf.MC_CLASScE;

public class KeyBindingQuery1_17 extends KeyBindingQuery {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public HashMap hashMap = new HashMap();

  @Override
  public boolean isActive() {
    try {
      MC_CLASScA screen;
      if ((screen = (MC_CLASScA) Vec3dAccess.getObject9()) instanceof MC_CLASScE) {
        return true;
      }

      MemberAccessorBase[] objectArray;
      if ((objectArray = (MemberAccessorBase[]) this.hashMap.get(screen.getClass())) == null) {
        FastArrayList fastArrayList = new FastArrayList();
        this.applyClassRef(screen.getClass(), fastArrayList);
        this.applyClassRef(screen.getClass().getSuperclass(), fastArrayList);
        objectArray =
            (MemberAccessorBase[])
                fastArrayList.getObjectArray(new MemberAccessorBase[fastArrayList.getIndex()]);
        this.hashMap.put(screen.getClass(), objectArray);
      }

      for (int objectIndex = 0; objectIndex < objectArray.length; objectIndex++) {
        MC_CLASSXB editBox;
        if ((editBox = (MC_CLASSXB) objectArray[objectIndex].readObject(screen)) != null
            && editBox.MC_METHOD4A()) {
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
            if (MC_CLASSXB.class.isAssignableFrom(type2)) {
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
