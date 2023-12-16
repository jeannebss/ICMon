package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        08/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;

public class RequestResumeAction implements Action {
    private ICMon.ICMonGameState gameState;
    public RequestResumeAction(ICMon.ICMonGameState gameState){
        this.gameState=gameState;
    }
    @Override
    public void perform(){
        gameState.requestTheResume();
    }
}
