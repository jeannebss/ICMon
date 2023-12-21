package ch.epfl.cs107.icmon.gamelogic.events;/*
 *	Author:      Jeanne Bassier
 *	Date:        30/11/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.items.ICMonItem;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.gamelogic.actions.RegisterinAreaAction;
import ch.epfl.cs107.play.areagame.area.Area;

public class CollectItemEvent extends ICMonEvent {

    // The item to collect
    private final ICMonItem item;

    /**
     * Default CollectItemEvent constructor
     * @param manager (ICMon): the EventManager of the game, not null
     * @param player (ICMonPlayer): the player of the game, not null
     * @param item (ICMonItem): the item to collect, not null
     * @param area (Area): the area where the item is, not null
     */
    public CollectItemEvent(ICMon.ICMonEventManager manager, ICMonPlayer player, ICMonItem item, ICMonItem secondItem, Area area){
        super(manager, player);
        this.item=item;
        //onStart(new LogAction("CollectItemEvent started !"));
        onStart(new RegisterinAreaAction(area,item));
        onStart(new RegisterinAreaAction(area,secondItem));
        //onComplete(new LogAction("CollectItemEvent completed !"));
    }

    /**
     * Updates the event
     * @param deltaTime elapsed time since last update, in seconds, non-negative
     */
    @Override
    public void update(float deltaTime) {
        if (item.isCollected() && !(isCompleted())){
            complete();
        }
    }

    /**
     * Interacts with the player by opening a dialog
     * @param other (ICShopAssistant): the assistant to interact with, not null
     * @param isCellInteraction (boolean): whether the interaction is a cell interaction or not
     */
    @Override
    public void interactWith(ICShopAssistant other , boolean isCellInteraction){
        if (other.wantsViewInteraction()) {
            //System.out.println("This is an interaction between the player and ICShopAssistant based on events !");
            player.openDialog("collect_item_event_interaction_with_icshopassistant");
        }
    }
}