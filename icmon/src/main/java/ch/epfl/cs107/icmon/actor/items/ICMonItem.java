package ch.epfl.cs107.icmon.actor.items;/*
 *	Author:      Jeanne Bassier
 *	Date:        30/11/2023
 */

import ch.epfl.cs107.play.areagame.actor.CollectableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

public abstract class ICMonItem extends CollectableAreaEntity {
    private final Sprite sprite;
    /**
     * ???
     * @param canvas target, not null
     */
    @Override
    public void draw(Canvas canvas) {
        sprite.draw(canvas);
    }

    public ICMonItem(Area area, DiscreteCoordinates position, String spriteName){
        super(area, Orientation.DOWN,position);
        sprite = new RPGSprite(spriteName , 1f, 1f, this);
    }
    /**
     * ???
     * @return ???
     */
    @Override
    public boolean isViewInteractable() {
        return false;
    }
    /**
     * ???
     * @return ???
     */
    @Override
    public boolean isCellInteractable(){ return true;}
    /**
     * ???
     * @return ???
     */
    @Override
    public boolean takeCellSpace() {
        return true;
    }
    /**
     * ???
     * @return ???
     */
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }


}
