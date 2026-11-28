package com.doomsdayclient.module.helper;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersion;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.MappingRegistry;
import com.doomsdayclient.mapping.versions.FieldMappings_1_21_1;
import com.doomsdayclient.mapping.versions.FieldMappings_1_21_10;
import com.doomsdayclient.mapping.versions.FieldMappings_1_21_11;
import com.doomsdayclient.mapping.versions.FieldMappings_1_21_3;
import com.doomsdayclient.mapping.versions.FieldMappings_1_21_4;
import com.doomsdayclient.mapping.versions.FieldMappings_1_21_5;
import com.doomsdayclient.mapping.versions.FieldMappings_1_21_8;
import com.doomsdayclient.mapping.versions.FieldMappings_1_8_8;
import com.doomsdayclient.mapping.versions.FieldMappings_26_1_2;
import com.doomsdayclient.mapping.versions.FieldMappings_26_2;
import com.doomsdayclient.mapping.versions.MethodMappings_1_8_8;
import com.doomsdayclient.module.ModuleManager;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.MethodInvoker;
import com.doomsdayclient.reflect.UnsafeFieldAccessor;

public class ClientSessionStateAdapter extends ModuleSessionAdapter {
  public MemberAccessorBase memberAccessorBase;
  public MemberAccessorBase memberAccessorBase2;
  public MemberAccessorBase memberAccessorBase3;
  public MemberAccessorBase memberAccessorBase4;
  public MemberAccessorBase memberAccessorBase5;
  public MemberAccessorBase memberAccessorBase6;
  public MemberAccessorBase memberAccessorBase7;
  public MemberAccessorBase memberAccessorBase8;
  public MemberAccessorBase memberAccessorBase9;
  public MemberAccessorBase memberAccessorBase10;
  public MemberAccessorBase memberAccessorBase11;
  public MemberAccessorBase memberAccessorBase12;
  public MemberAccessorBase memberAccessorBase13;
  public MemberAccessorBase memberAccessorBase14;
  public MemberAccessorBase memberAccessorBase15;
  public MemberAccessorBase memberAccessorBase16;
  public MemberAccessorBase memberAccessorBase17;
  public MemberAccessorBase memberAccessorBase18;
  public MemberAccessorBase memberAccessorBase19;
  public MemberAccessorBase memberAccessorBase20;
  public MemberAccessorBase memberAccessorBase21;
  public MemberAccessorBase memberAccessorBase22;
  public MemberAccessorBase memberAccessorBase23;
  public MemberAccessorBase memberAccessorBase24;
  public MemberAccessorBase memberAccessorBase25;
  public MemberAccessorBase memberAccessorBase26;
  public MemberAccessorBase memberAccessorBase27;
  public MemberAccessorBase memberAccessorBase28;
  public MemberAccessorBase memberAccessorBase29;
  public MemberAccessorBase memberAccessorBase30;
  private MethodInvoker methodInvoker;
  public MemberAccessorBase memberAccessorBase31;
  public MemberAccessorBase memberAccessorBase32;
  public MemberAccessorBase memberAccessorBase33;
  public MemberAccessorBase memberAccessorBase34;
  private MemberAccessorBase memberAccessorBase35;
  private MemberAccessorBase memberAccessorBase36;
  public MemberAccessorBase memberAccessorBase37;
  public MemberAccessorBase memberAccessorBase38;
  private MemberAccessorBase memberAccessorBase39;
  public MemberAccessorBase memberAccessorBase40;
  public MemberAccessorBase memberAccessorBase41;
  public MemberAccessorBase memberAccessorBase42;
  public MemberAccessorBase memberAccessorBase43;
  public MemberAccessorBase memberAccessorBase44;
  public MemberAccessorBase memberAccessorBase45;
  public MemberAccessorBase memberAccessorBase46;
  public MemberAccessorBase memberAccessorBase47;
  public MemberAccessorBase memberAccessorBase48;
  public MemberAccessorBase memberAccessorBase49;
  public MethodInvoker methodInvoker2;
  public MemberAccessorBase memberAccessorBase50;
  public MethodInvoker methodInvoker3;
  public MemberAccessorBase memberAccessorBase51;
  public MemberAccessorBase memberAccessorBase52;
  public MethodInvoker methodInvoker4;
  public MethodInvoker methodInvoker5;
  public MethodInvoker methodInvoker6;
  public MethodInvoker methodInvoker7;
  public MemberAccessorBase memberAccessorBase53;
  public MemberAccessorBase memberAccessorBase54;
  public MemberAccessorBase memberAccessorBase55;
  public MemberAccessorBase memberAccessorBase56;
  public MethodInvoker methodInvoker8;
  private MemberAccessorBase memberAccessorBase57;
  public MemberAccessorBase memberAccessorBase58;
  public MemberAccessorBase memberAccessorBase59;
  public MemberAccessorBase memberAccessorBase60;
  public MemberAccessorBase memberAccessorBase61;
  public MemberAccessorBase memberAccessorBase62;
  public MemberAccessorBase memberAccessorBase63;
  public MemberAccessorBase memberAccessorBase64;
  public MemberAccessorBase memberAccessorBase65;
  public MemberAccessorBase memberAccessorBase66;
  public MemberAccessorBase memberAccessorBase67;
  public MemberAccessorBase memberAccessorBase68;
  public static MemberAccessorBase memberAccessorBase69;
  public static MemberAccessorBase memberAccessorBase70;
  public static MemberAccessorBase memberAccessorBase71;
  public static MemberAccessorBase memberAccessorBase72;
  public static MemberAccessorBase memberAccessorBase73;
  public static MemberAccessorBase memberAccessorBase74;
  public static MemberAccessorBase memberAccessorBase75;
  public static MemberAccessorBase memberAccessorBase76;
  public static MemberAccessorBase memberAccessorBase77;
  public static UnsafeFieldAccessor unsafeFieldAccessor;
  public static UnsafeFieldAccessor unsafeFieldAccessor2;
  public static UnsafeFieldAccessor unsafeFieldAccessor3;
  public static UnsafeFieldAccessor unsafeFieldAccessor4;
  public static UnsafeFieldAccessor unsafeFieldAccessor5;
  public static UnsafeFieldAccessor unsafeFieldAccessor6;
  public static UnsafeFieldAccessor unsafeFieldAccessor7;
  public static MemberAccessorBase memberAccessorBase78;
  public static MemberAccessorBase memberAccessorBase79;
  public static MemberAccessorBase memberAccessorBase80;
  public static MemberAccessorBase memberAccessorBase81;
  public MemberAccessorBase memberAccessorBase82;

