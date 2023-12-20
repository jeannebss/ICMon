package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        03/12/2023
 */

import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;

public class StartEventAction implements Action {

    // The event to start, final because it should not change
    private final ICMonEvent event;

    /**
     * Default StartEventAction constructor
     * @param event (ICMonEvent): the event to start
     */
    public StartEventAction(ICMonEvent event){
        this.event=event;
    }

    /**
     * Perform the action by starting the event
     */
    @Override
    public void perform(){
        event.start();
    }
}