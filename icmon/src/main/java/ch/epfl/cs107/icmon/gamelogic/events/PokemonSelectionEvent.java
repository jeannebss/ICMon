package ch.epfl.cs107.icmon.gamelogic.events;/*
 *	Author:      Jeanne Bassier
 *	Date:        17/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.gamelogic.actions.AfterPokemonSelectionFightAction;
import ch.epfl.cs107.icmon.gamelogic.actions.RequestPauseAction;
import ch.epfl.cs107.icmon.gamelogic.actions.RequestResumeAction;
import ch.epfl.cs107.icmon.gamelogic.actions.SetPauseMenuAction;
import ch.epfl.cs107.icmon.gamelogic.fights.PokemonSelectionMenu;
import ch.epfl.cs107.icmon.handler.ICMonFightableActor;

public class PokemonSelectionEvent extends ICMonEvent{

    // The selection menu of the Game
    private final PokemonSelectionMenu selectionMenu;

    /**
     * Default PokemonSelectionEvent constructor
     * @param player (ICMonPlayer): the player of the game
     * @param manager (ICMonEventManager): the Event Manager of the game
     * @param gameState (ICMonGameState): the GameState of the game
     * @param selectionMenu (PokemonSelectionMenu): the selection menu of the game
     * @param actor (ICMonFightableActor): the actor that we fight
     */
    public PokemonSelectionEvent(ICMonPlayer player, ICMon.ICMonEventManager manager, ICMon.ICMonGameState gameState, PokemonSelectionMenu selectionMenu, ICMonFightableActor actor){
        super(manager,player);
        this.selectionMenu=selectionMenu;
        onStart(new SetPauseMenuAction(this,gameState));
        onStart(new RequestPauseAction(gameState));
        onComplete(new RequestResumeAction(gameState));
        onComplete(new AfterPokemonSelectionFightAction(player,manager,gameState,selectionMenu,actor));
    }

    /**
     * Updates the event
     * @param deltaTime elapsed time since last update, in seconds, non-negative
     */
    @Override
    public void update(float deltaTime) {
        if (!isCompleted() && !selectionMenu.isRunning()){
            complete();
        }
    }

    /**
     * Getter for the selection menu of the game
     * @return (PokemonSelectionMenu): the selection menu of the game
     */
    public PokemonSelectionMenu getSelectionMenu(){
        return selectionMenu;
    }
}