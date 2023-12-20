package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        18/12/2023
 */

import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;

public class CompleteEventAction implements Action{

    //event to complete, final because it won't change
    private final ICMonEvent event;

    /**
     * Default CompleteEventAction constructor
     * @param event (ICMonEvent): event to complete
     */
    public CompleteEventAction(ICMonEvent event){
        this.event=event;
    }

    /**
     * Perform the event by completing it
     */
    @Override
    public void perform(){
        event.complete();
    }
}