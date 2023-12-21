package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        08/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;

import java.util.List;

public class ResumeEventAction implements Action{

    //Event to keep, final because it should never change
    private final ICMonEvent event;

    // The game state, final because it should not change
    private final ICMon.ICMonGameState gameState;

    /**
     * Constructor for the ResumeEventAction
     * @param event (ICMonEvent): the event to resume
     */
    public ResumeEventAction(ICMonEvent event, ICMon.ICMonGameState gameState) {
        this.event=event;
        this.gameState=gameState;
    }

    /**
     * Performs the action by resuming the events through the game state
     */
    @Override
    public void perform(){
        gameState.resumeOtherEvents(event);
    }
}