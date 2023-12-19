package ch.epfl.cs107.icmon.gamelogic.events;/*
 *	Author:      Jeanne Bassier
 *	Date:        17/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.npc.Garry;
import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.gamelogic.actions.AfterPokemonSelectionFightAction;
import ch.epfl.cs107.icmon.gamelogic.actions.RequestPauseAction;
import ch.epfl.cs107.icmon.gamelogic.actions.RequestResumeAction;
import ch.epfl.cs107.icmon.gamelogic.actions.SetPauseMenuAction;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFight;
import ch.epfl.cs107.icmon.gamelogic.fights.PokemonSelectionMenu;
import ch.epfl.cs107.icmon.handler.ICMonFightableActor;
import ch.epfl.cs107.play.engine.PauseMenu;

import java.util.List;

public class PokemonSelectionEvent extends ICMonEvent{
    private final PokemonSelectionMenu selectionMenu;
    private final ICMon.ICMonEventManager manager;
    private boolean startedYet=false;
    public PokemonSelectionEvent(ICMonPlayer player, ICMon.ICMonEventManager manager, ICMon.ICMonGameState gameState, PokemonSelectionMenu selectionMenu, ICMonFightableActor actor){
        super(manager,player);
        this.selectionMenu=selectionMenu;
        this.manager= manager;
        onStart(new SetPauseMenuAction(this,gameState));
        onStart(new RequestPauseAction(gameState));
        onComplete(new RequestResumeAction(gameState));
        onComplete(new AfterPokemonSelectionFightAction(player,manager,gameState,selectionMenu,actor));
    }
    @Override
    public void update(float deltaTime) {
        if (!isCompleted() && !selectionMenu.isRunning()){
            complete();
            //manager.unRegisterEvent(this);
        }
    }
    public PokemonSelectionMenu getPauseMenu(){
        return selectionMenu;
    }
}