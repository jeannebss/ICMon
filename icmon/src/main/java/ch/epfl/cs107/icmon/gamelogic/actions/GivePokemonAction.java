package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        18/12/2023
 */

import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;

public class GivePokemonAction implements Action{
    private ICMonPlayer player;
    private Pokemon pokemon;
    public GivePokemonAction(ICMonPlayer player, Pokemon pokemon){
        this.player=player;
        this.pokemon=pokemon;
    }
    @Override
    public void perform(){
        player.addPokemon(pokemon);
    }
}
