package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        18/12/2023
 */

import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;

public class CompleteEventAction implements Action{
    private ICMonEvent event;
    public CompleteEventAction(ICMonEvent event){
        this.event=event;
    }
    @Override
    public void perform(){
        event.complete();
    }
}
