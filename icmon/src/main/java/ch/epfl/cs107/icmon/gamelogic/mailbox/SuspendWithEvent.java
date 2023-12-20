package ch.epfl.cs107.icmon.gamelogic.mailbox;/*
 *	Author:      Jeanne Bassier
 *	Date:        05/12/2023
 */

import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;

public class SuspendWithEvent extends GamePlayMessage {

    // The event to start, final because it won't change
    private final ICMonEvent event;

    /**
     * Default SuspendWithEvent constructor
     * @param event (ICMonEvent): the event to start
     */
    public SuspendWithEvent(ICMonEvent event){
        this.event=event;
    }

    /**
     * Starts the event
     */
    @Override
    public void process() {
        event.start();
    }
}
