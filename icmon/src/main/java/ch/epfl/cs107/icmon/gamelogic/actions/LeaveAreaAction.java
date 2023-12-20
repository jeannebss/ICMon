package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        08/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;
import ch.epfl.cs107.icmon.handler.ICMonFightableActor;

public class LeaveAreaAction implements Action {

    // The actor that will leave the area
    private final ICMonFightableActor actor;

    /**
     * Default LeaveAreaAction constructor
     * @param other (ICMonFightableActor): the actor that will leave the area
     */
    public LeaveAreaAction(ICMonFightableActor other) {
        this.actor = other;
    }

    /**
     * Performs the action by making the actor leave the area
     */
    @Override
    public void perform() {
        actor.leaveArea();
    }
}