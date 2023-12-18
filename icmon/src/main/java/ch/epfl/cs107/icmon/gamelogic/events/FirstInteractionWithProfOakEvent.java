package ch.epfl.cs107.icmon.gamelogic.events;/*
 *	Author:      Jeanne Bassier
 *	Date:        18/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.actor.npc.ProfOak;
import ch.epfl.cs107.icmon.actor.pokemon.Latios;
import ch.epfl.cs107.icmon.area.maps.Lab;
import ch.epfl.cs107.icmon.gamelogic.actions.GivePokemonAction;
import ch.epfl.cs107.icmon.gamelogic.actions.LogAction;
import ch.epfl.cs107.icmon.gamelogic.actions.OpenDialogAction;
import ch.epfl.cs107.icmon.gamelogic.actions.RegisterinAreaAction;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

public class FirstInteractionWithProfOakEvent extends ICMonEvent{
    private boolean interacted=false;
    public FirstInteractionWithProfOakEvent(ICMon.ICMonEventManager manager, ICMonPlayer player, Lab lab){
        super(manager,player);
        Latios latios = new Latios(lab,player.getOrientation(),new DiscreteCoordinates(11,4), true);
        onStart(new LogAction("first action started"));
        onComplete(new LogAction("first action finished"));
        onComplete(new GivePokemonAction(player,latios));
        onComplete(new RegisterinAreaAction(lab,latios));
    }
    public void interactWith(ProfOak oak , boolean isCellInteraction){
        if (oak.wantsViewInteraction()) {
            player.openDialog("first_interaction_with_prof_oak");
            interacted = true;
        }
    }
    public void interactWith(ICShopAssistant assistant , boolean isCellInteraction){
        if (assistant.wantsViewInteraction()){
                player.openDialog("first_interaction_with_oak_event_icshopassistant");
        }
    }
    @Override
    public void update(float deltaTime) {
        if (!isCompleted() && interacted && !player.isInDialog()){
            complete();
        }
    }
}
