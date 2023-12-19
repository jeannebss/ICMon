package ch.epfl.cs107.icmon.actor;/*
 *	Author:      Jeanne Bassier
 *	Date:        28/11/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.items.ICBall;
import ch.epfl.cs107.icmon.actor.npc.Garry;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.actor.npc.ProfOak;
import ch.epfl.cs107.icmon.actor.pokemon.*;
import ch.epfl.cs107.icmon.area.ICMonBehavior;
import ch.epfl.cs107.icmon.gamelogic.actions.LeaveAreaAction;
import ch.epfl.cs107.icmon.gamelogic.actions.RegisterinAreaAction;
import ch.epfl.cs107.icmon.gamelogic.actions.UnRegisterEventAction;
import ch.epfl.cs107.icmon.gamelogic.events.PokemonFightEvent;
import ch.epfl.cs107.icmon.gamelogic.events.PokemonSelectionEvent;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFight;
import ch.epfl.cs107.icmon.gamelogic.fights.PokemonSelectionMenu;
import ch.epfl.cs107.icmon.gamelogic.mailbox.GamePlayMessage;
import ch.epfl.cs107.icmon.gamelogic.mailbox.ICMonMailBox;
import ch.epfl.cs107.icmon.gamelogic.mailbox.PassDoorMessage;
import ch.epfl.cs107.icmon.gamelogic.mailbox.SuspendWithEvent;
import ch.epfl.cs107.icmon.handler.ICMonFightableActor;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.Game;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Button;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;
import ch.epfl.cs107.play.engine.actor.Dialog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ICMonPlayer extends ICMonActor implements Interactor {
    /**
     * ???
     */
    private final static int ANIMATION_DURATION = 2;
    private final ICMonPlayerInteractionHandler handler = new ICMonPlayerInteractionHandler();
    /**
     * ???
     */
    private OrientedAnimation sprite;
    /**
     * ???
     */
    private OrientedAnimation[] orientations = {new OrientedAnimation("actors/player",ANIMATION_DURATION/2,Orientation.DOWN,this),new OrientedAnimation("actors/player_water",ANIMATION_DURATION/2,Orientation.DOWN,this)};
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
    private ICMon.ICMonEventManager manager;
    private ICMonFight pauseMenu;
    private PokemonSelectionMenu selectionMenu;
    private List<Pokemon> pokemons;
    private List<Pokemon> pokemonsForTheArena;


    /**
     * ???
     */
    public ICMonPlayer(Area owner, Orientation orientation, DiscreteCoordinates coordinates, String spriteName, ICMon.ICMonGameState gameState, ICMon.ICMonEventManager manager) {
        super(owner, orientation, coordinates);
        sprite = new OrientedAnimation(spriteName, ANIMATION_DURATION / 2, orientation, this);
        resetMotion();
        this.gameState = gameState;
        this.manager= manager;
        pokemons= new ArrayList<>();
        pokemonsForTheArena=new ArrayList<>();
        pokemonsForTheArena.add(new Bulbizarre(owner,orientation,coordinates));
        pokemonsForTheArena.add(new Poussacha(owner,orientation,coordinates));
        pokemonsForTheArena.add(new Cobray(owner,orientation,coordinates));
        pokemonsForTheArena.add(new Latios(owner,orientation,coordinates,false));
        pokemonsForTheArena.add(new Nidoqueen(owner,orientation,coordinates,false));
    }
    public List<Pokemon> getPokemons(){
        return new ArrayList<>(pokemons);
    }
    public List<Pokemon> getPokemonsForTheArena(){ return new ArrayList<>(pokemonsForTheArena);}
    public void addPokemon(Pokemon pokemon){
        pokemons.add(pokemon);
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
        } if (!isInDialog) {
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
        for (int i=0; i<pokemons.size(); ++i){
            Pokemon pokemon = pokemons.get(i);
            if (!pokemon.isAlive()){
                new LeaveAreaAction(pokemon).perform();
                pokemons.remove(pokemon);
            }
        }
    }
    public boolean isInDialog(){
        return isInDialog;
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
                for (Pokemon pokemon : pokemons){
                    pokemon.changePosition(new DiscreteCoordinates(getCurrentMainCellCoordinates().x, getCurrentMainCellCoordinates().y -2));
                }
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
    //methode avec selections
    public void fight(ICMonFightableActor actor, List<Pokemon> pokemons){
        selectionMenu=new PokemonSelectionMenu(pokemons);
        PokemonSelectionEvent event = new PokemonSelectionEvent(this, manager,gameState, selectionMenu, actor);
        //manager.registerEvent(event);
        event.start();
    }
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);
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
                if (other.walkingType() == ICMonBehavior.AllowedWalkingType.FEET) {
                    orientations[0].orientate(getOrientation());
                    sprite =orientations[0];
                } else if (other.walkingType() == ICMonBehavior.AllowedWalkingType.SURF) {
                    orientations[1].orientate(getOrientation());
                    sprite = orientations[1];
                }
            }
        }

        public void interactWith(ICBall other, boolean isCellInteraction) {
            if (wantsViewInteraction()) {
                other.collect();
            }
        }
        public void interactWith(Pokemon other, boolean isCellInteraction){
            fight(other, getPokemonsForTheArena());
            //pauseMenu = new ICMonFight(gameState.getCurrentChoice(),other);
        }

        public void interactWith(ICShopAssistant other, boolean isCellInteraction) {
            if (wantsViewInteraction()) {
                gameState.acceptInteraction(other, isCellInteraction);
            }
        }
        public void interactWith(Door door, boolean isCellInteraction) {
            if (isCellInteraction) {
                PassDoorMessage message = new PassDoorMessage(gameState, door);
                gameState.send(message);
            }
        }
        @Override
        public void interactWith(ProfOak other, boolean isCellInteraction) {
            if (wantsViewInteraction()) {
                gameState.acceptInteraction(other, isCellInteraction);
            }
        }
        public void interactWith(Garry other, boolean isCellInteraction){
            if (wantsViewInteraction()) {
                gameState.acceptInteraction(other, isCellInteraction);
            }
        }
    }
}