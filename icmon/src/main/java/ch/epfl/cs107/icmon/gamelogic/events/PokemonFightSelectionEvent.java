package ch.epfl.cs107.icmon.gamelogic.events;/*
 *	Author:      Jeanne Bassier
 *	Date:        17/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;

public class PokemonFightSelectionEvent extends ICMonEvent{
    public PokemonFightSelectionEvent(ICMon.ICMonEventManager game, ICMonPlayer player){
        super(game,player);
    }
    @Override
    public void update(float deltaTime) {

    }
}
