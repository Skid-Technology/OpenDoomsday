package com.doomsdayclient.mc.chat;

import com.doomsdayclient.command.chat.ChatScreen1_14;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.util.collections.CollectionPredicate;
import com.doomsdayclient.util.collections.FastHashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.obf.MC_CLASSHA;
import net.minecraft.obf.MC_CLASSJA;
import net.minecraft.obf.MC_CLASSLA;
import net.minecraft.obf.MC_CLASSiA;
import net.minecraft.obf.MC_CLASSiB;
import net.minecraft.obf.MC_CLASSjB;
import net.minecraft.obf.MC_CLASStA;

public class ModernChatScreen1_15 extends ModernChatScreenAdapter {
  public MC_CLASSHA mcHA = MC_CLASSHA.MC_METHODMA();
  public Map map;
  public MC_CLASSjB mcjB;
  public FastHashMap fastHashMap2 = new FastHashMap();

  private Integer createInteger(MC_CLASSJA item, MC_CLASSLA entity, Integer integer) {
    if (item.MC_METHOD_C().equals(entity.MC_METHODAD().MC_METHOD_C())) {
      MC_CLASSiA color2;
      if ((color2 = item.MC_METHOD9C().MC_METHODrA()) != null) {
        integer = color2.MC_METHOD0C();
      }

      return integer;
    } else {
      Iterator iterator = item.MC_METHOD$C().iterator();

      while (iterator.hasNext()) {
        MC_CLASSiA color3;
        if ((color3 = (item = (MC_CLASSJA) iterator.next()).MC_METHOD9C().MC_METHODrA()) != null) {
          integer = color3.MC_METHOD0C();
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
                this.createInteger(((MC_CLASSLA) entity).MC_METHOD8C(), (MC_CLASSLA) entity, null))
            != null
        ? integer
        : 16777215;
  }

  @Override
  public void update() {
    super.update();
    if (this.mcHA.MC_FIELDEA != null) {
      if (this.mcjB != this.mcHA.MC_FIELDEA.MC_METHODHE()) {
        this.mcjB = this.mcHA.MC_FIELDEA.MC_METHODHE();
        this.map =
            (Map)
                super.moduleManager.worldStateAdapter.memberAccessorBase72.readObject(
                    this.mcHA.MC_FIELDEA.MC_METHODHE());
      }

      if (this.fastHashMap2.getInt() > 0) {
        ChatLineFilter chatLineFilter = this.fastHashMap2.getChatLineFilter();

        while (chatLineFilter.isActive()) {
          CollectionPredicate collectionPredicat;
          if (((ChatScreen1_14)
                      (collectionPredicat = chatLineFilter.getCollectionPredicat()).object2)
                  .getProtectedString()
              == null) {
            this.map.put(
                (String) collectionPredicat.object,
                (MC_CLASSiB) ((ChatScreen1_14) collectionPredicat.object2).getMcIE());
            chatLineFilter.execute();
          } else if ((MC_CLASSiB) this.map.get(collectionPredicat.object)
              != collectionPredicat.object2) {
            this.map.put(
                (String) collectionPredicat.object, (MC_CLASSiB) collectionPredicat.object2);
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
          (MC_CLASSiB) ((ChatScreen1_14) collectionPredicat.object2).getMcIE());
    }

    this.fastHashMap2.execute();
  }

  @Override
  public void applyObject(Object playerEntity, ProtectedString text) {
    if (playerEntity instanceof MC_CLASStA) {
      MC_CLASStA playerEntity2;
      String scoreboardName = (playerEntity2 = (MC_CLASStA) playerEntity).MC_METHOD9D();
      ChatScreen1_14 chatScreen1_14;
      if ((chatScreen1_14 = (ChatScreen1_14) this.fastHashMap2.getObject(scoreboardName)) == null) {
        chatScreen1_14 = new ChatScreen1_14(text, playerEntity2, super.moduleManager);
        this.fastHashMap2.createObject(scoreboardName, chatScreen1_14);
        return;
      }

      chatScreen1_14.setProtectedString(text);
    }
  }
}
