package ch.epfl.cs107.icmon.gamelogic.events;/*
 *	Author:      Jeanne Bassier
 *	Date:        18/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.gamelogic.actions.CompleteEventAction;
import ch.epfl.cs107.icmon.gamelogic.actions.StartEventAction;

public class ICMonChainedEvent extends ICMonEvent{

    /**
     * Default ICMonChainedEvent constructor
     * @param manager (ICMonEventManager): the manager of the event
     * @param player (ICMonPlayer): the player of the game
     * @param event (ICMonEvent): the first event of the chain
     * @param chain (ICMonEvent...): the other events of the chain
     */
    public ICMonChainedEvent(ICMon.ICMonEventManager manager, ICMonPlayer player, ICMonEvent event, ICMonEvent ... chain){
        super(manager,player);
        onStart(new StartEventAction(event));
        event.onComplete(new StartEventAction(chain[0]));
        for (int i =0; i<chain.length-1;++i){
            chain[i].onComplete(new StartEventAction(chain[i+1]));
        }
        chain[chain.length-1].onComplete(new CompleteEventAction(this));
    }

    /**
     * Updates the event
     * @param deltaTime elapsed time since last update, in seconds, non-negative
     */
    @Override
    public void update(float deltaTime) {
    }
}