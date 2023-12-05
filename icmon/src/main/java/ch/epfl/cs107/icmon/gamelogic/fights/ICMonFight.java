package ch.epfl.cs107.icmon.gamelogic.fights;/*
 *	Author:      Jeanne Bassier
 *	Date:        05/12/2023
 */

import ch.epfl.cs107.play.engine.PauseMenu;
import ch.epfl.cs107.play.window.Canvas;

public class ICMonFight extends PauseMenu {
    private float counter = 5f;
    public void drawMenu(Canvas canva){}
    public void update(float deltaTime){
        super.update(deltaTime);
        counter-=deltaTime;
    }
    public boolean isRunning(){
        return counter>0;
    }
}
