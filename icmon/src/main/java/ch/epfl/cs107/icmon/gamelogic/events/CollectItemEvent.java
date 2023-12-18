package ch.epfl.cs107.icmon.gamelogic.events;/*
 *	Author:      Jeanne Bassier
 *	Date:        30/11/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.items.ICBall;
import ch.epfl.cs107.icmon.actor.items.ICMonItem;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.actor.npc.ProfOak;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.icmon.gamelogic.actions.LogAction;
import ch.epfl.cs107.icmon.gamelogic.actions.RegisterinAreaAction;
import ch.epfl.cs107.icmon.gamelogic.mailbox.PassDoorMessage;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.Dialog;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

import java.util.Collections;

public class CollectItemEvent extends ICMonEvent {
    private ICMonItem item;
    public CollectItemEvent(ICMon.ICMonEventManager game, ICMonPlayer player, ICMonItem item, Area area){
        super(game, player);
        this.item=item;
        onStart(new LogAction("CollectItemEvent started !"));
        onComplete(new LogAction("CollectItemEvent completed !"));
        onStart(new RegisterinAreaAction(area,item));
    }

    @Override
    public void update(float deltaTime) {
        if (item.isCollected() && !(isCompleted())){
            complete();
        }
    }
    public void interactWith(ICShopAssistant assistant , boolean isCellInteraction){
        if (assistant.wantsViewInteraction()) {
            //System.out.println("This is an interaction between the player and ICShopAssistant based on events !");
            player.openDialog("collect_item_event_interaction_with_icshopassistant");
        }
    }
}
