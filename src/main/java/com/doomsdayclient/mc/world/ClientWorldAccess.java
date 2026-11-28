package com.doomsdayclient.mc.world;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.MinecraftVersionEntry;
import com.doomsdayclient.event.listener.ClickMouseListener;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.input.KeyCode;
import com.doomsdayclient.input.KeyNameRegistry;
import com.doomsdayclient.input.KeyboardDevice;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.mapping.versions.MethodMappings_1_8_8;
import com.doomsdayclient.mc.entity.MinecraftGameBridge;
import com.doomsdayclient.mc.inventory.InventoryClickTransaction;
import com.doomsdayclient.mc.physics.BoundingBoxAccess;
import com.doomsdayclient.mc.registry.RegistryAccessor;
import com.doomsdayclient.module.helper.ModuleSessionAdapter;
import com.doomsdayclient.reflect.MemberAccessorBase;
import com.doomsdayclient.reflect.MemberDescriptorPair;
import com.doomsdayclient.reflect.MethodInvoker;
import com.doomsdayclient.reflect.Reflector;
import com.doomsdayclient.text.StringTable;
import net.minecraft.obf.MC_CLASS.C;
import net.minecraft.obf.MC_CLASS4A;
import net.minecraft.obf.MC_CLASS6B;
import net.minecraft.obf.MC_CLASS8C;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSAD;
import net.minecraft.obf.MC_CLASSBD;
import net.minecraft.obf.MC_CLASSCD;
import net.minecraft.obf.MC_CLASSDA;
import net.minecraft.obf.MC_CLASSFD;
import net.minecraft.obf.MC_CLASSKA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSMA;
import net.minecraft.obf.MC_CLASSMD;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSRD;
import net.minecraft.obf.MC_CLASSVA;
import net.minecraft.obf.MC_CLASSXI;
import net.minecraft.obf.MC_CLASSYI;
import net.minecraft.obf.MC_CLASSZA;
import net.minecraft.obf.MC_CLASSZE;
import net.minecraft.obf.MC_CLASS_A;
import net.minecraft.obf.MC_CLASS_C;
import net.minecraft.obf.MC_CLASSaA;
import net.minecraft.obf.MC_CLASSkA;
import net.minecraft.obf.MC_CLASSkB;
import net.minecraft.obf.MC_CLASSkC;
import net.minecraft.obf.MC_CLASSkF;
import net.minecraft.obf.MC_CLASSlB;
import net.minecraft.obf.MC_CLASSlD;
import net.minecraft.obf.MC_CLASSmD;

public abstract class ClientWorldAccess extends MinecraftGameBridge {
  private MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODuA();
  public MemberAccessorBase memberAccessorBase;
  public boolean active;
  public MethodInvoker methodInvoker;
  public boolean visible;
  public boolean initialized;
  private MinecraftVersionEntry minecraftVersionEntry =
      MinecraftVersionEntry.getMinecraftVersionEn(MC_CLASSRD.MC_FIELDaF);
  private MinecraftVersionEntry minecraftVersionEntry2 =
      MinecraftVersionEntry.getMinecraftVersionEn(MC_CLASSRD.MC_FIELDhF);
  private MinecraftVersionEntry minecraftVersionEntry3 =
      MinecraftVersionEntry.getMinecraftVersionEn(MC_CLASSRD.MC_FIELDnF);
  private MinecraftVersionEntry minecraftVersionEntry4 =
      MinecraftVersionEntry.getMinecraftVersionEn(MC_CLASSRD.MC_FIELDtF);

  @Override
  public int getInt4(Object itemStack) {
    return ((MC_CLASS_A) itemStack).MC_METHODLC();
  }

  @Override
  public int getInt9(Object itemStack) {
    return ((MC_CLASS_A) itemStack).MC_METHODMC();
  }

  @Override
  public int getInt10(Object itemStack) {
    return ((MC_CLASS_A) itemStack).MC_METHODNC();
  }

  @Override
  public void execute7() {
    super.moduleManager.clientSessionStateAdapter.memberAccessorBase49.writeObject(this.mcAA, 0);
  }

