package ch.epfl.cs107.icmon.gamelogic.events;/*
 *	Author:      Jeanne Bassier
 *	Date:        05/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.items.ICMonItem;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.gamelogic.actions.LeaveAreaAction;
import ch.epfl.cs107.icmon.gamelogic.actions.RequestPauseAction;
import ch.epfl.cs107.icmon.gamelogic.actions.RequestResumeAction;
import ch.epfl.cs107.icmon.gamelogic.actions.SetPauseMenuAction;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFight;
import ch.epfl.cs107.icmon.gamelogic.mailbox.SuspendWithEvent;
import ch.epfl.cs107.icmon.handler.ICMonFightableActor;

public class PokemonFightEvent extends ICMonEvent{
    private final ICMonFight pauseMenu;
    private final ICMon.ICMonEventManager manager;
    public PokemonFightEvent(ICMonPlayer player,ICMon.ICMonEventManager manager, ICMon.ICMonGameState gameState, ICMonFight pauseMenu, ICMonFightableActor actor){
        super(manager,player);
        this.pauseMenu=pauseMenu;
        this.manager=manager;
        //onStart(new LogAction("suspension des événements en cours à cause d’un événement combat"));
        onStart(new SetPauseMenuAction(this,gameState));
        onStart(new RequestPauseAction(gameState));
        onComplete(new RequestResumeAction(gameState));
        onComplete(new LeaveAreaAction(actor));
    }
    @Override
    public void update(float deltaTime) {
        if (!isCompleted() && !pauseMenu.isRunning()){
            complete();
            manager.unRegisterEvent(this);
        }
    }
    public ICMonFight getPauseMenu(){
        return pauseMenu;
    }
}
