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
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFight;
import ch.epfl.cs107.icmon.gamelogic.mailbox.SuspendWithEvent;

public class PokemonFightEvent extends ICMonEvent{
    private final ICMonFight pauseMenu;
    private final ICMon.ICMonEventManager game;
    public PokemonFightEvent(ICMon.ICMonEventManager game, ICMonPlayer player, ICMonFight pauseMenu){
        super(game,player);
        this.pauseMenu=pauseMenu;
        this.game=game;
    }
    @Override
    public void update(float deltaTime) {
        if (!isCompleted() && !pauseMenu.isRunning()){
            complete();
            game.unRegisterEvent(this);
        }
    }
    public ICMonFight getPauseMenu(){
        return pauseMenu;
    }
}
