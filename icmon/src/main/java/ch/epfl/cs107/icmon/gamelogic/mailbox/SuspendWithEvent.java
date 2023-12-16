package ch.epfl.cs107.icmon.gamelogic.mailbox;/*
 *	Author:      Jeanne Bassier
 *	Date:        05/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.gamelogic.actions.LogAction;
import ch.epfl.cs107.icmon.gamelogic.actions.RequestPauseAction;
import ch.epfl.cs107.icmon.gamelogic.actions.RequestResumeAction;
import ch.epfl.cs107.icmon.gamelogic.actions.SetPauseMenuAction;
import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;
import ch.epfl.cs107.icmon.gamelogic.events.PokemonFightEvent;
import ch.epfl.cs107.play.engine.Game;
import ch.epfl.cs107.play.engine.PauseMenu;

public class SuspendWithEvent extends GamePlayMessage {
    private ICMon.ICMonGameState gameState;
    private ICMonEvent event;
    private boolean started= false;
    private boolean completed = false;
    public SuspendWithEvent(ICMon.ICMonGameState gameState, ICMonEvent event){
        this.event=event;
        this.gameState=gameState;
        //this.event.onStart(new LogAction("suspension des événements en cours à cause d’un événement combat"));
        this.event.onStart(new SetPauseMenuAction(event,gameState));
        this.event.onStart(new RequestPauseAction(gameState));
        this.event.onComplete(new RequestResumeAction(gameState));
    }
    @Override
    public void process() {
            event.start();
            if (event.hasStarted() && !started){
                gameState.suspendOtherEvents();
                started = true;
            }
            if (event.isCompleted() && !completed){
                gameState.resumeOtherEvents();
                completed = true;
            }
    }
}
