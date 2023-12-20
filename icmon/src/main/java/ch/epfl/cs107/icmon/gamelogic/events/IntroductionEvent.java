package ch.epfl.cs107.icmon.gamelogic.events;/*
 *	Author:      Jeanne Bassier
 *	Date:        18/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.gamelogic.actions.LogAction;
import ch.epfl.cs107.icmon.gamelogic.actions.OpenDialogAction;

public class IntroductionEvent extends ICMonEvent{

    /**
     * Default IntroductionEvent constructor
     * @param manager (ICMonEventManager): the manager of the event
     * @param player (ICMonPlayer): the player
     */
    public IntroductionEvent(ICMon.ICMonEventManager manager, ICMonPlayer player){
        super(manager,player);
        onStart(new OpenDialogAction(player,"welcome_to_icmon"));
        onStart(new LogAction("introduction started"));
        onComplete(new LogAction("introduction finished"));
    }

    /**
     * Updates the event
     * @param deltaTime (float): the time elapsed since the last update
     */
    @Override
    public void update(float deltaTime) {
        if (!isCompleted() && player.isNotInDialog() ){
            complete();
        }
    }
}