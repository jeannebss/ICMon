package ch.epfl.cs107.icmon.gamelogic.mailbox;/*
 *	Author:      Jeanne Bassier
 *	Date:        04/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.area.ICMonArea;

public class PassDoorMessage extends GamePlayMessage{
    private ICMon.ICMonGameState gameState;
    private Door door;
    public PassDoorMessage(ICMon.ICMonGameState gameState, Door door){
        this.gameState=gameState;
        this.door = door;
    }
    @Override
    public void process() {
        gameState.passDoor(door);
    }
}
