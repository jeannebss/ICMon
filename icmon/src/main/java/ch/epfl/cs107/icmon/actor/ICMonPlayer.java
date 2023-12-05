package ch.epfl.cs107.icmon.actor;/*
 *	Author:      Jeanne Bassier
 *	Date:        28/11/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.items.ICBall;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.area.ICMonBehavior;
import ch.epfl.cs107.icmon.gamelogic.mailbox.GamePlayMessage;
import ch.epfl.cs107.icmon.gamelogic.mailbox.ICMonMailBox;
import ch.epfl.cs107.icmon.gamelogic.mailbox.PassDoorMessage;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.Game;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Button;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;
import ch.epfl.cs107.play.engine.actor.Dialog;

import java.util.Collections;
import java.util.List;

public class ICMonPlayer extends ICMonActor implements Interactor {
    /**
     * ???
     */
    private final static int ANIMATION_DURATION = 8;
    private final ICMonPlayerInteractionHandler handler = new ICMonPlayerInteractionHandler();
    /**
     * ???
     */
    private OrientedAnimation sprite;
    /**
     * ???
     */
    private String[] animations = {"actors/player", "actors/player_water"};
    /**
     * ???
     */
    private int index = 0;
    /**
     * ???
     */
    private final ICMon.ICMonGameState gameState;
    private Dialog dialog;
    private boolean isInDialog;

    /**
     * ???
     */
    public ICMonPlayer(Area owner, Orientation orientation, DiscreteCoordinates coordinates, String spriteName, ICMon.ICMonGameState gameState) {
        super(owner, orientation, coordinates);
        sprite = new OrientedAnimation(spriteName, ANIMATION_DURATION / 2, orientation, this);
        resetMotion();
        this.gameState = gameState;
    }

    /**
     * ???
     *
     * @param canvas target, not null
     */
    @Override
    public void draw(Canvas canvas) {
        sprite.draw(canvas);
        if (isInDialog) {
            dialog.draw(canvas);
        }
    }

    /**
     * ???
     *
     * @param deltaTime elapsed time since last update, in seconds, non-negative
     */
    public void update(float deltaTime) {
        super.update(deltaTime);
        Keyboard keyboard = getOwnerArea().getKeyboard();
        if (isInDialog && keyboard.get(Keyboard.SPACE).isPressed()) {
            dialog.update(deltaTime);
            if (dialog.isCompleted()) {
                isInDialog = false;
            }
        } else {
            //Keyboard keyboard = getOwnerArea().getKeyboard();
            moveIfPressed(Orientation.LEFT, keyboard.get(Keyboard.LEFT));
            moveIfPressed(Orientation.UP, keyboard.get(Keyboard.UP));
            moveIfPressed(Orientation.RIGHT, keyboard.get(Keyboard.RIGHT));
            moveIfPressed(Orientation.DOWN, keyboard.get(Keyboard.DOWN));
            if (isDisplacementOccurs()) {
                sprite.update(deltaTime);
            } else {
                sprite.reset();
            }
        }
    }

    /**
     * Orientate and Move this player in the given orientation if the given button is down
     *
     * @param orientation (Orientation): given orientation, not null
     * @param b           (Button): button corresponding to the given orientation, not null
     */
    private void moveIfPressed(Orientation orientation, Button b) {
        if (b.isDown()) {
            if (!isDisplacementOccurs()) {
                sprite.orientate(orientation);
                orientate(orientation);
                move(ANIMATION_DURATION);
            }
        }
    }

    /**
     * Center the camera on the player
     */
    public void centerCamera() {
        getOwnerArea().setViewCandidate(this);
    }

    /**
     * ???
     *
     * @return ???
     */
    @Override
    public boolean takeCellSpace() {
        return true;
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

    /**
     * ???
     *
     * @return ???
     */
    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates().jump(getOrientation().toVector()));
    }

    /**
     * ???
     *
     * @return ???
     */
    @Override
    public boolean wantsCellInteraction() {
        return true;
    }

    /**
     * ???
     *
     * @return ???
     */
    @Override
    public boolean wantsViewInteraction() {
        if (!isInDialog) {
            Keyboard keyboard = getOwnerArea().getKeyboard();
            return keyboard.get(Keyboard.L).isPressed();
        } else {
            return false;
        }
    }

    public void interactWith(Interactable other, boolean isCellInteraction) {
        if (other instanceof ICShopAssistant) {
            gameState.acceptInteraction(other, isCellInteraction);
        } else {
            other.acceptInteraction(handler, isCellInteraction);
        }
    }

    /**
     * ???
     *
     * @param v                 (AreaInteractionVisitor) : the visitor
     * @param isCellInteraction ???
     */
    @Override

    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    public void openDialog(String message) {
        dialog = new Dialog(message);
        isInDialog = true;
    }

    private class ICMonPlayerInteractionHandler implements ICMonInteractionVisitor {
        public void interactWith(ICMonBehavior.ICMonCell other, boolean isCellInteraction) {
            if (isCellInteraction) {
                if (other.walkingType() == ICMonBehavior.AllowedWalkingType.FEET && index != 0) {
                    index = 0;
                    sprite = new OrientedAnimation(animations[index], ANIMATION_DURATION / 2, getOrientation(), ICMonPlayer.this);
                } else if (other.walkingType() == ICMonBehavior.AllowedWalkingType.SURF && index != 1) {
                    index = 1;
                    sprite = new OrientedAnimation(animations[index], ANIMATION_DURATION / 2, getOrientation(), ICMonPlayer.this);
                }
            }
        }

        public void interactWith(ICBall other, boolean isCellInteraction) {
            if (wantsViewInteraction()) {
                other.collect();
            }
        }
        public void interactWith(Door door, boolean isCellInteraction) {
            if (isCellInteraction) {
                PassDoorMessage message = new PassDoorMessage(gameState, door);
                gameState.send(message);
            }
        }
    }
}
