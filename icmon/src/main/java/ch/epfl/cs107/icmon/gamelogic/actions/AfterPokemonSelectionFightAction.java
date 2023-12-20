package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        17/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.npc.Garry;
import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.gamelogic.events.PokemonFightEvent;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFight;
import ch.epfl.cs107.icmon.gamelogic.fights.PokemonSelectionMenu;
import ch.epfl.cs107.icmon.gamelogic.mailbox.SuspendWithEvent;
import ch.epfl.cs107.icmon.handler.ICMonFightableActor;

public class AfterPokemonSelectionFightAction implements Action{

    // Player qui interagit avec le Pokemon, final car on ne change pas de joueur
    private final ICMonPlayer player;

    // GameState qui contient les informations sur le jeu, final car on ne change pas de GameState
    private final ICMon.ICMonGameState gameState;

    // Pokemon avec lequel on interagit, final car on ne change pas de Pokemon
    private final ICMonFightableActor actor;

    // Manager qui gère les événements, final car on ne change pas de manager
    private final ICMon.ICMonEventManager manager;

    // Menu de sélection des Pokemons
    private final PokemonSelectionMenu selectionMenu;

    /**
     * Default AfterPokemonSelectionFightAction constructor
     * @param player (ICMonPlayer): the player that interacts with the Pokemon, not null
     * @param manager (ICMonEventManager): the manager that manages the events, not null
     * @param gameState (ICMonGameState): the gameState that contains the information about the game, not null
     * @param selectionMenu (PokemonSelectionMenu): the menu that contains the Pokemons, not null
     * @param actor (ICMonFightableActor): the Pokemon with which we interact, not null, or Garry
     */
    public AfterPokemonSelectionFightAction(ICMonPlayer player, ICMon.ICMonEventManager manager, ICMon.ICMonGameState gameState, PokemonSelectionMenu selectionMenu, ICMonFightableActor actor){
        this.player=player;
        this.manager=manager;
        this.gameState=gameState;
        this.actor=actor;
        this.selectionMenu=selectionMenu;
    }

    /**
     * Performs the action
     * creates a new PokemonFightEvent and sends it with the GameState
     */
    @Override
    public void perform(){
        ICMonFight pauseMenu;
        if (actor instanceof Garry){
            pauseMenu = new ICMonFight(selectionMenu.getCurrentChoice(),((Garry) actor).getPokemon());
        } else {
            pauseMenu = new ICMonFight(selectionMenu.getCurrentChoice(),(Pokemon) actor);
        }
        PokemonFightEvent event = new PokemonFightEvent(player,manager,gameState, pauseMenu,actor);
        gameState.send(new SuspendWithEvent(event));
    }
}