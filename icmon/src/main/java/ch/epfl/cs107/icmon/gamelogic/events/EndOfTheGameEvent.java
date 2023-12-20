package ch.epfl.cs107.icmon.gamelogic.events;/*
 *	Author:      Jeanne Bassier
 *	Date:        03/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.gamelogic.actions.LogAction;

public class EndOfTheGameEvent extends ICMonEvent {

    // Indicates if the interaction with the ICShopAssistant has already happened
    private boolean interactionHappend=false;

    /**
     * Default EndOfTheGameEvent constructor
     * @param manager (ICMonEventManager): the manager of the event
     * @param player (ICMonPlayer): the player
     */
    public EndOfTheGameEvent(ICMon.ICMonEventManager manager, ICMonPlayer player) {
        super(manager, player);
        onStart(new LogAction("End of the game Starte"));
        onComplete(new LogAction("End of the game finished"));
    }

    /**
     * Interact with the ICShopAssistant by opening a dialog
     * @param other (ICShopAssistant): the assistant
     * @param isCellInteraction (boolean): true if the interaction is a cell interaction
     */
    @Override
    public void interactWith(ICShopAssistant other , boolean isCellInteraction){
        if (other.wantsViewInteraction()) {
            System.out.println("I heard that you were able to implement this step successfully. Congrats !");
            player.openDialog("end_of_game_event_interaction_with_icshopassistant");
            interactionHappend=true;
        }
    }

    /**
     * Update the event
     * @param deltaTime (float): the time elapsed since the last update
     */
    @Override
    public void update(float deltaTime) {
        if (!isCompleted() && interactionHappend){
            complete();
        }
    }
}