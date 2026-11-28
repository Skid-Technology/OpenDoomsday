package com.doomsdayclient.gui.component;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.gui.atlas.GlyphAtlas;
import com.doomsdayclient.gui.click.GuiActionListenerAction;
import com.doomsdayclient.gui.click.GuiActionListenerPanelLayoutAction;
import com.doomsdayclient.gui.render.UiItemRenderer;
import com.doomsdayclient.gui.render.UiRenderHelper;
import com.doomsdayclient.gui.render.UiRenderHelperEntry;
import com.doomsdayclient.gui.theme.DialogStylePalette;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.module.render.ClickGui;
import com.doomsdayclient.platform.WindowsEnvironmentKeys;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.font.AbstractFontRenderer;
import com.doomsdayclient.render.font.BitmapFontRenderer;
import com.doomsdayclient.render.font.FontAsciiTable;
import com.doomsdayclient.render.mesh.VertexAttributeMode;
import com.doomsdayclient.text.IdentifierParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.util.collections.CompactArrayList;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.math.MathHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ClickGuiRootPanel implements GuiActionListener {
  private ClickGuiRootPanelEntry clickGuiRootPanelEntry;
  private double x = 1.0;
  private double y;
  private ProtectedStringBuilder protectedStringBuilder = new ProtectedStringBuilder();
  private GuiActionListenerEntry guiActionListenerEntry = new GuiActionListenerEntry();
  private double z;
  private ContainerScrollListener containerScrollListener;
  private byte kind;
  private GuiContainer1_20 guiContainer1_20;
  private GuiComponent guiComponent;
  private GuiComponent guiComponent2;
  private KeyNameRegistry keyNameRegistry;
  private boolean enabled;
  private GuiComponent guiComponent3;
  private GuiComponent guiComponent4;
  private TextFieldComponent textFieldComponent;
  private GuiComponent guiComponent5;
  private FlowContainerComponent flowContainerComponent;
  private FlowContainerComponent flowContainerComponent2;
  private ListItemComponent listItemComponent;
  private FastArrayList fastArrayList = new FastArrayList(2);
  private boolean active;
  private long address;
  private UiItemRenderer uiItemRenderer;
  private int index;
  private int count;
  private long handle;
  private boolean visible;
  private static int size;
  private double minX;
  private double minY;
  private static boolean initialized;
  private UiRenderHelper uiRenderHelper;
  private UiRenderHelperEntry uiRenderHelperEntry = new UiRenderHelperEntry();
  private FastArrayList fastArrayList2 = new FastArrayList();
  private ProtectedString protectedString;
  private int length;
  private int capacity;
  private BitmapFontRenderer bitmapFontRenderer;
  private List list = Collections.synchronizedList(new ArrayList());
  private CompactArrayList compactArrayList = new CompactArrayList();
  private int offset = 150;
  private ContextPopupMenu contextPopupMenu = new ContextPopupMenu(500);
  private PopupMenuOverlay popupMenuOverlay = new PopupMenuOverlay(250);
  private PopupMenuOverlay popupMenuOverlay2 = new PopupMenuOverlay(250);
  private PopupMenuOverlay popupMenuOverlay3 = new PopupMenuOverlay(250);
  private ContextPopupMenu contextPopupMenu2 = new ContextPopupMenu(600);
  private ContextPopupMenu contextPopupMenu3 = new ContextPopupMenu(600);
  private PopupMenuOverlay popupMenuOverlay4 = new PopupMenuOverlay(135);
  private PopupMenuOverlay popupMenuOverlay5 = new PopupMenuOverlay(150);
  private PopupMenuOverlay popupMenuOverlay6 = new PopupMenuOverlay(150);
  private ContextPopupMenu contextPopupMenu4 = new ContextPopupMenu(150);

  static {
    MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_20, MinecraftVersion.V1_20_1);
  }

  public ClickGuiRootPanel(ContainerScrollListener containerScrollListener2, byte byteValue) {
    this(containerScrollListener2);
  }

  private ClickGuiRootPanel(ContainerScrollListener containerScrollListener2) {
    this.containerScrollListener = containerScrollListener2;
    this.handle = DoomsDay.getLong();
    this.index = 854;
    this.count = 480;
    this.guiContainer1_20 = new GuiContainer1_20(this, this.index, this.count);
    this.guiComponent = this.guiContainer1_20;
    this.kind = 1;
    this.guiContainer1_20.applyFloat2(this.index, this.count);
  }

  @Override
  public final void update() {
    int index2 = this.containerScrollListener.getInt();
    int count2 = this.containerScrollListener.readInt();
    this.y = this.containerScrollListener.readFloat();
    float floatValue = (float) (this.index / this.guiActionListenerEntry.getX());
    float floatValue2 = (float) (this.count / this.guiActionListenerEntry.getX());
    this.guiContainer1_20.applyFloat2(floatValue, floatValue2);
    this.index = index2;
    this.count = count2;
    if (ClientConfig.enabled3
        && !initialized
        && this.y > 2.0
        && this.guiActionListenerEntry.getX() > 1.0) {
      initialized = true;
      this.guiActionListenerEntry.setDouble(1.0);
    }

    if (this.y != this.x || this.guiActionListenerEntry.getX() != this.z) {
      double x2;
      if (this.kind != 1) {
        x2 = this.y * this.guiActionListenerEntry.getX();
      } else {
        x2 = this.guiActionListenerEntry.getX();
      }

      BitmapFontRenderer bitmapFontRenderer2 = this.bitmapFontRenderer;
      if (this.bitmapFontRenderer != null && bitmapFontRenderer2.getX() != x2) {
        bitmapFontRenderer2.setDouble(x2);
      }

      this.applyGuiContainer(this.guiContainer1_20, x2);
      if (this.uiItemRenderer != null) {
        this.uiItemRenderer.setFloat((float) x2 * 1.25F);
      }

      this.setGuiContainer(this.guiContainer1_20);
      this.applyGuiContainer(this.guiContainer1_20);
      float floatValue3 = (float) (this.index / this.guiActionListenerEntry.getX());
      floatValue = (float) (this.count / this.guiActionListenerEntry.getX());
      this.guiContainer1_20.applyFloat2(floatValue3, floatValue);
      this.x = this.y;
      this.z = this.guiActionListenerEntry.getX();
    }
  }

  @Override
  public final boolean matchesKeyNameRegistry(
      KeyNameRegistry keyNameRegistry2, int intValue, int intValue2, int intValue3) {
    if (intValue == 1) {
      if (this.containerScrollListener instanceof ClickGui) {
        ClickGui containerScrollListener2;
        ModuleManager moduleManager =
            (ModuleManager)
                (containerScrollListener2 = (ClickGui) this.containerScrollListener).getObject();
        if (containerScrollListener2.gUI != null && containerScrollListener2.gUI.isActive()) {
          if (keyNameRegistry2 == KeyCode.keyNameRegistry4) {
            if (this.isValid()) {
              try {
                if ((!this.matchesKeyNameRegistry(KeyCode.keyNameRegistry27)
                            && !this.matchesKeyNameRegistry(KeyCode.keyNameRegistry31)
                        ? 0
                        : 1)
                    != 0) {
                  GlyphAtlas.height = 34030;
                  size = 0;
                } else {
                  GlyphAtlas.height =
                      switch (size % 56) {
                        case 0 -> '躌';
                        case 1 -> '躍';
                        case 2 -> '躎';
                        case 3 -> '躏';
                        case 4 -> '菰';
                        case 5 -> '菱';
                        case 6 -> '菲';
                        case 7 -> '菳';
                        case 8 -> '赤';
                        case 9 -> '鉴';
                        case 10 -> '鉵';
                        case 11 -> '鉶';
                        case 12 -> '鉷';
                        case 13 -> '鉸';
                        case 14 -> '鉹';
                        case 15 -> '鉰';
                        case 16 -> '鉱';
                        case 17 -> '鉲';
                        case 18 -> '鉳';
                        case 19 -> '鎰';
                        case 20 -> '鎱';
                        case 21 -> '鎲';
                        case 22 -> '鎳';
                        case 23 -> '鎴';
                        case 24 -> '鎵';
                        case 25 -> '鎶';
                        case 26 -> '鎷';
                        case 27 -> '鎸';
                        case 28 -> '鎹';
                        case 29 -> '鎺';
                        case 30 -> '鎻';
                        case 31 -> '鎼';
                        case 32 -> '鎽';
                        case 33 -> '鏐';
                        case 34 -> '鏑';
                        case 35 -> '鏒';
                        case 36 -> '鏓';
                        case 37 -> '鏔';
                        case 38 -> '鏕';
                        case 39 -> '鏖';
                        case 40 -> '鏗';
                        case 41 -> '鏘';
                        case 42 -> '鏙';
                        case 43 -> '鏚';
                        case 44 -> '鏛';
                        case 45 -> '鏜';
                        case 46 -> '鏝';
                        case 47 -> '貒';
                        case 48 -> '貓';
                        case 49 -> '蟮';
                        case 50 -> '趻';
                        case 51 -> '趼';
                        case 52 -> '趽';
                        case 53 -> '趾';
                        case 54 -> '蚰';
                        case 55 -> '蚱';
                        default -> 0;
                      };
                  size++;
                }

                moduleManager.bitmapFontInstance.glyphAtlas.refresh();
              } catch (Throwable exception) {
                ClientLog.applyThrowable(exception);
              }
            }
          } else if (keyNameRegistry2 == KeyCode.keyNameRegistry5 && this.isValid()) {
            GlyphAtlas.height = 6408;
            size = 0;
            moduleManager.bitmapFontInstance.glyphAtlas.refresh();
          }
        }
      }

      if (keyNameRegistry2 == KeyCode.keyNameRegistry12) {
        if (this.flowContainerComponent != null) {
          this.visible = true;
          this.flowContainerComponent.applyBoolean(false);
          this.flowContainerComponent2 = this.flowContainerComponent;
          this.flowContainerComponent = null;
          this.guiComponent5 = null;
        }

        byte byteValue = 0;

        for (int index2 = 0; index2 < this.fastArrayList.getIndex(); index2++) {
          if (((PanelLayoutListener) this.fastArrayList.getObject(index2)).isActive()) {
            byteValue = 1;
          }
        }

        return (byteValue != 0);
      }
    }

    if (this.isValid()
        && this.isReady()
        && keyNameRegistry2 == KeyCode.keyNameRegistry6
        && intValue == 1) {
      try {
        ((ClickGui) this.containerScrollListener).setClickGuiSupport(null);
      } catch (Throwable exception2) {
        ClientLog.applyThrowable(exception2);
      }
    }

    if (intValue != 1 && intValue != 2) {
      this.updateGuiContainer(this.guiContainer1_20, keyNameRegistry2, intValue2, intValue3);
    } else {
      this.applyGuiContainer(this.guiContainer1_20, keyNameRegistry2, intValue2, intValue3);
      if (keyNameRegistry2 == KeyCode.keyNameRegistry14) {
        ClickGuiRootPanel clickGuiRootPanel = this;
        FastArrayList fastArrayList3 = new FastArrayList();
        this.applyGuiContainer(this.guiContainer1_20, fastArrayList3);

        GuiComponent guiComponent6 =
            fastArrayList3.getIndex() > 0 ? (GuiComponent) fastArrayList3.getObject(0) : null;
        for (int index3 = 0; index3 < fastArrayList3.getIndex(); index3++) {
          if ((GuiComponent) fastArrayList3.getObject(index3) == clickGuiRootPanel.guiComponent4) {
            guiComponent6 =
                index3 + 1 < fastArrayList3.getIndex()
                    ? (GuiComponent) fastArrayList3.getObject(index3 + 1)
                    : (GuiComponent) fastArrayList3.getObject(0);
            break;
          }
        }

        GuiComponent guiComponent7 = guiComponent6;
        if (guiComponent6 != null) {
          this.onGuiComponent(guiComponent7);
        }
      }
    }

    this.visible = false;
    return true;
  }

  @Override
  public final boolean matchesInt(int character, int intValue) {
    KeyNameRegistry keyNameRegistry2;
    if (((keyNameRegistry2 = this.containerScrollListener.readKeybindSetting().getKeyNameRegistry())
                    != null
                && this.matchesKeyNameRegistry(keyNameRegistry2)
            ? 1
            : 0)
        != 0) {
      return true;
    } else {
      this.applyGuiContainer(this.guiContainer1_20, (char) character, intValue);
      return true;
    }
  }

  @Override
  public final boolean supportsDouble(double minX2, double minY2) {
    float floatValue = (float) minX2;
    float floatValue2 = (float) minY2;
    this.writeFloat(floatValue, floatValue2);
    float floatValue3 = (float) (this.minX - minX2);
    float floatValue4 = (float) (this.minY - minY2);
    if (this.guiComponent2 != null && this.enabled) {
      this.enabled = false;
      this.guiComponent2.writeFloat(
          floatValue - floatValue3, floatValue2 - floatValue4, this.keyNameRegistry);
    }

    this.guiComponent.applyFloat(floatValue, floatValue2, floatValue3, floatValue4);
    if (this.guiComponent2 != null) {
      KeyNameRegistry keyNameRegistry2 = this.keyNameRegistry;
      this.guiComponent2.applyFloat(
          floatValue, floatValue2, floatValue3, floatValue4, keyNameRegistry2);
    }

    this.processFloat(floatValue, floatValue2);
    this.minX = minX2;
    this.minY = minY2;
    return true;
  }

  @Override
  public final boolean matchesKeyNameRegistry(KeyNameRegistry keyNameRegistry2, int intValue) {
    if (intValue == 1) {
      this.writeFloat((float) this.minX, (float) this.minY);
      float minX2 = (float) this.minX;
      float minY2 = (float) this.minY;

      for (Object index2 = this.guiComponent;
          ((GuiComponent) index2).getGuiContainer() != null;
          index2 = ((GuiComponent) index2).getGuiContainer()) {
        if (((GuiComponent) index2).getGuiContainer().initialized) {
          if (index2 instanceof ExpandableModulePanel) {
            index2 = ((ExpandableModulePanel) index2).getGuiComponent();
          }

          FastArrayList fastArrayList3;
          if ((fastArrayList3 = ((GuiComponent) index2).getGuiContainer().getFastArrayList())
                  .getObject()
              != index2) {
            fastArrayList3.containsObject(index2);
            fastArrayList3.matchesObject(index2);
            ((GuiComponent) index2).getGuiContainer();
          }
        }
      }

      this.guiComponent3 = this.guiComponent;
      if (this.guiComponent4 != this.guiComponent
          && (keyNameRegistry2 == KeyCode.keyNameRegistry33
              || keyNameRegistry2 == KeyCode.keyNameRegistry34
              || keyNameRegistry2 == KeyCode.keyNameRegistry35)) {
        this.onGuiComponent(this.guiComponent);
      }

      if (this.keyNameRegistry == null) {
        this.enabled = true;
        this.guiComponent2 = this.guiComponent;
        this.keyNameRegistry = keyNameRegistry2;
      }

      FlowContainerComponent flowContainerComponent22 = this.flowContainerComponent;
      if (this.flowContainerComponent != null
          && flowContainerComponent22 != this.guiComponent
          && !flowContainerComponent22.isReady()) {
        this.visible = true;
        flowContainerComponent22.applyBoolean(false);
        this.flowContainerComponent2 = flowContainerComponent22;
        this.flowContainerComponent = null;
        this.guiComponent5 = this.guiComponent;
      }

      this.guiComponent.applyFloat(minX2, minY2, keyNameRegistry2);
      if (keyNameRegistry2 != KeyCode.keyNameRegistry33
          && keyNameRegistry2 != KeyCode.keyNameRegistry34
          && keyNameRegistry2 != KeyCode.keyNameRegistry35) {
        this.applyGuiContainer(this.guiContainer1_20, keyNameRegistry2, 0, 0);
      }

      this.processFloat((float) this.minX, (float) this.minY);
    } else {
      this.writeFloat((float) this.minX, (float) this.minY);
      float minX3 = (float) this.minX;
      float minY3 = (float) this.minY;
      if (keyNameRegistry2 == this.keyNameRegistry) {
        this.enabled = false;
        if (this.guiComponent2 != null) {
          this.guiComponent2.processFloat(minX3, minY3, this.keyNameRegistry);
          this.guiComponent2 = null;
          this.updateFloat(minX3, minY3);
        }

        this.keyNameRegistry = null;
      }

      this.guiComponent.dispatch(minX3, minY3, keyNameRegistry2);
      if (this.guiComponent3 == this.guiComponent) {
        this.guiComponent3.updateFloat(minX3, minY3, keyNameRegistry2);
        this.guiComponent3 = null;
      }

      if (keyNameRegistry2 != KeyCode.keyNameRegistry33
          && keyNameRegistry2 != KeyCode.keyNameRegistry34
          && keyNameRegistry2 != KeyCode.keyNameRegistry35) {
        this.updateGuiContainer(this.guiContainer1_20, keyNameRegistry2, 0, 0);
      }

      this.visible = false;
      this.processFloat((float) this.minX, (float) this.minY);
    }

    return true;
  }

  @Override
  public final boolean matchesDouble(double doubleValue, double doubleValue2) {
    boolean active2 = this.containerScrollListener.isActive();
    double floatValue = this.containerScrollListener.buildFloat();
    if (active2) {
      MathHelper.findDouble(doubleValue);
    }

    double product = (active2 ? MathHelper.findDouble(doubleValue2) : doubleValue2) * floatValue;
    double minY2 = this.minY;
    double minX2 = this.minX;
    if (this.isValid() || WindowsEnvironmentKeys.isActive3() && !this.guiComponent.isActive4()) {
      if (product < 0.0) {
        this.guiActionListenerEntry.applyDouble(-0.0625);
      } else {
        this.guiActionListenerEntry.applyDouble(0.0625);
      }

      this.protectedStringBuilder.append(0, this.protectedStringBuilder.getInt());
      this.protectedStringBuilder.appendString(this.guiActionListenerEntry.toString());
      this.protectedStringBuilder.appendChar(' ');
      this.protectedStringBuilder.appendChar('%');
      this.address = DoomsDay.getLong() + 3000L;
    }

    float floatValue2 = (float) minX2;
    float floatValue3 = (float) minY2;
    this.writeFloat(floatValue2, floatValue3);
    int product2 = (int) product * 120;
    float floatValue4 = floatValue3;
    float floatValue5 = floatValue2;

    for (Object index2 = this.guiComponent;
        index2 != null;
        index2 = ((GuiComponent) index2).getGuiContainer()) {
      ((GuiComponent) index2).applyFloat(floatValue5, floatValue4, product2);
      if (((GuiComponent) index2).enabled) {
        break;
      }
    }

    this.processFloat(floatValue2, floatValue3);
    return true;
  }

  private void setGuiContainer(GuiContainer guiContainer) {
    for (int index2 = guiContainer.getFastArrayList().getIndex() - 1; index2 >= 0; index2 += -1) {
      GuiComponent guiContainer2;
      ExpandableModulePanel expandableModulePanel;
      if ((expandableModulePanel =
              (guiContainer2 = (GuiComponent) guiContainer.getFastArrayList().getObject(index2))
                  .getExpandableModulePanel())
          != null) {
        expandableModulePanel.onUpdate();
      }

      guiContainer2.onUpdate();
      if (guiContainer2 instanceof GuiContainer) {
        this.setGuiContainer((GuiContainer) guiContainer2);
      }
    }
  }

  private void applyGuiContainer(GuiContainer guiContainer) {
    for (int index2 = guiContainer.getFastArrayList().getIndex() - 1; index2 >= 0; index2 += -1) {
      GuiComponent hoverableComponent;
      ExpandableModulePanel expandableModulePanel;
      if ((expandableModulePanel =
              (hoverableComponent =
                      (GuiComponent) guiContainer.getFastArrayList().getObject(index2))
                  .getExpandableModulePanel())
          != null) {
        expandableModulePanel.refresh();
      }

      if (hoverableComponent instanceof HoverableComponent) {
        ((HoverableComponent) hoverableComponent).refresh();
      }

      if (hoverableComponent instanceof GuiContainer) {
        this.applyGuiContainer((GuiContainer) hoverableComponent);
      }
    }
  }

  private void applyGuiContainer(GuiContainer guiContainer, double doubleValue) {
    for (int index2 = guiContainer.getFastArrayList().getIndex() - 1; index2 >= 0; index2 += -1) {
      GuiComponent hoverableComponent;
      if ((hoverableComponent = (GuiComponent) guiContainer.getFastArrayList().getObject(index2))
              .getExpandableModulePanel()
          != null) {
        AbstractFontRenderer abstractFontRenderer;
        if ((abstractFontRenderer =
                    hoverableComponent.getExpandableModulePanel().getAbstractFontRenderer())
                != null
            && abstractFontRenderer.getX() != doubleValue) {
          abstractFontRenderer.setDouble(doubleValue);
        }

        this.applyGuiContainer(hoverableComponent.getExpandableModulePanel(), doubleValue);
      }

      AbstractFontRenderer abstractFontRenderer2;
      if (hoverableComponent instanceof HoverableComponent
          && (abstractFontRenderer2 =
                  ((HoverableComponent) hoverableComponent).getAbstractFontRenderer())
              != null
          && abstractFontRenderer2.getX() != doubleValue) {
        abstractFontRenderer2.setDouble(doubleValue);
      }

      if (hoverableComponent instanceof GuiContainer) {
        this.applyGuiContainer((GuiContainer) hoverableComponent, doubleValue);
      }
    }
  }

  @Override
  public final void setActive(boolean active2) {
    this.active = active2;
  }

  @Override
  public final void applyFloat(float minX2, float minY2) {
    this.minX = minX2;
    this.minY = minY2;
  }

  @Override
  public final boolean isActive() {
    return this.active;
  }

  @Override
  public final void applyRenderHelper(RenderHelper renderHelper) {
    try {
      ClickGuiRootPanel clickGuiRootPanel = this;
      if (this.uiRenderHelper == null) {
        this.uiRenderHelper =
            new UiRenderHelper(
                renderHelper, (ModuleManager) this.containerScrollListener.getObject());
      }

      this.uiRenderHelper.setRenderHelper(renderHelper);
      renderHelper.execute16();
      renderHelper.execute9();
      renderHelper.execute22();
      renderHelper.execute14();
      float width;
      if (this.kind == 1) {
        width = 1.0F;
      } else {
        width = (float) this.y;
      }

      width = (float) (width * this.guiActionListenerEntry.getX());
      ModuleManager moduleManager = (ModuleManager) this.containerScrollListener.getObject();
      renderHelper.setInt(moduleManager.bitmapFontInstance.glyphAtlas.getLength());
      renderHelper.width = width;
      this.uiRenderHelper.x = width;
      renderHelper.setVertexAttributeModArray(VertexAttributeMode.VALUES5);
      renderHelper.execute();

      try {
        ClickGui containerScrollListener2;
        if (clickGuiRootPanel.containerScrollListener instanceof ClickGui
            && (containerScrollListener2 = (ClickGui) clickGuiRootPanel.containerScrollListener).gUI
                != null
            && containerScrollListener2.gUI.isActive()) {
          moduleManager.bitmapFontInstance.glyphAtlas.setUiRenderHelper(
              clickGuiRootPanel.uiRenderHelper);
          if (clickGuiRootPanel.bitmapFontRenderer != null) {
            ProtectedStringBuilder builder;
            (builder = new ProtectedStringBuilder())
                .appendInt(moduleManager.bitmapFontInstance.glyphAtlas.getTicks());
            builder.appendChar('x');
            builder.appendInt(moduleManager.bitmapFontInstance.glyphAtlas.getColor());
            clickGuiRootPanel.uiRenderHelper.applyAbstractFontRender(
                clickGuiRootPanel.bitmapFontRenderer,
                builder,
                clickGuiRootPanel.guiContainer1_20.getInt3() - 200,
                clickGuiRootPanel.guiContainer1_20.getInt2() - 200,
                -1);
            builder.append2();
            builder.appendInt(moduleManager.bitmapFontInstance.glyphAtlas.getInt());
            builder.appendChar(' ');
            builder.appendInt(moduleManager.bitmapFontInstance.glyphAtlas.readInt());
            builder.appendChar(' ');
            builder.appendInt(moduleManager.bitmapFontInstance.glyphAtlas.buildInt());
            builder.appendChar(' ');
            builder.appendInt(moduleManager.bitmapFontInstance.glyphAtlas.computeInt());
            builder.appendChar(' ');
            builder.appendInt(moduleManager.bitmapFontInstance.glyphAtlas.createInt());
            clickGuiRootPanel.uiRenderHelper.applyAbstractFontRender(
                clickGuiRootPanel.bitmapFontRenderer,
                builder,
                clickGuiRootPanel.guiContainer1_20.getInt3() - 200,
                clickGuiRootPanel.guiContainer1_20.getInt2() - 150,
                -1);
            builder.append2();
          }
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }

      UiRenderHelper uiRenderHelper2 = this.uiRenderHelper;
      ClickGuiRootPanel clickGuiRootPanel2 = this;
      uiRenderHelper2.uiRenderHelperEntry = this.uiRenderHelperEntry;
      this.guiContainer1_20.setUiRenderHelper(uiRenderHelper2);

      try {
        uiRenderHelper2.enabled = true;
      } finally {
        uiRenderHelper2.enabled = false;
      }

      if (this.fastArrayList2.getIndex() > 0) {
        for (int index2 = this.fastArrayList2.getIndex() - 1; index2 >= 0; index2 += -1) {
          GuiComponent guiComponent6;
          if (!(guiComponent6 = (GuiComponent) clickGuiRootPanel2.fastArrayList2.getObject(index2))
              .isActive()) {
            clickGuiRootPanel2.fastArrayList2.findObject(index2);
            clickGuiRootPanel2.applyGuiComponent(guiComponent6);
          }
        }
      }

      clickGuiRootPanel2.compactArrayList.getIndex();
      clickGuiRootPanel2.setUiRenderHelper(uiRenderHelper2);
      long longValue = DoomsDay.getLong();
      long longValue2 = longValue;
      UiRenderHelper uiRenderHelper3 = uiRenderHelper2;
      ClickGuiRootPanel clickGuiRootPanel3 = clickGuiRootPanel2;

      for (int index3 = clickGuiRootPanel2.list.size() - 1; index3 >= 0; index3 += -1) {
        DialogStylePalette dialogStylePalette;
        dialogStylePalette = (DialogStylePalette) clickGuiRootPanel3.list.get(index3);
        if (clickGuiRootPanel3.bitmapFontRenderer != null
            && (dialogStylePalette.textFieldComponent == null
                || dialogStylePalette.textFieldComponent.canRun())) {
          int total = MathHelper.getInt(dialogStylePalette.x * uiRenderHelper3.x);
          int total2 = MathHelper.getInt(dialogStylePalette.y * uiRenderHelper3.x);
          if (dialogStylePalette.textFieldComponent != null) {
            total += dialogStylePalette.textFieldComponent.index;
            total2 += dialogStylePalette.textFieldComponent.count;
          }

          ProtectedString protectedString2 = dialogStylePalette.protectedString;
          int intValue = clickGuiRootPanel3.bitmapFontRenderer.getInt(protectedString2);
          int intValue2 = clickGuiRootPanel3.bitmapFontRenderer.getInt();
          int sum = MathHelper.computeInt(intValue, 40) + 26;
          int sum2 = clickGuiRootPanel3.bitmapFontRenderer.getInt() + 10;
          int difference = total - 10;
          int difference2 = total + sum - 10;
          int difference3 = total2 - 25 - sum2;
          int difference4 = total2 - 25;
          float floatValue = 1.0F;
          if (dialogStylePalette.address < longValue2 + 350L
              && (floatValue = (float) (dialogStylePalette.address - longValue2) / 350.0F) < 0.0F) {
            floatValue = 0.0F;
          }

          int intValue3;
          int intValue4 = (intValue3 = (int) (255.0F * floatValue) << 24) | 0xFF;
          intValue3 |= 16777215;
          int intValue5 = (int) (200.0F * floatValue) << 24;
          uiRenderHelper3.applyInt(difference, difference3, difference2, difference4, 5, intValue5);
          uiRenderHelper3.applyInt(
              difference, difference3, difference2, difference4, 2, 5, intValue4);
          uiRenderHelper3.applyInt(total, difference4, total + 2, total2, intValue4);
          total = difference + sum / 2 - intValue / 2;
          total2 = difference3 + sum2 / 2 - intValue2 / 2;
          uiRenderHelper3.applyAbstractFontRender(
              clickGuiRootPanel3.bitmapFontRenderer, protectedString2, total, total2, intValue3);
        }

        if (dialogStylePalette.address < longValue2) {
          clickGuiRootPanel3.list.remove(index3);
        }
      }

      if (clickGuiRootPanel2.protectedString != null
          && clickGuiRootPanel2.bitmapFontRenderer != null) {
        int intValue6 =
            clickGuiRootPanel2.bitmapFontRenderer.getInt(clickGuiRootPanel2.protectedString);
        int intValue7 = clickGuiRootPanel2.bitmapFontRenderer.getInt();
        if (clickGuiRootPanel2.length + intValue6 > clickGuiRootPanel2.guiContainer1_20.getInt3()) {
          clickGuiRootPanel2.length -= intValue6;
        }

        clickGuiRootPanel2.capacity -= intValue7;
        uiRenderHelper2.applyInt(
            clickGuiRootPanel2.length - 1,
            clickGuiRootPanel2.capacity,
            clickGuiRootPanel2.length + intValue6 + 1,
            clickGuiRootPanel2.capacity + intValue7,
            -16777216);
        uiRenderHelper2.applyAbstractFontRender(
            clickGuiRootPanel2.bitmapFontRenderer,
            clickGuiRootPanel2.protectedString,
            clickGuiRootPanel2.length,
            clickGuiRootPanel2.capacity,
            -1);
        clickGuiRootPanel2.protectedString = null;
      }

      if (longValue < clickGuiRootPanel2.address && clickGuiRootPanel2.bitmapFontRenderer != null) {
        ProtectedStringBuilder protectedStringBuilder2 = clickGuiRootPanel2.protectedStringBuilder;
        int intValue8 = clickGuiRootPanel2.bitmapFontRenderer.getInt(protectedStringBuilder2);
        int quotient = (clickGuiRootPanel2.guiContainer1_20.createInt() - intValue8) / 2;
        int difference5 = clickGuiRootPanel2.guiContainer1_20.computeInt() - 120;
        uiRenderHelper2.applyAbstractFontRender(
            clickGuiRootPanel2.bitmapFontRenderer,
            protectedStringBuilder2,
            quotient,
            difference5,
            -1);
      }

      if (clickGuiRootPanel2.active) {
        uiRenderHelper2.processInt(
            FontAsciiTable.ticks,
            (int) clickGuiRootPanel2.minX,
            (int) clickGuiRootPanel2.minY,
            32,
            32,
            -1);
      }

      renderHelper.dispatch();
      renderHelper.setBoolean(false);
      renderHelper.reset3();
      renderHelper.execute13();
    } catch (Throwable exception2) {
      ClientLog.applyThrowable(exception2);
    }
  }

  private void applyGuiContainer(
      GuiContainer guiContainer, KeyNameRegistry keyNameRegistry2, int intValue, int intValue2) {
    for (int index2 = guiContainer.getFastArrayList().getIndex() - 1; index2 >= 0; index2 += -1) {
      GuiComponent guiContainer2;
      if ((guiContainer2 = (GuiComponent) guiContainer.getFastArrayList().getObject(index2))
              .getExpandableModulePanel()
          != null) {
        guiContainer2
            .getExpandableModulePanel()
            .applyKeyNameRegistry(keyNameRegistry2, intValue, intValue2);
        this.applyGuiContainer(
            guiContainer2.getExpandableModulePanel(), keyNameRegistry2, intValue, intValue2);
      }

      guiContainer2.applyKeyNameRegistry(keyNameRegistry2, intValue, intValue2);
      if (guiContainer2 instanceof GuiContainer) {
        this.applyGuiContainer((GuiContainer) guiContainer2, keyNameRegistry2, intValue, intValue2);
      }
    }
  }

  private void updateGuiContainer(
      GuiContainer guiContainer, KeyNameRegistry keyNameRegistry2, int intValue, int intValue2) {
    for (int index2 = guiContainer.getFastArrayList().getIndex() - 1; index2 >= 0; index2 += -1) {
      GuiComponent guiContainer2;
      if ((guiContainer2 = (GuiComponent) guiContainer.getFastArrayList().getObject(index2))
              .getExpandableModulePanel()
          != null) {
        guiContainer2
            .getExpandableModulePanel()
            .updateKeyNameRegistry(keyNameRegistry2, intValue, intValue2);
        this.updateGuiContainer(
            guiContainer2.getExpandableModulePanel(), keyNameRegistry2, intValue, intValue2);
      }

      guiContainer2.updateKeyNameRegistry(keyNameRegistry2, intValue, intValue2);
      if (guiContainer2 instanceof GuiContainer) {
        this.updateGuiContainer(
            (GuiContainer) guiContainer2, keyNameRegistry2, intValue, intValue2);
      }
    }
  }

  private void updateFloat(float floatValue, float floatValue2) {
    GuiComponent guiComponent6 = this.createGuiComponent(floatValue, floatValue2);
    if (this.guiComponent != guiComponent6 && this.guiComponent2 == null) {
      int depth = this.buildInt();
      if (this.guiComponent.readGuiActionListener() == this) {
        this.guiComponent.depth = depth;
        this.guiComponent.execute();
      }

      guiComponent6.step = depth;
      guiComponent6.applyFloat(floatValue, floatValue2);
      this.guiComponent = guiComponent6;
    }
  }

  private void writeFloat(float floatValue, float floatValue2) {
    this.updateFloat(floatValue, floatValue2);
  }

  private void processFloat(float floatValue, float floatValue2) {
    this.updateFloat(floatValue, floatValue2);
  }

  private void onGuiContainer(GuiContainer guiContainer) {
    for (int index2 = guiContainer.getFastArrayList().getIndex() - 1; index2 >= 0; index2 += -1) {
      GuiComponent guiContainer2;
      if ((guiContainer2 = (GuiComponent) guiContainer.getFastArrayList().getObject(index2))
              .getExpandableModulePanel()
          != null) {
        this.onGuiContainer(guiContainer2.getExpandableModulePanel());
      }

      if (guiContainer2 instanceof GuiContainer) {
        this.onGuiContainer((GuiContainer) guiContainer2);
      }
    }
  }

  @Override
  public final void onGuiComponent(GuiComponent guiComponent42) {
    if (this.textFieldComponent == null) {
      if (this.guiComponent4 != null) {
        this.guiComponent4.setGuiComponent(guiComponent42);
      }

      this.guiComponent4 = guiComponent42;
      if (this.guiComponent4 != null) {
        this.guiComponent4.execute4();
      }

      this.onGuiContainer(this.guiContainer1_20);
    }
  }

  private void applyGuiContainer(GuiContainer guiContainer, char character, int intValue) {
    for (int index2 = guiContainer.getFastArrayList().getIndex() - 1; index2 >= 0; index2 += -1) {
      GuiComponent guiContainer2;
      if ((guiContainer2 = (GuiComponent) guiContainer.getFastArrayList().getObject(index2))
              .getExpandableModulePanel()
          != null) {
        guiContainer2.getExpandableModulePanel().updateChar(character, intValue);
        this.applyGuiContainer(guiContainer2.getExpandableModulePanel(), character, intValue);
      }

      guiContainer2.updateChar(character, intValue);
      if (guiContainer2 instanceof GuiContainer) {
        this.applyGuiContainer((GuiContainer) guiContainer2, character, intValue);
      }
    }
  }

  private GuiComponent createGuiComponent(float mouseX, float mouseY) {
    if (this.compactArrayList.getIndex() > 0) {
      GuiComponent container;
      if ((container =
                      (GuiComponent)
                          this.compactArrayList.getObject(this.compactArrayList.getIndex() - 1))
                  .getExpandableModulePanel()
              != null
          && container.getExpandableModulePanel().matchesFloat(mouseX, mouseY)) {
        return this.createGuiComponent(container.expandableModulePanel, mouseX, mouseY);
      } else if (container.matchesFloat(mouseX, mouseY)) {
        return container instanceof GuiContainer
            ? this.createGuiComponent((GuiContainer) container, mouseX, mouseY)
            : container;
      } else {
        return this.guiContainer1_20;
      }
    } else {
      return this.createGuiComponent(this.guiContainer1_20, mouseX, mouseY);
    }
  }

  private GuiComponent createGuiComponent(GuiContainer container, float mouseX, float mouseY) {
    GuiContainer current = container;
    while (true) {
      GuiContainer nested = null;
      FastArrayList children = current.getFastArrayList();
      for (int childIndex = children.getIndex() - 1; childIndex >= 0; childIndex--) {
        GuiComponent child = (GuiComponent) children.getObject(childIndex);
        if (child.getExpandableModulePanel() != null
            && child.getExpandableModulePanel().matchesFloat(mouseX, mouseY)) {
          nested = child.expandableModulePanel;
          break;
        }
        if (child.matchesFloat(mouseX, mouseY)) {
          if (child instanceof GuiContainer) {
            nested = (GuiContainer) child;
            break;
          }
          return child;
        }
      }
      if (nested == null) {
        return current;
      }
      current = nested;
    }
  }

  @Override
  public final GuiActionListenerEntry getGuiActionListenerEntry() {
    return this.guiActionListenerEntry;
  }

  @Override
  public final void setGuiActionListenerEntry(GuiActionListenerEntry guiActionListenerEntry2) {
    this.guiActionListenerEntry = guiActionListenerEntry2;
  }

  @Override
  public final float getFloat() {
    return (float) this.guiActionListenerEntry.getX();
  }

  @Override
  public final void setGuiComponent(GuiComponent guiComponent6) {
    this.guiContainer1_20.matchesGuiComponent(guiComponent6);
  }

  @Override
  public final void setFlexPanelContainer(FlexPanelContainer flexPanelContainer) {
    this.guiContainer1_20.supportsGuiComponent(flexPanelContainer);
  }

  @Override
  public final void applyGuiComponent(GuiComponent guiComponent6) {
    this.guiContainer1_20.containsGuiComponent(guiComponent6);
  }

  @Override
  public final void setUiRenderHelper(UiRenderHelper uiRenderHelper2) {
    uiRenderHelper2.applyInt(
        this.guiContainer1_20.capacity,
        this.guiContainer1_20.offset,
        this.guiContainer1_20.delay,
        this.guiContainer1_20.ticks);
  }

  @Override
  public final void setRenderHelper(RenderHelper renderHelper) {
    this.guiContainer1_20.setRenderHelper(renderHelper);
  }

  @Override
  public final boolean isValid() {
    if (WindowsEnvironmentKeys.canRun()) {
      return !(!this.matchesKeyNameRegistry(KeyCode.keyNameRegistry28)
          && !this.matchesKeyNameRegistry(KeyCode.keyNameRegistry32));
    } else {
      return !(!this.matchesKeyNameRegistry(KeyCode.keyNameRegistry26)
          && !this.matchesKeyNameRegistry(KeyCode.keyNameRegistry30));
    }
  }

  @Override
  public final boolean isReady() {
    return !(!this.matchesKeyNameRegistry(KeyCode.keyNameRegistry25)
        && !this.matchesKeyNameRegistry(KeyCode.keyNameRegistry29));
  }

  @Override
  public final boolean matchesKeyNameRegistry(KeyNameRegistry keyNameRegistry2) {
    return this.containerScrollListener.matchesKeyNameRegistry(keyNameRegistry2);
  }

  @Override
  public final String getString() {
    return this.containerScrollListener.getString();
  }

  @Override
  public final void setString(String string) {
    this.containerScrollListener.setString(string);
  }

  @Override
  public final void applyProtectedString(
      ProtectedString protectedString2, float floatValue, float floatValue2) {
    this.protectedString = protectedString2;
    this.length = (int) MathHelper.getLong(floatValue * this.guiActionListenerEntry.getX());
    this.capacity = (int) MathHelper.getLong(floatValue2 * this.guiActionListenerEntry.getX());
  }

  @Override
  public final void applyProtectedString(
      ProtectedString protectedString2, int length2, int capacity2) {
    this.protectedString = protectedString2;
    this.length = length2;
    this.capacity = capacity2;
  }

  @Override
  public final void setBitmapFontRenderer(BitmapFontRenderer bitmapFontRenderer2) {
    this.bitmapFontRenderer = bitmapFontRenderer2;
  }

  @Override
  public final void refresh() {
    if (this.textFieldComponent != null) {
      this.guiComponent4 = this.textFieldComponent;
      this.textFieldComponent.execute4();
    }

    this.guiContainer1_20.clearState();
    this.onGuiContainer(this.guiContainer1_20);
  }

  @Override
  public final void clearState() {
    this.protectedString = null;
    this.listItemComponent = null;
    if (this.guiComponent4 != null) {
      this.guiComponent4.setGuiComponent(null);
      this.guiComponent4 = null;
    }

    if (this.guiComponent != null) {
      if (this.guiComponent.readGuiActionListener() == this) {
        this.guiComponent.depth = this.buildInt();
        this.guiComponent.execute();
      }

      this.guiComponent = this.guiContainer1_20;
    }

    if (this.guiComponent2 != null) {
      this.guiComponent2.processFloat((float) this.minX, (float) this.minY, null);
      this.guiComponent2 = null;
    }

    this.keyNameRegistry = null;
  }

  @Override
  public final void setGuiActionListenerP(GuiActionListenerPanelLayoutAction guiActionListenerP) {
    this.fastArrayList.matchesObject(guiActionListenerP);
  }

  @Override
  public final float readFloat() {
    return this.guiContainer1_20.getZ2();
  }

  @Override
  public final float buildFloat() {
    return this.guiContainer1_20.getWidth();
  }

  @Override
  public final int getInt() {
    return this.guiContainer1_20.getInt3();
  }

  @Override
  public final double getMinX() {
    return this.minX;
  }

  @Override
  public final double getMinY() {
    return this.minY;
  }

  @Override
  public final int readInt() {
    return this.guiContainer1_20.getInt2();
  }

  @Override
  public final void setGuiActionListenerA(GuiActionListenerAction guiActionListenerAction) {
    this.guiContainer1_20.guiActionListenerAction = guiActionListenerAction;
  }

  @Override
  public final GuiComponent getGuiComponent4() {
    return this.guiComponent4;
  }

  @Override
  public final void reset3() {
    this.guiComponent5 = null;
  }

  @Override
  public final GuiComponent getGuiComponent5() {
    return this.guiComponent5;
  }

  @Override
  public final FlowContainerComponent getFlowContainerComponent2() {
    return this.flowContainerComponent2;
  }

  @Override
  public final void setFlowContainerCompo(FlowContainerComponent flowContainerComponent3) {
    FlowContainerComponent flowContainerComponent4 = this.flowContainerComponent;
    this.flowContainerComponent = flowContainerComponent3;
    this.fastArrayList2.matchesObject(this.flowContainerComponent);
    if (flowContainerComponent3 == null) {
      if (flowContainerComponent4 != null) {
        this.applyGuiComponent(flowContainerComponent4);
        this.guiComponent5 = null;
        return;
      }
    } else {
      this.setGuiComponent(this.flowContainerComponent);
    }
  }

  @Override
  public final void reset4() {
    this.guiContainer1_20.initialized = false;
  }

  @Override
  public final void setDialogStylePalette(DialogStylePalette dialogStylePalette) {
    for (int listIndex = 0; listIndex < this.list.size(); listIndex++) {
      DialogStylePalette dialogStylePalette2;
      if ((dialogStylePalette2 = (DialogStylePalette) this.list.get(listIndex)).textFieldComponent
              == dialogStylePalette.textFieldComponent
          && dialogStylePalette2.x == dialogStylePalette.x
          && dialogStylePalette2.y == dialogStylePalette.y
          && IdentifierParser.matchesProtectedCharSeque(
              dialogStylePalette.protectedString, dialogStylePalette2.protectedString)) {
        this.list.set(listIndex, dialogStylePalette);
        return;
      }
    }

    this.list.add(dialogStylePalette);
  }

  @Override
  public final void applyFlexPanelContainer(FlexPanelContainer flexPanelContainer) {
    this.compactArrayList.matchesObject(flexPanelContainer);
    this.guiContainer1_20.matchesGuiComponent(flexPanelContainer);
    this.onGuiComponent(flexPanelContainer);
    this.guiComponent3 = null;
  }

  @Override
  public final boolean isSupported() {
    if (this.compactArrayList.getIndex() > 0) {
      GuiComponent guiComponent6 =
          (GuiComponent) this.compactArrayList.findObject(this.compactArrayList.getIndex() - 1);
      return this.guiContainer1_20.containsGuiComponent(guiComponent6);
    } else {
      return false;
    }
  }

  @Override
  public final void setTextFieldComponent(TextFieldComponent textFieldComponent2) {
    this.textFieldComponent = textFieldComponent2;
    if (this.guiComponent4 != null) {
      this.guiComponent4.setGuiComponent(null);
    }

    this.guiComponent4 = this.textFieldComponent;
    if (this.guiComponent4 != null) {
      this.guiComponent4.execute4();
    }

    this.onGuiContainer(this.guiContainer1_20);
  }

  private void applyGuiContainer(GuiContainer guiContainer, FastArrayList fastArrayList3) {
    FastArrayList fastArrayList4 = guiContainer.getFastArrayList();

    for (int index2 = 0; index2 < fastArrayList4.getIndex(); index2++) {
      GuiComponent guiContainer2;
      if ((guiContainer2 = (GuiComponent) fastArrayList4.getObject(index2)).hasActive()) {
        if (guiContainer2 instanceof GuiContainer) {
          this.applyGuiContainer((GuiContainer) guiContainer2, fastArrayList3);
        }

        if (guiContainer2.isSupported()) {
          fastArrayList3.matchesObject(guiContainer2);
        }
      }
    }
  }

  @Override
  public final UiItemRenderer getUiItemRenderer(float floatValue) {
    if (this.uiItemRenderer == null) {
      ModuleFactory containerScrollListener2 = (ModuleFactory) this.containerScrollListener;
      this.uiItemRenderer =
          containerScrollListener2.moduleManager.bitmapFontInstance.getUiItemRenderer(floatValue);
    }

    return this.uiItemRenderer;
  }

  @Override
  public final void reset2() {
    this.listItemComponent = null;
  }

  @Override
  public final ListItemComponent getListItemComponent() {
    return this.listItemComponent;
  }

  @Override
  public final int buildInt() {
    return (int) (DoomsDay.getLong() - this.handle);
  }

  @Override
  public final PopupMenuOverlay getPopupMenuOverlay(int selector) {
    switch (selector) {
      case 2:
      case 13:
        return this.contextPopupMenu;
      case 3:
      case 14:
        return this.popupMenuOverlay;
      case 4:
      case 15:
        return this.popupMenuOverlay2;
      case 5:
      case 16:
        return this.popupMenuOverlay3;
      case 6:
        return this.contextPopupMenu2;
      case 7:
        return this.contextPopupMenu3;
      case 8:
      default:
        return null;
      case 9:
        return this.popupMenuOverlay4;
      case 10:
        return this.popupMenuOverlay5;
      case 11:
        return this.popupMenuOverlay6;
      case 12:
        return this.contextPopupMenu4;
    }
  }

  @Override
  public final int getInt(int selector) {
    switch (selector) {
      case 1:
        return this.offset;
      case 2:
      case 13:
        return this.contextPopupMenu.index;
      case 3:
      case 14:
        return this.popupMenuOverlay.index;
      case 4:
      case 15:
        return this.popupMenuOverlay2.index;
      case 5:
      case 16:
        return this.popupMenuOverlay3.index;
      case 6:
        return this.contextPopupMenu2.index;
      case 7:
        return this.contextPopupMenu3.index;
      case 8:
      default:
        return 0;
      case 9:
        return this.popupMenuOverlay4.index;
      case 10:
        return this.popupMenuOverlay5.index;
      case 11:
        return this.popupMenuOverlay6.index;
      case 12:
        return this.contextPopupMenu4.index;
    }
  }

  @Override
  public final boolean canRun() {
    return this.containerScrollListener.isValid();
  }
}
