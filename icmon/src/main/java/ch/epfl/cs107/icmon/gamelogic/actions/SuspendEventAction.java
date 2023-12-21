package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        16/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;

import java.util.List;

public class SuspendEventAction implements Action{

    // The event to keep, final because it should not change
    private final ICMonEvent event;

    // The game state, final because it should not change
    private final ICMon.ICMonGameState gameState;

    /**
     * Constructor for the SuspendEventAction
     * @param event (ICMonEvent): the event to suspend
     * @param gameState (List<ICMonEvent>): the events to suspend
     */
    public SuspendEventAction(ICMonEvent event, ICMon.ICMonGameState gameState) {
        this.event=event;
        this.gameState=gameState;
    }

    /**
     * Performs the action by suspending the others events through the game state
     */
    @Override
    public void perform(){
        gameState.suspendOtherEvents(event);
    }
}