  public ClientSessionStateAdapter(ModuleManager moduleManager2) {
    super(moduleManager2);
    this.update();
  }

  private void update() {
    try {
      DoomsDay doomsDay = super.moduleManager.doomsDay;
      FieldMappings_1_8_8 fieldMappings_1_8_ =
          super.moduleManager
              .doomsDay
              .bootstrapContext
              .getMappingRegistry17()
              .fieldMappingTable
              .readFieldMappings_1_8_();
      if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_4,
          super.moduleManager.doomsDay.clientState.minecraftVersion,
          MinecraftVersion.V1_21_4)) {
        MappingRegistry mappingRegistry10 = doomsDay.bootstrapContext.getMappingRegistry10();
        this.memberAccessorBase26 =
            this.getMemberAccessorBase(
                mappingRegistry10.fieldMappingTable.buildFieldMappings_1_21().mappedField);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_21_2,
          super.moduleManager.doomsDay.clientState.minecraftVersion,
          MinecraftVersion.V1_21_3)) {
        MappingRegistry mappingRegistry9 = doomsDay.bootstrapContext.getMappingRegistry9();
        this.memberAccessorBase26 =
            this.getMemberAccessorBase(
                mappingRegistry9.fieldMappingTable.readFieldMappings_1_21().mappedField2);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_19,
          super.moduleManager.doomsDay.clientState.minecraftVersion,
          MinecraftVersion.V1_21_1)) {
        MappingRegistry mappingRegistry8 = doomsDay.bootstrapContext.getMappingRegistry8();
        this.memberAccessorBase26 =
            this.getMemberAccessorBase(
                mappingRegistry8.fieldMappingTable.getFieldMappings_1_21().mappedField9);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_18,
          super.moduleManager.doomsDay.clientState.minecraftVersion,
          MinecraftVersion.V1_18_2)) {
        MappingRegistry mappingRegistry7 = doomsDay.bootstrapContext.getMappingRegistry7();
        this.memberAccessorBase26 =
            this.getMemberAccessorBase(
                mappingRegistry7.fieldMappingTable.getFieldMappings_1_18().mappedField);
      } else if (MinecraftVersion.matchesMinecraftVersion(
          MinecraftVersion.V1_17,
          super.moduleManager.doomsDay.clientState.minecraftVersion,
          MinecraftVersion.V1_17_1)) {
        MappingRegistry mappingRegistry6 = doomsDay.bootstrapContext.getMappingRegistry6();
        this.memberAccessorBase26 =
            this.getMemberAccessorBase(
                mappingRegistry6.fieldMappingTable.getFieldMappings_1_17().mappedField);
      }

      if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_5)) {
        unsafeFieldAccessor = this.getUnsafeFieldAccesso(fieldMappings_1_8_.mappedField64);
        unsafeFieldAccessor2 = this.getUnsafeFieldAccesso(fieldMappings_1_8_.mappedField65);
      }

      if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_6)) {
        unsafeFieldAccessor3 = this.getUnsafeFieldAccesso(fieldMappings_1_8_.mappedField68);
        unsafeFieldAccessor4 = this.getUnsafeFieldAccesso(fieldMappings_1_8_.mappedField69);
        memberAccessorBase78 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField70);
        if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_21_6, MinecraftVersion.V1_21_8)) {
          FieldMappings_1_21_8 fieldMappings_1_21 =
              doomsDay
                  .bootstrapContext
                  .getMappingRegistry12()
                  .fieldMappingTable
                  .computeFieldMappings_1_21();
          doomsDay
              .bootstrapContext
              .getMappingRegistry12()
              .methodMappingTable
              .getMethodMappings_1_24();
          memberAccessorBase79 = this.findMemberAccessorBase(fieldMappings_1_21.mappedField5);
        } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_21_9, MinecraftVersion.V1_21_10)) {
          FieldMappings_1_21_10 fieldMappings_1_212 =
              doomsDay
                  .bootstrapContext
                  .getMappingRegistry13()
                  .fieldMappingTable
                  .getFieldMappings_1_212();
          doomsDay
              .bootstrapContext
              .getMappingRegistry13()
              .methodMappingTable
              .getMethodMappings_1_25();
          memberAccessorBase79 = this.findMemberAccessorBase(fieldMappings_1_212.mappedField2);
        } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
            MinecraftVersion.V1_21_11, MinecraftVersion.V1_21_11)) {
          FieldMappings_1_21_11 fieldMappings_1_213 =
              doomsDay
                  .bootstrapContext
                  .getMappingRegistry14()
                  .fieldMappingTable
                  .getFieldMappings_1_213();
          doomsDay
              .bootstrapContext
              .getMappingRegistry14()
              .methodMappingTable
              .getMethodMappings_26_();
          memberAccessorBase79 = this.findMemberAccessorBase(fieldMappings_1_213.mappedField2);
        }

        memberAccessorBase80 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField72);
        memberAccessorBase81 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField73);
        if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_1)) {
          memberAccessorBase70 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField82);
          if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_3)) {
            memberAccessorBase69 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField81);
          } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
              MinecraftVersion.V26_2)) {
            FieldMappings_26_2 fieldMappings_26_2 =
                doomsDay
                    .bootstrapContext
                    .getMappingRegistry16()
                    .fieldMappingTable
                    .getFieldMappings_26_2();
            memberAccessorBase69 = this.findMemberAccessorBase(fieldMappings_26_2.mappedField81);
          } else {
            FieldMappings_26_1_2 fieldMappings_26_1 =
                doomsDay
                    .bootstrapContext
                    .getMappingRegistry15()
                    .fieldMappingTable
                    .getFieldMappings_26_1();
            memberAccessorBase69 = this.findMemberAccessorBase(fieldMappings_26_1.mappedField3);
          }
        }

        if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_2)) {
          memberAccessorBase71 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField85);
          memberAccessorBase72 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField86);
        }
      }

      if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_3)) {
        memberAccessorBase73 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField88);
        memberAccessorBase74 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField89);
        memberAccessorBase75 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField90);
        memberAccessorBase76 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField91);
        memberAccessorBase77 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField92);
      }

      this.memberAccessorBase44 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField46);
      if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_5)) {
        this.memberAccessorBase45 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField66);
        return;
      }
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  public final void refresh() {
    DoomsDay doomsDay = super.moduleManager.doomsDay;
    MappingRegistry mappingRegistry17;
    FieldMappings_1_8_8 fieldMappings_1_8_ =
        (mappingRegistry17 = super.moduleManager.doomsDay.bootstrapContext.getMappingRegistry17())
            .fieldMappingTable.readFieldMappings_1_8_();
    MethodMappings_1_8_8 methodMappings_1_8 =
        mappingRegistry17.methodMappingTable.readMethodMappings_1_8();
    if (this.memberAccessorBase26 == null) {
      this.update();
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_19)) {
      this.memberAccessorBase29 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField32);
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_9)) {
      this.memberAccessorBase8 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField13);
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_11, MinecraftVersion.V1_21_11)) {
      FieldMappings_1_21_11 fieldMappings_1_213 =
          doomsDay
              .bootstrapContext
              .getMappingRegistry14()
              .fieldMappingTable
              .getFieldMappings_1_213();
      doomsDay.bootstrapContext.getMappingRegistry14().methodMappingTable.getMethodMappings_26_();
      this.memberAccessorBase24 = this.findMemberAccessorBase(fieldMappings_1_213.mappedField);
      this.memberAccessorBase34 = this.findMemberAccessorBase(fieldMappings_1_213.mappedField3);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_9, MinecraftVersion.V1_21_10)) {
      FieldMappings_1_21_10 fieldMappings_1_212 =
          doomsDay
              .bootstrapContext
              .getMappingRegistry13()
              .fieldMappingTable
              .getFieldMappings_1_212();
      doomsDay.bootstrapContext.getMappingRegistry13().methodMappingTable.getMethodMappings_1_25();
      this.memberAccessorBase24 = this.findMemberAccessorBase(fieldMappings_1_212.mappedField);
      this.memberAccessorBase34 = this.findMemberAccessorBase(fieldMappings_1_212.mappedField3);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_6, MinecraftVersion.V1_21_8)) {
      FieldMappings_1_21_8 fieldMappings_1_21 =
          doomsDay
              .bootstrapContext
              .getMappingRegistry12()
              .fieldMappingTable
              .computeFieldMappings_1_21();
      doomsDay.bootstrapContext.getMappingRegistry12().methodMappingTable.getMethodMappings_1_24();
      this.memberAccessorBase5 = this.findMemberAccessorBase(fieldMappings_1_21.mappedField);
      this.memberAccessorBase6 = this.findMemberAccessorBase(fieldMappings_1_21.mappedField2);
      this.memberAccessorBase7 = this.findMemberAccessorBase(fieldMappings_1_21.mappedField3);
      this.memberAccessorBase24 = this.findMemberAccessorBase(fieldMappings_1_21.mappedField4);
      this.memberAccessorBase34 = this.findMemberAccessorBase(fieldMappings_1_21.mappedField6);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_5, MinecraftVersion.V1_21_5)) {
      FieldMappings_1_21_5 fieldMappings_1_214 =
          doomsDay
              .bootstrapContext
              .getMappingRegistry11()
              .fieldMappingTable
              .createFieldMappings_1_21();
      doomsDay.bootstrapContext.getMappingRegistry11().methodMappingTable.getMethodMappings_1_23();
      this.memberAccessorBase5 = this.findMemberAccessorBase(fieldMappings_1_214.mappedField);
      this.memberAccessorBase6 = this.findMemberAccessorBase(fieldMappings_1_214.mappedField2);
      this.memberAccessorBase7 = this.findMemberAccessorBase(fieldMappings_1_214.mappedField3);
      this.memberAccessorBase24 = this.findMemberAccessorBase(fieldMappings_1_214.mappedField4);
      this.memberAccessorBase34 = this.findMemberAccessorBase(fieldMappings_1_214.mappedField5);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_4, MinecraftVersion.V1_21_4)) {
      FieldMappings_1_21_4 fieldMappings_1_215 =
          doomsDay
              .bootstrapContext
              .getMappingRegistry10()
              .fieldMappingTable
              .buildFieldMappings_1_21();
      doomsDay.bootstrapContext.getMappingRegistry10().methodMappingTable.getMethodMappings_1_22();
      this.memberAccessorBase5 = this.findMemberAccessorBase(fieldMappings_1_215.mappedField2);
      this.memberAccessorBase6 = this.findMemberAccessorBase(fieldMappings_1_215.mappedField3);
      this.memberAccessorBase7 = this.findMemberAccessorBase(fieldMappings_1_215.mappedField4);
      this.memberAccessorBase24 = this.findMemberAccessorBase(fieldMappings_1_215.mappedField5);
      this.memberAccessorBase34 = this.findMemberAccessorBase(fieldMappings_1_215.mappedField6);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
      FieldMappings_1_21_3 fieldMappings_1_216 =
          doomsDay
              .bootstrapContext
              .getMappingRegistry9()
              .fieldMappingTable
              .readFieldMappings_1_21();
      doomsDay
          .bootstrapContext
          .getMappingRegistry9()
          .methodMappingTable
          .computeMethodMappings_1_2();
      this.memberAccessorBase5 = this.findMemberAccessorBase(fieldMappings_1_216.mappedField3);
      this.memberAccessorBase6 = this.findMemberAccessorBase(fieldMappings_1_216.mappedField4);
      this.memberAccessorBase7 = this.findMemberAccessorBase(fieldMappings_1_216.mappedField5);
      this.memberAccessorBase24 = this.findMemberAccessorBase(fieldMappings_1_216.mappedField6);
      this.memberAccessorBase34 = this.findMemberAccessorBase(fieldMappings_1_216.mappedField7);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
      FieldMappings_1_21_1 fieldMappings_1_217 =
          doomsDay.bootstrapContext.getMappingRegistry8().fieldMappingTable.getFieldMappings_1_21();
      doomsDay.bootstrapContext.getMappingRegistry8().methodMappingTable.createMethodMappings_1_2();
      this.memberAccessorBase5 = this.findMemberAccessorBase(fieldMappings_1_217.mappedField10);
      this.memberAccessorBase6 = this.findMemberAccessorBase(fieldMappings_1_217.mappedField11);
      this.memberAccessorBase7 = this.findMemberAccessorBase(fieldMappings_1_217.mappedField12);
      this.memberAccessorBase24 = this.findMemberAccessorBase(fieldMappings_1_217.mappedField13);
      this.memberAccessorBase34 = this.findMemberAccessorBase(fieldMappings_1_217.mappedField14);
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V26_1)) {
      this.memberAccessorBase68 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField83);
      unsafeFieldAccessor6 = this.getUnsafeFieldAccesso(fieldMappings_1_8_.mappedField84);
      unsafeFieldAccessor7 = this.getUnsafeFieldAccesso(fieldMappings_1_8_.mappedField87);
    }

    this.memberAccessorBase60 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField74);
    this.memberAccessorBase61 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField75);
    this.memberAccessorBase9 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField14);
    this.memberAccessorBase10 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField7);
    this.memberAccessorBase11 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField8);
    this.memberAccessorBase12 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField9);
    this.memberAccessorBase16 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField10);
    this.memberAccessorBase13 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField16);
    this.memberAccessorBase14 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField15);
    this.memberAccessorBase15 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField17);
    this.memberAccessorBase17 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField11);
    this.memberAccessorBase20 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField3);
    this.memberAccessorBase21 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField18);
    this.memberAccessorBase22 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField19);
    this.memberAccessorBase23 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField20);
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_2, MinecraftVersion.V26_1_2)) {
      this.memberAccessorBase82 =
          this.findMemberAccessorBase(
              doomsDay.bootstrapContext.getFieldMappings_26_1().mappedField2);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
      this.memberAccessorBase82 =
          this.findMemberAccessorBase(
              doomsDay.bootstrapContext.getFieldMappings_1_21().mappedField16);
    }

    this.memberAccessorBase27 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField30);
    this.memberAccessorBase28 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField31);
    this.memberAccessorBase30 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField33);
    this.methodInvoker = this.getMethodInvoker(methodMappings_1_8.mappedMethod57);
    this.memberAccessorBase31 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField34);
    this.memberAccessorBase32 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField35);
    this.memberAccessorBase33 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField39);
    this.memberAccessorBase35 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField40);
    this.memberAccessorBase36 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField41);
    this.memberAccessorBase37 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField42);
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V1_19_2)) {
      this.memberAccessorBase38 =
          this.findMemberAccessorBase(
              doomsDay.bootstrapContext.getFieldMappings_1_19().mappedField3);
      this.memberAccessorBase66 =
          this.findMemberAccessorBase(
              doomsDay.bootstrapContext.getFieldMappings_1_19().mappedField4);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_19_3, MinecraftVersion.V1_19_3)) {
      this.memberAccessorBase38 =
          this.findMemberAccessorBase(
              doomsDay.bootstrapContext.readFieldMappings_1_19().mappedField2);
      this.memberAccessorBase66 =
          this.findMemberAccessorBase(
              doomsDay.bootstrapContext.readFieldMappings_1_19().mappedField3);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_19_4, MinecraftVersion.V1_19_4)) {
      this.memberAccessorBase38 =
          this.findMemberAccessorBase(
              doomsDay.bootstrapContext.buildFieldMappings_1_19().mappedField2);
      this.memberAccessorBase66 =
          this.findMemberAccessorBase(
              doomsDay.bootstrapContext.buildFieldMappings_1_19().mappedField3);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_20, MinecraftVersion.V1_20_1)) {
      this.memberAccessorBase38 =
          this.findMemberAccessorBase(
              doomsDay.bootstrapContext.readFieldMappings_1_20().mappedField2);
      this.memberAccessorBase66 =
          this.findMemberAccessorBase(
              doomsDay.bootstrapContext.readFieldMappings_1_20().mappedField3);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_20_2, MinecraftVersion.V1_20_2)) {
      this.memberAccessorBase38 =
          this.findMemberAccessorBase(
              doomsDay.bootstrapContext.buildFieldMappings_1_20().mappedField2);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_20_3, MinecraftVersion.V1_20_4)) {
      this.memberAccessorBase38 =
          this.findMemberAccessorBase(
              doomsDay.bootstrapContext.getFieldMappings_1_20().mappedField3);
    } else if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_20_5, MinecraftVersion.V1_20_6)) {
      this.memberAccessorBase38 =
          this.findMemberAccessorBase(
              doomsDay.bootstrapContext.createFieldMappings_1_20().mappedField3);
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_18, MinecraftVersion.V1_18_2)) {
      this.methodInvoker8 =
          this.getMethodInvoker(doomsDay.bootstrapContext.readMethodMappings_1_1().mappedMethod6);
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_20_2)) {
      this.memberAccessorBase67 =
          this.findMemberAccessorBase(
              doomsDay.bootstrapContext.getFieldMappings_1_8_().mappedField80);
    }

    this.memberAccessorBase39 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField43);
    this.memberAccessorBase40 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField44);
    this.memberAccessorBase41 = this.getMemberAccessorBase(fieldMappings_1_8_.mappedField45);
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_17, MinecraftVersion.V1_21_1)) {
      FieldMappings_1_21_1 fieldMappings_1_218 = doomsDay.bootstrapContext.getFieldMappings_1_21();
      this.memberAccessorBase42 = this.findMemberAccessorBase(fieldMappings_1_218.mappedField8);
      this.memberAccessorBase46 = this.findMemberAccessorBase(fieldMappings_1_218.mappedField);
      this.memberAccessorBase43 = this.findMemberAccessorBase(fieldMappings_1_218.mappedField7);
      this.memberAccessorBase18 = this.findMemberAccessorBase(fieldMappings_1_218.mappedField5);
      this.memberAccessorBase19 = this.findMemberAccessorBase(fieldMappings_1_218.mappedField6);
      this.memberAccessorBase = this.findMemberAccessorBase(fieldMappings_1_218.mappedField2);
      this.memberAccessorBase2 = this.findMemberAccessorBase(fieldMappings_1_218.mappedField3);
      this.memberAccessorBase3 = this.findMemberAccessorBase(fieldMappings_1_218.mappedField4);
    } else {
      this.memberAccessorBase4 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField12);
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(
        MinecraftVersion.V1_21_2, MinecraftVersion.V1_21_3)) {
      FieldMappings_1_21_3 fieldMappings_1_219 = doomsDay.bootstrapContext.readFieldMappings_1_21();
      this.memberAccessorBase42 = this.findMemberAccessorBase(fieldMappings_1_219.mappedField);
    }

    this.memberAccessorBase47 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField47);
    this.memberAccessorBase48 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField48);
    this.memberAccessorBase49 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField50);
    this.methodInvoker2 = this.getMethodInvoker(methodMappings_1_8.mappedMethod78);
    this.memberAccessorBase50 = this.getMemberAccessorBase(fieldMappings_1_8_.mappedField51);
    this.memberAccessorBase25 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField52);
    this.methodInvoker3 = this.getMethodInvoker(methodMappings_1_8.mappedMethod86);
    this.memberAccessorBase51 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField53);
    this.memberAccessorBase52 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField54);
    this.methodInvoker4 = this.getMethodInvoker(methodMappings_1_8.mappedMethod87);
    this.methodInvoker5 = this.getMethodInvoker(methodMappings_1_8.mappedMethod88);
    this.methodInvoker6 = this.getMethodInvoker(methodMappings_1_8.mappedMethod90);
    this.methodInvoker7 = this.getMethodInvoker(methodMappings_1_8.mappedMethod91);
    this.memberAccessorBase53 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField55);
    this.memberAccessorBase54 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField56);
    this.memberAccessorBase55 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField57);
    this.memberAccessorBase56 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField58);
    this.memberAccessorBase62 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField76);
    this.memberAccessorBase63 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField77);
    this.memberAccessorBase64 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField78);
    this.memberAccessorBase65 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField79);
    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_5)) {
      this.memberAccessorBase57 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField61);
      unsafeFieldAccessor5 = this.getUnsafeFieldAccesso(fieldMappings_1_8_.mappedField67);
    }

    if (MinecraftVersion.minecraftVersion.matchesMinecraftVersion(MinecraftVersion.V1_21_2)) {
      this.memberAccessorBase58 = this.getMemberAccessorBase(fieldMappings_1_8_.mappedField62);
    }

    this.memberAccessorBase59 = this.findMemberAccessorBase(fieldMappings_1_8_.mappedField63);
  }
}
