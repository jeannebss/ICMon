package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        03/12/2023
 */

import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;

public class StartEventAction implements Action {
    private ICMonEvent event;
    public StartEventAction(ICMonEvent event){
        this.event=event;
    }
    @Override
    public void perform(){
        event.start();
    }
}