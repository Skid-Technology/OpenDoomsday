package com.doomsdayclient.module;

import com.doomsdayclient.ClientConfig;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.gui.click.ClickGuiConfigChangeAction;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.json.JsonArray;
import com.doomsdayclient.json.JsonObject;
import com.doomsdayclient.json.JsonParser;
import com.doomsdayclient.jvm.ClientDiagnosticsRunner;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.Setting;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.util.Iterator;

public final class ProfileManager {
  private JsonObject jsonObject;
  private ProtectedString protectedString;
  private ModuleManager moduleManager;
  private boolean enabled;
  private JsonObject jsonObject2;
  public ClickGuiConfigChangeAction clickGuiConfigChangeAction;
  public volatile ProtectedString protectedString2;
  private static long address;

  private void execute() {
    if (this.clickGuiConfigChangeAction != null) {
      this.clickGuiConfigChangeAction.applyProtectedString(this.protectedString);
    }

    try {
      for (int index = 0; index < this.moduleManager.fastArrayList.getIndex(); index++) {
        ((ModuleFactory) this.moduleManager.fastArrayList.getObject(index)).execute5();
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public ProfileManager(ModuleManager moduleManager2) {
    this.moduleManager = moduleManager2;
    if (!ClientConfig.isValid()) {
      try {
        this.jsonObject = this.createJsonObject();
      } catch (Exception exception) {
        ClientLog.applyThrowable(exception);
        this.jsonObject = new JsonObject();
      }

      this.update();
      this.execute();
    } else {
      this.update();
    }
  }

  public final void setProtectedString(ProtectedString protectedString22) {
    try {
      if (this.jsonObject2 != null) {
        for (CollectionPredicate collectionPredicate : this.jsonObject2) {
          if (this.clickGuiConfigChangeAction != null
              && collectionPredicate.object2 instanceof JsonObject) {
            this.clickGuiConfigChangeAction.setProtectedString(
                (ProtectedString) collectionPredicate.object);
          }
        }
      }

      this.protectedString2 = protectedString22;
      JsonObject jsonObject3 = (JsonObject) new JsonParser().getObject(protectedString22);
      this.jsonObject = jsonObject3;
      this.update();

      for (CollectionPredicate collectionPredicate2 : this.jsonObject2) {
        if (this.clickGuiConfigChangeAction != null
            && collectionPredicate2.object2 instanceof JsonObject) {
          this.clickGuiConfigChangeAction.setProfileDescriptor(
              this.getProfileDescriptor((ProtectedString) collectionPredicate2.object));
        }
      }

      this.execute();
    } catch (Exception exception) {
      ClientLog.applyThrowable(exception);
      ClientLog.setProtectedCharSeque(protectedString22);
    }
  }

  private void update() {
    if (this.jsonObject == null) {
      this.jsonObject = new JsonObject();
    }
    Object configsValue = this.jsonObject.getObject(StringTable.STR_CONFIGS);
    JsonObject configs;
    if (configsValue instanceof JsonObject) {
      configs = (JsonObject) configsValue;
    } else {
      configs = new JsonObject();
      this.jsonObject.createObject(StringTable.STR_CONFIGS, configs);
    }

    Object selectedValue = configs.getObject(StringTable.STR_SELECTED);
    ProtectedString selected;
    if (selectedValue instanceof ProtectedString) {
      selected = (ProtectedString) selectedValue;
    } else {
      selected = StringTable.STR_DEFAULT2;
      configs.createObject(StringTable.STR_SELECTED, selected);
    }

    Object dataValue = configs.getObject(StringTable.STR_DATA);
    JsonObject profiles;
    if (dataValue instanceof JsonObject) {
      profiles = (JsonObject) dataValue;
    } else {
      profiles = new JsonObject();
      configs.createObject(StringTable.STR_DATA, profiles);
    }
    this.jsonObject2 = profiles;
    if (!(profiles.getObject(selected) instanceof JsonObject)) {
      for (CollectionPredicate entry : profiles) {
        if (entry.object2 instanceof JsonObject) {
          selected = (ProtectedString) entry.object;
          configs.createObject(StringTable.STR_SELECTED, selected);
          break;
        }
      }
    }
    if (selected == null) {
      selected = StringTable.STR_DEFAULT2;
    }
    if (profiles.getObject(selected) == null) {
      JsonObject profile = new JsonObject();
      profile.createObject(StringTable.STR_MODULES, new JsonObject());
      profiles.createObject(selected, profile);
    }
    if (this.jsonObject.getObject(StringTable.STR_SELFDESTRUCT) == null) {
      this.jsonObject.createObject(StringTable.STR_SELFDESTRUCT, this.getJsonObject2());
    }
    if (this.jsonObject.getObject(StringTable.STR_FRIENDS) == null) {
      this.jsonObject.createObject(StringTable.STR_FRIENDS, this.computeJsonObject());
    }
    if (this.jsonObject.getObject(StringTable.STR_GLOBAL) == null) {
      this.jsonObject.createObject(StringTable.STR_GLOBAL, this.getJsonObject());
    }
    this.protectedString = selected;
  }

  private JsonObject getJsonObject() {
    JsonObject jsonObject3;
    if ((jsonObject3 = (JsonObject) this.jsonObject.getObject(StringTable.STR_GLOBAL)) == null) {
      jsonObject3 = new JsonObject();
    }

    for (int index = 0; index < this.moduleManager.fastArrayList.getIndex(); index++) {
      ModuleFactory moduleFactory =
          (ModuleFactory) this.moduleManager.fastArrayList.getObject(index);

      for (int index2 = 0; index2 < moduleFactory.fastArrayList.getIndex(); index2++) {
        Setting setting;
        ProtectedString text =
            (setting = (Setting) moduleFactory.fastArrayList.getObject(index2))
                .getProtectedString5();
        if (setting.a_() && text != null) {
          JsonObject jsonObject4;
          if ((jsonObject4 = jsonObject3.appendProtectedString(text)) == null) {
            jsonObject4 = new JsonObject();
            jsonObject3.createObject(text, jsonObject4);
          }

          Object settingValue = setting.getObject();
          if (settingValue != null) {
            jsonObject4.createObject(setting.protectedString, settingValue);
          } else {
            jsonObject4.findObject(setting.protectedString);
          }
        }
      }
    }

    return jsonObject3;
  }

  public final void setString(String serverName) {
    for (CollectionPredicate entry : this.jsonObject2) {
      if (entry.object2 instanceof JsonObject profile) {
        JsonArray servers = (JsonArray) profile.getObject(StringTable.STR_SERVERS);
        if (servers != null) {
          for (int serverIndex = 0; serverIndex < servers.getIndex(); serverIndex++) {
            if (((ProtectedString) servers.getObject(serverIndex)).containsString(serverName)) {
              this.containsProtectedString((ProtectedString) entry.object);
              return;
            }
          }
        }
      }
    }
  }

  public final boolean matchesFastArrayList(FastArrayList fastArrayList) {
    if (fastArrayList.getIndex() != this.jsonObject2.getInt()) {
      return false;
    } else {
      for (int index = 0; index < fastArrayList.getIndex(); index++) {
        ProtectedString text = (ProtectedString) fastArrayList.getObject(index);
        if (this.jsonObject2.getObject(text) == null) {
          return false;
        }
      }

      FastArrayList fastArrayList2 = new FastArrayList(fastArrayList.getIndex());

      for (int index2 = 0; index2 < fastArrayList.getIndex(); index2++) {
        ProtectedString text2 = (ProtectedString) fastArrayList.getObject(index2);
        JsonObject jsonObject3 = (JsonObject) this.jsonObject2.findObject(text2);
        fastArrayList2.matchesObject(jsonObject3);
      }

      for (int index3 = 0; index3 < fastArrayList2.getIndex(); index3++) {
        JsonObject jsonObject4 = (JsonObject) fastArrayList2.getObject(index3);
        ProtectedString text3 = (ProtectedString) fastArrayList.getObject(index3);
        this.jsonObject2.createObject(text3, jsonObject4);
      }

      if (this.clickGuiConfigChangeAction != null) {
        ;
      }

      return true;
    }
  }

  public final boolean matchesProtectedString(ProtectedString text) {
    if ((JsonObject) this.jsonObject2.findObject(text) != null) {
      if (this.clickGuiConfigChangeAction != null) {
        this.clickGuiConfigChangeAction.setProtectedString(text);
      }

      if (text.matchesProtectedCharSeque(this.protectedString)) {
        byte byteValue = 0;
        Iterator iterator;
        if ((iterator = this.jsonObject2.iterator()).hasNext()) {
          CollectionPredicate item = (CollectionPredicate) iterator.next();
          this.containsProtectedString((ProtectedString) item.object);
          byteValue = 1;
        }

        if (byteValue == 0) {
          this.protectedString = null;
        }
      }

      return true;
    } else {
      return false;
    }
  }

  public final boolean matchesProtectedString(
      ProtectedString text, ProtectedString protectedString3) {
    if (this.jsonObject2.getObject(protectedString3) != null) {
      return false;
    } else if (this.jsonObject2.getObject(text) == null) {
      return false;
    } else {
      FastArrayList fastArrayList = new FastArrayList(this.jsonObject2.getInt());
      Iterator iterator = this.jsonObject2.iterator();

      while (iterator.hasNext()) {
        ProtectedString object;
        if ((object = (ProtectedString) ((CollectionPredicate) iterator.next()).object)
            .matchesProtectedCharSeque(text)) {
          object = protectedString3;
        }

        fastArrayList.matchesObject(object);
      }

      if (this.protectedString.matchesProtectedCharSeque(text)) {
        this.protectedString = protectedString3;
      }

      Object value = this.jsonObject2.findObject(text);
      this.jsonObject2.createObject(protectedString3, value);
      this.matchesFastArrayList(fastArrayList);
      if (this.clickGuiConfigChangeAction != null) {
        this.clickGuiConfigChangeAction.applyProtectedString(text, protectedString3);
      }

      return true;
    }
  }

  public final boolean matchesProfileDescriptor(ProfileDescriptor profileDescriptor) {
    JsonObject jsonObject3;
    if ((jsonObject3 = (JsonObject) this.jsonObject2.getObject(profileDescriptor.protectedString))
        == null) {
      return false;
    } else {
      JsonObject modules;
      if ((modules = (JsonObject) jsonObject3.getObject(StringTable.STR_MODULES)) == null) {
        modules = new JsonObject();
      }

      this.writeJsonObject(modules);
      jsonObject3.createObject(StringTable.STR_MODULES, modules);
      if (profileDescriptor.protectedStrings != null
          && profileDescriptor.protectedStrings.length > 0) {
        JsonArray jsonArray = new JsonArray();

        for (int protectedStringIndex = 0;
            protectedStringIndex < profileDescriptor.protectedStrings.length;
            protectedStringIndex++) {
          jsonArray.matchesObject(profileDescriptor.protectedStrings[protectedStringIndex]);
        }

        jsonObject3.createObject(StringTable.STR_SERVERS, jsonArray);
      } else {
        jsonObject3.findObject(StringTable.STR_SERVERS);
      }

      if (this.clickGuiConfigChangeAction != null) {
        ;
      }

      return true;
    }
  }

  public final boolean supportsProfileDescriptor(ProfileDescriptor profileDescriptor) {
    if (this.jsonObject2.getObject(profileDescriptor.protectedString) != null) {
      return false;
    } else {
      JsonObject modules;
      if ((modules = (JsonObject) this.jsonObject2.getObject(this.protectedString)) != null) {
        if ((modules = (JsonObject) modules.getObject(StringTable.STR_MODULES)) == null) {
          modules = new JsonObject();
        } else {
          modules = modules.configure();
        }
      } else {
        modules = new JsonObject();
      }

      this.writeJsonObject(modules);
      JsonObject jsonObject3;
      (jsonObject3 = new JsonObject()).createObject(StringTable.STR_MODULES, modules);
      if (profileDescriptor.protectedStrings != null
          && profileDescriptor.protectedStrings.length > 0) {
        JsonArray jsonArray = new JsonArray();

        for (int protectedStringIndex = 0;
            protectedStringIndex < profileDescriptor.protectedStrings.length;
            protectedStringIndex++) {
          jsonArray.matchesObject(profileDescriptor.protectedStrings[protectedStringIndex]);
        }

        jsonObject3.createObject(StringTable.STR_SERVERS, jsonArray);
      }

      this.jsonObject2.createObject(profileDescriptor.protectedString, jsonObject3);
      if (this.clickGuiConfigChangeAction != null) {
        this.clickGuiConfigChangeAction.setProfileDescriptor(profileDescriptor);
      }

      return true;
    }
  }

  public final synchronized void refresh() {
    if (this.jsonObject2 != null && this.protectedString != null) {
      Object profile;
      if ((profile = this.jsonObject2.getObject(this.protectedString)) == null
          || !(profile instanceof JsonObject)) {
        profile = new JsonObject();
      }

      profile = (JsonObject) profile;
      ClientLog.setProtectedCharSeque(StringTable.STR_APPLY_MODULES);
      this.setJsonObject((JsonObject) profile);
      JsonObject jsonObject3;
      if ((jsonObject3 = (JsonObject) this.jsonObject.getObject(StringTable.STR_GUI3)) != null) {
        ClientLog.setProtectedCharSeque(StringTable.protectedString8);
        this.moduleManager.clickGui.setJsonObject(jsonObject3);
      }

      ClientLog.setProtectedCharSeque(StringTable.STR_APPLY_SELF_DESTRUCT);
      if ((jsonObject3 = (JsonObject) this.jsonObject.getObject(StringTable.STR_SELFDESTRUCT))
          != null) {
        Object value = jsonObject3.getObject(StringTable.STR_REMOVELOADER);
        Object value2 = jsonObject3.getObject(StringTable.STR_REMOVEVERSION);
        Object value3 = jsonObject3.getObject(StringTable.STR_REMOVEFROMMODLIST);
        Object value4 = jsonObject3.getObject(StringTable.STR_REMOVEMOD);
        Object value5 = jsonObject3.getObject(StringTable.STR_REMOVECONFIG);
        jsonObject3.getObject(StringTable.STR_CLEAREXPLORER);
        Object value6 = jsonObject3.getObject(StringTable.STR_CLEARDCOMLAUNCH);
        Object value7 = jsonObject3.getObject(StringTable.STR_CLEARPCASVC);
        Object value8 = jsonObject3.getObject(StringTable.STR_CLEARDIAGTRACK);
        Object value9 = jsonObject3.getObject(StringTable.STR_CLEARWINMGMT);
        Object value10 = jsonObject3.getObject(StringTable.STR_UNINJECT);
        Object value11 = jsonObject3.getObject(StringTable.STR_KEYBIND);
        Object number = jsonObject3.getObject(StringTable.STR_MODE2);
        if (value != null) {
          this.moduleManager.doomsDay.doomsdayResourceUrlHelper.active = (value == Boolean.TRUE);
        }

        if (value2 != null) {
          this.moduleManager.doomsDay.doomsdayResourceUrlHelper.enabled = (value == Boolean.TRUE);
        }

        if (value3 != null) {
          this.moduleManager.doomsDay.doomsdayResourceUrlHelper.visible = (value3 == Boolean.TRUE);
        }

        if (value4 != null) {
          this.moduleManager.doomsDay.doomsdayResourceUrlHelper.initialized =
              (value4 == Boolean.TRUE);
        }

        if (value6 != null) {
          this.moduleManager.doomsDay.doomsdayResourceUrlHelper.ready = (value6 == Boolean.TRUE);
        }

        if (value7 != null) {
          this.moduleManager.doomsDay.doomsdayResourceUrlHelper.cancelled =
              (value7 == Boolean.TRUE);
        }

        if (value8 != null) {
          this.moduleManager.doomsDay.doomsdayResourceUrlHelper.dirty = (value8 == Boolean.TRUE);
        }

        if (value9 != null) {
          this.moduleManager.doomsDay.doomsdayResourceUrlHelper.focused = (value9 == Boolean.TRUE);
        }

        if (value5 != null) {
          this.moduleManager.doomsDay.doomsdayResourceUrlHelper.running = (value5 == Boolean.TRUE);
        }

        if (value10 != null) {
          if (value10 == Boolean.TRUE) {
            this.moduleManager.doomsDay.doomsdayResourceUrlHelper.index = 0;
          } else {
            this.moduleManager.doomsDay.doomsdayResourceUrlHelper.index = 2;
          }

          jsonObject3.findObject(StringTable.STR_UNINJECT);
        }

        if (number != null && number instanceof Number) {
          this.moduleManager.doomsDay.doomsdayResourceUrlHelper.index =
              ((Number) number).intValue();
        }

        if (value11 != null) {
          this.moduleManager.bindSetting.setObject(value11);
        }

        if (this.moduleManager.clickGui != null) {
          this.moduleManager.clickGui.execute2();
        }
      }

      ClientLog.setProtectedCharSeque(StringTable.STR_APPLY_FRIEND);
      profile = this;
      if ((jsonObject3 = (JsonObject) this.jsonObject.getObject(StringTable.STR_FRIENDS)) != null) {
        this.moduleManager.friendManager.caseInsensitiveMap.execute();
        Iterator iterator = jsonObject3.iterator();

        while (iterator.hasNext()) {
          CollectionPredicate item;
          if ((item = (CollectionPredicate) iterator.next()).object != null
              && item.object2 instanceof ProtectedString) {
            ((ProfileManager) profile)
                .moduleManager.friendManager.matchesProtectedString(
                    (ProtectedString) item.object, (ProtectedString) item.object2);
          }
        }
      }

      ClientLog.setProtectedCharSeque(StringTable.STR_APPLIED);
    }
  }

  public final JsonObject readJsonObject() {
    return (JsonObject) this.jsonObject.getObject(StringTable.STR_GUI3);
  }

  public final ProtectedString getProtectedString() {
    return this.protectedString;
  }

  public final boolean supportsProtectedString(ProtectedString text) {
    Object jsonObject3;
    if ((jsonObject3 = this.jsonObject.getObject(StringTable.STR_CONFIGS)) != null
        && jsonObject3 instanceof JsonObject) {
      if ((jsonObject3 = ((JsonObject) jsonObject3).getObject(StringTable.STR_DATA)) != null
          && jsonObject3 instanceof JsonObject) {
        return (((JsonObject) jsonObject3).getObject(text) != null);
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  public final boolean containsProtectedString(ProtectedString protectedString3) {
    JsonObject jsonObject22 = this.jsonObject2;
    JsonObject jsonObject3;
    if ((jsonObject3 = (JsonObject) this.jsonObject2.getObject(this.protectedString)) != null) {
      JsonObject modules;
      if ((modules = (JsonObject) jsonObject3.getObject(StringTable.STR_MODULES)) == null) {
        modules = new JsonObject();
      }

      this.writeJsonObject(modules);
      jsonObject3.createObject(StringTable.STR_MODULES, modules);
    }

    jsonObject22.createObject(this.protectedString, jsonObject3);
    Object profile;
    if ((profile = jsonObject22.getObject(protectedString3)) != null
        && profile instanceof JsonObject) {
      this.protectedString = protectedString3;
      ((JsonObject) this.jsonObject.getObject(StringTable.STR_CONFIGS))
          .createObject(StringTable.STR_SELECTED, this.protectedString);
      this.setJsonObject((JsonObject) profile);
      this.execute();
      return true;
    } else {
      return false;
    }
  }

  public final JsonObject buildJsonObject() {
    JsonObject jsonObject3;
    if ((jsonObject3 = (JsonObject) this.jsonObject2.getObject(this.protectedString)) != null) {
      JsonObject modules;
      if ((modules = (JsonObject) jsonObject3.getObject(StringTable.STR_MODULES)) == null) {
        modules = new JsonObject();
      }

      this.writeJsonObject(modules);
      jsonObject3.createObject(StringTable.STR_MODULES, modules);
    } else {
      ClientLog.setProtectedCharSeque(StringTable.STR_WTF_CONFIGSDATA_GET_THIS_SELECTEDC);
    }

    this.jsonObject.createObject(StringTable.STR_GUI3, this.moduleManager.clickGui.getJsonObject());
    this.jsonObject.createObject(StringTable.STR_SELFDESTRUCT, this.getJsonObject2());
    this.jsonObject.createObject(StringTable.STR_FRIENDS, this.computeJsonObject());
    this.jsonObject.createObject(StringTable.STR_GLOBAL, this.getJsonObject());
    return this.jsonObject;
  }

  public final boolean matchesJsonObject(
      JsonObject jsonObject3, ProtectedString text, int intValue, int intValue2, boolean flag) {
    if (this.supportsProtectedString(text)) {
      return false;
    } else {
      KeyNameRegistry keyNameRegistry =
          this.moduleManager.clickGui.keybindSetting.getKeyNameRegistry();
      KeyNameRegistry keyNameRegistry2 =
          this.moduleManager.terminal.keybindSetting.getKeyNameRegistry();
      JsonObject jsonObject4 = (JsonObject) jsonObject3.getObject(StringTable.STR_MODULES);
      if (intValue == 0) {
        JsonObject jsonObject5 = jsonObject4;
        ProfileManager profileManager = this;

        for (int index = 0;
            index < profileManager.moduleManager.fastArrayList.getIndex();
            index++) {
          ModuleFactory moduleFactory =
              (ModuleFactory) profileManager.moduleManager.fastArrayList.getObject(index);
          Object jsonObject6;
          JsonObject jsonObject7;
          if ((jsonObject6 = jsonObject5.getObject(moduleFactory.protectedString)) != null
              && jsonObject6 instanceof JsonObject) {
            jsonObject7 = (JsonObject) jsonObject6;
          } else {
            jsonObject7 = new JsonObject();
          }

          if (moduleFactory.keybindSetting != null) {
            if ((jsonObject6 = moduleFactory.keybindSetting.getObject()) != null) {
              jsonObject7.createObject(StringTable.STR_KEYBIND2, jsonObject6);
            } else {
              jsonObject7.findObject(StringTable.STR_KEYBIND2);
            }
          }

          if (jsonObject7.getInt() > 0) {
            jsonObject5.createObject(moduleFactory.protectedString, jsonObject7);
          } else {
            jsonObject5.findObject(moduleFactory.protectedString);
          }
        }
      } else if (intValue == 1) {
        this.applyJsonObject(jsonObject4);
      } else if (intValue == 2) {
        JsonObject jsonObject8;
        if ((jsonObject8 =
                    (JsonObject) jsonObject4.getObject(this.moduleManager.clickGui.protectedString))
                == null
            && this.moduleManager.clickGui.protectedString2 != null) {
          jsonObject8 =
              (JsonObject) jsonObject4.getObject(this.moduleManager.clickGui.protectedString2);
        }

        if (jsonObject8 != null) {
          jsonObject8.createObject(
              StringTable.STR_KEYBIND2, this.moduleManager.clickGui.keybindSetting.getObject());
        }

        JsonObject jsonObject9;
        if ((jsonObject9 =
                (JsonObject) jsonObject4.getObject(this.moduleManager.terminal.protectedString))
            != null) {
          jsonObject9.createObject(
              StringTable.STR_KEYBIND2, this.moduleManager.terminal.keybindSetting.getObject());
        }
      }

      if (intValue2 == 0) {
        JsonObject jsonObject10 = jsonObject4;
        ProfileManager profileManager2 = this;

        for (int index2 = 0;
            index2 < profileManager2.moduleManager.fastArrayList.getIndex();
            index2++) {
          ModuleFactory moduleFactory2 =
              (ModuleFactory) profileManager2.moduleManager.fastArrayList.getObject(index2);
          Object jsonObject11;
          JsonObject jsonObject12;
          if ((jsonObject11 = jsonObject10.getObject(moduleFactory2.protectedString)) != null
              && jsonObject11 instanceof JsonObject) {
            jsonObject12 = (JsonObject) jsonObject11;
          } else {
            jsonObject12 = new JsonObject();
          }

          if (moduleFactory2.colorSetting != null) {
            if ((jsonObject11 = moduleFactory2.colorSetting.getObject()) != null) {
              jsonObject12.createObject(StringTable.protectedString128, jsonObject11);
            } else {
              jsonObject12.findObject(StringTable.protectedString128);
            }
          }

          if (jsonObject12.getInt() > 0) {
            jsonObject10.createObject(moduleFactory2.protectedString, jsonObject12);
          } else {
            jsonObject10.findObject(moduleFactory2.protectedString);
          }
        }
      } else if (intValue2 == 1) {
        this.onJsonObject(jsonObject4);
      }

      JsonObject jsonObject13 = jsonObject4;

      try {
        Object jsonObject14;
        if ((jsonObject14 = jsonObject13.getObject(StringTable.STR_GUI)) instanceof JsonObject) {
          JsonObject jsonObject15;
          Iterator iterator = (jsonObject15 = (JsonObject) jsonObject14).configure().iterator();

          while (iterator.hasNext()) {
            CollectionPredicate item;
            if (((ProtectedString) (item = (CollectionPredicate) iterator.next()).object)
                .containsProtectedString(StringTable.STR_COLOR)) {
              jsonObject15.findObject(item.object);
            }
          }
        }
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
      }

      if (!flag) {
        jsonObject3.findObject(StringTable.STR_SERVERS);
      }

      this.jsonObject2.createObject(text, jsonObject3);
      if (this.clickGuiConfigChangeAction != null) {
        this.clickGuiConfigChangeAction.setProfileDescriptor(this.getProfileDescriptor(text));
      }

      this.moduleManager.clickGui.keybindSetting.setKeyNameRegistry(keyNameRegistry);
      this.moduleManager.terminal.keybindSetting.setKeyNameRegistry(keyNameRegistry2);
      return true;
    }
  }

  public final JsonObject createJsonObject(
      ProtectedString text, ProtectedString text2, boolean flag, boolean flag2, boolean flag3) {
    JsonObject jsonObject3 = new JsonObject();
    JsonObject jsonObject4;
    JsonObject modules =
        ((JsonObject)
                (jsonObject4 = (JsonObject) this.jsonObject2.getObject(text))
                    .getObject(StringTable.STR_MODULES))
            .configure();
    if (text.matchesProtectedCharSeque(this.protectedString)) {
      this.writeJsonObject(modules);
    }

    if (!flag) {
      this.applyJsonObject(modules);
    }

    if (!flag2) {
      this.onJsonObject(modules);
    }

    jsonObject3.createObject(StringTable.STR_MODULES, modules);
    JsonArray jsonArray;
    if (flag3 && (jsonArray = (JsonArray) jsonObject4.getObject(StringTable.STR_SERVERS)) != null) {
      jsonObject3.createObject(StringTable.STR_SERVERS, jsonArray.configure());
    }

    JsonObject jsonObject5;
    (jsonObject5 = new JsonObject()).createObject(text2, jsonObject3);
    return jsonObject5;
  }

  public final boolean matchesJsonObject(JsonObject jsonObject3) {
    Iterator iterator = jsonObject3.iterator();

    while (iterator.hasNext()) {
      CollectionPredicate item;
      if (!((ProtectedString) (item = (CollectionPredicate) iterator.next()).object)
              .matchesProtectedCharSeque(this.moduleManager.terminal.protectedString)
          && !((ProtectedString) item.object)
              .matchesProtectedCharSeque(this.moduleManager.clickGui.protectedString)
          && ((JsonObject) item.object2).getObject(StringTable.STR_KEYBIND2) != null) {
        return true;
      }
    }

    return false;
  }

  public final boolean checkProtectedString(ProtectedString text) {
    if (text.matchesProtectedCharSeque(this.protectedString)) {
      for (int index = 0; index < this.moduleManager.fastArrayList.getIndex(); index++) {
        Setting setting;
        if ((setting =
                    ((ModuleFactory) this.moduleManager.fastArrayList.getObject(index))
                        .getSetting(StringTable.protectedString128))
                != null
            && setting.getObject() != null) {
          return true;
        }
      }
    } else {
      Object jsonObject3;
      JsonObject jsonObject4;
      if ((jsonObject3 = this.jsonObject2.getObject(text)) != null
          && jsonObject3 instanceof JsonObject
          && (jsonObject4 =
                  (JsonObject) ((JsonObject) jsonObject3).getObject(StringTable.STR_MODULES))
              != null) {
        Iterator iterator = jsonObject4.iterator();

        while (iterator.hasNext()) {
          if (((JsonObject) ((CollectionPredicate) iterator.next()).object2)
                  .getObject(StringTable.protectedString128)
              != null) {
            return true;
          }
        }
      }
    }

    return false;
  }

  private JsonObject createJsonObject() {
    if (this.moduleManager.doomsDay.directoryWatcher == null) {
      return new JsonObject();
    } else if (!this.moduleManager.doomsDay.directoryWatcher.matchesProtectedString(
        StringTable.STR_CFG_JSON)) {
      JsonObject jsonObject3;
      (jsonObject3 = new JsonObject()).createObject(StringTable.STR_VERSION2, StringTable.STR_1_1);
      JsonObject jsonObject4 = new JsonObject();
      jsonObject3.createObject(StringTable.STR_CONFIGS, jsonObject4);
      jsonObject4.createObject(StringTable.STR_SELECTED, StringTable.STR_DEFAULT2);
      JsonObject jsonObject5 = null;
      byte[] bytes;
      if ((bytes =
              this.moduleManager.doomsDay.directoryWatcher.getByteArray(
                  StringTable.STR_CONFIG_JSON))
          != null) {
        try {
          ProtectedString text = new ProtectedString(bytes);
          UnsafeMemory.setByteArray(bytes);
          (jsonObject5 = (JsonObject) new JsonParser().getObject(text))
              .findObject(StringTable.STR_VERSION3);
        } catch (Exception exception) {
          ClientLog.applyThrowable(exception);
        }
      }

      if (jsonObject5 == null) {
        jsonObject5 = new JsonObject();
      }

      JsonObject jsonObject6 = new JsonObject();
      jsonObject4.createObject(StringTable.STR_DATA, jsonObject6);
      jsonObject6.createObject(StringTable.STR_DEFAULT2, jsonObject5);
      if ((jsonObject4 = (JsonObject) jsonObject5.getObject(StringTable.STR_MODULES2)) == null) {
        jsonObject4 = new JsonObject();
        jsonObject5.createObject(StringTable.STR_MODULES, jsonObject4);
      }

      if ((JsonObject) jsonObject5.getObject(StringTable.STR_MACROS) == null) {
        JsonObject jsonObject7 = new JsonObject();
        jsonObject5.createObject(StringTable.STR_MACROS, jsonObject7);
      }

      if (this.moduleManager.xray != null) {
        if ((jsonObject4 = (JsonObject) jsonObject4.getObject(StringTable.STR_XRAY)) == null) {
          jsonObject4 = new JsonObject();
          jsonObject5.createObject(StringTable.STR_XRAY, jsonObject4);
        }

        byte[] bytes2 = null;
        MinecraftVersion minecraftVersion =
            this.moduleManager.doomsDay.clientState.minecraftVersion;
        ProtectedString xrayAfter113Json;
        if (this.moduleManager.doomsDay.clientState.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_13)) {
          xrayAfter113Json = StringTable.STR_XRAY_AFTER_1_13_JSON;
        } else {
          xrayAfter113Json = StringTable.STR_XRAY_BEFORE_1_13_JSON;
        }

        if (this.moduleManager.doomsDay.directoryWatcher.matchesProtectedString(xrayAfter113Json)) {
          bytes2 = this.moduleManager.doomsDay.directoryWatcher.getByteArray(xrayAfter113Json);
        } else {
          ProtectedString xrayAfter113Json2;
          if (!minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_13)) {
            xrayAfter113Json2 = StringTable.STR_XRAY_AFTER_1_13_JSON;
          } else {
            xrayAfter113Json2 = StringTable.STR_XRAY_BEFORE_1_13_JSON;
          }

          if (this.moduleManager.doomsDay.directoryWatcher.matchesProtectedString(
              xrayAfter113Json2)) {
            bytes2 = this.moduleManager.doomsDay.directoryWatcher.getByteArray(xrayAfter113Json2);
          }
        }

        if (bytes2 != null) {
          this.enabled = true;

          try {
            ProtectedString text2 = new ProtectedString(bytes2);
            UnsafeMemory.setByteArray(bytes2);
            jsonObject5 = (JsonObject) new JsonParser().getObject(text2);
            jsonObject4.createObject(
                StringTable.STR_BLOCKS, jsonObject5.getObject(StringTable.STR_BLOCKS));
          } catch (Exception exception2) {
            ClientLog.applyThrowable(exception2);
          }
        }
      }

      try {
        byte[] bytes3;
        if ((bytes3 =
                this.moduleManager.doomsDay.directoryWatcher.getByteArray(StringTable.STR_GUI_JSON))
            != null) {
          ProtectedString text3 = new ProtectedString(bytes3);
          UnsafeMemory.setByteArray(bytes3);
          JsonObject jsonObject8 = (JsonObject) new JsonParser().getObject(text3);
          jsonObject3.createObject(StringTable.STR_GUI3, jsonObject8);
        }
      } catch (Exception exception3) {
        ClientLog.applyThrowable(exception3);
      }

      return jsonObject3;
    } else {
      byte[] bytes4;
      if ((bytes4 =
              this.moduleManager.doomsDay.directoryWatcher.getByteArray(StringTable.STR_CFG_JSON))
          != null) {
        try {
          ProtectedString text4 = new ProtectedString(bytes4);
          UnsafeMemory.setByteArray(bytes4);
          return (JsonObject) new JsonParser().getObject(text4);
        } catch (Throwable exception4) {
          ClientLog.applyThrowable(exception4);
        }
      }

      return new JsonObject();
    }
  }

  private void tick() {
    for (int index = 0; index < this.moduleManager.fastArrayList.getIndex(); index++) {
      ModuleFactory moduleFactory =
          (ModuleFactory) this.moduleManager.fastArrayList.getObject(index);
      ModuleFactory moduleFactory2 = moduleFactory;
      JsonObject jsonObject3 = (JsonObject) this.jsonObject.getObject(StringTable.STR_GLOBAL);

      for (int index2 = 0; index2 < moduleFactory2.fastArrayList.getIndex(); index2++) {
        Setting setting;
        ProtectedString text;
        JsonObject jsonObject4;
        if ((text =
                    (setting = (Setting) moduleFactory2.fastArrayList.getObject(index2))
                        .getProtectedString5())
                != null
            && (jsonObject4 = jsonObject3.appendProtectedString(text)) != null) {
          Object settingValue = jsonObject4.getObject(setting.protectedString);
          if (settingValue == null) {
            setting.update();
          } else {
            setting.setObject(settingValue);
          }
        }
      }
    }
  }

  private void setJsonObject(JsonObject profile) {
    long configHash = 31L;
    try {
      JsonObject modules = (JsonObject) profile.getObject(StringTable.STR_MODULES);
      if (modules != null) {
        for (int moduleIndex = 0;
            moduleIndex < this.moduleManager.fastArrayList.getIndex();
            moduleIndex++) {
          ModuleFactory module =
              (ModuleFactory) this.moduleManager.fastArrayList.getObject(moduleIndex);
          JsonObject moduleConfig = (JsonObject) modules.getObject(module.protectedString);
          if (moduleConfig == null && module.protectedString2 != null) {
            moduleConfig = (JsonObject) modules.getObject(module.protectedString2);
          }
          if (moduleConfig == null) {
            module.setBoolean(module.canRun());
            for (int settingIndex = 0;
                settingIndex < module.fastArrayList.getIndex();
                settingIndex++) {
              Setting setting = (Setting) module.fastArrayList.getObject(settingIndex);
              if (setting.getProtectedString5() == null) {
                setting.update();
              }
            }
            continue;
          }
          Object enabledValue = moduleConfig.getObject(StringTable.STR_ENABLED);
          if (enabledValue instanceof Boolean enabled) {
            if (module != this.moduleManager.clickGui
                && module != this.moduleManager.terminal
                && module != this.moduleManager.blink) {
              module.setBoolean(enabled);
            }
            if (enabled) {
              configHash = 31L * configHash + moduleIndex;
            }
          } else {
            module.setBoolean(module.canRun());
          }
          for (int settingIndex = 0;
              settingIndex < module.fastArrayList.getIndex();
              settingIndex++) {
            Setting setting = (Setting) module.fastArrayList.getObject(settingIndex);
            KeyNameRegistry configuredKey;
            if (module == this.moduleManager.clickGui
                && (configuredKey = this.moduleManager.doomsDay.clientConfig.getKeyNameRegistry())
                    != null
                && setting == module.keybindSetting) {
              module.keybindSetting.setKeyNameRegistry(configuredKey);
            } else if (this.moduleManager.doomsDay.clientConfig.isVisible()
                && (module == this.moduleManager.clickGui || module == this.moduleManager.terminal)
                && setting == module.keybindSetting) {
              setting.update();
            } else if ((!this.moduleManager.doomsDay.clientConfig.isExpanded()
                    || module != this.moduleManager.renderSettings
                    || !this.moduleManager.renderSettings.supportsSetting(setting))
                && setting.getProtectedString5() == null) {
              Object settingValue = moduleConfig.getObject(setting.protectedString);
              if (settingValue == null) {
                setting.update();
              } else {
                setting.setObject(settingValue);
              }
              if (setting instanceof BooleanSetting && ((BooleanSetting) setting).isActive()) {
                configHash = 31L * configHash + setting.protectedString.readInt();
              }
              if (setting == module.keybindSetting
                  && module.keybindSetting.getKeyNameRegistry() != null) {
                configHash = 31L * configHash + module.keybindSetting.getKeyNameRegistry().index;
              }
            }
          }
        }
      }
    } catch (Throwable failure) {
      ClientLog.applyThrowable(failure);
    }
    this.tick();
    if (address == 0L && this.moduleManager.doomsDay.constantTimeEquals != null) {
      address = configHash;
      ClientLog.setProtectedCharSeque(
          new ProtectedStringBuilder(StringTable.STR_CONFIGDATAHASH).withLong(address));
      ClientDiagnosticsRunner.timestamp = address;
      ClientDiagnosticsRunner.clientDiagnosticsRunner.refresh();
    }
  }

  public final ProfileDescriptor getProfileDescriptor(ProtectedString protectedString3) {
    JsonObject jsonObject3;
    if ((jsonObject3 = (JsonObject) this.jsonObject2.getObject(protectedString3)) == null) {
      return null;
    } else {
      ProfileDescriptor profileDescriptor;
      (profileDescriptor = new ProfileDescriptor()).protectedString = protectedString3;
      JsonArray jsonArray;
      if ((jsonArray = (JsonArray) jsonObject3.getObject(StringTable.STR_SERVERS)) != null) {
        profileDescriptor.protectedStrings = new ProtectedString[jsonArray.getIndex()];

        for (int protectedStringIndex = 0;
            protectedStringIndex < profileDescriptor.protectedStrings.length;
            protectedStringIndex++) {
          profileDescriptor.protectedStrings[protectedStringIndex] =
              (ProtectedString) jsonArray.getObject(protectedStringIndex);
        }
      }

      return profileDescriptor;
    }
  }

  public final FastArrayList getFastArrayList() {
    JsonObject jsonObject3 =
        (JsonObject)
            ((JsonObject) this.jsonObject.getObject(StringTable.STR_CONFIGS))
                .getObject(StringTable.STR_DATA);
    FastArrayList fastArrayList = new FastArrayList();
    Iterator iterator = jsonObject3.iterator();

    while (iterator.hasNext()) {
      CollectionPredicate item;
      if ((item = (CollectionPredicate) iterator.next()).object != null && item.object2 != null) {
        JsonObject object2 = (JsonObject) item.object2;
        ProfileDescriptor profileDescriptor;
        (profileDescriptor = new ProfileDescriptor()).protectedString =
            (ProtectedString) item.object;
        JsonArray jsonArray;
        if ((jsonArray = (JsonArray) object2.getObject(StringTable.STR_SERVERS)) != null) {
          profileDescriptor.protectedStrings = new ProtectedString[jsonArray.getIndex()];

          for (int protectedStringIndex = 0;
              protectedStringIndex < profileDescriptor.protectedStrings.length;
              protectedStringIndex++) {
            profileDescriptor.protectedStrings[protectedStringIndex] =
                (ProtectedString) jsonArray.getObject(protectedStringIndex);
          }
        }

        fastArrayList.matchesObject(profileDescriptor);
      }
    }

    return fastArrayList;
  }

  private JsonObject computeJsonObject() {
    JsonObject jsonObject3 = new JsonObject();
    Iterator iterator = this.moduleManager.friendManager.caseInsensitiveMap.iterator();

    while (iterator.hasNext()) {
      CollectionPredicate item;
      if ((item = (CollectionPredicate) iterator.next()).object != null) {
        jsonObject3.createObject(item.object, item.object2);
      }
    }

    return jsonObject3;
  }

  private JsonObject getJsonObject2() {
    JsonObject jsonObject22;
    (jsonObject22 = new JsonObject())
        .createObject(
            StringTable.STR_REMOVELOADER,
            this.moduleManager.doomsDay.doomsdayResourceUrlHelper.active);
    jsonObject22.createObject(
        StringTable.STR_REMOVEVERSION,
        this.moduleManager.doomsDay.doomsdayResourceUrlHelper.enabled);
    jsonObject22.createObject(
        StringTable.STR_REMOVEFROMMODLIST,
        this.moduleManager.doomsDay.doomsdayResourceUrlHelper.visible);
    jsonObject22.createObject(
        StringTable.STR_REMOVECONFIG,
        this.moduleManager.doomsDay.doomsdayResourceUrlHelper.running);
    jsonObject22.createObject(
        StringTable.STR_CLEAREXPLORER,
        this.moduleManager.doomsDay.doomsdayResourceUrlHelper.loaded);
    jsonObject22.createObject(
        StringTable.STR_CLEARDCOMLAUNCH,
        this.moduleManager.doomsDay.doomsdayResourceUrlHelper.ready);
    jsonObject22.createObject(
        StringTable.STR_CLEARDIAGTRACK,
        this.moduleManager.doomsDay.doomsdayResourceUrlHelper.dirty);
    jsonObject22.createObject(
        StringTable.STR_CLEARPCASVC,
        this.moduleManager.doomsDay.doomsdayResourceUrlHelper.cancelled);
    jsonObject22.createObject(
        StringTable.STR_CLEARWINMGMT,
        this.moduleManager.doomsDay.doomsdayResourceUrlHelper.focused);
    jsonObject22.createObject(
        StringTable.STR_KEYBIND, this.moduleManager.bindSetting.readProtectedString());
    jsonObject22.createObject(
        StringTable.STR_MODE2, this.moduleManager.doomsDay.doomsdayResourceUrlHelper.index);
    return jsonObject22;
  }

  private void applyJsonObject(JsonObject jsonObject3) {
    Iterator iterator = jsonObject3.iterator();

    while (iterator.hasNext()) {
      CollectionPredicate item;
      if ((item = (CollectionPredicate) iterator.next()).object2 instanceof JsonObject) {
        ((JsonObject) item.object2).findObject(StringTable.STR_KEYBIND2);
      }
    }
  }

  private void onJsonObject(JsonObject jsonObject3) {
    Iterator iterator = jsonObject3.iterator();

    while (iterator.hasNext()) {
      CollectionPredicate item;
      if ((item = (CollectionPredicate) iterator.next()).object2 instanceof JsonObject) {
        ((JsonObject) item.object2).findObject(StringTable.protectedString128);
      }
    }
  }

  private void writeJsonObject(JsonObject modules) {
    for (int moduleIndex = 0;
        moduleIndex < this.moduleManager.fastArrayList.getIndex();
        moduleIndex++) {
      ModuleFactory module =
          (ModuleFactory) this.moduleManager.fastArrayList.getObject(moduleIndex);
      Object value = modules.getObject(module.protectedString);
      if (value == null) {
        value = modules.getObject(module.protectedString2);
      }
      JsonObject moduleConfig = value instanceof JsonObject ? (JsonObject) value : new JsonObject();
      if (module.protectedString2 != null) {
        modules.findObject(module.protectedString2);
      }
      if (module == this.moduleManager.clickGui
          || module == this.moduleManager.terminal
          || module == this.moduleManager.blink) {
        moduleConfig.createObject(StringTable.STR_ENABLED, Boolean.FALSE);
      } else if (module.initialized != module.canRun()) {
        moduleConfig.createObject(StringTable.STR_ENABLED, module.initialized);
      } else {
        moduleConfig.findObject(StringTable.STR_ENABLED);
      }
      for (int settingIndex = 0; settingIndex < module.fastArrayList.getIndex(); settingIndex++) {
        Setting setting = (Setting) module.fastArrayList.getObject(settingIndex);
        if (setting.a_() && setting.getProtectedString5() == null) {
          Object settingValue = setting.getObject();
          if (settingValue != null) {
            moduleConfig.createObject(setting.protectedString, settingValue);
          } else {
            moduleConfig.findObject(setting.protectedString);
          }
        }
      }
      if (moduleConfig.getInt() > 0) {
        modules.createObject(module.protectedString, moduleConfig);
      } else {
        modules.findObject(module.protectedString);
      }
    }
  }
}
