package com.doomsdayclient.render.shader;

import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.text.StringTable;
import java.util.List;
import net.minecraft.obf.MC_CLASS.A;
import net.minecraft.obf.MC_CLASS0A;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSLA;

public class EntityOutlineShaderPass1_17 extends EntityOutlineShaderPass {
  public MC_CLASSAA mcAA;
  public MC_CLASS0A mc0A;
  public MC_CLASS0A mc0A2;
  public MC_CLASS0A mc0A3;
  public Object object;
  public MC_CLASSLA mcLA = MC_CLASSLA.MC_METHODBA();
  public boolean enabled;

  @Override
  public void execute() {
    if (this.object != this.mcLA.MC_FIELDsA.MC_METHOD6A() || this.mcAA == null && !this.enabled) {
      this.object = this.mcLA.MC_FIELDsA.MC_METHOD6A();

      try {
        Object value =
            super.moduleManager.clientSessionStateAdapter.memberAccessorBase43.readObject(
                this.mcLA.MC_FIELDsA);
        List<?> shaderPasses =
            (List<?>)
                super.moduleManager.clientSessionStateAdapter.memberAccessorBase44.readObject(
                    value);
        if (shaderPasses == null) {
          this.enabled = true;
          return;
        }

        for (int shaderPassIndex = 0; shaderPassIndex < shaderPasses.size(); shaderPassIndex++) {
          MC_CLASSAA mcAA2 = ((A) shaderPasses.get(shaderPassIndex)).MC_METHOD7A();
          String text =
              (String)
                  super.moduleManager.clientSessionStateAdapter.memberAccessorBase46.readObject(
                      mcAA2);
          if (StringTable.STR_ENTITY_OUTLINE.checkString(text)) {
            this.mcAA = mcAA2;
            this.mc0A = this.mcAA.MC_METHOD8A("ProjMat");
            this.mc0A2 = this.mcAA.MC_METHOD8A("InSize");
            this.mc0A3 = this.mcAA.MC_METHOD8A("OutSize");
            return;
          }
        }

        return;
      } catch (Throwable exception) {
        ClientLog.applyThrowable(exception);
        this.enabled = true;
      }
    }
  }

  @Override
  public void setObject(Object object2) {
    super.moduleManager.minecraftBridge.minecraftGameBridge.updateObject(this.mc0A, object2);
  }

  @Override
  public void applyFloat(float floatValue, float floatValue2) {
    this.mc0A2.MC_METHOD9A(floatValue, floatValue2);
  }

  @Override
  public void updateFloat(float floatValue, float floatValue2) {
    this.mc0A3.MC_METHOD9A(floatValue, floatValue2);
  }

  @Override
  public void setInt(int intValue) {
    this.mcAA.MC_METHOD0A(
        "DiffuseSampler", new EntityOutlineShaderPassSupplier1_17(this, intValue));
  }

  @Override
  public void tick() {
    this.mcAA.MC_METHOD$A();
  }

  @Override
  public void update() {
    this.mcAA.MC_METHOD_A();
  }

  @Override
  public void onUpdate() {
    this.mcAA.MC_METHOD0A("DiffuseSampler", null);
  }

  @Override
  public boolean isActive() {
    return (this.mcAA != null);
  }

  @Override
  public Object getObject() {
    return this.mcAA;
  }
}
