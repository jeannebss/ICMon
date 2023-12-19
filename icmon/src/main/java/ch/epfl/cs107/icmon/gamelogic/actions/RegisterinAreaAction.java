package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        03/12/2023
 */

import ch.epfl.cs107.icmon.actor.ICMonActor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;

public class RegisterinAreaAction implements Action {
    private Area area;
    private AreaEntity actor;
    public RegisterinAreaAction(Area area, AreaEntity actor){
        this.area=area;
        this.actor=actor;
    }
    public void perform(){
        area.registerActor(actor);
    }

}