package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        03/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;

import java.util.List;

public class UnRegisterEventAction implements Action {
    private ICMonEvent event;
    private ICMon.ICMonEventManager game;
    public UnRegisterEventAction(ICMon.ICMonEventManager game, ICMonEvent event){
        this.event = event;
        this.game=game;
    }
    @Override
    public void perform() {
        game.unRegisterEvent(event);
    }
}
