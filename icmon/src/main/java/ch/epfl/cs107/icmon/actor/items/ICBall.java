package ch.epfl.cs107.icmon.actor.items;/*
 *	Author:      Jeanne Bassier
 *	Date:        30/11/2023
 */

import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;

import java.util.Collections;
import java.util.List;

public class ICBall extends ICMonItem{

    public ICBall(Area area, DiscreteCoordinates position){
        super(area,position,"items/icball");
    }
    /**
     * ???
     * @return ???
     */
    @Override
    public boolean isViewInteractable() {
        return true;
    }
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this , isCellInteraction);
    }
}
