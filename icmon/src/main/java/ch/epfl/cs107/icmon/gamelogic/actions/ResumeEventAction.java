package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        08/12/2023
 */

import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;

import java.util.List;

public class ResumeEventAction implements Action{

    //Event to keep, final because it should never change
    private final ICMonEvent event;

    //Events to resume, final because it is set in the constructor and never changed
    private final List<ICMonEvent> events;

    /**
     * Constructor for the ResumeEventAction
     * @param event (ICMonEvent): the event to resume
     */
    public ResumeEventAction(ICMonEvent event, List<ICMonEvent> events){
        this.event=event;
        this.events=events;
    }

    /**
     * Performs the action by resuming the events
     */
    @Override
    public void perform(){
        for(ICMonEvent e: events){
            if(e!=event){
                e.resume();
            }
        }
    }
}