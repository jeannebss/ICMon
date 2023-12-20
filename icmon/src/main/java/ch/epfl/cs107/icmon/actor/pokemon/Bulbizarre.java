package ch.epfl.cs107.icmon.actor.pokemon;/*
 *	Author:      Jeanne Bassier
 *	Date:        05/12/2023
 */

import ch.epfl.cs107.icmon.actor.pokemon.actions.AttackAction;
import ch.epfl.cs107.icmon.actor.pokemon.actions.RunAwayAction;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

public class Bulbizarre extends Pokemon{

    /**
     * Default Bulbizarre constructor
     * @param owner (Area): Owner area. Not null
     * @param orientation (Orientation): Initial orientation of the entity in the Area. Not null
     * @param coordinates (DiscreteCoordinates): Initial coordinates of the entity in the Area. Not null
     */
    public Bulbizarre(Area owner, Orientation orientation, DiscreteCoordinates coordinates){
        super(owner,orientation,coordinates,"bulbizarre",10,1, new RunAwayAction(), new AttackAction());
    }
}