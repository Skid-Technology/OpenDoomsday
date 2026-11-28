package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.Command;
import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.mc.render.Vec3d;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.render.RenderHelper;
import com.doomsdayclient.render.mesh.WorldRenderSubscriber;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;

public final class GpsCommand extends Command implements WorldRenderSubscriber {
  private FastArrayList fastArrayList = new FastArrayList();

  public GpsCommand() {
    super.protectedStrings = new ProtectedString[] {StringTable.STR_GPS};
    super.protectedString = StringTable.STR_DRAW_A_LINE_TO_THE_COORDINATE;
  }

  @Override
  public final boolean matchesProtectedStringArray(
      ProtectedString[] texts, CommandSender commandSender) {
    if (texts.length <= 1) {
      commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_VALID_USAGE);
      commandSender.setProtectedCharSeque(StringTable.STR_GPS_X_Y_Z);
      commandSender.setProtectedCharSeque(StringTable.STR_GPS_CLEAR);
      return true;
    } else if (texts.length == 2) {
      if (StringTable.STR_CLEAR2.checkProtectedString(texts[1])) {
        commandSender.setProtectedCharSeque(StringTable.STR_GPS_CLEARED);
        this.fastArrayList.update();
        return false;
      } else {
        commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_VALID_USAGE);
        commandSender.setProtectedCharSeque(StringTable.STR_GPS_X_Y_Z);
        commandSender.setProtectedCharSeque(StringTable.STR_GPS_CLEAR);
        return true;
      }
    } else if (texts.length == 4) {
      try {
        int intValue = NumberParser.getInt(texts[1]);
        int intValue2 = NumberParser.getInt(texts[2]);
        int intValue3 = NumberParser.getInt(texts[3]);
        Vec3d vec3d = new Vec3d(intValue + 0.5, intValue2 + 0.5, intValue3 + 0.5);
        if (this.fastArrayList.supportsObject(vec3d)) {
          commandSender.setProtectedCharSeque(
              new ProtectedStringBuilder(StringTable.STR_POINT)
                  .appendInt(intValue)
                  .appendProtectedCharSeque(StringTable.STR_COMMA_SPACE)
                  .appendInt(intValue2)
                  .appendProtectedCharSeque(StringTable.STR_COMMA_SPACE)
                  .appendInt(intValue3)
                  .appendChar(']')
                  .appendProtectedCharSeque(StringTable.STR_ALREADY_EXISTS));
        } else {
          this.fastArrayList.matchesObject(vec3d);
          commandSender.setProtectedCharSeque(
              new ProtectedStringBuilder(StringTable.STR_ADDED_POINT)
                  .appendInt(intValue)
                  .appendProtectedCharSeque(StringTable.STR_COMMA_SPACE)
                  .appendInt(intValue2)
                  .appendProtectedCharSeque(StringTable.STR_COMMA_SPACE)
                  .appendInt(intValue3)
                  .appendChar(']'));
        }
      } catch (Throwable exception) {
        commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_VALID_USAGE);
        commandSender.setProtectedCharSeque(StringTable.STR_GPS_X_Y_Z);
      }

      return false;
    } else {
      commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_VALID_USAGE);
      commandSender.setProtectedCharSeque(StringTable.STR_GPS_X_Y_Z);
      commandSender.setProtectedCharSeque(StringTable.STR_GPS_CLEAR);
      return true;
    }
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_GPS;
  }

  @Override
  public final boolean isSupported() {
    return true;
  }

  @Override
  public final void onRenderHelper(RenderHelper renderHelper) {
    if (super.doomsDay.moduleManager != null) {
      if (super.doomsDay.moduleManager.minecraftBridge != null) {
        if (super.doomsDay.moduleManager.minecraftBridge.minecraftClientAccess != null) {
          if (super.doomsDay.moduleManager.minecraftBridge.minecraftClientAccess.readObject()
              != null) {
            if (this.fastArrayList.getIndex() != 0) {
              renderHelper.execute();
              float x = (float) RenderHelper.vec3d.x;
              float y = (float) RenderHelper.vec3d.y;
              float z = (float) RenderHelper.vec3d.z;

              for (int index = 0; index < this.fastArrayList.getIndex(); index++) {
                Vec3d vec3d;
                float floatValue =
                    (float)
                        ((vec3d = (Vec3d) this.fastArrayList.getObject(index)).x - RenderHelper.x);
                float y2 = (float) vec3d.y;
                float floatValue2 = (float) (vec3d.z - RenderHelper.z);
                renderHelper.applyFloat(floatValue, y2, floatValue2, x, y, z, -16711936);
                renderHelper.updateFloat(
                    floatValue - 0.5F,
                    y2 - 0.5F,
                    floatValue2 - 0.5F,
                    floatValue + 0.5F,
                    y2 + 0.5F,
                    floatValue2 + 0.5F,
                    -16711936);
              }

              renderHelper.setFloat(2.0F);
              renderHelper.dispatch();
              renderHelper.setBoolean(false);
              renderHelper.setFloat(1.0F);
            }
          }
        }
      }
    }
  }

  @Override
  public final void writeRenderHelper(RenderHelper renderHelper) {}

  @Override
  public final void applyRenderHelper(RenderHelper renderHelper) {}

  @Override
  public final void setRenderHelper(RenderHelper renderHelper) {}

  @Override
  public final void updateRenderHelper(RenderHelper renderHelper) {}

  @Override
  public final ModuleFactory configure() {
    return null;
  }
}
