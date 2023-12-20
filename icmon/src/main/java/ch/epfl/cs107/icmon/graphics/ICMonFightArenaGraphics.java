package ch.epfl.cs107.icmon.graphics;

import ch.epfl.cs107.icmon.actor.pokemon.Pokemon.PokemonProperties;
import ch.epfl.cs107.play.engine.actor.Graphics;
import ch.epfl.cs107.play.engine.actor.GraphicsEntity;
import ch.epfl.cs107.play.engine.actor.ImageGraphics;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Transform;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import static ch.epfl.cs107.play.io.ResourcePath.getBackground;
import static ch.epfl.cs107.play.io.ResourcePath.getSprite;
import static java.util.Objects.nonNull;

/**
 * ???
 *
 * @author Hamza REMMAL (hamza.remmal@epfl.ch)
 */
public final class ICMonFightArenaGraphics implements Graphics {

    // The background's graphics of the arena, final because it won't change
    private final ImageGraphics background;

    // The graphics of the player's pokemon, final because it won't change */
    private final GraphicsEntity player;

    // The graphics of the opponent's pokemon, final because it won't change
    private final GraphicsEntity opponent;

    // The info's graphics of the player's pokemon, final because it won't change
    private final ICMonFightInfoGraphics playerInfo;

    // The info's graphics of the opponent's pokemon, final because it won't change
    private final ICMonFightInfoGraphics opponentInfo;

    // The interaction's graphics of the arena
    private ICMonFightInteractionGraphics interactionGraphics;


    /**
     * Default ICMonFightArenaGraphics constructor
     * @param scaleFactor (float): the scale factor of the graphics
     * @param player (PokemonProperties): the player's pokemon
     * @param opponent (PokemonProperties): the opponent's pokemon
     */
    public ICMonFightArenaGraphics(float scaleFactor, PokemonProperties player, PokemonProperties opponent) {

        // HR : The background will be displayed in the top 2/3 part of the screen
        background = new ImageGraphics(getBackground("fight"), scaleFactor, scaleFactor * 2 / 3);
        background.setRelativeTransform(Transform.I.translated(0, scaleFactor / 3));

        // HR : Add the pokemon's fight sprite
        this.player = new GraphicsEntity(new Vector(scaleFactor * 2 / 3 -.5f, scaleFactor * 2 / 3 - .5f), new ImageGraphics(getSprite("fight/" + player.name()), 5, 5, new RegionOfInterest(0, 0, 64, 64), true));
        this.opponent = new GraphicsEntity(new Vector(0f, scaleFactor / 3), new ImageGraphics(getSprite("fight/" + opponent.name()), 5, 5, new RegionOfInterest(128, 0, 64, 64), true));

        // HR : Prepare the info's graphics
        this.playerInfo = new ICMonFightInfoGraphics(new Vector(0.5f, scaleFactor - 2.5f), player);
        this.opponentInfo = new ICMonFightInfoGraphics(new Vector(scaleFactor - 6.5f, scaleFactor / 3 + .5f), opponent);
    }

    /**
     * Sets the interaction's graphics of the arena
     * @param graphics (ICMonFightInteractionGraphics): the interaction's graphics
     */
    public void setInteractionGraphics(ICMonFightInteractionGraphics graphics){
        this.interactionGraphics = graphics;
    }

    /**
     * Draws the arena
     * @param canvas (Canvas): the canvas
     */
    @Override
    public void draw(Canvas canvas) {

        // HR : Draw the background
        background.draw(canvas);

        // HR : Draw the pokemons
        player.draw(canvas);
        opponent.draw(canvas);

        // HR : Draw the infos
        playerInfo.draw(canvas);
        opponentInfo.draw(canvas);
        if(nonNull(interactionGraphics))
            interactionGraphics.draw(canvas);
    }
}