  @Override
  public void execute4() {
    this.mcAA.MC_FIELDWA.MC_METHODQC();
  }

  @Override
  public void execute6() {
    if (super.moduleManager.clientSessionStateAdapter.memberAccessorBase49 != null
        && this.isActive8()) {
      this.execute7();
    }
  }

  @Override
  public void applyObject(Object value, InventoryClickTransaction inventoryClickTransaction) {
    this.mcAA.MC_FIELDvB.MC_METHODbB(
        inventoryClickTransaction.index,
        inventoryClickTransaction.count,
        inventoryClickTransaction.size,
        MC_CLASSkC.MC_METHOD3Q()[inventoryClickTransaction.length],
        this.mcAA.MC_FIELDWA);
  }

  @Override
  public void setBoolean(boolean booleanValue) {
    this.mcAA.MC_FIELDWA.MC_METHODIL(booleanValue);
  }

  @Override
  public Object getObject7(Object player) {
    return ((MC_CLASSkA) player).MC_METHOD3C();
  }

  @Override
  public Object getObject8(Object player) {
    return ((MC_CLASSkA) player).MC_METHODpK();
  }

  @Override
  public void applyObject(Object keyMapping, boolean flag) {
    ((MC_CLASSMD) keyMapping).MC_METHODJC(flag);
  }

  @Override
  public Object getObject13(Object keyMapping) {
    return MC_CLASSkF.MC_METHODxJ(((MC_CLASSMD) keyMapping).MC_METHODwJ());
  }

  @Override
  public Object getObject9(Object entity) {
    return ((MC_CLASSVA) entity).MC_METHOD4Q();
  }

  @Override
  public int getInt2() {
    return super.moduleManager.clientSessionStateAdapter.memberAccessorBase49 != null
        ? super.moduleManager.clientSessionStateAdapter.memberAccessorBase49.readInt(this.mcAA)
        : 0;
  }

  @Override
  public boolean matchesObject8(Object itemStack) {
    return ((MC_CLASS_A) itemStack).MC_METHODHC();
  }

  @Override
  public Object buildObject() {
    return MC_CLASS_A.MC_FIELD4B;
  }

  @Override
  public Object createObject() {
    return this.mcAA.MC_FIELDWA.MC_METHODkB();
  }

  @Override
  public Object computeObject() {
    return this.mcAA.MC_FIELDWA.MC_METHOD9C();
  }

  @Override
  public boolean isValid() {
    return this.mcAA.MC_FIELDiB.MC_METHOD5Q().MC_METHOD6Q().MC_METHODsK().equals("the_nether");
  }

  @Override
  public boolean isReady() {
    return this.mcAA.MC_FIELDiB.MC_METHOD5Q().MC_METHOD6Q().MC_METHODsK().equals("overworld");
  }

  @Override
  public boolean isSupported() {
    return this.mcAA.MC_FIELDiB.MC_METHOD5Q().MC_METHOD6Q().MC_METHODsK().equals("the_end");
  }

  @Override
  public boolean canRun() {
    return this.mcAA.MC_FIELDWA.MC_METHOD7D();
  }

  @Override
  public boolean matchesObject10(Object entity) {
    return ((MC_CLASSVA) entity).MC_METHODcF();
  }

  @Override
  public void refresh() {
    if (this.methodInvoker == null) {
      try {
        DoomsDay doomsDay = super.moduleManager.doomsDay;
        MethodMappings_1_8_8 methodMappings_1_8 =
            super.moduleManager
                .doomsDay
                .bootstrapContext
                .getMappingRegistry17()
                .methodMappingTable
                .readMethodMappings_1_8();
        this.methodInvoker =
            ModuleSessionAdapter.createMethodInvoker(doomsDay, methodMappings_1_8.mappedMethod45);
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
        this.methodInvoker = MethodInvoker.METHOD_INVOKER;
      }
    }

    this.methodInvoker.createObject(this.mcAA.MC_FIELDvB);
  }

  @Override
  public void setObject4(Object object4) {
    if (BoundingBoxAccess.matchesObject10(object4)) {
      this.visible = true;
    }

    if (object4 instanceof MC_CLASS4A || this.matchesObject5(object4)) {
      this.visible = true;
      this.initialized = true;
    }
  }

