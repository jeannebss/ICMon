package ch.epfl.cs107.icmon.actor;/*
 *	Author:      Jeanne Bassier
 *	Date:        04/12/2023
 */

import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class Door extends AreaEntity {

    // The name of the destination area, final because it won't change
    private final String destinationArea;
    // The coordinates of the arrival in the destination area, final because it won't change
    private final DiscreteCoordinates arrivalCoordinates;
    // The coordinates of the door in the current area, final because it won't change
    private final DiscreteCoordinates position;
    // The additional coordinates of the door in the current area
    private List<DiscreteCoordinates> additionalCoordinates;

    /**
     * Default Door constructor
     * @param destinationArea (String): the name of the destination area
     * @param arrivalCoordinates (DiscreteCoordinates): the coordinates of the arrival in the destination area
     * @param currentArea (Area): the current area
     * @param position (DiscreteCoordinates): the coordinates of the door in the current area
     */
    public Door(String destinationArea, DiscreteCoordinates arrivalCoordinates, Area currentArea, DiscreteCoordinates position){
        super(currentArea, Orientation.UP,position);
        this.destinationArea=destinationArea;
        this.arrivalCoordinates=arrivalCoordinates;
        this.position=position;
        additionalCoordinates = new ArrayList<>();
    }

    /**
     * Door constructor with additional coordinates
     * @param destinationArea (String): the name of the destination area
     * @param arrivalCoordinates (DiscreteCoordinates): the coordinates of the arrival in the destination area
     * @param currentArea (Area): the current area
     * @param position (DiscreteCoordinates): the coordinates of the door in the current area
     * @param additionalCellCoordinates (DiscreteCoordinates...): the additional coordinates of the door in the current area
     */
    public Door(String destinationArea, DiscreteCoordinates arrivalCoordinates, Area currentArea, DiscreteCoordinates position, DiscreteCoordinates... additionalCellCoordinates){
        this(destinationArea,arrivalCoordinates,currentArea,position);
        this.additionalCoordinates = Arrays.asList(additionalCellCoordinates);
    }

    /**
     * Getter for all the current cells occupied by the door
     * Regroups the position and the additional coordinates
     * @return (List<DiscreteCoordinates>): All the current cells occupied by the door
     */
    @Override
    public List<DiscreteCoordinates> getCurrentCells(){
        List<DiscreteCoordinates> cellOccupied = new ArrayList<>();
        cellOccupied.add(position);
        cellOccupied.addAll(additionalCoordinates);
        return cellOccupied;
    }

    /**
     * Getter to know if the door takes cell space
     * In this case, it doesn't
     * @return (boolean): true if the door takes cell space, false otherwise
     */
    @Override
    public boolean takeCellSpace() {
        return false;
    }

    /**
     * Getter to know if the cell is interactable
     * In this case, it is
     * @return (boolean): true if the cell is interactable, false otherwise
     */
    @Override
    public boolean isCellInteractable() {
        return true;
    }

    /**
     * Getter to know if the view is interactable
     * In this case, it isn't
     * @return (boolean): true if the view is interactable, false otherwise
     */
    @Override
    public boolean isViewInteractable() {
        return false;
    }

    /**
     * Redirect the interaction to the ICMonInteractionVisitor
     * @param v (AreaInteractionVisitor): the visitor
     * @param isCellInteraction (boolean): true if the interaction is with a cell, false if it is with a view
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this , isCellInteraction);
    }

    /**
     * Draw the door
     * @param canvas target, not null
     */
    @Override
    public void draw(Canvas canvas) {
    }

    /**
     * Getter for the name of the destination area
     * @return (String): the name of the destination area
     */
    public String getDestinationArea() {
        return destinationArea;
    }

    /**
     * Getter for the coordinates of the arrival in the destination area
     * @return (DiscreteCoordinates): the coordinates of the arrival in the destination area
     */
    public DiscreteCoordinates getArrivalCoordinates(){
        return new DiscreteCoordinates(arrivalCoordinates.x,arrivalCoordinates.y);
    }
}