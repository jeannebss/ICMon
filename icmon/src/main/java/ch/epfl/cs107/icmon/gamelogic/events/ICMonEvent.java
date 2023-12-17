package ch.epfl.cs107.icmon.gamelogic.events;/*
 *	Author:      Jeanne Bassier
 *	Date:        30/11/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.area.ICMonBehavior;
import ch.epfl.cs107.icmon.gamelogic.actions.Action;
import ch.epfl.cs107.icmon.gamelogic.actions.RegisterEventAction;
import ch.epfl.cs107.icmon.gamelogic.actions.UnRegisterEventAction;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.engine.Updatable;

import java.util.ArrayList;
import java.util.List;

public abstract class ICMonEvent implements Updatable, ICMonInteractionVisitor {
    protected final ICMonPlayer player;
    private boolean hasStarted = false;
    private boolean isCompleted = false;
    private boolean isSuspended = false;
    private List<Action> onStartActions = new ArrayList<>();
    private List<Action> onCompleteActions = new ArrayList<>();
    private List<Action> onSuspensionActions = new ArrayList<>();
    private List<Action> onResumeActions = new ArrayList<>();
    public ICMonEvent(ICMon.ICMonEventManager game, ICMonPlayer player) {
        this.player=player;
        onStart(new RegisterEventAction(game, this));
        onComplete(new UnRegisterEventAction(game, this));
        onSuspension(new UnRegisterEventAction(game, this));
        onResume(new RegisterEventAction(game,this));
    }
    public ICMonEvent(ICMonEvent event){
        this.player=event.player;
        this.hasStarted = event.hasStarted;
        this.isCompleted = event.isCompleted;
        this.isSuspended = event.isSuspended;
        this.onStartActions = event.onStartActions;
        this.onCompleteActions =event.onCompleteActions;
        this.onSuspensionActions = event.onSuspensionActions;
        this.onResumeActions = event.onResumeActions;
    }

    public final void start(){
        if (!hasStarted){
            executeActions(onStartActions);
            hasStarted=true;
        }
    }
    public final void complete(){
        if (!isCompleted && hasStarted){
            executeActions(onCompleteActions);
            isCompleted=true;
        }
    }
    public final void suspend(){
        if (!isCompleted && !isSuspended && hasStarted){
            executeActions(onSuspensionActions);
            isSuspended=true;
        }
    }
    public final void resume(){
        if (!isCompleted && isSuspended && hasStarted){
            executeActions(onResumeActions);
            isSuspended=false;
        }
    }
    // use the method perform() on every action in a List<Action> list
    private void executeActions(List<Action> actions) {
        for (Action action : actions) {
            action.perform();
        }
    }
    public final void onStart(Action action){
        onStartActions.add(action);
    }
    public final void onComplete(Action action){
        onCompleteActions.add(action);
    }
    public final void onSuspension(Action action){
        onSuspensionActions.add(action);
    }
    public final void onResume(Action action){
        onResumeActions.add(action);
    }
    public final boolean hasStarted(){
        return hasStarted;
    }
    public final boolean isCompleted(){
        return isCompleted;
    }
    public final boolean isSuspended(){
        return isSuspended;
    }
}
