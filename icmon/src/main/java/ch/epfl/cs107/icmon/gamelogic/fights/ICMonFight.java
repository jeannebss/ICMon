package ch.epfl.cs107.icmon.gamelogic.fights;/*
 *	Author:      Jeanne Bassier
 *	Date:        05/12/2023
 */

import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.graphics.ICMonFightArenaGraphics;
import ch.epfl.cs107.icmon.graphics.ICMonFightInteractionGraphics;
import ch.epfl.cs107.icmon.graphics.ICMonFightTextGraphics;
import ch.epfl.cs107.play.engine.PauseMenu;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;

public class ICMonFight extends PauseMenu {
    private Pokemon player;
    private Pokemon opponent;
    private ICMonFightArenaGraphics arena;
    private State currentState;

    private float counter = 5f;
    public void drawMenu(Canvas canva){
        arena.draw(canva);
    }
    public ICMonFight(Pokemon player, Pokemon opponent){
        this.player=player;
        this.opponent=opponent;
        arena =new ICMonFightArenaGraphics(CAMERA_SCALE_FACTOR , player.properties(), opponent.properties());
        arena.setInteractionGraphics(new ICMonFightTextGraphics(CAMERA_SCALE_FACTOR , "hello world"));
        currentState = State.introduction;
    }
    public void update(float deltaTime){
        super.update(deltaTime);
        switch (currentState){
            case introduction -> {
                arena.setInteractionGraphics(new ICMonFightTextGraphics(CAMERA_SCALE_FACTOR , "Welcome to the fight"));
                Keyboard keyboard = getKeyboard();
                if (keyboard.get(Keyboard.SPACE).isPressed()){
                    currentState = State.timeCounterManagement;
                    }
            }
            case timeCounterManagement -> {
                counter = Math.max(0, counter - deltaTime);
                //counter -= deltaTime;
                arena.setInteractionGraphics(new ICMonFightTextGraphics(deltaTime,""));
                System.out.println(counter);
                if (counter==0){
                    currentState=State.conclusion;
                }
            }
            case conclusion -> {
                arena.setInteractionGraphics(new ICMonFightTextGraphics(CAMERA_SCALE_FACTOR , "Good fight!"));
                Keyboard keyboard = getKeyboard();
                if (keyboard.get(Keyboard.SPACE).isPressed()){
                    end();
                    currentState=State.introduction;
                }
            }


        }
    }
    public boolean isRunning(){
        return counter>0 || currentState==State.conclusion;
    }
    private enum State{
        introduction , conclusion, timeCounterManagement
    }
}
