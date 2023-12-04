package ch.epfl.cs107.icmon.actor.npc;/*
 *	Author:      Jeanne Bassier
 *	Date:        01/12/2023
 */


import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

public class ICShopAssistant extends NPCActor{

    //private final ICShopAssistant.ICMonPlayerHandler handler = new ICShopAssistant.ICMonPlayerHandler();

    public ICShopAssistant(Area area, Orientation orientation, DiscreteCoordinates coordinates){
        super(area,orientation,coordinates,"actors/assistant" );
    }

    /*public boolean wantsViewInteraction() {
        Keyboard keyboard = getOwnerArea().getKeyboard();
        return keyboard.get(Keyboard.L).isDown();
    }*/
/*
    public void interactWith(Interactable other, boolean isCellInteraction){
        other.acceptInteraction(handler , isCellInteraction);
    }

 */
    /**
     * ???
     * @return ???
     */
    public boolean wantsCellInteraction() {
        return false;
    }
    /**
     * ???
     * @return ???
     */
    public boolean wantsViewInteraction() {
        return true;
    }
    /**
     * ???
     * @param v (AreaInteractionVisitor) : the visitor
     * @param isCellInteraction ???
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this , isCellInteraction);
    }
}
