package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        08/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;

public class SetPauseMenuAction implements Action {

    //The event that triggered the pause menu, final because it is not supposed to change
    private final ICMonEvent event;

    //The game state, final because it is not supposed to change
    private final ICMon.ICMonGameState gameState;

    /**
     * Constructor for the SetPauseMenuAction
     * @param event (ICMonEvent): the event that triggered the pause menu
     * @param gameState (ICMon.ICMonGameState): the game state
     */
    public SetPauseMenuAction(ICMonEvent event, ICMon.ICMonGameState gameState){
        this.event=event;
        this.gameState=gameState;
    }

    /**
     * Performs the action by setting the pause menu
     */
    @Override
    public void perform(){
        gameState.setThePauseMenu(event);
    }
}