package com.doomsdayclient.mc.chat;

import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastHashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.obf.MC_CLASS1A;
import net.minecraft.obf.MC_CLASSBB;
import net.minecraft.obf.MC_CLASSCA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSMC;
import net.minecraft.obf.MC_CLASSOA;
import net.minecraft.obf.MC_CLASSoC;

public class ModernChatScreen1_14 extends ModernChatScreenAdapter {
  public MC_CLASSCA mcCA = MC_CLASSCA.MC_METHODCA();
  public Map map;
  public MC_CLASSMC mcMC;
  public FastHashMap fastHashMap2 = new FastHashMap();

  private Integer createInteger(MC_CLASSJA item, MC_CLASSOA entity, Integer integer) {
    if (item.MC_METHODaB().equals(entity.MC_METHODmG().MC_METHODaB())) {
      MC_CLASS1A color2;
      if ((color2 = item.MC_METHODjG().MC_METHOD_A()) != null) {
        integer = color2.MC_METHODkG();
      }

      return integer;
    } else {
      Iterator iterator = item.MC_METHODlG().iterator();

      while (iterator.hasNext()) {
        MC_CLASS1A color3;
        if ((color3 = (item = (MC_CLASSJA) iterator.next()).MC_METHODjG().MC_METHOD_A()) != null) {
          integer = color3.MC_METHODkG();
        }

        Integer integer2;
        if ((integer2 = this.createInteger(item, entity, integer)) != null) {
          return integer2;
        }
      }

      return null;
    }
  }

  @Override
  public int getInt(Object entity) {
    Integer integer;
    return (integer =
                this.createInteger(((MC_CLASSOA) entity).MC_METHODiG(), (MC_CLASSOA) entity, null))
            != null
        ? integer
        : 16777215;
  }

  @Override
  public void update() {
    super.update();
    if (this.mcCA.MC_FIELDRA != null) {
      if (this.mcMC != this.mcCA.MC_FIELDRA.MC_METHODFG()) {
        this.mcMC = this.mcCA.MC_FIELDRA.MC_METHODFG();
        this.map =
            (Map)
                super.moduleManager.worldStateAdapter.memberAccessorBase72.readObject(
                    this.mcCA.MC_FIELDRA.MC_METHODFG());
      }

      if (this.fastHashMap2.getInt() > 0) {
        ChatLineFilter chatLineFilter = this.fastHashMap2.getChatLineFilter();

        while (chatLineFilter.isActive()) {
          CollectionPredicate collectionPredicat;
          if (((com.doomsdayclient.command.chat.ChatScreen1_13)
                      (collectionPredicat = chatLineFilter.getCollectionPredicat()).object2)
                  .getProtectedString()
              == null) {
            this.map.put(
                (String) collectionPredicat.object,
                (MC_CLASSoC)
                    ((com.doomsdayclient.command.chat.ChatScreen1_13) collectionPredicat.object2)
                        .getMcIE());
            chatLineFilter.execute();
          } else if ((MC_CLASSoC) this.map.get(collectionPredicat.object)
              != collectionPredicat.object2) {
            this.map.put(
                (String) collectionPredicat.object, (MC_CLASSoC) collectionPredicat.object2);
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
          (MC_CLASSoC)
              ((com.doomsdayclient.command.chat.ChatScreen1_13) collectionPredicat.object2)
                  .getMcIE());
    }

    this.fastHashMap2.execute();
  }

  @Override
  public void applyObject(Object playerEntity, ProtectedString text) {
    if (playerEntity instanceof MC_CLASSBB) {
      MC_CLASSBB playerEntity2;
      String scoreboardName = (playerEntity2 = (MC_CLASSBB) playerEntity).MC_METHODdH();
      com.doomsdayclient.command.chat.ChatScreen1_13 chatScreen1_13;
      if ((chatScreen1_13 =
              (com.doomsdayclient.command.chat.ChatScreen1_13)
                  this.fastHashMap2.getObject(scoreboardName))
          == null) {
        chatScreen1_13 =
            new com.doomsdayclient.command.chat.ChatScreen1_13(
                text, playerEntity2, super.moduleManager);
        this.fastHashMap2.createObject(scoreboardName, chatScreen1_13);
        return;
      }

      chatScreen1_13.setProtectedString(text);
    }
  }
}
