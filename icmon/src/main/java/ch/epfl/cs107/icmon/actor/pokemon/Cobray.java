package ch.epfl.cs107.icmon.actor.pokemon;/*
 *	Author:      Jeanne Bassier
 *	Date:        19/12/2023
 */

import ch.epfl.cs107.icmon.actor.pokemon.actions.AttackAction;
import ch.epfl.cs107.icmon.actor.pokemon.actions.RunAwayAction;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

public class Cobray extends Pokemon{

    /**
     * Default Cobray constructor
     * @param owner (Area): Owner area. Not null
     * @param orientation (Orientation): Initial orientation of the entity in the Area. Not null
     * @param coordinates (DiscreteCoordinates): Initial coordinates of the entity in the Area. Not null
     */
    public Cobray(Area owner, Orientation orientation, DiscreteCoordinates coordinates){
        super(owner,orientation,coordinates,"cobray",10,2,new RunAwayAction(),new AttackAction());
    }
}
