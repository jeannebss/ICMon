package ch.epfl.cs107.icmon.gamelogic.events;/*
 *	Author:      Jeanne Bassier
 *	Date:        18/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.npc.Garry;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.actor.npc.ProfOak;
import ch.epfl.cs107.icmon.actor.pokemon.Latios;
import ch.epfl.cs107.icmon.gamelogic.actions.GivePokemonAction;
import ch.epfl.cs107.icmon.gamelogic.actions.LeaveAreaAction;
import ch.epfl.cs107.icmon.gamelogic.actions.LogAction;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

public class FirstInteractionWithGarryEvent extends ICMonEvent{
    private boolean interacted=false;
    private ICMonPlayer player;
    public FirstInteractionWithGarryEvent(ICMon.ICMonEventManager manager, ICMonPlayer player){
        super(manager,player);
        this.player=player;
        onStart(new LogAction("interaction with Garry started"));
        onComplete(new LogAction("interaction with Garry finished"));
    }
    public void interactWith(Garry garry , boolean isCellInteraction){
        if (garry.wantsViewInteraction()) {
            player.fight(garry, player.getPokemons());
            interacted=true;
        }
    }
    @Override
    public void update(float deltaTime) {
        if (!isCompleted() && interacted){
            complete();
        }
    }
}