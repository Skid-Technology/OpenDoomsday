package com.doomsdayclient.command;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.command.impl.BindCommand;
import com.doomsdayclient.command.impl.BindListCommand;
import com.doomsdayclient.command.impl.CenterCommand;
import com.doomsdayclient.command.impl.ChatCommand;
import com.doomsdayclient.command.impl.ClearCommand;
import com.doomsdayclient.command.impl.FriendCommand;
import com.doomsdayclient.command.impl.GpsCommand;
import com.doomsdayclient.command.impl.HClipCommand;
import com.doomsdayclient.command.impl.HelpCommand;
import com.doomsdayclient.command.impl.IntaveFixCommand;
import com.doomsdayclient.command.impl.ModCommand;
import com.doomsdayclient.command.impl.PlayerCommand;
import com.doomsdayclient.command.impl.ReloadCommand;
import com.doomsdayclient.command.impl.SelfDestructCommand;
import com.doomsdayclient.command.impl.SettingCommand;
import com.doomsdayclient.command.impl.ToggleCommand;
import com.doomsdayclient.command.impl.VClipCommand;
import com.doomsdayclient.command.impl.XrayCommand;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.CaseInsensitiveMap;
import com.doomsdayclient.util.collections.FastHashMap;

public class CommandManager {
  public DoomsDay doomsDay;
  private final FastHashMap fastHashMap = new FastHashMap();
  public final CaseInsensitiveMap caseInsensitiveMap = new CaseInsensitiveMap();
  public SelfDestructCommand selfDestructCommand;
  private ToggleCommand toggleCommand;
  public XrayCommand xrayCommand;
  public VClipCommand vClipCommand;
  public HClipCommand hClipCommand;
  private SettingCommand settingCommand;
  public CenterCommand centerCommand;
  private BindCommand bindCommand;
  private ClearCommand clearCommand;
  private HelpCommand helpCommand;
  private ReloadCommand reloadCommand;
  private FriendCommand friendCommand;
  private BindListCommand bindListCommand;
  public GpsCommand gpsCommand;
  private ModCommand modCommand;
  public ChatCommand chatCommand;
  public PlayerCommand playerCommand;
  private IntaveFixCommand intaveFixCommand;

  public CommandManager(DoomsDay doomsDay2) {
    this.doomsDay = doomsDay2;
    this.bindCommand = (BindCommand) this.getCommand(new BindCommand());
    this.clearCommand = (ClearCommand) this.getCommand(new ClearCommand());
    this.helpCommand = (HelpCommand) this.getCommand(new HelpCommand());
    this.reloadCommand = (ReloadCommand) this.getCommand(new ReloadCommand());
    this.bindListCommand = (BindListCommand) this.getCommand(new BindListCommand());
    this.selfDestructCommand = (SelfDestructCommand) this.getCommand(new SelfDestructCommand());
    this.friendCommand = (FriendCommand) this.getCommand(new FriendCommand());
    this.toggleCommand = (ToggleCommand) this.getCommand(new ToggleCommand());
    this.settingCommand = (SettingCommand) this.getCommand(new SettingCommand());
    this.gpsCommand = (GpsCommand) this.getCommand(new GpsCommand());
    this.modCommand = (ModCommand) this.getCommand(new ModCommand());
    this.intaveFixCommand = (IntaveFixCommand) this.getCommand(new IntaveFixCommand());
  }

  public final Command getCommand(ProtectedString text) {
    return (Command) this.fastHashMap.getObject(text);
  }

  public final Command getCommand(Command command) {
    if (command == null) {
      return null;
    } else {
      if (command.protectedStrings != null) {
        int protectedStringIndex = 0;

        for (int protectedStringIndex2 = 0;
            protectedStringIndex2 < command.protectedStrings.length;
            protectedStringIndex2++) {
          this.fastHashMap.createObject(command.protectedStrings[protectedStringIndex2], command);
          if (command.protectedStrings[protectedStringIndex2].getInt()
              > command.protectedStrings[protectedStringIndex].getInt()) {
            protectedStringIndex = protectedStringIndex2;
          }
        }

        this.caseInsensitiveMap.createObject(
            command.protectedStrings[protectedStringIndex], command);
      }

      command.doomsDay = this.doomsDay;
      return command;
    }
  }
}
