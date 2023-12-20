package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        03/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;

import java.util.List;

public class UnRegisterEventAction implements Action {

    // Event to unregister, final because it should not change
    private final ICMonEvent event;

    // GameState used to unregister the event, final because it should not change
    private final ICMon.ICMonEventManager game;

    /**
     * Constructor for the UnRegisterEventAction
     * @param game (ICMonEventManager): the game
     * @param event (ICMonEvent): the event to unregister
     */
    public UnRegisterEventAction(ICMon.ICMonEventManager game, ICMonEvent event){
        this.event = event;
        this.game=game;
    }

    /**
     * Performs the action by unregistering the event
     */
    @Override
    public void perform() {
        game.unRegisterEvent(event);
    }
}