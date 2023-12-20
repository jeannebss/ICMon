package ch.epfl.cs107.icmon.actor;/*
 *	Author:      Jeanne Bassier
 *	Date:        30/11/2023
 */

import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

import java.util.Collections;
import java.util.List;

public abstract class ICMonActor extends MovableAreaEntity {

    /**
     * Default ICMonActor constructor
     * @param owner (Area): Owner area. Not null
     * @param orientation (Orientation): Initial orientation of the entity in the Area. Not null
     * @param coordinates (DiscreteCoordinates): Initial coordinates of the entity in the Area. Not null
     */
    public ICMonActor(Area owner, Orientation orientation, DiscreteCoordinates coordinates) {
        super(owner, orientation, coordinates);
    }

    /**
     * Get the list of cells occupied by the main cell of this entity
     * @return (List<DiscreteCoordinates>): list of coordinates
     */
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    /**
     * Getter to know if the entity takes space in the grid
     * It is false by default
     * @return (boolean): true if the entity takes space, false otherwise
     */
    @Override
    public boolean takeCellSpace() {
        return false;
    }

    /**
     * Leave an area by unregister this player
     */
    public void leaveArea() {
        getOwnerArea().unregisterActor(this);
    }

    /**
     * Enter an area by registering this player
     * @param area (Area): the area to enter. Not null
     * @param position (DiscreteCoordinates): the position of the player in the area. Not null
     */
    public void enterArea(Area area, DiscreteCoordinates position) {
        area.registerActor(this);
        area.setViewCandidate(this);
        setOwnerArea(area);
        setCurrentPosition(position.toVector());
        resetMotion();
    }

    /**
     * Getter to know if the entity is cell interactable
     * It is true by default
     * @return (boolean): true if the entity is cell interactable, false otherwise
     */
    @Override
    public boolean isCellInteractable() {
        return true;
    }

    /**
     * Getter to know if the entity is view interactable
     * It is false by default
     * @return (boolean): true if the entity is view interactable, false otherwise
     */
    @Override
    public boolean isViewInteractable() {
        return false;
    }

    /**
     * Update the entity
     * @param deltatime (float): the time between two frames of the game. Not null
     */
    @Override
    public void update(float deltatime){
        super.update(deltatime);
    }
}