  @Override
  public void setObject3(Object object3) {
    MC_CLASSAD hitResult = (MC_CLASSAD) object3;
    if (this.isActive7()) {
      if (this.mcAA.MC_FIELDsB instanceof MC_CLASSCD) {
        if (!super.enabled) {
          this.execute7();
        }

        super.enabled = true;
      } else {
        super.enabled = false;
      }

      this.execute6();
    } else {
      this.execute7();
    }

    this.visible = false;
    this.initialized = false;
    MC_CLASSAD hitResult2 = this.mcAA.MC_FIELDsB;
    this.mcAA.MC_FIELDsB = hitResult;
    this.clearState();
    ClickMouseListener.enabled = true;
    if (super.moduleManager.clientSessionStateAdapter.methodInvoker2 != null) {
      super.moduleManager.clientSessionStateAdapter.methodInvoker2.setObject(this.mcAA);
    }

    ClickMouseListener.enabled = false;
    this.mcAA.MC_FIELDsB = hitResult2;
    if (!this.visible) {
      this.setObject9(object3);
    }
  }

  public void setObject9(Object object9) {
    int intValue;
    if (!this.isActive7()
        || !this.isActive9()
        || (intValue = this.getInt2()) <= 0
        || intValue > 10) {
      MC_CLASSAD blockHit2;
      if ((blockHit2 = (MC_CLASSAD) object9) != null) {
        if (!this.mcAA.MC_FIELDWA.MC_METHODWH()) {
          if (blockHit2.MC_METHODoB() == MC_CLASS_C.MC_FIELDwC) {
            this.mcAA.MC_FIELDvB.MC_METHODOB(
                this.mcAA.MC_FIELDWA, ((MC_CLASSCD) blockHit2).MC_METHODyB());
          } else if (blockHit2.MC_METHODoB() == MC_CLASS_C.MC_FIELDlB) {
            C blockHit = (C) blockHit2;
            MC_CLASSMA blockPos = blockHit.MC_METHODpC();
            if (!this.mcAA.MC_FIELDiB.MC_METHODqC(blockPos).MC_METHODOI()) {
              this.mcAA.MC_FIELDvB.MC_METHODBO(blockPos, blockHit.MC_METHODtC());
              if (this.mcAA.MC_FIELDiB.MC_METHODqC(blockPos).MC_METHODOI()) {}
            }
          } else {
            this.mcAA.MC_FIELDWA.MC_METHODQC();
          }

          BoundingBoxAccess.setObject3(MC_CLASSFD.MC_FIELDwB);
        }
      }
    }
  }

  private void clearState() {
    if (this.mcAA.MC_FIELDsB instanceof MC_CLASSCD) {
      MC_CLASSCD hitResult = (MC_CLASSCD) this.mcAA.MC_FIELDsB;
      MC_CLASSDA eyePosition = this.mcAA.MC_FIELDWA.MC_METHOD9B(1.0F);
      MC_CLASSDA location = hitResult.MC_METHODVE();
      double doubleValue = eyePosition.MC_METHODQE(location);
      double doubleValue2 = this.getDouble(doubleValue);
      if (doubleValue != doubleValue2) {
        double difference = eyePosition.MC_FIELDlA - location.MC_FIELDlA;
        double difference2 = eyePosition.MC_FIELDmA - location.MC_FIELDmA;
        double difference3 = eyePosition.MC_FIELDnA - location.MC_FIELDnA;
        difference = difference / doubleValue * doubleValue2;
        difference2 = difference2 / doubleValue * doubleValue2;
        difference3 = difference3 / doubleValue * doubleValue2;
        this.mcAA.MC_FIELDsB =
            new MC_CLASSCD(
                hitResult.MC_METHODyB(),
                new MC_CLASSDA(
                    eyePosition.MC_FIELDlA + difference,
                    eyePosition.MC_FIELDmA + difference2,
                    eyePosition.MC_FIELDnA + difference3));
      }
    }
  }

