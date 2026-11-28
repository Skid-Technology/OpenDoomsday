package com.doomsdayclient.command.impl;

import com.doomsdayclient.command.Command;
import com.doomsdayclient.command.CommandSender;
import com.doomsdayclient.crypto.ConstantTimeEquals;
import com.doomsdayclient.module.ModuleFactory;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.setting.BooleanSetting;
import com.doomsdayclient.setting.DoubleSetting;
import com.doomsdayclient.setting.EmptySetting;
import com.doomsdayclient.setting.FloatSetting;
import com.doomsdayclient.setting.IntSetting;
import com.doomsdayclient.setting.ModeSetting;
import com.doomsdayclient.setting.PrecisionFloatSetting;
import com.doomsdayclient.setting.RangeIntSetting;
import com.doomsdayclient.setting.Setting;
import com.doomsdayclient.text.NumberParser;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;

public final class SettingCommand extends Command {
  public SettingCommand() {
    super.protectedStrings = new ProtectedString[] {StringTable.STR_S3};
    super.protectedString = StringTable.STR_SETTINGS_FOR_MODULE;
  }

  @Override
  public final boolean matchesConstantTimeEquals(ConstantTimeEquals constantTimeEquals) {
    return (constantTimeEquals != null);
  }

  @Override
  public final boolean matchesProtectedStringArray(
      ProtectedString[] texts, CommandSender commandSender) {
    if (texts.length < 2) {
      commandSender.setProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S_MODULE_NAME);
      return true;
    } else {
      ProtectedString text = texts[1];
      ModuleManager moduleManager = super.doomsDay.moduleManager;
      ModuleFactory candidate2 = null;
      for (int moduleIndex = 0;
          moduleIndex < moduleManager.fastArrayList.getIndex();
          moduleIndex++) {
        ModuleFactory candidate =
            (ModuleFactory) moduleManager.fastArrayList.getObject(moduleIndex);
        if (candidate.protectedString.matchesProtectedString(text)) {
          candidate2 = candidate;
          break;
        }
      }
      if (candidate2 == null) {
        commandSender.setProtectedCharSeque(StringTable.STR_MODULE_NOT_FOUND);
        return true;
      } else if (texts.length < 3) {
        ProtectedStringBuilder builder;
        (builder = new ProtectedStringBuilder())
            .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
        builder.appendProtectedCharSeque(candidate2.protectedString);
        builder.appendChar(' ');
        int count = 0;

        for (int index = candidate2.fastArrayList.getIndex(); count < index; count++) {
          builder.appendProtectedCharSeque(
              ((Setting) candidate2.fastArrayList.getObject(count)).protectedString);
          if (count < index - 1) {
            builder.appendChar(' ');
            builder.appendChar('/');
            builder.appendChar(' ');
          }
        }

        commandSender.setProtectedCharSeque(builder);
        return true;
      } else {
        try {
          int count2 = 0;

          for (int index2 = candidate2.fastArrayList.getIndex(); count2 < index2; count2++) {
            Setting doubleSetting;
            if ((doubleSetting = (Setting) candidate2.fastArrayList.getObject(count2))
                .protectedString.matchesProtectedString(texts[2])) {
              if (doubleSetting.getClass() == DoubleSetting.class) {
                DoubleSetting doubleSetting2 = (DoubleSetting) doubleSetting;
                ModuleFactory moduleFactory = candidate2;
                CommandSender commandSender2 = commandSender;
                ProtectedString[] texts2 = texts;
                if (texts.length < 4) {
                  ProtectedStringBuilder builder2;
                  (builder2 = new ProtectedStringBuilder())
                      .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                  builder2.appendProtectedCharSeque(candidate2.protectedString.append());
                  builder2.appendChar(' ');
                  builder2.appendProtectedCharSeque(doubleSetting2.protectedString);
                  builder2.appendProtectedCharSeque(StringTable.STR_NEW_VALUE);
                  commandSender.setProtectedCharSeque(builder2);
                } else if (texts[3].matchesProtectedString(StringTable.STR_GET3)) {
                  ProtectedStringBuilder builder3;
                  (builder3 = new ProtectedStringBuilder())
                      .appendProtectedCharSeque(candidate2.protectedString);
                  builder3.appendChar(' ');
                  builder3.appendProtectedCharSeque(doubleSetting2.protectedString);
                  builder3.appendProtectedCharSeque(StringTable.STR_IS);
                  builder3.appendDouble(doubleSetting2.getX());
                  commandSender.setProtectedCharSeque(builder3);
                } else if (texts[3].matchesProtectedString(StringTable.STR_SET)) {
                  try {
                    doubleSetting2.applyDouble(NumberParser.getDouble(texts2[4]), null);
                    ProtectedStringBuilder builder4;
                    (builder4 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(moduleFactory.protectedString);
                    builder4.appendChar(' ');
                    builder4.appendProtectedCharSeque(doubleSetting2.protectedString);
                    builder4.appendProtectedCharSeque(StringTable.STR_SET_TO);
                    builder4.appendDouble(doubleSetting2.getX());
                    commandSender2.setProtectedCharSeque(builder4);
                  } catch (Exception exception) {
                    ProtectedStringBuilder builder5;
                    (builder5 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                    builder5.appendProtectedCharSeque(candidate2.protectedString.append());
                    builder5.appendChar(' ');
                    builder5.appendProtectedCharSeque(doubleSetting2.protectedString);
                    builder5.appendProtectedCharSeque(StringTable.STR_NEW_VALUE);
                    commandSender.setProtectedCharSeque(builder5);
                  }
                } else {
                  try {
                    doubleSetting2.applyDouble(NumberParser.getDouble(texts2[3]), null);
                    ProtectedStringBuilder builder6;
                    (builder6 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(moduleFactory.protectedString);
                    builder6.appendChar(' ');
                    builder6.appendProtectedCharSeque(doubleSetting2.protectedString);
                    builder6.appendProtectedCharSeque(StringTable.STR_SET_TO);
                    builder6.appendDouble(doubleSetting2.getX());
                    commandSender2.setProtectedCharSeque(builder6);
                  } catch (Exception exception2) {
                    ProtectedStringBuilder builder7;
                    (builder7 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                    builder7.appendProtectedCharSeque(candidate2.protectedString.append());
                    builder7.appendChar(' ');
                    builder7.appendProtectedCharSeque(doubleSetting2.protectedString);
                    builder7.appendProtectedCharSeque(StringTable.STR_NEW_VALUE);
                    commandSender.setProtectedCharSeque(builder7);
                  }
                }
              } else if (doubleSetting.getClass() == IntSetting.class) {
                IntSetting intSetting = (IntSetting) doubleSetting;
                ModuleFactory moduleFactory2 = candidate2;
                CommandSender commandSender3 = commandSender;
                ProtectedString[] texts3 = texts;
                if (texts.length < 4) {
                  ProtectedStringBuilder builder8;
                  (builder8 = new ProtectedStringBuilder())
                      .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                  builder8.appendProtectedCharSeque(candidate2.protectedString.append());
                  builder8.appendChar(' ');
                  builder8.appendProtectedCharSeque(intSetting.protectedString);
                  builder8.appendProtectedCharSeque(StringTable.STR_NEW_VALUE);
                  commandSender.setProtectedCharSeque(builder8);
                } else if (texts[3].matchesProtectedString(StringTable.STR_GET3)) {
                  ProtectedStringBuilder builder9;
                  (builder9 = new ProtectedStringBuilder())
                      .appendProtectedCharSeque(candidate2.protectedString);
                  builder9.appendChar(' ');
                  builder9.appendProtectedCharSeque(intSetting.protectedString);
                  builder9.appendProtectedCharSeque(StringTable.STR_IS);
                  builder9.appendInt(intSetting.getIndex());
                  commandSender.setProtectedCharSeque(builder9);
                } else if (texts[3].matchesProtectedString(StringTable.STR_SET)) {
                  try {
                    intSetting.applyInt(NumberParser.getInt(texts3[4]), null);
                    ProtectedStringBuilder builder10;
                    (builder10 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(moduleFactory2.protectedString);
                    builder10.appendChar(' ');
                    builder10.appendProtectedCharSeque(intSetting.protectedString);
                    builder10.appendProtectedCharSeque(StringTable.STR_SET_TO);
                    builder10.appendInt(intSetting.getIndex());
                    commandSender3.setProtectedCharSeque(builder10);
                  } catch (Exception exception3) {
                    ProtectedStringBuilder builder11;
                    (builder11 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                    builder11.appendProtectedCharSeque(candidate2.protectedString.append());
                    builder11.appendChar(' ');
                    builder11.appendProtectedCharSeque(intSetting.protectedString);
                    builder11.appendProtectedCharSeque(StringTable.STR_NEW_VALUE);
                    commandSender.setProtectedCharSeque(builder11);
                  }
                } else {
                  try {
                    intSetting.applyInt(NumberParser.getInt(texts3[3]), null);
                    ProtectedStringBuilder builder12;
                    (builder12 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(moduleFactory2.protectedString);
                    builder12.appendChar(' ');
                    builder12.appendProtectedCharSeque(intSetting.protectedString);
                    builder12.appendProtectedCharSeque(StringTable.STR_SET_TO);
                    builder12.appendInt(intSetting.getIndex());
                    commandSender3.setProtectedCharSeque(builder12);
                  } catch (Exception exception4) {
                    ProtectedStringBuilder builder13;
                    (builder13 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                    builder13.appendProtectedCharSeque(candidate2.protectedString.append());
                    builder13.appendChar(' ');
                    builder13.appendProtectedCharSeque(intSetting.protectedString);
                    builder13.appendProtectedCharSeque(StringTable.STR_NEW_VALUE);
                    commandSender.setProtectedCharSeque(builder13);
                  }
                }
              } else if (doubleSetting.getClass() == FloatSetting.class) {
                FloatSetting floatSetting = (FloatSetting) doubleSetting;
                ModuleFactory moduleFactory3 = candidate2;
                CommandSender commandSender4 = commandSender;
                ProtectedString[] texts4 = texts;
                if (texts.length < 4) {
                  ProtectedStringBuilder builder14;
                  (builder14 = new ProtectedStringBuilder())
                      .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                  builder14.appendProtectedCharSeque(candidate2.protectedString.append());
                  builder14.appendChar(' ');
                  builder14.appendProtectedCharSeque(floatSetting.protectedString);
                  builder14.appendProtectedCharSeque(StringTable.STR_NEW_VALUE);
                  commandSender.setProtectedCharSeque(builder14);
                } else if (texts[3].matchesProtectedString(StringTable.STR_GET3)) {
                  ProtectedStringBuilder builder15;
                  (builder15 = new ProtectedStringBuilder())
                      .appendProtectedCharSeque(candidate2.protectedString);
                  builder15.appendChar(' ');
                  builder15.appendProtectedCharSeque(floatSetting.protectedString);
                  builder15.appendProtectedCharSeque(StringTable.STR_IS);
                  builder15.appendFloat(floatSetting.getX());
                  commandSender.setProtectedCharSeque(builder15);
                } else if (texts[3].matchesProtectedString(StringTable.STR_SET)) {
                  try {
                    floatSetting.applyFloat(NumberParser.getFloat(texts4[4]), null);
                    ProtectedStringBuilder builder16;
                    (builder16 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(moduleFactory3.protectedString);
                    builder16.appendChar(' ');
                    builder16.appendProtectedCharSeque(floatSetting.protectedString);
                    builder16.appendProtectedCharSeque(StringTable.STR_SET_TO);
                    builder16.appendFloat(floatSetting.getX());
                    commandSender4.setProtectedCharSeque(builder16);
                  } catch (Exception exception5) {
                    ProtectedStringBuilder builder17;
                    (builder17 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                    builder17.appendProtectedCharSeque(candidate2.protectedString.append());
                    builder17.appendChar(' ');
                    builder17.appendProtectedCharSeque(floatSetting.protectedString);
                    builder17.appendProtectedCharSeque(StringTable.STR_NEW_VALUE);
                    commandSender.setProtectedCharSeque(builder17);
                  }
                } else {
                  try {
                    floatSetting.applyFloat(NumberParser.getFloat(texts4[3]), null);
                    ProtectedStringBuilder builder18;
                    (builder18 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(moduleFactory3.protectedString);
                    builder18.appendChar(' ');
                    builder18.appendProtectedCharSeque(floatSetting.protectedString);
                    builder18.appendProtectedCharSeque(StringTable.STR_SET_TO);
                    builder18.appendFloat(floatSetting.getX());
                    commandSender4.setProtectedCharSeque(builder18);
                  } catch (Exception exception6) {
                    ProtectedStringBuilder builder19;
                    (builder19 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                    builder19.appendProtectedCharSeque(candidate2.protectedString.append());
                    builder19.appendChar(' ');
                    builder19.appendProtectedCharSeque(floatSetting.protectedString);
                    builder19.appendProtectedCharSeque(StringTable.STR_NEW_VALUE);
                    commandSender.setProtectedCharSeque(builder19);
                  }
                }
              } else if (doubleSetting.getClass() == BooleanSetting.class) {
                BooleanSetting booleanSetting = (BooleanSetting) doubleSetting;
                ModuleFactory moduleFactory4 = candidate2;
                CommandSender commandSender5 = commandSender;
                ProtectedString[] texts5 = texts;
                if (texts.length < 4) {
                  booleanSetting.applyBoolean((!(booleanSetting.isActive())), null);
                  ProtectedStringBuilder builder20;
                  (builder20 = new ProtectedStringBuilder())
                      .appendProtectedCharSeque(candidate2.protectedString);
                  builder20.appendChar(' ');
                  builder20.appendProtectedCharSeque(booleanSetting.protectedString);
                  builder20.appendProtectedCharSeque(StringTable.STR_SET_TO);
                  builder20.appendBoolean(booleanSetting.isActive());
                  commandSender.setProtectedCharSeque(builder20);
                } else if (texts[3].matchesProtectedString(StringTable.STR_GET3)) {
                  ProtectedStringBuilder builder21;
                  (builder21 = new ProtectedStringBuilder())
                      .appendProtectedCharSeque(candidate2.protectedString);
                  builder21.appendChar(' ');
                  builder21.appendProtectedCharSeque(booleanSetting.protectedString);
                  builder21.appendProtectedCharSeque(StringTable.STR_IS);
                  builder21.appendBoolean(booleanSetting.isActive());
                  commandSender.setProtectedCharSeque(builder21);
                } else if (texts[3].matchesProtectedString(StringTable.STR_SET)) {
                  try {
                    booleanSetting.applyBoolean(
                        texts5[4].matchesProtectedString(StringTable.STR_TRUE), null);
                    ProtectedStringBuilder builder22;
                    (builder22 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(moduleFactory4.protectedString);
                    builder22.appendChar(' ');
                    builder22.appendProtectedCharSeque(booleanSetting.protectedString);
                    builder22.appendProtectedCharSeque(StringTable.STR_SET_TO);
                    builder22.appendBoolean(booleanSetting.isActive());
                    commandSender5.setProtectedCharSeque(builder22);
                  } catch (Exception exception7) {
                    ProtectedStringBuilder builder23;
                    (builder23 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                    builder23.appendProtectedCharSeque(candidate2.protectedString.append());
                    builder23.appendChar(' ');
                    builder23.appendProtectedCharSeque(booleanSetting.protectedString);
                    builder23.appendProtectedCharSeque(StringTable.STR_NEW_VALUE);
                    commandSender.setProtectedCharSeque(builder23);
                  }
                } else {
                  try {
                    booleanSetting.applyBoolean(
                        texts5[3].matchesProtectedString(StringTable.STR_TRUE), null);
                    ProtectedStringBuilder builder24;
                    (builder24 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(moduleFactory4.protectedString);
                    builder24.appendChar(' ');
                    builder24.appendProtectedCharSeque(booleanSetting.protectedString);
                    builder24.appendProtectedCharSeque(StringTable.STR_SET_TO);
                    builder24.appendBoolean(booleanSetting.isActive());
                    commandSender5.setProtectedCharSeque(builder24);
                  } catch (Exception exception8) {
                    ProtectedStringBuilder builder25;
                    (builder25 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                    builder25.appendProtectedCharSeque(candidate2.protectedString.append());
                    builder25.appendChar(' ');
                    builder25.appendProtectedCharSeque(booleanSetting.protectedString);
                    builder25.appendProtectedCharSeque(StringTable.STR_NEW_VALUE);
                    commandSender.setProtectedCharSeque(builder25);
                  }
                }
              } else if (doubleSetting.getClass() == ModeSetting.class) {
                ModeSetting modeSetting = (ModeSetting) doubleSetting;
                ModuleFactory moduleFactory5 = candidate2;
                CommandSender commandSender6 = commandSender;
                ProtectedString[] texts6 = texts;
                if (texts.length < 4) {
                  ProtectedStringBuilder builder26;
                  (builder26 = new ProtectedStringBuilder())
                      .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                  builder26.appendProtectedCharSeque(candidate2.protectedString.append());
                  builder26.appendChar(' ');
                  builder26.appendProtectedCharSeque(modeSetting.protectedString);
                  builder26.appendChar(' ');
                  builder26.appendChar('<');
                  builder26.appendProtectedCharSeque(modeSetting.getProtectedString());
                  builder26.appendChar('>');
                  commandSender.setProtectedCharSeque(builder26);
                } else if (texts[3].matchesProtectedString(StringTable.STR_GET3)) {
                  if (modeSetting.getInt() < 0) {
                    ProtectedStringBuilder builder27;
                    (builder27 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(candidate2.protectedString);
                    builder27.appendChar(' ');
                    builder27.appendProtectedCharSeque(modeSetting.protectedString);
                    builder27.appendProtectedCharSeque(StringTable.STR_IS_NONE);
                    commandSender.setProtectedCharSeque(builder27);
                  } else {
                    ProtectedStringBuilder builder28;
                    (builder28 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(candidate2.protectedString);
                    builder28.appendChar(' ');
                    builder28.appendProtectedCharSeque(modeSetting.protectedString);
                    builder28.appendProtectedCharSeque(StringTable.STR_IS);
                    builder28.appendProtectedCharSeque(
                        modeSetting.protectedStrings[modeSetting.getInt()]);
                    commandSender.setProtectedCharSeque(builder28);
                  }
                } else if (texts[3].matchesProtectedString(StringTable.STR_SET)) {
                  try {
                    int intValue;
                    if ((intValue = modeSetting.getInt(texts6[4])) < 0) {
                      ProtectedStringBuilder builder29;
                      (builder29 = new ProtectedStringBuilder())
                          .appendProtectedCharSeque(StringTable.STR_ERROR_UNKNOWN_VALUE);
                      builder29.appendProtectedCharSeque(texts6[4]);
                      builder29.appendProtectedCharSeque(StringTable.STR_POSSIBLE_VALUES);
                      builder29.appendProtectedCharSeque(modeSetting.getProtectedString());
                      commandSender6.setProtectedCharSeque(builder29);
                    } else {
                      modeSetting.applyInt(intValue, null);
                      ProtectedStringBuilder builder30;
                      (builder30 = new ProtectedStringBuilder())
                          .appendProtectedCharSeque(moduleFactory5.protectedString);
                      builder30.appendChar(' ');
                      builder30.appendProtectedCharSeque(modeSetting.protectedString);
                      builder30.appendProtectedCharSeque(StringTable.STR_SET_TO);
                      builder30.appendProtectedCharSeque(
                          modeSetting.protectedStrings[modeSetting.getInt()]);
                      commandSender6.setProtectedCharSeque(builder30);
                    }

                    texts6[4].matchesProtectedString(StringTable.STR_TRUE);
                  } catch (Exception exception9) {
                    ProtectedStringBuilder builder31;
                    (builder31 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                    builder31.appendProtectedCharSeque(candidate2.protectedString.append());
                    builder31.appendChar(' ');
                    builder31.appendProtectedCharSeque(modeSetting.protectedString);
                    builder31.appendChar(' ');
                    builder31.appendChar('<');
                    builder31.appendProtectedCharSeque(modeSetting.getProtectedString());
                    builder31.appendChar('>');
                    commandSender.setProtectedCharSeque(builder31);
                  }
                } else {
                  try {
                    int intValue2;
                    if ((intValue2 = modeSetting.getInt(texts6[3])) < 0) {
                      ProtectedStringBuilder builder32;
                      (builder32 = new ProtectedStringBuilder())
                          .appendProtectedCharSeque(StringTable.STR_ERROR_UNKNOWN_VALUE);
                      builder32.appendProtectedCharSeque(texts6[3]);
                      builder32.appendProtectedCharSeque(StringTable.STR_POSSIBLE_VALUES);
                      builder32.appendProtectedCharSeque(modeSetting.getProtectedString());
                      commandSender6.setProtectedCharSeque(builder32);
                    } else {
                      modeSetting.applyInt(intValue2, null);
                      ProtectedStringBuilder builder33;
                      (builder33 = new ProtectedStringBuilder())
                          .appendProtectedCharSeque(moduleFactory5.protectedString);
                      builder33.appendChar(' ');
                      builder33.appendProtectedCharSeque(modeSetting.protectedString);
                      builder33.appendProtectedCharSeque(StringTable.STR_SET_TO);
                      builder33.appendProtectedCharSeque(
                          modeSetting.protectedStrings[modeSetting.getInt()]);
                      commandSender6.setProtectedCharSeque(builder33);
                    }

                    texts6[3].matchesProtectedString(StringTable.STR_TRUE);
                  } catch (Exception exception10) {
                    ProtectedStringBuilder builder34;
                    (builder34 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                    builder34.appendProtectedCharSeque(candidate2.protectedString.append());
                    builder34.appendChar(' ');
                    builder34.appendProtectedCharSeque(modeSetting.protectedString);
                    builder34.appendChar(' ');
                    builder34.appendChar('<');
                    builder34.appendProtectedCharSeque(modeSetting.getProtectedString());
                    builder34.appendChar('>');
                    commandSender.setProtectedCharSeque(builder34);
                  }
                }
              } else {
                if (doubleSetting.getClass() == EmptySetting.class) {
                  EmptySetting emptySetting = (EmptySetting) doubleSetting;
                  if (texts.length < 4) {
                    ProtectedStringBuilder builder35;
                    (builder35 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                    builder35.appendProtectedCharSeque(candidate2.protectedString.append());
                    builder35.appendChar(' ');
                    builder35.appendProtectedCharSeque(emptySetting.protectedString);
                    builder35.appendChar(' ');
                    builder35.appendChar('<');
                    new ProtectedStringBuilder();
                    throw new NullPointerException();
                  }

                  if (texts[3].matchesProtectedString(StringTable.STR_GET3)) {
                    ProtectedStringBuilder builder36;
                    (builder36 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(candidate2.protectedString);
                    builder36.appendChar(' ');
                    builder36.appendProtectedCharSeque(emptySetting.protectedString);
                    builder36.appendProtectedCharSeque(StringTable.STR_COLON_SPACE);
                    throw new NullPointerException();
                  }

                  throw new NullPointerException();
                }

                if (doubleSetting.getClass() == RangeIntSetting.class) {
                  RangeIntSetting rangeIntSetting = (RangeIntSetting) doubleSetting;
                  ModuleFactory moduleFactory6 = candidate2;
                  CommandSender commandSender7 = commandSender;
                  ProtectedString[] texts7 = texts;
                  if (texts.length < 5) {
                    ProtectedStringBuilder builder37;
                    (builder37 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                    builder37.appendProtectedCharSeque(candidate2.protectedString.append());
                    builder37.appendChar(' ');
                    builder37.appendProtectedCharSeque(rangeIntSetting.protectedString);
                    builder37.appendProtectedCharSeque(StringTable.STR_MIN_VALUE_MAX_VALUE);
                    commandSender.setProtectedCharSeque(builder37);
                  } else if (texts[3].matchesProtectedString(StringTable.STR_GET3)) {
                    ProtectedStringBuilder builder38;
                    (builder38 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(candidate2.protectedString);
                    builder38.appendChar(' ');
                    builder38.appendProtectedCharSeque(rangeIntSetting.protectedString);
                    builder38.appendProtectedCharSeque(StringTable.STR_IS);
                    builder38.appendInt(rangeIntSetting.getIndex());
                    builder38.appendProtectedCharSeque(StringTable.STR_SYMBOL_7DB3);
                    builder38.appendInt(rangeIntSetting.getCount());
                    commandSender.setProtectedCharSeque(builder38);
                  } else if (texts[3].matchesProtectedString(StringTable.STR_SET)) {
                    try {
                      rangeIntSetting.applyInt(
                          NumberParser.getInt(texts7[4]), NumberParser.getInt(texts7[5]), null);
                      ProtectedStringBuilder builder39;
                      (builder39 = new ProtectedStringBuilder())
                          .appendProtectedCharSeque(moduleFactory6.protectedString);
                      builder39.appendChar(' ');
                      builder39.appendProtectedCharSeque(rangeIntSetting.protectedString);
                      builder39.appendProtectedCharSeque(StringTable.STR_SET_TO);
                      builder39.appendInt(rangeIntSetting.getIndex());
                      builder39.appendProtectedCharSeque(StringTable.STR_SYMBOL_7DB3);
                      builder39.appendInt(rangeIntSetting.getCount());
                      commandSender7.setProtectedCharSeque(builder39);
                    } catch (Exception exception11) {
                      ProtectedStringBuilder builder40;
                      (builder40 = new ProtectedStringBuilder())
                          .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                      builder40.appendProtectedCharSeque(candidate2.protectedString.append());
                      builder40.appendChar(' ');
                      builder40.appendProtectedCharSeque(rangeIntSetting.protectedString);
                      builder40.appendProtectedCharSeque(StringTable.STR_MIN_VALUE_MAX_VALUE);
                      commandSender.setProtectedCharSeque(builder40);
                    }
                  } else {
                    try {
                      rangeIntSetting.applyInt(
                          NumberParser.getInt(texts7[3]), NumberParser.getInt(texts7[4]), null);
                      ProtectedStringBuilder builder41;
                      (builder41 = new ProtectedStringBuilder())
                          .appendProtectedCharSeque(moduleFactory6.protectedString);
                      builder41.appendChar(' ');
                      builder41.appendProtectedCharSeque(rangeIntSetting.protectedString);
                      builder41.appendProtectedCharSeque(StringTable.STR_SET_TO);
                      builder41.appendInt(rangeIntSetting.getIndex());
                      builder41.appendProtectedCharSeque(StringTable.STR_SYMBOL_7DB3);
                      builder41.appendInt(rangeIntSetting.getCount());
                      commandSender7.setProtectedCharSeque(builder41);
                    } catch (Exception exception12) {
                      ProtectedStringBuilder builder42;
                      (builder42 = new ProtectedStringBuilder())
                          .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                      builder42.appendProtectedCharSeque(candidate2.protectedString.append());
                      builder42.appendChar(' ');
                      builder42.appendProtectedCharSeque(rangeIntSetting.protectedString);
                      builder42.appendProtectedCharSeque(StringTable.STR_MIN_VALUE_MAX_VALUE);
                      commandSender.setProtectedCharSeque(builder42);
                    }
                  }
                } else if (doubleSetting.getClass() == PrecisionFloatSetting.class) {
                  PrecisionFloatSetting precisionFloatSetting =
                      (PrecisionFloatSetting) doubleSetting;
                  ModuleFactory moduleFactory7 = candidate2;
                  CommandSender commandSender8 = commandSender;
                  ProtectedString[] texts8 = texts;
                  if (texts.length < 5) {
                    ProtectedStringBuilder builder43;
                    (builder43 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                    builder43.appendProtectedCharSeque(candidate2.protectedString.append());
                    builder43.appendChar(' ');
                    builder43.appendProtectedCharSeque(precisionFloatSetting.protectedString);
                    builder43.appendProtectedCharSeque(StringTable.STR_MIN_VALUE_MAX_VALUE);
                    commandSender.setProtectedCharSeque(builder43);
                  } else if (texts[3].matchesProtectedString(StringTable.STR_GET3)) {
                    ProtectedStringBuilder builder44;
                    (builder44 = new ProtectedStringBuilder())
                        .appendProtectedCharSeque(candidate2.protectedString);
                    builder44.appendChar(' ');
                    builder44.appendProtectedCharSeque(precisionFloatSetting.protectedString);
                    builder44.appendProtectedCharSeque(StringTable.STR_IS);
                    builder44.appendFloat(precisionFloatSetting.getX());
                    builder44.appendProtectedCharSeque(StringTable.STR_SYMBOL_7DB3);
                    builder44.appendFloat(precisionFloatSetting.getY());
                    commandSender.setProtectedCharSeque(builder44);
                  } else if (texts[3].matchesProtectedString(StringTable.STR_SET)) {
                    try {
                      precisionFloatSetting.applyFloat(
                          NumberParser.getFloat(texts8[4]), NumberParser.getFloat(texts8[5]), null);
                      ProtectedStringBuilder builder45;
                      (builder45 = new ProtectedStringBuilder())
                          .appendProtectedCharSeque(moduleFactory7.protectedString);
                      builder45.appendChar(' ');
                      builder45.appendProtectedCharSeque(precisionFloatSetting.protectedString);
                      builder45.appendProtectedCharSeque(StringTable.STR_SET_TO);
                      builder45.appendFloat(precisionFloatSetting.getX());
                      builder45.appendProtectedCharSeque(StringTable.STR_SYMBOL_7DB3);
                      builder45.appendFloat(precisionFloatSetting.getY());
                      commandSender8.setProtectedCharSeque(builder45);
                    } catch (Exception exception13) {
                      ProtectedStringBuilder builder46;
                      (builder46 = new ProtectedStringBuilder())
                          .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                      builder46.appendProtectedCharSeque(candidate2.protectedString.append());
                      builder46.appendChar(' ');
                      builder46.appendProtectedCharSeque(precisionFloatSetting.protectedString);
                      builder46.appendProtectedCharSeque(StringTable.STR_MIN_VALUE_MAX_VALUE);
                      commandSender.setProtectedCharSeque(builder46);
                    }
                  } else {
                    try {
                      precisionFloatSetting.applyFloat(
                          NumberParser.getFloat(texts8[3]), NumberParser.getFloat(texts8[4]), null);
                      ProtectedStringBuilder builder47;
                      (builder47 = new ProtectedStringBuilder())
                          .appendProtectedCharSeque(moduleFactory7.protectedString);
                      builder47.appendChar(' ');
                      builder47.appendProtectedCharSeque(precisionFloatSetting.protectedString);
                      builder47.appendProtectedCharSeque(StringTable.STR_SET_TO);
                      builder47.appendFloat(precisionFloatSetting.getX());
                      builder47.appendProtectedCharSeque(StringTable.STR_SYMBOL_7DB3);
                      builder47.appendFloat(precisionFloatSetting.getY());
                      commandSender8.setProtectedCharSeque(builder47);
                    } catch (Exception exception14) {
                      ProtectedStringBuilder builder48;
                      (builder48 = new ProtectedStringBuilder())
                          .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
                      builder48.appendProtectedCharSeque(candidate2.protectedString.append());
                      builder48.appendChar(' ');
                      builder48.appendProtectedCharSeque(precisionFloatSetting.protectedString);
                      builder48.appendProtectedCharSeque(StringTable.STR_MIN_VALUE_MAX_VALUE);
                      commandSender.setProtectedCharSeque(builder48);
                    }
                  }
                }
              }
            }
          }
        } catch (Throwable exception15) {
          ProtectedStringBuilder builder49;
          (builder49 = new ProtectedStringBuilder())
              .appendProtectedCharSeque(StringTable.STR_FORMAT_ERROR_USE_S);
          builder49.appendProtectedCharSeque(candidate2.protectedString.append());
          builder49.appendChar(' ');
          int count3 = 0;

          for (int index3 = candidate2.fastArrayList.getIndex(); count3 < index3; count3++) {
            builder49.appendProtectedCharSeque(
                ((Setting) candidate2.fastArrayList.getObject(count3)).protectedString);
            if (count3 < index3 - 1) {
              builder49.appendChar(' ');
              builder49.appendChar('/');
              builder49.appendChar(' ');
            }
          }

          commandSender.setProtectedCharSeque(builder49);
        }

        return true;
      }
    }
  }

  @Override
  public final ProtectedString getProtectedString() {
    return StringTable.STR_S_MODULE_NAME;
  }
}
