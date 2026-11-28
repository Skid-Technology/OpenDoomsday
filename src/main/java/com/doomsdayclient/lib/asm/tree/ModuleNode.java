package com.doomsdayclient.lib.asm.tree;

import com.doomsdayclient.exception.ClientIllegalStateException;
import com.doomsdayclient.lib.asm.ModuleVisitor;
import java.util.ArrayList;
import java.util.List;

public class ModuleNode extends ModuleVisitor {
  public String string;
  public int index;
  public String string2;
  public String string3;
  public List list;
  public List list2;
  public List list3;
  public List list4;
  public List list5;
  public List list6;

  public ModuleNode(String string4, int index2, String string22) {
    super((byte) 0);
    if (this.getClass() != ModuleNode.class) {
      throw new ClientIllegalStateException();
    } else {
      this.string = string4;
      this.index = index2;
      this.string2 = string22;
    }
  }

  @Override
  public final void setString(String string32) {
    this.string3 = string32;
  }

  @Override
  public final void applyString(String text) {
    if (this.list == null) {
      this.list = new ArrayList(5);
    }

    this.list.add(text);
  }

  @Override
  public final void applyString(String text, int intValue, String text2) {
    if (this.list2 == null) {
      this.list2 = new ArrayList(5);
    }

    this.list2.add(new MultiANewArrayInsnNode(text, intValue, text2));
  }

  @Override
  public final void applyString(String text, int intValue, String... arguments) {
    if (this.list3 == null) {
      this.list3 = new ArrayList(5);
    }

    List list7 = UnsupportedTreeHelper.getList((Object[]) arguments);
    this.list3.add(new ModuleExportNode(text, intValue, list7));
  }

  @Override
  public final void updateString(String text, int intValue, String... arguments) {
    if (this.list4 == null) {
      this.list4 = new ArrayList(5);
    }

    List list7 = UnsupportedTreeHelper.getList((Object[]) arguments);
    this.list4.add(new ModuleOpenNode(text, intValue, list7));
  }

  @Override
  public final void onString(String text) {
    if (this.list5 == null) {
      this.list5 = new ArrayList(5);
    }

    this.list5.add(text);
  }

  @Override
  public final void applyString(String text, String... arguments) {
    if (this.list6 == null) {
      this.list6 = new ArrayList(5);
    }

    this.list6.add(
        new ModuleProvideNode(text, UnsupportedTreeHelper.getList((Object[]) arguments)));
  }
}
