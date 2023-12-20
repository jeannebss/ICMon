package ch.epfl.cs107.icmon.graphics;

import ch.epfl.cs107.play.engine.actor.Graphics;
import ch.epfl.cs107.play.engine.actor.ImageGraphics;
import ch.epfl.cs107.play.window.Canvas;

import static ch.epfl.cs107.play.io.ResourcePath.getBackground;

/**
 * ???
 *
 * @author Hamza REMMAL (hamza.remmal@epfl.ch)
 */
public abstract class ICMonFightInteractionGraphics implements Graphics {

    // The background's graphics of the fight interaction, final because it won't change
    private final ImageGraphics background;

    /**
     * Default ICMonFightInteractionGraphics constructor
     * @param scaleFactor (float): the scale factor of the graphics
     */
    protected ICMonFightInteractionGraphics(float scaleFactor){
        background = new ImageGraphics(getBackground("fight_interaction_background"), scaleFactor, scaleFactor / 3);
    }

    /**
     * Draws the fight interaction
     * @param canvas (Canvas): the canvas on which the fight interaction is drawn
     */
    @Override
    public void draw(Canvas canvas) {
        background.draw(canvas);
    }
}
