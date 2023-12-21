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

    // The Garry, if there is one
    private Garry garry;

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
        //onStart(new LogAction("suspension des événements en cours à cause d’un événement combat"));
        onStart(new SetPauseMenuAction(this,gameState));
        onStart(new RequestPauseAction(gameState));
        onStart(new SuspendEventAction(this,gameState));
        onComplete(new RequestResumeAction(gameState));
        onComplete(new ResumeEventAction(this,gameState));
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
        if (!isCompleted() && !pauseMenu.isRunning()){
            if (garry!=null && pauseMenu.opponentIsDead()){
                onComplete(new LeaveAreaAction(garry));
            }
            complete();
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