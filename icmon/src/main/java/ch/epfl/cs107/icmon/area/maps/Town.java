package ch.epfl.cs107.icmon.area.maps;/*
 *	Author:      Jeanne Bassier
 *	Date:        28/11/2023
 */

import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.items.ICBall;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.actor.pokemon.Bulbizarre;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.icmon.gamelogic.actions.LogAction;
import ch.epfl.cs107.icmon.gamelogic.events.CollectItemEvent;
import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

import java.util.ArrayList;
import java.util.List;

public class Town extends ICMonArea {
    @Override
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
        registerActor(new ICShopAssistant(this, Orientation.DOWN,new DiscreteCoordinates(8,8)));
        registerActor(new Door("lab",new DiscreteCoordinates(6,2),this,new DiscreteCoordinates(15,24)));
        registerActor(new Door("arena",new DiscreteCoordinates(4,2),this,new DiscreteCoordinates(20,16)));
        registerActor(new Door("house",new DiscreteCoordinates(2,2),this,new DiscreteCoordinates(7,27)));
        registerActor(new Door("shop",new DiscreteCoordinates(3,2),this,new DiscreteCoordinates(25,20)));

    }
    /**
     * ???
     * @return ???
     */
    @Override
    public String getTitle() {
        return "town";
    }
    public void update(float deltaTime){
        super.update(deltaTime);
    }
}
