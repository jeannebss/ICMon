package ch.epfl.cs107.icmon.actor.items;/*
 *	Author:      Jeanne Bassier
 *	Date:        30/11/2023
 */

import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;

public class ICBall extends ICMonItem{

    /**
     * Constructor for the ICBall that invoques the constructor of ICMonItem
     * @param area (Area) : the area where the ICBall is
     * @param position (DiscreteCoordinates) : the position of the ICBall in the area
     */
    public ICBall(Area area, DiscreteCoordinates position){
        super(area,position,"items/icball");
    }
    /**
     * Defines if the ICBall is View Interactable
     * @return (boolean) : true if the ICBall is View Interactable, false otherwise.
     */
    @Override
    public boolean isViewInteractable() {
        return true;
    }
    /**
     * Redirects the interaction to the ICMonInteractionVisitor
     * @param v (AreaInteractionVisitor) : the visitor
     * @param isCellInteraction (boolean) : true if the interaction is there is a Cell Interaction, false otherwise.
     */
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this , isCellInteraction);
    }
}