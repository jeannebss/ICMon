package ch.epfl.cs107.icmon.gamelogic.mailbox;/*
 *	Author:      Jeanne Bassier
 *	Date:        04/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.Door;

public class PassDoorMessage extends GamePlayMessage{

    // The GameState to use, final because it won't change
    private final ICMon.ICMonGameState gameState;

    // The door to pass, final because it won't change
    private final Door door;

    /**
     * Default PassDoorMessage constructor
     * @param gameState (ICMonGameState): the game state
     * @param door (Door): the door to pass
     */
    public PassDoorMessage(ICMon.ICMonGameState gameState, Door door){
        this.gameState=gameState;
        this.door = door;
    }

    /**
     * Processes the message by passing the door through the game state
     */
    @Override
    public void process() {
        gameState.passDoor(door);
    }
}