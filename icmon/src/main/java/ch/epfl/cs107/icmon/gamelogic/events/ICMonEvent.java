package ch.epfl.cs107.icmon.gamelogic.events;/*
 *	Author:      Jeanne Bassier
 *	Date:        30/11/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.gamelogic.actions.Action;
import ch.epfl.cs107.icmon.gamelogic.actions.RegisterEventAction;
import ch.epfl.cs107.icmon.gamelogic.actions.UnRegisterEventAction;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.engine.Updatable;

import java.util.ArrayList;
import java.util.List;

public abstract class ICMonEvent implements Updatable, ICMonInteractionVisitor {

    // Player of the game, final because it should not change
    protected final ICMonPlayer player;

    // Indicates if the event has started
    private boolean hasStarted = false;

    // Indicates if the event has been completed
    private boolean isCompleted = false;

    // Indicates if the event has been suspended
    private boolean isSuspended = false;

    // Lists of actions to perform when the event starts, final because it should not change
    private final List<Action> onStartActions;

    // Lists of actions to perform when the event completes, final because it should not change
    private final List<Action> onCompleteActions;

    // Lists of actions to perform when the event is suspended, final because it should not change
    private final List<Action> onSuspensionActions;

    // Lists of actions to perform when the event resumes, final because it should not change
    private final List<Action> onResumeActions;

    /**
     * Default ICmonEvent constructor
     * @param manager (ICMonEventManager): the Event Manager of the game
     * @param player (ICMonPlayer): the player of the game
     */
    public ICMonEvent(ICMon.ICMonEventManager manager, ICMonPlayer player) {
        this.player=player;
        onStartActions = new ArrayList<>();
        onCompleteActions = new ArrayList<>();
        onSuspensionActions = new ArrayList<>();
        onResumeActions = new ArrayList<>();
        onStart(new RegisterEventAction(manager, this));
        onComplete(new UnRegisterEventAction(manager, this));
        onSuspension(new UnRegisterEventAction(manager, this));
        onResume(new RegisterEventAction(manager,this));
    }

    /**
     * Starts the event by executing the actions in the onStartActions list
     */
    public final void start(){
        if (!hasStarted){
            executeActions(onStartActions);
            hasStarted=true;
        }
    }

    /**
     * Completes the event by executing the actions in the onCompleteActions list
     */
    public final void complete(){
        if (!isCompleted && hasStarted){
            executeActions(onCompleteActions);
            isCompleted=true;
        }
    }

    /**
     * Suspends the event by executing the actions in the onSuspensionActions list
     */
    public final void suspend(){
        if (!isCompleted && !isSuspended && hasStarted){
            executeActions(onSuspensionActions);
            isSuspended=true;
        }
    }

    /**
     * Resumes the event by executing the actions in the onResumeActions list
     */
    public final void resume(){
        if (!isCompleted && isSuspended && hasStarted){
            executeActions(onResumeActions);
            isSuspended=false;
        }
    }

    /**
     * Performs the actions in the given list
     * @param actions (List<Action>): the list of actions to perform
     */
    private void executeActions(List<Action> actions) {
        for (Action action : actions) {
            action.perform();
        }
    }

    /**
     * Adds an action to the onStartActions list
     * @param action (Action): the action to add
     */
    public final void onStart(Action action){
        onStartActions.add(action);
    }

    /**
     * Adds an action to the onCompleteActions list
     * @param action (Action): the action to add
     */
    public final void onComplete(Action action){
        onCompleteActions.add(action);
    }

    /**
     * Adds an action to the onSuspensionActions list
     * @param action (Action): the action to add
     */
    public final void onSuspension(Action action){
        onSuspensionActions.add(action);
    }

    /**
     * Adds an action to the onResumeActions list
     * @param action (Action): the action to add
     */
    public final void onResume(Action action){
        onResumeActions.add(action);
    }

    /**
     * @return (boolean): true if the event has started, false otherwise
     */
    public final boolean hasStarted(){
        return hasStarted;
    }

/**
     * @return (boolean): true if the event has been completed, false otherwise
     */
    public final boolean isCompleted(){
        return isCompleted;
    }

    public final boolean isSuspended(){
        return isSuspended;
    }
}
