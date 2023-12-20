package ch.epfl.cs107.icmon.actor.npc;/*
 *	Author:      Jeanne Bassier
 *	Date:        18/12/2023
 */

import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

public class ProfOak extends NPCActor{

    /**
     * Default ProfOak constructor
     * @param area (Area): Owner area. Not null
     * @param orientation (Orientation): Initial orientation of the entity in the Area. Not null
     * @param coordinates (DiscreteCoordinates): Initial coordinates of the entity in the Area. Not null
     */
    public ProfOak(Area area, Orientation orientation, DiscreteCoordinates coordinates){
        super(area,orientation,coordinates,"actors/prof-oak" );
    }

    /**
     * Redirects the interaction to the ICMonInteractionVisitor
     * @param v (AreaInteractionVisitor) : the visitor
     * @param isCellInteraction (boolean) : whether the interaction comes from a cell or not
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this , isCellInteraction);
    }
}
