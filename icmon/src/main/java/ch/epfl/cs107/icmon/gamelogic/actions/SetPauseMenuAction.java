package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        08/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;

public class SetPauseMenuAction implements Action {
    private ICMonEvent event;
    private ICMon.ICMonGameState gameState;
    public SetPauseMenuAction(ICMonEvent event, ICMon.ICMonGameState gameState){
        this.event=event;
        this.gameState=gameState;
    }
    @Override
    public void perform(){
        gameState.setThePauseMenu(event);
    }
}
