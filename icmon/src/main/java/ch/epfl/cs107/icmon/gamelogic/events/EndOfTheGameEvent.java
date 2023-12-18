package ch.epfl.cs107.icmon.gamelogic.events;/*
 *	Author:      Jeanne Bassier
 *	Date:        03/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.gamelogic.actions.LogAction;
import ch.epfl.cs107.play.engine.actor.Dialog;

public class EndOfTheGameEvent extends ICMonEvent {
    private boolean interactionHappend=false;
    public EndOfTheGameEvent(ICMon.ICMonEventManager game, ICMonPlayer player) {
        super(game, player);
        onStart(new LogAction("End of the game Starte"));
        onComplete(new LogAction("End of the game finished"));
    }
    public void interactWith(ICShopAssistant assistant , boolean isCellInteraction){
        if (assistant.wantsViewInteraction()) {
            System.out.println("I heard that you were able to implement this step successfully. Congrats !");
            player.openDialog("end_of_game_event_interaction_with_icshopassistant");
            interactionHappend=true;
        }
    }
    @Override
    public void update(float deltaTime) {
        if (!isCompleted() && interactionHappend){
            complete();
        }
    }
}