  @Override
  public boolean matchesObject(Object entity, boolean flag) {
    this.visible = false;
    this.initialized = false;
    if (this.active) {
      MemberDescriptorPair memberDescriptorPa;
      if ((memberDescriptorPa =
              Reflector.createMemberDescriptorPa(
                  MC_CLASSAA.class, StringTable.STR_FABRIC_ATTACKCANCELLED, StringTable.STR_Z2))
          != null) {
        this.memberAccessorBase = Reflector.getJvmMemberAccessor(memberDescriptorPa);
      }

      this.active = false;
    }

    if (this.memberAccessorBase != null) {
      this.memberAccessorBase.writeObject(this.mcAA, false);
    }

    MC_CLASSAD hitResult = this.mcAA.MC_FIELDsB;
    if (flag) {
      if (!(this.mcAA.MC_FIELDsB instanceof MC_CLASSCD)
          || ((MC_CLASSCD) this.mcAA.MC_FIELDsB).MC_METHODyB() != entity) {
        this.mcAA.MC_FIELDsB = new MC_CLASSCD((MC_CLASSVA) entity);
      }

      this.clearState();
    } else {
      MC_CLASSDA location = this.mcAA.MC_FIELDsB.MC_METHODTE();
      MC_CLASSDA location2 = this.mcAA.MC_FIELDWA.MC_METHOD$B();
      MC_CLASSaA approximateNearest =
          MC_CLASSaA.MC_METHODXF(
              location.MC_FIELDlA - location2.MC_FIELDlA,
              location.MC_FIELDmA - location2.MC_FIELDmA,
              location.MC_FIELDnA - location2.MC_FIELDnA);
      location2 = this.mcAA.MC_FIELDsB.MC_METHODTE();
      this.mcAA.MC_FIELDsB =
          C.MC_METHODUE(
              location2,
              approximateNearest,
              new MC_CLASSMA(
                  MC_CLASSBD.MC_METHODXC(location2.MC_FIELDlA),
                  MC_CLASSBD.MC_METHODXC(location2.MC_FIELDmA),
                  MC_CLASSBD.MC_METHODXC(location2.MC_FIELDnA)));
    }

    if (this.isActive7()) {
      this.execute6();
    } else {
      this.execute7();
    }

    ClickMouseListener.enabled = true;
    if (super.moduleManager.clientSessionStateAdapter.methodInvoker2 != null) {
      super.moduleManager.clientSessionStateAdapter.methodInvoker2.setObject(this.mcAA);
    }

    ClickMouseListener.enabled = false;
    this.mcAA.MC_FIELDsB = hitResult;
    if (!this.visible) {
      this.writeObject(entity, flag);
    }

    return this.initialized;
  }

  private void writeObject(Object entity, boolean flag) {
    int intValue;
    if (!this.isActive7()
        || !this.isActive9()
        || (intValue = this.getInt2()) <= 0
        || intValue > 10) {
      if (flag) {
        this.mcAA.MC_FIELDvB.MC_METHODOB(this.mcAA.MC_FIELDWA, (MC_CLASSVA) entity);
      } else {
        this.mcAA.MC_FIELDWA.MC_METHODQC();
      }

      BoundingBoxAccess.setObject3(MC_CLASSFD.MC_FIELDwB);
    }
  }

  @Override
  public Object getObject5(Object blockPosition2) {
    MC_CLASSMA blockPosition = (MC_CLASSMA) blockPosition2;
    MC_CLASSOA shape;
    return (shape =
                this.mcAA
                    .MC_FIELDiB
                    .MC_METHODqC(blockPosition)
                    .MC_METHODYI(this.mcAA.MC_FIELDiB, blockPosition))
            == MC_CLASSZE.MC_METHODHI()
        ? null
        : shape.MC_METHOD7G();
  }

  @Override
  public int getInt8(Object blockState) {
    MC_CLASSZA fluidState;
    return (fluidState = ((MC_CLASSKA) blockState).MC_METHODuC()).MC_METHODwE()
        ? -1
        : fluidState.MC_METHOD7Q();
  }

  @Override
  public Object getObject11(Object blockPos) {
    return this.mcAA.MC_FIELDiB.MC_METHODvE((MC_CLASSMA) blockPos);
  }

