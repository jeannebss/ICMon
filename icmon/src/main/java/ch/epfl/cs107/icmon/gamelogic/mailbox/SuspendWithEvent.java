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
    private ICMonEvent event;
    public SuspendWithEvent(ICMonEvent event){
        this.event=event;
    }
    @Override
    public void process() {
            event.start();
    }
}
