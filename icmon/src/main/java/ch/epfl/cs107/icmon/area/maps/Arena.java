package ch.epfl.cs107.icmon.area.maps;/*
 *	Author:      Jeanne Bassier
 *	Date:        05/12/2023
 */

import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.pokemon.Bulbizarre;
import ch.epfl.cs107.icmon.actor.pokemon.Nidoqueen;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

public class Arena extends ICMonArea {
    public DiscreteCoordinates getPlayerSpawnPosition() {
        return new DiscreteCoordinates(5, 5);
    }
    /**
     * ???
     */

    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        registerActor(new Door("town",new DiscreteCoordinates(20,15),this,new DiscreteCoordinates(4,1), new DiscreteCoordinates(5,1)));
        registerActor(new Nidoqueen(this, Orientation.DOWN,new DiscreteCoordinates(6,6),false));
    }
    /**
     * ???
     * @return ???
     */

    @Override
    public String getTitle() {
        return "arena";
    }
    public void update(float deltaTime){
        super.update(deltaTime);
    }
}
