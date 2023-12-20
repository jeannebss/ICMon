package ch.epfl.cs107.icmon.graphics;/*
 *	Author:      Jeanne Bassier
 *	Date:        17/12/2023
 */

import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.play.engine.Updatable;
import ch.epfl.cs107.play.engine.actor.*;
import ch.epfl.cs107.play.engine.actor.Graphics;
import ch.epfl.cs107.play.io.ResourcePath;
import ch.epfl.cs107.play.math.TextAlign;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;

import java.awt.*;
import java.util.List;

import static java.lang.Math.max;
import static java.lang.Math.min;
import static java.util.Objects.nonNull;

public final class ICMonSelectionGraphics implements Updatable {

    // The font size of the header, final and static because it is a constant
    private static final float FONT_SIZE = .6f;

    // The keyboard, final because it won't change
    private final Keyboard keyboard;

    // The scale factor of the camera, final because it won't change
    private final float CAMERA_SCALE_FACTOR;

    // The list of available pokemons, final because it won't change
    private final Pokemon[] pokemons;

    // The list of selectors, final because it won't change
    private final GraphicsEntity[] selectors;

    // The header, final because it won't change
    private final Graphics header;

    // The choice of the player, null if no choice has been made yet
    private Pokemon choice;

    // The index of th ecurrent choice of the player
    private int currentChoice;

    /**
     * Default ICMonSelectionGraphics constructor
     * @param scaleFactor (float): the scale factor of the camera
     * @param keyboard (Keyboard): the keyboard
     * @param pokemons (List<Pokemon>): the list of available pokemons
     */
    public ICMonSelectionGraphics(float scaleFactor, Keyboard keyboard, List<Pokemon> pokemons) {
        assert !pokemons.isEmpty();
        this.keyboard = keyboard;
        this.CAMERA_SCALE_FACTOR = scaleFactor;
        this.pokemons = pokemons.toArray(new Pokemon[0]);
        selectors = new GraphicsEntity[3];
        header = new GraphicsEntity(new Vector(scaleFactor / 2f, scaleFactor - 1f), new TextGraphics("Please, select a pokemon", FONT_SIZE, Color.WHITE, null, 0.0f, true, false, Vector.ZERO, TextAlign.Horizontal.CENTER, TextAlign.Vertical.MIDDLE,  1f, 1003));
        currentChoice = 0;
    }

    /**
     * Updates the selection
     * @param deltaTime elapsed time since last update, in seconds, non-negative
     */
    @Override
    public void update(float deltaTime) {

        // HR : Keyboard management
        if (keyboard.get(Keyboard.LEFT).isPressed()){
            currentChoice = max(0, currentChoice - 1);
        } else if (keyboard.get(Keyboard.RIGHT).isPressed()){
            currentChoice = min(currentChoice + 1, pokemons.length - 1);}
        else if (keyboard.get(Keyboard.ENTER).isPressed()) {
            choice = pokemons[currentChoice];
        }
        // HR : Prepare the left selector
        if (currentChoice == 0){
            selectors[0] = null;
        } else {
            var spriteName = "pokemon/" + pokemons[currentChoice - 1].properties().name();
            var scale = CAMERA_SCALE_FACTOR;
            var image = new ImageGraphics(ResourcePath.getSprite(spriteName), scale / 2, scale / 2);
            image.setAlpha(.6f);
            selectors[0] = new GraphicsEntity(new Vector(scale / 3 - 5f, scale / 2 - 4f), image);
        }

        // HR : Prepare the middle selector
        { var spriteName = "pokemon/" + pokemons[currentChoice].properties().name();
            var scale = CAMERA_SCALE_FACTOR;
            var image = new ImageGraphics(ResourcePath.getSprite(spriteName), scale / 2, scale / 2);
            image.setAlpha(.6f);
            selectors[1] = new GraphicsEntity(new Vector(scale / 3 , scale / 2 - 4f), image);}

        // HR : Prepare the Right selector
        if (currentChoice == pokemons.length - 1 ){
            selectors[2] = null;
        } else {
            var spriteName = "pokemon/" + pokemons[currentChoice + 1].properties().name();
            var scale = CAMERA_SCALE_FACTOR;
            var image = new ImageGraphics(ResourcePath.getSprite(spriteName), scale / 2, scale / 2);
            image.setAlpha(.6f);
            selectors[2] = new GraphicsEntity(new Vector(scale / 3 + 5f, scale / 2 - 4f), image);
        }
    }

    /**
     * Getter for the choice of the player
     * @return (Pokemon): the choice of the player
     */
    public Pokemon choice(){
        return choice;
    }

    /**
     * Draws the selection
     * @param canvas (Canvas): the canvas
     */
    public void draw(Canvas canvas) {

        // HR : Draw the header
        header.draw(canvas);

        // HR : Draw the selectors that are visible (not null)
        for (var selector : selectors)
            if(nonNull(selector))
                selector.draw(canvas);
    }
}