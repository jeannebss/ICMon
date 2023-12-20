package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        18/12/2023
 */

import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;

public class GivePokemonAction implements Action{

    // Player to give the pokemon to, final because it won't change
    private final ICMonPlayer player;

    // Pokemon to give, final because it won't change
    private final Pokemon pokemon;

    /**
     * Constructor for the GivePokemonAction
     * @param player (ICMonPlayer): player to give the pokemon to
     * @param pokemon (Pokemon): pokemon to give
     */
    public GivePokemonAction(ICMonPlayer player, Pokemon pokemon){
        this.player=player;
        this.pokemon=pokemon;
    }

    /**
     * Perform the action by adding the pokemon to the player's pokemon list
     */
    @Override
    public void perform(){
        player.addPokemon(pokemon);
    }
}
