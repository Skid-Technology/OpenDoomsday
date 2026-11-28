package com.doomsdayclient.gui.component;

import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.text.ProtectedCharSequence;

public interface HoverableComponent {
  ProtectedCharSequence getProtectedCharSequence();

  AbstractFontRenderer getAbstractFontRenderer();

  void setAbstractFontRender(AbstractFontRenderer abstractFontRender);

  void refresh();
}
