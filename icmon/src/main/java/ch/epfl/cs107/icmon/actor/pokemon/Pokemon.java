package ch.epfl.cs107.icmon.actor.pokemon;

import ch.epfl.cs107.icmon.actor.ICMonActor;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFightAction;
import ch.epfl.cs107.icmon.handler.ICMonFightableActor;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * ???
 *
 * @author Hamza REMMAL (hamza.remmal@epfl.ch)
 */
public abstract class Pokemon extends ICMonActor implements ICMonFightableActor {

    //Indicates the name of the pokemon, final because it won't change
    private final String name;
    //Indicates the current hp of the pokemon, final because it won't change
    private float currentHp;
    //Indicates the max hp of the pokemon, final because it won't change
    private final float maxHp;
    //Indicates the damage points of the pokemon, final because it won't change
    private final int damagePoints;
    //Indicates the sprite of the pokemon, final because it won't change
    private final Sprite sprite;

    //Indicates the list of actions of the pokemon, final because it won't change
    private final List<ICMonFightAction> actions;

    //Indicates if the pokemon takes cell space, final because it won't change
    private final boolean takeCellSpace;

    /**
     * Default constructor for the Pokemon
     * @param owner (Area) : Owner area, not null
     * @param orientation (Orientation) : Orientation of the pokemon, not null
     * @param coordinates (DiscreteCoordinates) : Coordinates of the pokemon, not null
     * @param name (String) : Name of the pokemon, not null
     * @param maxHp (float) : Max hp of the pokemon, not null
     * @param damagePoints (int) : Damage points of the pokemon, not null
     * @param fightActions (ICMonFightAction) : Fight actions of the pokemon, not null
     * @param takeCellSpace (boolean) : True if the pokemon takes cell space, false otherwise
     */
    public Pokemon(Area owner, Orientation orientation, DiscreteCoordinates coordinates, String name, float maxHp, int damagePoints, boolean takeCellSpace,ICMonFightAction... fightActions) {
        super(owner, orientation, coordinates);
        this.name = name;
        this.currentHp = maxHp;
        this.maxHp = maxHp;
        this.damagePoints = damagePoints;
        this.takeCellSpace= takeCellSpace;
        sprite = new RPGSprite("pokemon/" + name, 1, 1, this);
        actions = Arrays.asList(fightActions);
    }

    /**
     * Getter for the list of actions
     * @return (List<ICMonFightAction>) : Copy of the list of actions
     */
    public List<ICMonFightAction> listActions() {
        return new ArrayList<>(actions);
    }

    /**
     * Getter to know if the pokemon is dead
     * @return (boolean) : True if its current hp is less or equal to 0, false otherwise
     */
    public boolean isDead() {
        return !(currentHp > 0);
    }

    /** Inflicts damage to the pokemon
     * Decreases the current hp of the pokemon by the damage points
     * @param damagePoints (int) : Damage points to inflict
     */
    public void receiveDamage(int damagePoints) {
        currentHp -= damagePoints;
        if (currentHp <= 0) {
            currentHp = 0;
        }
    }

    /**
     * Draws the pokemon
     * @param canvas (Canvas) : Canvas to draw on, not null
     */
    @Override
    public void draw(Canvas canvas) {
        sprite.draw(canvas);
    }

    /**
     * Redirects the interaction to the ICMonInteractionVisitor
     * @param v (AreaInteractionVisitor) : the visitor
     * @param isCellInteraction (boolean) : true if the interaction is a cell interaction, false otherwise
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    /**
     * Getter for the current coordinates of the pokemon
     * @return (List<DiscreteCoordinates>) : List containing the current coordinates of the pokemon
     */
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    /**
     * Getter to know if the pokemon takes cell space
     * @return (boolean) : True if the pokemon takes cell space, false otherwise
     */
    @Override
    public boolean takeCellSpace() {
        return takeCellSpace;
    }

    /**
     * Getter for the properties of the pokemon
     * @return (PokemonProperties) : Properties of the pokemon
     */
    public PokemonProperties properties() {
        return new PokemonProperties();
    }

    /**
     * @author Hamza REMMAL (hamza.remmal@epfl.ch)
     */

    /**
     * Nested final class that contains the properties of the pokemon
     */
    public final class PokemonProperties {

        /**
         * Getter for the name of the pokemon
         * @return (String) : Name of the pokemon
         */
        public String name() {
            return name;
        }

        /**
         * Getter for the current hp of the pokemon
         * @return (float) : Current hp of the pokemon
         */
        public float hp() {
            return currentHp;
        }

        /**
         * Getter for the max hp of the pokemon
         * @return (float) : Max hp of the pokemon
         */
        public float maxHp() {
            return maxHp;
        }

        /**
         * Getter for the damage points of the pokemon
         * @return (int) : Damage points of the pokemon
         */
        public int damage() {
            return damagePoints;
        }
    }
}