package ch.epfl.cs107.icmon.handler;

import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.items.ICBall;
import ch.epfl.cs107.icmon.actor.items.ICCoin;
import ch.epfl.cs107.icmon.actor.npc.Garry;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.actor.npc.ProfOak;
import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.area.ICMonBehavior;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;

public interface ICMonInteractionVisitor extends AreaInteractionVisitor {

    /**
     * Interacts with an ICMonCell
     * @param other (ICMonCell): the other ICMonCell
     * @param isCellInteraction (boolean): true if the interaction is between two cells, false otherwise
     */
    default void interactWith(ICMonBehavior.ICMonCell other, boolean isCellInteraction){
    }

    /**
     * Interacts with an ICMonPlayer
     * @param other (ICMonPlayer): the other ICMonPlayer
     * @param isCellInteraction (boolean): true if the interaction is between two cells, false otherwise
     */
    default void interactWith(ICMonPlayer other, boolean isCellInteraction){
    }

    /**
     * Interacts with an ICBall
     * @param other (ICBall): the other ICBall
     * @param isCellInteraction (boolean): true if the interaction is between two cells, false otherwise
     */
    default void interactWith(ICBall other, boolean isCellInteraction){}

    /**
     * Interacts with an ICCoin
     * @param other (ICBall): the other ICCoin
     * @param isCellInteraction (boolean): true if the interaction is between two cells, false otherwise
     */
    default void interactWith(ICCoin other, boolean isCellInteraction){}

    /**
     * Interacts with an ICShopAssistant
     * @param other (ICShopAssistant): the other ICShopAssistant
     * @param isCellInteraction (boolean): true if the interaction is between two cells, false otherwise
     */
    default void interactWith(ICShopAssistant other, boolean isCellInteraction){}

    /**
     * Interacts with a Door
     * @param other (Door): the other Door
     * @param isCellInteraction (boolean): true if the interaction is between two cells, false otherwise
     */
    default void interactWith(Door other, boolean isCellInteraction){}

    /**
     * Interacts with a Pokemon
     * @param other (Pokemon): the other Pokemon
     * @param isCellInteraction (boolean): true if the interaction is between two cells, false otherwise
     */
    default void interactWith(Pokemon other, boolean isCellInteraction){}

    /**
     * Interacts with a ProfOak
     * @param other (ProfOak): the other ProfOak
     * @param isCellInteraction (boolean): true if the interaction is between two cells, false otherwise
     */
    default void interactWith(ProfOak other, boolean isCellInteraction){}

    /**
     * Interacts with a Garry
     * @param other (Garry): the other Garry
     * @param isCellInteraction (boolean): true if the interaction is between two cells, false otherwise
     */
    default void interactWith(Garry other, boolean isCellInteraction){}
}