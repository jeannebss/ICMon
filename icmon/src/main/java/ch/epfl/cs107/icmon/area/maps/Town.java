package ch.epfl.cs107.icmon.area.maps;/*
 *	Author:      Jeanne Bassier
 *	Date:        28/11/2023
 */

import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

public class Town extends ICMonArea {

    /**
     * Getter for the player spawn position
     * @return (DiscreteCoordinates): the position where the player will spawn
     */
    @Override
    public DiscreteCoordinates getPlayerSpawnPosition() {
        return new DiscreteCoordinates(5, 5);
    }

    /**
     * Creates the area by registering the actors
     */
    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        registerActor(new ICShopAssistant(this, Orientation.DOWN,new DiscreteCoordinates(8,8)));
        registerActor(new Door("lab",new DiscreteCoordinates(6,2),this,new DiscreteCoordinates(15,24)));
        registerActor(new Door("arena",new DiscreteCoordinates(4,2),this,new DiscreteCoordinates(20,16)));
        registerActor(new Door("house",new DiscreteCoordinates(2,2),this,new DiscreteCoordinates(7,27)));
        registerActor(new Door("shop",new DiscreteCoordinates(3,2),this,new DiscreteCoordinates(25,20)));

    }

    /**
     * Getter for the title of the area
     * It is used to load the corresponding .txt file
     * It is "town" for this area
     * @return (String): the title of the area
     */
    @Override
    public String getTitle() {
        return "town";
    }

    /**
     * updates the area
     * @param deltaTime (float): the time elapsed since the last update
     */
    @Override
    public void update(float deltaTime){
        super.update(deltaTime);
    }
}