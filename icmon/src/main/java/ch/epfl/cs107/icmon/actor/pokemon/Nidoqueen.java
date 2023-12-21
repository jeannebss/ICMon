package ch.epfl.cs107.icmon.actor.pokemon;/*
 *	Author:      Jeanne Bassier
 *	Date:        05/12/2023
 */

import ch.epfl.cs107.icmon.actor.pokemon.actions.AttackAction;
import ch.epfl.cs107.icmon.actor.pokemon.actions.RunAwayAction;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

public class Nidoqueen extends Pokemon{

    // Indicates if the pokemon takes cell space, final because it won't change
    private final boolean takeCellSpace;

    /**
     * Default Nidoqueen constructor
     * @param owner (Area): Owner area. Not null
     * @param orientation (Orientation): Initial orientation of the entity in the Area. Not null
     * @param coordinates (DiscreteCoordinates): Initial coordinates of the entity in the Area. Not null
     * @param takeCellSpace (boolean): indicates if the pokemon takes cell space
     */
    public Nidoqueen(Area owner, Orientation orientation, DiscreteCoordinates coordinates, boolean takeCellSpace){
        super(owner,orientation,coordinates,"nidoqueen",10,2,new RunAwayAction(),new AttackAction());
        this.takeCellSpace=takeCellSpace;
    }

    /**
     * Getter for the takeCellSpace attribute
     * @return (boolean): true if the pokemon takes cell space
     */
    @Override
    public boolean takeCellSpace() {
        return takeCellSpace;
    }
}