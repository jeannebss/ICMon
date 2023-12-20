package ch.epfl.cs107.icmon.gamelogic.fights;/*
 *	Author:      Jeanne Bassier
 *	Date:        05/12/2023
 */

import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.graphics.ICMonFightActionSelectionGraphics;
import ch.epfl.cs107.icmon.graphics.ICMonFightArenaGraphics;
import ch.epfl.cs107.icmon.graphics.ICMonFightTextGraphics;
import ch.epfl.cs107.play.engine.PauseMenu;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;

import java.util.Objects;

public class ICMonFight extends PauseMenu {

    // Pokemon of the player
    private final Pokemon player;

    // Pokemon of the opponent
    private final Pokemon opponent;

    // Arena of the fight
    private final ICMonFightArenaGraphics arena;

    // Current state of the fight
    private State currentState;

    // Current action of the player
    private ICMonFightAction currentActionPlayer;

    // Current action of the opponent
    private ICMonFightAction currentActionOpponent;

    // Graphics for the fight action selection
    private ICMonFightActionSelectionGraphics fightActionSelection;

    // Indicates if the fight is over
    private boolean end=false;

    /**
     * Draws the menu
     * @param canva (Canvas): the canvas to draw on
     */
    @Override
    public void drawMenu(Canvas canva){
        arena.draw(canva);
    }

    /**
     * Default ICMonFight constructor
     * @param player (Pokemon): the player's pokemon
     * @param opponent (Pokemon): the opponent's pokemon
     */
    public ICMonFight(Pokemon player, Pokemon opponent){
        this.player=player;
        this.opponent=opponent;
        arena =new ICMonFightArenaGraphics(CAMERA_SCALE_FACTOR , player.properties(), opponent.properties());
        currentState = State.INTRODUCTION;
    }

    /**
     * Updates the fight by updating the current state
     * Test if an Action can be performed and if it can, performs it
     * If the fight is over, updates the end boolean
     * @param deltaTime (float): the time elapsed since the last update
     */
    @Override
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
                if (!currentActionPlayer.doAction(opponent) || areDead()){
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
                        if (!currentActionOpponent.doAction(player) || areDead()) {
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

    /**
     * Indicates if the pokemon are dead
     * @return (boolean): true if the pokemon are dead, false otherwise
     */
    private boolean areDead(){
        return !player.isAlive() || !opponent.isAlive();
    }

    /**
     * Indicates if the fight is over
     * @return (boolean): true if the fight is over, false otherwise
     */
    public boolean isRunning(){
        return !end;
    }

    /**
     * Indicates if the opponent is dead
     * @return (boolean): true if the opponent is dead, false otherwise
     */
    public boolean opponentIsDead(){
        return !opponent.isAlive();
    }

    // Nested class for the different states of the fight
    private enum State{
        INTRODUCTION , ACTION_SELECTION, EXECUTION_OF_THE_ACTION, ACTION_OF_THE_OPPONENT, CONCLUSION
    }
}