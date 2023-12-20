package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        16/12/2023
 */

import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;

import java.util.List;

public class SuspendEventAction implements Action{

    // The event to keep, final because it should not change
    private final ICMonEvent event;

    //The events to suspend, final because it should not change
    private final List<ICMonEvent> events;

    /**
     * Constructor for the SuspendEventAction
     * @param event (ICMonEvent): the event to suspend
     * @param events (List<ICMonEvent>): the events to suspend
     */
    public SuspendEventAction(ICMonEvent event, List<ICMonEvent> events){
        this.event=event;
        this.events=events;
    }

    /**
     * Performs the action by suspending the events
     */
    @Override
    public void perform(){
        for (ICMonEvent icMonEvent : events) {
            if (icMonEvent != event) {
                icMonEvent.suspend();
            }
        }
    }
}