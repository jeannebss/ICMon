package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        08/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;
import ch.epfl.cs107.icmon.handler.ICMonFightableActor;

public class LeaveAreaAction implements Action {
    private ICMonFightableActor actor;

    public LeaveAreaAction(ICMonFightableActor other) {
        this.actor = other;
    }

    @Override
    public void perform() {
        actor.leaveArea();
    }
}