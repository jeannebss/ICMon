package ch.epfl.cs107.icmon.actor.items;/*
 *	Author:      Jeanne Bassier
 *	Date:        30/11/2023
 */

import ch.epfl.cs107.play.areagame.actor.CollectableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

public abstract class ICMonItem extends CollectableAreaEntity {

    //The sprite of the item, final because it will never change
    private final Sprite sprite;

    /**
     * Draw the item
     * @param canvas target, not null
     */
    @Override
    public void draw(Canvas canvas) {
        sprite.draw(canvas);
    }

    /**
     * Default ICMonItem constructor
     * @param area       (Area): Owner area. Not null
     * @param position   (DiscreteCoordinates): Initial position of the entity. Not null
     * @param spriteName (String): Name of the sprite associated to the entity. Not null
     */
    public ICMonItem(Area area, DiscreteCoordinates position, String spriteName) {
        super(area, Orientation.DOWN, position);
        sprite = new RPGSprite(spriteName, 1f, 1f, this);
    }

    /**
     * Defines if the ICMonItem is View Interactable
     * By default, it is not
     * @return (boolean) : true if the ICBall is View Interactable, false otherwise.
     */
    @Override
    public boolean isViewInteractable() {
        return false;
    }

    /**
     * Defines if the ICMonItem is Cell Interactable
     * By default, it is
     * @return (boolean) : true if the ICBall is Cell Interactable, false otherwise.
     */
    @Override
    public boolean isCellInteractable() {
        return true;
    }

    /**
     * Defines if the ICMonItem takes Cell Space
     * By default, it does
     * @return (boolean) : true if the ICBall takes Cell Space, false otherwise.
     */
    @Override
    public boolean takeCellSpace() {
        return true;
    }

    /**
     * Getter for the CurrentCells of the ICMonItem
     * @return (List < DiscreteCoordinates >) : the list of the current cells of the ICMonItem
     */
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }
}