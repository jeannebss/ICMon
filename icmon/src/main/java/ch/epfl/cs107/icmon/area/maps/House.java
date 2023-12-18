package ch.epfl.cs107.icmon.area.maps;/*
 *	Author:      Jeanne Bassier
 *	Date:        18/12/2023
 */

import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.npc.Garry;
import ch.epfl.cs107.icmon.actor.pokemon.Bulbizarre;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

public class House extends ICMonArea {
    public DiscreteCoordinates getPlayerSpawnPosition() {
        return new DiscreteCoordinates(3, 2);
    }
    /**
     * ???
     */

    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        registerActor(new Garry(this,Orientation.DOWN,new DiscreteCoordinates(1,3)));
        registerActor(new Door("town",new DiscreteCoordinates(7,26),this,new DiscreteCoordinates(3,1), new DiscreteCoordinates(4,1)));
    }
    /**
     * ???
     * @return ???
     */

    @Override
    public String getTitle() {
        return "house";
    }
    public void update(float deltaTime){
        super.update(deltaTime);
    }
}
