package ch.epfl.cs107.icmon.area.maps;/*
 *	Author:      Jeanne Bassier
 *	Date:        18/12/2023
 */

import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

public class Shop extends ICMonArea {

    /**
     * Getter for the player spawn position
     * @return (DiscreteCoordinates): the coordinates of the player spawn position
     */
    @Override
    public DiscreteCoordinates getPlayerSpawnPosition() {
        return new DiscreteCoordinates(3, 2);
    }

    /**
     * Creates the area by registering the actors
     */
    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        registerActor(new ICShopAssistant(this, Orientation.DOWN,new DiscreteCoordinates(4,6)));
        registerActor(new Door("town",new DiscreteCoordinates(25,19),this,new DiscreteCoordinates(3,1), new DiscreteCoordinates(4,1)));
    }

    /**
     * Getter for the title of the area
     * It is used to load the corresponding .txt file
     * It is "shop" for this area
     * @return (String): the title of the area
     */
    @Override
    public String getTitle() {
        return "shop";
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
