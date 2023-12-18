package ch.epfl.cs107.icmon.gamelogic.events;/*
 *	Author:      Jeanne Bassier
 *	Date:        05/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.items.ICMonItem;
import ch.epfl.cs107.icmon.actor.npc.Garry;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.gamelogic.actions.*;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFight;
import ch.epfl.cs107.icmon.gamelogic.mailbox.SuspendWithEvent;
import ch.epfl.cs107.icmon.handler.ICMonFightableActor;

public class PokemonFightEvent extends ICMonEvent{
    private final ICMonFight pauseMenu;
    private final ICMon.ICMonGameState gameState;
    private boolean notStartedYet = false;
    private Garry garry;
    public PokemonFightEvent(ICMonPlayer player,ICMon.ICMonEventManager manager, ICMon.ICMonGameState gameState, ICMonFight pauseMenu, ICMonFightableActor actor){
        super(manager,player);
        this.pauseMenu=pauseMenu;
        this.gameState=gameState;
        onStart(new LogAction("suspension des événements en cours à cause d’un événement combat"));
        onStart(new SetPauseMenuAction(this,gameState));
        onStart(new RequestPauseAction(gameState));
        onComplete(new RequestResumeAction(gameState));
        onComplete(new LeaveAreaAction(actor));
    }
    public PokemonFightEvent(ICMonPlayer player,ICMon.ICMonEventManager manager, ICMon.ICMonGameState gameState, ICMonFight pauseMenu,ICMonFightableActor actor,Garry garry){
        this(player,manager,gameState,pauseMenu,actor);
        this.garry=garry;
    }

    @Override
    public void update(float deltaTime) {
        if (hasStarted() && notStartedYet){
            gameState.suspendOtherEvents();}
        if (!isCompleted() && !pauseMenu.isRunning()){
            if (garry!=null && pauseMenu.opponentIsDead()){
                onComplete(new LeaveAreaAction(garry));
            }
            complete();
            gameState.resumeOtherEvents();
            //manager.unRegisterEvent(this);
        }
    }
    public ICMonFight getPauseMenu(){
        return pauseMenu;
    }
}
