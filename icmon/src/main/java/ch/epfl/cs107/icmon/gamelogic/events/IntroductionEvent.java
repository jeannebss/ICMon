package ch.epfl.cs107.icmon.gamelogic.events;/*
 *	Author:      Jeanne Bassier
 *	Date:        18/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.gamelogic.actions.LogAction;
import ch.epfl.cs107.icmon.gamelogic.actions.OpenDialogAction;

public class IntroductionEvent extends ICMonEvent{
    public IntroductionEvent(ICMon.ICMonEventManager manager, ICMonPlayer player){
        super(manager,player);
        onStart(new OpenDialogAction(player,"welcome_to_icmon"));
        onStart(new LogAction("introduction starte"));
        onComplete(new LogAction("introduction finished"));
    }
    public void update(float deltaTime) {
        if (!isCompleted() && !player.isInDialog() ){
            complete();
        }
    }
}
