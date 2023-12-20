package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        08/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;

public class RequestResumeAction implements Action {

    // The GameState used to request the resume, final because it won't change
    private final ICMon.ICMonGameState gameState;

    /**
     * Default RequestResumeAction constructor
     * @param gameState (ICMon.ICMonGameState): the ICMon.ICMonGameState used to request the resume
     */
    public RequestResumeAction(ICMon.ICMonGameState gameState){
        this.gameState=gameState;
    }

    /**
     * Performs the action, by requesting the resume through the GameState
     */
    @Override
    public void perform(){
        gameState.requestTheResume();
    }
}