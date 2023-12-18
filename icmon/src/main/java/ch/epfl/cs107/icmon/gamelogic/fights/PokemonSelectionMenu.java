package ch.epfl.cs107.icmon.gamelogic.fights;/*
 *	Author:      Jeanne Bassier
 *	Date:        17/12/2023
 */

import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.graphics.ICMonFightArenaGraphics;
import ch.epfl.cs107.icmon.graphics.ICMonFightInteractionGraphics;
import ch.epfl.cs107.icmon.graphics.ICMonSelectionGraphics;
import ch.epfl.cs107.play.engine.PauseMenu;
import ch.epfl.cs107.play.engine.Updatable;
import ch.epfl.cs107.play.engine.actor.Graphics;
import ch.epfl.cs107.play.engine.actor.GraphicsEntity;
import ch.epfl.cs107.play.engine.actor.TextGraphics;
import ch.epfl.cs107.play.math.TextAlign;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;

import java.awt.*;
import java.util.List;

import static java.lang.Math.max;
import static java.lang.Math.min;
import static java.util.Objects.nonNull;

public class PokemonSelectionMenu extends PauseMenu {
    private ICMonSelectionGraphics selectionGraphics;
    private PokemonSelectionMenu.State currentState;
    private boolean end= false;
    private final List<Pokemon> pokemons;
    private Pokemon currentChoice;

    public PokemonSelectionMenu(List<Pokemon> pokemons){
        this.pokemons=pokemons;
        currentState = PokemonSelectionMenu.State.introduction;
    }
    public void update(float deltaTime) {
        Keyboard keyboard = getKeyboard();
        if (selectionGraphics==null) {selectionGraphics =new ICMonSelectionGraphics(CAMERA_SCALE_FACTOR,keyboard,pokemons);}
        super.update(deltaTime);
        switch (currentState){
            case introduction -> {
                selectionGraphics.update(deltaTime);
                if (selectionGraphics.choice()!=null){
                    currentChoice=selectionGraphics.choice();
                    selectionGraphics=null;
                    currentState=State.conclusion;
                }
            }
            case conclusion -> end=true;
        }
    }

    public void drawMenu(Canvas canva){
        selectionGraphics.draw(canva);
    }
    public boolean isRunning(){
        return !end;
    }
    public Pokemon getCurrentChoice(){
        return currentChoice;
    }

    private enum State{
        introduction , conclusion
    }
}
