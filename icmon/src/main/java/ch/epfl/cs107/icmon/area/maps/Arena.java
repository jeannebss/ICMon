package ch.epfl.cs107.icmon.area.maps;/*
 *	Author:      Jeanne Bassier
 *	Date:        05/12/2023
 */

import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.pokemon.Nidoqueen;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

public class Arena extends ICMonArea {

    /**
     * Getter for the player spawn position
     * @return (DiscreteCoordinates): the position where the player will spawn in this area
     */
    @Override
    public DiscreteCoordinates getPlayerSpawnPosition() {
        return new DiscreteCoordinates(5, 5);
    }

     /**
     * Creates the area by registering all its actors
     */
    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        registerActor(new Door("town",new DiscreteCoordinates(20,15),this,new DiscreteCoordinates(4,1), new DiscreteCoordinates(5,1)));
        registerActor(new Nidoqueen(this, Orientation.DOWN,new DiscreteCoordinates(6,6),false));
    }

    /**
     * Getter for the title of the area
     * It is used to load the corresponding .txt file
     * It is "arena" for this area
     * @return (String): the title of the area
     */
    @Override
    public String getTitle() {
        return "arena";
    }

    /**
     * Updates the area
     * @param deltaTime (float): the time elapsed since the last update
     */
    @Override
    public void update(float deltaTime){
        super.update(deltaTime);
    }
}
