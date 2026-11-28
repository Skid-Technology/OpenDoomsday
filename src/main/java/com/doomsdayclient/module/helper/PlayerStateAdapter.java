package com.doomsdayclient.module.helper;

import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.MethodInvoker;

public class PlayerStateAdapter extends ModuleSessionAdapter {
  public MemberAccessorBase memberAccessorBase;
  public MemberAccessorBase memberAccessorBase2;
  public MethodInvoker methodInvoker;

  public PlayerStateAdapter(ModuleManager moduleManager2) {
    super(moduleManager2);
  }
}
