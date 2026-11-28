package com.doomsdayclient.mc.chat;

import com.doomsdayclient.command.chat.ChatScreen1_16;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastHashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.obf.MC_CLASS5F;
import net.minecraft.obf.MC_CLASSAA;
import net.minecraft.obf.MC_CLASSGA;
import net.minecraft.obf.MC_CLASSPA;
import net.minecraft.obf.MC_CLASSTA;
import net.minecraft.obf.MC_CLASScF;
import net.minecraft.obf.MC_CLASSsC;

public class ModernChatScreen1_16 extends ModernChatScreenAdapter {
  public MC_CLASSAA mcAA = MC_CLASSAA.MC_METHODAA();
  public Map map;
  public MC_CLASScF mccF;
  public FastHashMap fastHashMap2 = new FastHashMap();

  private MC_CLASSsC createMcsC(MC_CLASSTA item, MC_CLASSPA entity, MC_CLASSsC mcsC) {
    if (item.MC_METHODzD().equals(entity.MC_METHODyD().MC_METHODzD())) {
      if (item.MC_METHODRF().MC_METHOD_E() != null) {
        mcsC = item.MC_METHODRF().MC_METHOD_E();
      }

      return mcsC;
    } else {
      Iterator iterator = item.MC_METHODSF().iterator();

      while (iterator.hasNext()) {
        if ((item = (MC_CLASSTA) iterator.next()).MC_METHODRF().MC_METHOD_E() != null) {
          mcsC = item.MC_METHODRF().MC_METHOD_E();
        }

        MC_CLASSsC mcsC2;
        if ((mcsC2 = this.createMcsC(item, entity, mcsC)) != null) {
          return mcsC2;
        }
      }

      return null;
    }
  }

  @Override
  public int getInt(Object entity) {
    MC_CLASSsC mcsC;
    return (mcsC = this.createMcsC(((MC_CLASSPA) entity).MC_METHODGP(), (MC_CLASSPA) entity, null))
            != null
        ? mcsC.MC_METHODAF()
        : 16777215;
  }

  @Override
  public void update() {
    super.update();
    if (this.mcAA.MC_FIELDjA != null) {
      if (this.mccF != this.mcAA.MC_FIELDjA.MC_METHODdO()) {
        this.mccF = this.mcAA.MC_FIELDjA.MC_METHODdO();
        this.map =
            (Map)
                super.moduleManager.worldStateAdapter.memberAccessorBase72.readObject(
                    this.mcAA.MC_FIELDjA.MC_METHODdO());
      }

      if (this.fastHashMap2.getInt() > 0) {
        ChatLineFilter chatLineFilter = this.fastHashMap2.getChatLineFilter();

        while (chatLineFilter.isActive()) {
          CollectionPredicate collectionPredicat;
          if (((ChatScreen1_16)
                      (collectionPredicat = chatLineFilter.getCollectionPredicat()).object2)
                  .getProtectedString()
              == null) {
            this.map.put(
                (String) collectionPredicat.object,
                (MC_CLASS5F) ((ChatScreen1_16) collectionPredicat.object2).getMcIE());
            chatLineFilter.execute();
          } else if ((MC_CLASS5F) this.map.get(collectionPredicat.object)
              != collectionPredicat.object2) {
            this.map.put(
                (String) collectionPredicat.object, (MC_CLASS5F) collectionPredicat.object2);
          }
        }
      }
    }
  }

  @Override
  public void execute() {
    ChatLineFilter chatLineFilter = this.fastHashMap2.getChatLineFilter();

    while (chatLineFilter.isActive()) {
      CollectionPredicate collectionPredicat = chatLineFilter.getCollectionPredicat();
      this.map.put(
          (String) collectionPredicat.object,
          (MC_CLASS5F) ((ChatScreen1_16) collectionPredicat.object2).getMcIE());
    }

    this.fastHashMap2.execute();
  }

  @Override
  public void applyObject(Object playerEntity, ProtectedString text) {
    if (playerEntity instanceof MC_CLASSGA) {
      MC_CLASSGA playerEntity2;
      String scoreboardName = (playerEntity2 = (MC_CLASSGA) playerEntity).MC_METHODER();
      ChatScreen1_16 chatScreen1_16;
      if ((chatScreen1_16 = (ChatScreen1_16) this.fastHashMap2.getObject(scoreboardName)) == null) {
        chatScreen1_16 = new ChatScreen1_16(text, playerEntity2, super.moduleManager);
        this.fastHashMap2.createObject(scoreboardName, chatScreen1_16);
        return;
      }

      chatScreen1_16.setProtectedString(text);
    }
  }
}
