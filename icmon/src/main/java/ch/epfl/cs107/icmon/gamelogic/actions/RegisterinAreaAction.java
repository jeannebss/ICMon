package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        03/12/2023
 */

import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;

public class RegisterinAreaAction implements Action {

    //Area where the actor is registered
    private final Area area;

    //Actor to register
    private final AreaEntity actor;

    /**
     * Constructor for the RegisterinAreaAction
     * @param area (Area): the area where the actor is registered
     * @param actor (AreaEntity): the actor to register
     */
    public RegisterinAreaAction(Area area, AreaEntity actor){
        this.area=area;
        this.actor=actor;
    }

    /**
     * Performs the action, by registering the actor in the area
     */
    @Override
    public void perform(){
        area.registerActor(actor);
    }
}