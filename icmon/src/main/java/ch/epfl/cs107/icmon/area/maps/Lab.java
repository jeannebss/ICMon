package ch.epfl.cs107.icmon.area.maps;/*
 *	Author:      Jeanne Bassier
 *	Date:        04/12/2023
 */

import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.actor.npc.ProfOak;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

public class Lab extends ICMonArea {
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
        registerActor(new ProfOak(this,Orientation.DOWN,new DiscreteCoordinates(11,7)));
        registerActor(new Door("town",new DiscreteCoordinates(15,23),this,new DiscreteCoordinates(6,1), new DiscreteCoordinates(7,1)));
    }
    /**
     * ???
     * @return ???
     */
    @Override
    public String getTitle() {
        return "lab";
    }
    public void update(float deltaTime){
        super.update(deltaTime);
    }
}
