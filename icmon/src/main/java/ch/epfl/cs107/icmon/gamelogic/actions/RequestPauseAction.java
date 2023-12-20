package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        08/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;

public class RequestPauseAction implements Action {

    // The GameState used to request the pause, final because it won't change
    private final ICMon.ICMonGameState gameState;

    /**
     * Default RequestPauseAction constructor
     * @param gameState (ICMon.ICMonGameState): the GameState used to request the pause
     */
    public RequestPauseAction(ICMon.ICMonGameState gameState){
        this.gameState=gameState;
    }

    /**
     * Performs the action by requesting the pause through the GameState
     */
    @Override
    public void perform(){
        gameState.requestThePause();
    }
}