package ch.epfl.cs107.icmon.actor.pokemon;

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonActor;
import ch.epfl.cs107.icmon.gamelogic.events.PokemonFightEvent;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFightAction;
import ch.epfl.cs107.icmon.handler.ICMonFightableActor;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Entity;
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
    private final String name;
    private float currentHp;
    private final float maxHp;
    private final int damagePoints;
    private final Sprite sprite;
    private List<ICMonFightAction> actions;

    public Pokemon(Area owner, Orientation orientation, DiscreteCoordinates coordinates, String name, float maxHp, int damagePoints, ICMonFightAction... fightActions) {
        super(owner, orientation, coordinates);
        this.name = name;
        this.currentHp = maxHp;
        this.maxHp = maxHp;
        this.damagePoints = damagePoints;
        sprite = new RPGSprite("pokemon/" + name, 1, 1, this);
        actions = Arrays.asList(fightActions);
    }

    public List<ICMonFightAction> listActions() {
        return new ArrayList<>(actions);
    }

    public boolean isAlive() {
        return currentHp > 0;
    }

    public void receiveDamage(int damagePoints) {
        currentHp -= damagePoints;
        if (currentHp <= 0) {
            currentHp = 0;
        }
    }

    /**
     * ???
     *
     * @param canvas target, not null
     */
    @Override
    public void draw(Canvas canvas) {
        sprite.draw(canvas);
    }

    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    /**
     * ???
     *
     * @return ???
     */
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public boolean takeCellSpace() {
        return super.takeCellSpace();
    }

    public PokemonProperties properties() {
        return new PokemonProperties();
    }

    /**
     * @author Hamza REMMAL (hamza.remmal@epfl.ch)
     */

    public final class PokemonProperties {

        public String name() {
            return name;
        }

        public float hp() {
            return currentHp;
        }

        public float maxHp() {
            return maxHp;
        }

        public int damage() {
            return damagePoints;
        }
    }

}