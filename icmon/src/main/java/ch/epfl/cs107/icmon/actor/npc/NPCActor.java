package ch.epfl.cs107.icmon.actor.npc;/*
 *	Author:      Jeanne Bassier
 *	Date:        01/12/2023
 */

import ch.epfl.cs107.icmon.actor.ICMonActor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

public abstract class NPCActor extends ICMonActor implements Interactable {

    // Sprite of the NPC, final because it won't change
    private final Sprite sprite;

    /**
     * Default NPCActor constructor
     * @param owner (Area): Owner area. Not null
     * @param orientation (Orientation): Initial orientation of the NPCActor in the Area. Not null
     * @param coordinates (DiscreteCoordinates): Initial coordinates of the NPCActor in the Area. Not null
     * @param spriteName (String): Name of the sprite representing the NPCActor. Not null
     */
    public NPCActor(Area owner, Orientation orientation, DiscreteCoordinates coordinates, String spriteName) {
        super(owner, orientation, coordinates);
        sprite = new RPGSprite(spriteName , 1, 1.3125f, this , new RegionOfInterest(0, 0, 16, 21));
    }

    /**
     * Draws the NPCActor
     * @param canvas target, not null
     */
    @Override
    public void draw(Canvas canvas) {
        sprite.draw(canvas);
    }

    /**
     * Getter to know if the NPCActor takes cell space
     * By default, the NPCActor takes cell space
     * @return (boolean): true if the NPCActor takes cell space, false otherwise
     */
    @Override
    public boolean takeCellSpace() {
        return true;
    }

    /**
     * Getter to know if the NPCActor is cell interactable
     * By default, the NPCActor is not cell interactable
     * @return (boolean): true if the NPCActor is cell interactable, false otherwise
     */
    @Override
    public boolean isCellInteractable() {
        return false;
    }

    /**
     * Getter to know if the NPCActor is view interactable
     * By default, the NPCActor is view interactable
     * @return (boolean): true if the NPCActor is view interactable, false otherwise
     */
    @Override
    public boolean isViewInteractable() {
        return true;
    }

    /**
     * Getter to know if the NPCActor wants view interaction
     * By default, the NPCActor wants view interaction
     * @return (boolean): true if the NPCActor wants view interaction, false otherwise
     */
    public boolean wantsViewInteraction() {
        return true;
    }

    /**
     * Getter for the list of the cells occupied by the NPCActor
     * @return (List<DiscreteCoordinates>): list of the cells occupied by the NPCActor
     */
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }
}
