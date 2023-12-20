package ch.epfl.cs107.icmon.gamelogic.events;/*
 *	Author:      Jeanne Bassier
 *	Date:        05/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.npc.Garry;
import ch.epfl.cs107.icmon.gamelogic.actions.*;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFight;
import ch.epfl.cs107.icmon.handler.ICMonFightableActor;

public class PokemonFightEvent extends ICMonEvent{

    // The Fight menu, final because it won't change
    private final ICMonFight pauseMenu;

    // GameState used to suspend/resume events, final because it won't change
    private final ICMon.ICMonGameState gameState;

    // The Garry, if there is one
    private Garry garry;

    // Indicates if the event has started yet
    private boolean startedYet=false;

    /**
     * Default PokemonFightEvent constructor
     * @param player (ICMonPlayer): the player
     * @param manager (ICMonEventManager): the event manager
     * @param gameState (ICMonGameState): the game state
     * @param pauseMenu (ICMonFight): the pause menu
     * @param actor (ICMonFightableActor): the actor
     */
    public PokemonFightEvent(ICMonPlayer player,ICMon.ICMonEventManager manager, ICMon.ICMonGameState gameState, ICMonFight pauseMenu, ICMonFightableActor actor){
        super(manager,player);
        this.pauseMenu=pauseMenu;
        this.gameState=gameState;
        onStart(new LogAction("suspension des événements en cours à cause d’un événement combat"));
        onStart(new SetPauseMenuAction(this,gameState));
        onStart(new RequestPauseAction(gameState));
        onComplete(new RequestResumeAction(gameState));
        if (actor instanceof Garry){
            onComplete(new LeaveAreaAction(((Garry) actor).getPokemon()));
            garry=(Garry) actor;
        } else {
            onComplete(new LeaveAreaAction(actor));
        }
    }

    /**
     * Updates the event
     * @param deltaTime elapsed time since last update, in seconds, non-negative
     */
    @Override
    public void update(float deltaTime) {
        if (hasStarted() && !startedYet) {
            gameState.suspendOtherEvents(this);
            startedYet = true;
        }
        if (!isCompleted() && !pauseMenu.isRunning()){
            if (garry!=null && pauseMenu.opponentIsDead()){
                onComplete(new LeaveAreaAction(garry));
            }
            complete();
            gameState.resumeOtherEvents(this);
        }
    }

    /**
     * Getter for the pause menu
     * @return (ICMonFight): the pause menu
     */
    public ICMonFight getPauseMenu(){
        return pauseMenu;
    }
}