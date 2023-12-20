package ch.epfl.cs107.icmon.gamelogic.events;/*
 *	Author:      Jeanne Bassier
 *	Date:        18/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.npc.Garry;
import ch.epfl.cs107.icmon.gamelogic.actions.LogAction;

public class FirstInteractionWithGarryEvent extends ICMonEvent{

    //Indicates if the player has interacted with Garry
    private boolean interacted=false;

    //The player that interacts with Garry, final because it should not change
    private final ICMonPlayer player;

    /**
     * Constructor for the FirstInteractionWithGarryEvent
     * @param manager (ICMonEventManager): the manager of the event
     * @param player (ICMonPlayer): the player that interacts with Garry
     */
    public FirstInteractionWithGarryEvent(ICMon.ICMonEventManager manager, ICMonPlayer player){
        super(manager,player);
        this.player=player;
        onStart(new LogAction("interaction with Garry started"));
        onComplete(new LogAction("interaction with Garry finished"));
    }

    /**
     * Interacts with Garry if the player wants to, by fighting its pokemon
     * @param other (Garry): the garry that the player interacts with
     * @param isCellInteraction (boolean): indicates if the interaction is a cell interaction
     */
    @Override
    public void interactWith(Garry other , boolean isCellInteraction){
        if (other.wantsViewInteraction()) {
            player.fight(other, player.getPokemons());
            interacted=true;
        }
    }

    /**
     * Updates the event
     * @param deltaTime (float): the time elapsed since the last update
     */
    @Override
    public void update(float deltaTime) {
        if (!isCompleted() && interacted){
            complete();
        }
    }
}