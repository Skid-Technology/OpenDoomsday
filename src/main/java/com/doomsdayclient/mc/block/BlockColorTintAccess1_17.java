package com.doomsdayclient.mc.block;

import net.minecraft.obf.MC_CLASSaH;

public class BlockColorTintAccess1_17 extends BlockColorTintAccess {
  @Override
  public int getInt(Object event) {
    if ((event = ((MC_CLASSaH) event).MC_METHODdO()) == MC_CLASSaH.MC_FIELDwG) {
      return 0;
    } else if (event == MC_CLASSaH.MC_FIELDxG) {
      return 1;
    } else if (event == MC_CLASSaH.MC_FIELDyG) {
      return 2;
    } else if (event == MC_CLASSaH.MC_FIELDzG) {
      return 3;
    } else if (event == MC_CLASSaH.MC_FIELD1G) {
      return 4;
    } else if (event == MC_CLASSaH.MC_FIELD2G) {
      return 5;
    } else if (event == MC_CLASSaH.MC_FIELD3G) {
      return 6;
    } else if (event == MC_CLASSaH.MC_FIELD4G) {
      return 7;
    } else if (event == MC_CLASSaH.MC_FIELD5G) {
      return 8;
    } else if (event == MC_CLASSaH.MC_FIELD6G) {
      return 9;
    } else if (event == MC_CLASSaH.MC_FIELD7G) {
      return 10;
    } else {
      return event == MC_CLASSaH.MC_FIELD8G ? 11 : -1;
    }
  }
}