  @Override
  public Object createObject(
      Object clipContext, Object fluidState, Object blockGetter, Object blockPos) {
    return ((MC_CLASS8C) clipContext)
        .MC_METHOD5L((MC_CLASSZA) fluidState, (MC_CLASSLA) blockGetter, (MC_CLASSMA) blockPos);
  }

  @Override
  public Object getObject6() {
    return this.mcAA.MC_FIELDiB.MC_METHODSO();
  }

  @Override
  public float getFloat2() {
    return this.mcAA.MC_FIELDWA.MC_METHODgB();
  }

  @Override
  public float getFloat3() {
    return this.mcAA.MC_FIELDWA.MC_METHODfB();
  }

  @Override
  public void applyFloat(float floatValue) {
    this.mcAA.MC_FIELDWA.MC_METHODqB(floatValue);
  }

  @Override
  public void setFloat(float floatValue) {
    this.mcAA.MC_FIELDWA.MC_METHODpB(floatValue);
  }

  @Override
  public Object getObject10(Object value) {
    return this.mcAA.MC_FIELDiB.MC_METHODSE(this.lookupInt(value));
  }

  @Override
  public int computeInt() {
    MC_CLASSlB textureAtlasSprite;
    if ((textureAtlasSprite = (MC_CLASSlB) RegistryAccessor.parseObject(1)) != null
        && this.mcAA.MC_METHOD7O() != null) {
      MC_CLASSkB identifier =
          (MC_CLASSkB)
              super.moduleManager.minecraftBridge.itemStackTransform.getObject(textureAtlasSprite);
      MC_CLASSXI texture;
      if ((texture = this.mcAA.MC_METHOD7O().MC_METHOD8Q(identifier)) != null) {
        return this.getInt(texture);
      }
    }

    return -1;
  }

  @Override
  public void updateObject(Object value, int intValue) {
    if (value instanceof MC_CLASS4A) {
      super.moduleManager.clientSessionStateAdapter.memberAccessorBase22.writeObject(
          value, intValue);
    }

    throw new ClientRuntimeException(StringTable.STR_NOT_ATTACK_PACKET);
  }

  private boolean isActive10() {
    MC_CLASS6B window;
    return (!(!matchesMc6B(window = this.mcAA.MC_METHODhB(), KeyCode.keyNameRegistry26)
        && !matchesMc6B(window, KeyCode.keyNameRegistry30)));
  }

  private static boolean matchesMc6B(MC_CLASS6B window, KeyNameRegistry keyNameRegistry) {
    return KeyboardDevice.matchesLong(window.MC_METHODiB(), keyNameRegistry);
  }

  @Override
  public void execute3() {
    while (this.mcAA.MC_FIELDxB.MC_FIELD2I.MC_METHODIC()) {
      if (!this.mcAA.MC_FIELDWA.MC_METHODdF()) {
        this.mcAA
            .MC_METHODEK()
            .MC_METHOD1B(
                new MC_CLASSlD(
                    MC_CLASSmD.MC_FIELDMC, MC_CLASSMA.MC_FIELDNC, MC_CLASSaA.MC_FIELDFC));
      }
    }

    while (this.mcAA.MC_FIELDxB.MC_FIELD3I.MC_METHODIC()) {
      BoundingBoxAccess.applyBoolean(this.isActive10());
    }

    if (this.mcAA.MC_FIELDWA.MC_METHODVA() && !this.mcAA.MC_FIELDxB.MC_FIELD6B.MC_METHODeC()) {
      this.mcAA.MC_FIELDvB.MC_METHOD9Q(this.mcAA.MC_FIELDWA);
    }
  }

  @Override
  public boolean matchesObject3(Object value) {
    return value instanceof MC_CLASSYI;
  }

  @Override
  public Object getObject2() {
    return this.minecraftVersionEntry.getMc_A();
  }

  @Override
  public Object getObject3() {
    return this.minecraftVersionEntry2.getMc_A();
  }

  @Override
  public Object getObject4() {
    return this.minecraftVersionEntry3.getMc_A();
  }

  @Override
  public Object getObject5() {
    return this.minecraftVersionEntry4.getMc_A();
  }
}
