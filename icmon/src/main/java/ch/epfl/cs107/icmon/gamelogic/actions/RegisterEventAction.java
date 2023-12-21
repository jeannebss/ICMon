package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        03/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;

public class RegisterEventAction implements Action {

    // Event to register, final because it should not be modified
    private final ICMonEvent event;

    // GameState used to register the event, final because it should not be modified
    private final ICMon.ICMonEventManager manager;

    /**
     * Constructor for the RegisterEventAction
     * @param manager (ICMon.ICMonEventManager): the game to register the event to
     * @param event (ICMonEvent): the event to register
     */
    public RegisterEventAction(ICMon.ICMonEventManager manager, ICMonEvent event){
        this.event = event;
        this.manager = manager;
    }

    /**
     * Performs the action, by registering the event to the game
     */
    @Override
    public void perform() {
        manager.registerEvent(event);
    }
}