package ch.epfl.cs107.icmon.actor.items;/*
 *	Author:      Jeanne Bassier
 *	Date:        20/12/2023
 */

import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

public class ICCoin extends ICMonItem {

    /**
     * Default ICCoin constructor
     *
     * @param area     (Area) : the area where the ICCoin is, not null
     * @param position (DiscreteCoordinates) : the position of the ICCoin in the area, not null
     */
    public ICCoin(Area area, DiscreteCoordinates position) {
        super(area, position, "items/gold");
    }

    /**
     * Defines if the ICCoin is view interactable
     * It is the case
     *
     * @return (boolean) : true if the ICCoin is view interactable, false otherwise.
     */
    @Override
    public boolean isViewInteractable() {
        return true;
    }

    /**
     * Redirects the interaction to the ICMonInteractionVisitor
     *
     * @param v (AreaInteractionVisitor) : the visitor
     * @param isCellInteraction (boolean) : true if there is a Cell Interaction, false otherwise.
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this, isCellInteraction);
    }
}