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
import ch.epfl.cs107.icmon.area.maps.Lab;
import ch.epfl.cs107.icmon.gamelogic.actions.GivePokemonAction;
import ch.epfl.cs107.icmon.gamelogic.actions.RegisterinAreaAction;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

public class FirstInteractionWithProfOakEvent extends ICMonEvent{

    // Indicates if the player has interacted with ProfOak
    private boolean interacted=false;

    /**
     * Constructor for the FirstInteractionWithProfOakEvent
     * @param manager (ICMonEventManager): the manager of the event
     * @param player (ICMonPlayer): the player
     * @param lab (Lab): the lab where the pokemon is registered
     */
    public FirstInteractionWithProfOakEvent(ICMon.ICMonEventManager manager, ICMonPlayer player, Lab lab){
        super(manager,player);
        Latios latios = new Latios(lab,player.getOrientation(),new DiscreteCoordinates(11,4), true);
        //onStart(new LogAction("first action started"));
        //onComplete(new LogAction("first action finished"));
        onComplete(new GivePokemonAction(player,latios));
        onComplete(new RegisterinAreaAction(lab,latios));
    }

    /**
     * Interacts with the Prof oak by opening a dialog
     * @param other (ProfOak): the prof oak
     * @param isCellInteraction (boolean): whether the interaction is a cell interaction or not
     */
    @Override
    public void interactWith(ProfOak other , boolean isCellInteraction){
        if (other.wantsViewInteraction()) {
            player.openDialog("first_interaction_with_prof_oak");
            interacted = true;
        }
    }

    /**
     * Interacts with the ICSHOPAssistant by opening a dialog
     * @param other (ICShopAssistant): the assistant
     * @param isCellInteraction (boolean): whether the interaction is a cell interaction or not
     */
    @Override
    public void interactWith(ICShopAssistant other , boolean isCellInteraction){
        if (other.wantsViewInteraction()){
            player.openDialog("first_interaction_with_oak_event_icshopassistant");
        }
    }

    /**
     * Interacts with Garry by opening a dialog
     * @param other (Garry): the garry that the player interacts with
     * @param isCellInteraction (boolean): indicates if the interaction is a cell interaction
     */
    @Override
    public void interactWith(Garry other , boolean isCellInteraction) {
        if (other.wantsViewInteraction()) {
            player.openDialog("first_interaction_with_garry");
        }
    }

    /**
     * Updates the event
     * @param deltaTime (float): the time elapsed since the last update
     */
    @Override
    public void update(float deltaTime) {
        if (!isCompleted() && interacted && player.isNotInDialog()){
            complete();
        }
    }
}