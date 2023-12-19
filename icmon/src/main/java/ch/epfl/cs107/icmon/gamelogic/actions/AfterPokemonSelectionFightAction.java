package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        17/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.npc.Garry;
import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;
import ch.epfl.cs107.icmon.gamelogic.events.PokemonFightEvent;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFight;
import ch.epfl.cs107.icmon.gamelogic.fights.PokemonSelectionMenu;
import ch.epfl.cs107.icmon.gamelogic.mailbox.SuspendWithEvent;
import ch.epfl.cs107.icmon.graphics.ICMonSelectionGraphics;
import ch.epfl.cs107.icmon.handler.ICMonFightableActor;
import ch.epfl.cs107.play.engine.PauseMenu;

public class AfterPokemonSelectionFightAction implements Action{
    private final ICMonPlayer player;
    private ICMon.ICMonGameState gameState;
    private ICMonFightableActor actor;
    private final ICMon.ICMonEventManager manager;
    private ICMonFight pauseMenu;
    private final PokemonSelectionMenu selectionMenu;
    private Garry garry;
    public AfterPokemonSelectionFightAction(ICMonPlayer player, ICMon.ICMonEventManager manager, ICMon.ICMonGameState gameState, PokemonSelectionMenu selectionMenu, ICMonFightableActor actor){
        this.player=player;
        this.manager=manager;
        this.gameState=gameState;
        this.actor=actor;
        this.selectionMenu=selectionMenu;
    }
    @Override
    public void perform(){
        if (actor instanceof Garry){
            pauseMenu = new ICMonFight(selectionMenu.getCurrentChoice(),((Garry) actor).getPokemon());
        } else {
            pauseMenu = new ICMonFight(selectionMenu.getCurrentChoice(),(Pokemon) actor);
        }
        PokemonFightEvent event = new PokemonFightEvent(player,manager,gameState,pauseMenu,actor);
        //manager.registerEvent(event);
        gameState.send(new SuspendWithEvent(event));
    }

}