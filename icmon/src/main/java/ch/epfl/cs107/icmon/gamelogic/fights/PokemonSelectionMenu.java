package ch.epfl.cs107.icmon.gamelogic.fights;/*
 *	Author:      Jeanne Bassier
 *	Date:        17/12/2023
 */

import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.graphics.ICMonSelectionGraphics;
import ch.epfl.cs107.play.engine.PauseMenu;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;

import java.util.List;

public class PokemonSelectionMenu extends PauseMenu {

    // The Selection graphics of the menu
    private ICMonSelectionGraphics selectionGraphics;

    // The current state of the menu
    private PokemonSelectionMenu.State currentState;

    // Indicates if the menu has ended
    private boolean end= false;

    // The list of the player's pokemons, final because it won't change
    private final List<Pokemon> pokemons;

    // The current choice of the player
    private Pokemon currentChoice;

    /**
     * Default PokemonSelectionMenu constructor
     * @param pokemons (List<Pokemon>): the list of the player's pokemons
     */
    public PokemonSelectionMenu(List<Pokemon> pokemons){
        this.pokemons=pokemons;
        currentState = PokemonSelectionMenu.State.INTRODUCTION;
    }

    /**
     * Updates the menu
     * Checks the current state of the menu and updates it accordingly
     * @param deltaTime elapsed time since last update, in seconds, non-negative
     */
    @Override
    public void update(float deltaTime) {
        Keyboard keyboard = getKeyboard();
        if (selectionGraphics==null) {selectionGraphics =new ICMonSelectionGraphics(CAMERA_SCALE_FACTOR,keyboard,pokemons);}
        super.update(deltaTime);
        switch (currentState){
            case INTRODUCTION -> {
                selectionGraphics.update(deltaTime);
                if (selectionGraphics.choice()!=null){
                    currentChoice=selectionGraphics.choice();
                    selectionGraphics=null;
                    currentState=State.CONCLUSION;
                }
            }
            case CONCLUSION -> end=true;
        }
    }

    /**
     * Draws the menu
     * @param canva (Canvas): the canvas on which the menu is drawn
     */
    @Override
    public void drawMenu(Canvas canva){
        selectionGraphics.draw(canva);
    }

    /**
     * Indicates if the menu is running
     * @return (boolean): true if the menu is running, false otherwise
     */
    public boolean isRunning(){
        return !end;
    }

    /**
     * Getter for the current choice of the player
     * @return (Pokemon): the current choice of the player
     */
    public Pokemon getCurrentChoice(){
        return currentChoice;
    }

    // The different states of the menu
    private enum State{
        INTRODUCTION , CONCLUSION
    }
}