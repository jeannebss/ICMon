package ch.epfl.cs107.icmon.actor.pokemon;/*
 *	Author:      Jeanne Bassier
 *	Date:        05/12/2023
 */

import ch.epfl.cs107.icmon.actor.pokemon.actions.AttackAction;
import ch.epfl.cs107.icmon.actor.pokemon.actions.RunAwayAction;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

public class Latios extends Pokemon{

    // Indicates if the pokemon takes cell space, final because it won't change
    private final boolean takeCellSpace;

    /**
     * Default Latios constructor
     * @param owner (Area): Owner area, not null
     * @param orientation (Orientation): Initial orientation of the entity in the Area. not null
     * @param coordinates (DiscreteCoordinates): Initial coordinates of the entity in the Area. not null
     * @param takeCellSpace (boolean): indicates if the pokemon takes cell space
     */
    public Latios(Area owner, Orientation orientation, DiscreteCoordinates coordinates, boolean takeCellSpace){
        super(owner,orientation,coordinates,"latios",10,1, new RunAwayAction(), new AttackAction());
        this.takeCellSpace=takeCellSpace;
    }

    /**
     * Getter for the takeCellSpace attribute
     * To know if the pokemon takes cell space
     * @return (boolean): the takeCellSpace attribute
     */
    @Override
    public boolean takeCellSpace() {
        return takeCellSpace;
    }
}
