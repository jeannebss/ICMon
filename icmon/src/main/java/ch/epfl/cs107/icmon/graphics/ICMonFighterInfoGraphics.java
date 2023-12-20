package ch.epfl.cs107.icmon.graphics;

import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.play.engine.actor.Graphics;
import ch.epfl.cs107.play.engine.actor.ImageGraphics;
import ch.epfl.cs107.play.math.Positionable;
import ch.epfl.cs107.play.math.Transform;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import static ch.epfl.cs107.play.io.ResourcePath.getSprite;

/**
 * ???
 *
 * @author Hamza REMMAL (hamza.remmal@epfl.ch)
 */
public final class ICMonFighterInfoGraphics implements Graphics, Positionable {

    // The graphics' position, final because it won't change
    private final Vector position;

    // The graphics' background, final because it won't change
    private final ImageGraphics background;

    /**
     * Default ICMonFighterInfoGraphics constructor
     * @param position (Vector): the position of the graphics
     * @param properties (PokemonProperties): the properties of the pokemon
     */
    public ICMonFighterInfoGraphics(Vector position, Pokemon.PokemonProperties properties) {

        // HR : set the position
        this.position = position;

        // HR : Add the background
        background = new ImageGraphics(getSprite("dialog"), 6f, 2f);
        background.setParent(this);
    }

    /**
     * Draws the graphics
     * @param canvas target, not null
     */
    @Override
    public void draw(Canvas canvas) {

        // HR : Draw the background
        background.draw(canvas);
    }

    /**
     * Gets the transform of the graphics
     * @return (Transform): the transform of the graphics
     */
    @Override
    public Transform getTransform() {
        return Transform.I.translated(getPosition().x, getPosition().y);
    }

    /**
     * Gets the position of the graphics
     * @return (Vector): the position of the graphics
     */
    @Override
    public Vector getPosition() {
        return position;
    }

    /**
     * Gets the velocity of the graphics
     * @return (Vector): the velocity of the graphics
     */
    @Override
    public Vector getVelocity() {
        return Vector.ZERO;
    }
}