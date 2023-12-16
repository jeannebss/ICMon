package ch.epfl.cs107.icmon.gamelogic.fights;/*
 *	Author:      Jeanne Bassier
 *	Date:        05/12/2023
 */

import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.graphics.ICMonFightArenaGraphics;
import ch.epfl.cs107.icmon.graphics.ICMonFightTextGraphics;
import ch.epfl.cs107.play.engine.PauseMenu;
import ch.epfl.cs107.play.window.Canvas;

public class ICMonFight extends PauseMenu {
    private Pokemon player;
    private Pokemon opponent;
    private ICMonFightArenaGraphics arena;

    private float counter = 5f;
    public void drawMenu(Canvas canva){
        arena.draw(canva);
    }
    public ICMonFight(Pokemon player, Pokemon opponent){
        this.player=player;
        this.opponent=opponent;
        arena =new ICMonFightArenaGraphics(CAMERA_SCALE_FACTOR , player.properties(), opponent.properties());
        arena.setInteractionGraphics(new ICMonFightTextGraphics(CAMERA_SCALE_FACTOR , "hello world"));
    }
    public void update(float deltaTime){
        super.update(deltaTime);
        counter = Math.max(0, counter - deltaTime);
    }
    public boolean isRunning(){
        return counter>0;
    }
}
