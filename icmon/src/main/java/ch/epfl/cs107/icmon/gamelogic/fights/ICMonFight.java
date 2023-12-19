package ch.epfl.cs107.icmon.gamelogic.fights;/*
 *	Author:      Jeanne Bassier
 *	Date:        05/12/2023
 */

import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.actor.pokemon.actions.AttackAction;
import ch.epfl.cs107.icmon.graphics.ICMonFightActionSelectionGraphics;
import ch.epfl.cs107.icmon.graphics.ICMonFightArenaGraphics;
import ch.epfl.cs107.icmon.graphics.ICMonFightInteractionGraphics;
import ch.epfl.cs107.icmon.graphics.ICMonFightTextGraphics;
import ch.epfl.cs107.play.engine.PauseMenu;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;
import com.sun.security.jgss.GSSUtil;

import java.util.Objects;

public class ICMonFight extends PauseMenu {
    private Pokemon player;
    private Pokemon opponent;
    private ICMonFightArenaGraphics arena;
    private State currentState;
    private ICMonFightAction currentActionPlayer;
    private ICMonFightAction currentActionOpponent;
    private ICMonFightActionSelectionGraphics fightActionSelection;
    private boolean end=false;
    private boolean opponentIsDead=false;

    public void drawMenu(Canvas canva){
        arena.draw(canva);
    }
    public ICMonFight(Pokemon player, Pokemon opponent){
        this.player=player;
        this.opponent=opponent;
        arena =new ICMonFightArenaGraphics(CAMERA_SCALE_FACTOR , player.properties(), opponent.properties());
        currentState = State.INTRODUCTION;
    }
    public void update(float deltaTime){
        super.update(deltaTime);
        switch (currentState){
            case INTRODUCTION -> {
                arena.setInteractionGraphics(new ICMonFightTextGraphics(CAMERA_SCALE_FACTOR , "Welcome to the fight"));
                Keyboard keyboard = getKeyboard();
                if (keyboard.get(Keyboard.SPACE).isPressed()){
                    currentState = State.ACTION_SELECTION;
                }
            }
            case ACTION_SELECTION -> {
                if (fightActionSelection==null) {
                    fightActionSelection = new ICMonFightActionSelectionGraphics(CAMERA_SCALE_FACTOR, getKeyboard(), player.listActions());
                    arena.setInteractionGraphics(fightActionSelection);
                }
                fightActionSelection.update(deltaTime);
                if (fightActionSelection.choice()!=null) {
                    currentActionPlayer= fightActionSelection.choice();
                    fightActionSelection=null;
                    currentState = State.EXECUTION_OF_THE_ACTION;
                }
            }
            case EXECUTION_OF_THE_ACTION -> {
                if (!currentActionPlayer.doAction(opponent) || !areAlives()){
                    currentState=State.CONCLUSION;
                } else {
                    currentActionPlayer.doAction(opponent,player);
                    currentState= State.ACTION_OF_THE_OPPONENT;
                }
            }
            case ACTION_OF_THE_OPPONENT -> {
                System.out.println(opponent.properties().hp());
                for (ICMonFightAction action : opponent.listActions()){
                    if (Objects.equals(action.name(), "Attack")) {
                        currentActionOpponent = action;
                        System.out.println(currentActionOpponent.doAction(player));
                        if (!currentActionOpponent.doAction(player) || !areAlives()) {
                            currentState = State.CONCLUSION;
                        } else {
                            currentActionOpponent.doAction(player,opponent);
                            currentState = State.ACTION_SELECTION;
                        }
                    }

                }
            }
            case CONCLUSION -> {
                if (opponent.properties().hp()==0){
                    arena.setInteractionGraphics(new ICMonFightTextGraphics(CAMERA_SCALE_FACTOR , "The player has won the fight"));
                    opponentIsDead=true;
                } else if (!currentActionPlayer.doAction(opponent)) {
                    arena.setInteractionGraphics(new ICMonFightTextGraphics(CAMERA_SCALE_FACTOR , "The player decided not to continue the fight"));
                } else if (player.properties().hp()==0){
                    arena.setInteractionGraphics(new ICMonFightTextGraphics(CAMERA_SCALE_FACTOR , "The opponent has won the fight"));
                } else if (!currentActionOpponent.doAction(player)){
                    arena.setInteractionGraphics(new ICMonFightTextGraphics(CAMERA_SCALE_FACTOR , "The opponent decided not to continue the fight"));
                }
                Keyboard keyboard = getKeyboard();
                if (keyboard.get(Keyboard.SPACE).isPressed()){
                    end= true;
                }
            }


        }
    }
    private boolean areAlives(){
        return player.isAlive() && opponent.isAlive();
    }
    public boolean isRunning(){
        return !end;
    }
    public boolean opponentIsDead(){
        return opponentIsDead;
    }
    private enum State{
        INTRODUCTION , ACTION_SELECTION, EXECUTION_OF_THE_ACTION, ACTION_OF_THE_OPPONENT, CONCLUSION
    }
}