package ch.epfl.cs107.icmon.area.maps;/*
 *	Author:      Jeanne Bassier
 *	Date:        04/12/2023
 */

import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.npc.ProfOak;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

public class Lab extends ICMonArea {

    /**
     * Getter for the player spawn position
     * @return (DiscreteCoordinates): the position where the player will spawn
     */
    @Override
    public DiscreteCoordinates getPlayerSpawnPosition() {
        return new DiscreteCoordinates(5, 5);
    }

    /**
     * Creates the area by registering all the actors
     */
    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        registerActor(new ProfOak(this,Orientation.DOWN,new DiscreteCoordinates(11,7)));
        registerActor(new Door("town",new DiscreteCoordinates(15,23),this,new DiscreteCoordinates(6,1), new DiscreteCoordinates(7,1)));
    }

    /**
     * Getter for the title of the area
     * It is used to load the corresponding .txt file
     * It is "lab" for this area
     * @return (String): the title of the area
     */
    @Override
    public String getTitle() {
        return "lab";
    }

    /**
     * Updates the area
     * @param deltaTime (float): the time between two updates
     */
    @Override
    public void update(float deltaTime){
        super.update(deltaTime);
    }
}