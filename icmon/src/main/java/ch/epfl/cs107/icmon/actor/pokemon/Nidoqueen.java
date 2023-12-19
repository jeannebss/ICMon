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
    private boolean takeCellSpace;
    public Nidoqueen(Area owner, Orientation orientation, DiscreteCoordinates coordinates, boolean takeCellSpace){
        super(owner,orientation,coordinates,"nidoqueen",10,5,new RunAwayAction(),new AttackAction());
        this.takeCellSpace=takeCellSpace;
    }
    public boolean takeCellSpace() {
        return takeCellSpace;
    }

}
