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

    /**
     * Default Latios constructor
     * @param owner (Area): Owner area, not null
     * @param orientation (Orientation): Initial orientation of the entity in the Area. not null
     * @param coordinates (DiscreteCoordinates): Initial coordinates of the entity in the Area. not null
     * @param takeCellSpace (boolean): indicates if the pokemon takes cell space or not
     */
    public Latios(Area owner, Orientation orientation, DiscreteCoordinates coordinates, boolean takeCellSpace){
        super(owner,orientation,coordinates,"latios",10,1, takeCellSpace, new RunAwayAction(), new AttackAction());
    }
}