package ch.epfl.cs107.icmon.actor;/*
 *	Author:      Jeanne Bassier
 *	Date:        04/12/2023
 */

import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.area.AreaBehavior;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class Door extends AreaEntity {
    private String destinationArea;
    private DiscreteCoordinates arrivalCoordinates;
    private Area currentArea;
    private DiscreteCoordinates position;
    private List<DiscreteCoordinates> additionalCoordinates = new ArrayList<>();

    public Door(String destinationArea, DiscreteCoordinates arrivalCoordinates, Area currentArea, DiscreteCoordinates position){
        super(currentArea, Orientation.UP,position);
        this.destinationArea=destinationArea;
        this.arrivalCoordinates=arrivalCoordinates;
        this.currentArea=currentArea;
        this.position=position;
    }
    public Door(String destinationArea, DiscreteCoordinates arrivalCoordinates, Area currentArea, DiscreteCoordinates position, DiscreteCoordinates... additionalCellCoordinates){
        super(currentArea, Orientation.UP,position);
        this.destinationArea=destinationArea;
        this.arrivalCoordinates=arrivalCoordinates;
        this.currentArea=currentArea;
        this.position=position;
        this.additionalCoordinates = Arrays.asList(additionalCellCoordinates);
    }
    @Override
    public List<DiscreteCoordinates> getCurrentCells(){
        List<DiscreteCoordinates> cellOccupied = new ArrayList<>();
        cellOccupied.add(position);
        cellOccupied.addAll(additionalCoordinates);
        return cellOccupied;
    }
    public boolean takeCellSpace() {
        return false;
    }
    public boolean wantsCellInteraction() {
        return true;
    }
    public boolean wantsViewInteraction() {
        return false;
    }
    /**
     * ???
     * @return ???
     */
    @Override
    public boolean isCellInteractable() {
        return true;
    }
    /**
     * ???
     * @return ???
     */
    @Override
    public boolean isViewInteractable() {
        return false;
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
    public void draw(Canvas canvas) {
    }

    public String getDestinationArea() {
        return destinationArea;
    }
    public DiscreteCoordinates getArrivalCoordinates(){
        return arrivalCoordinates;
    }
}
