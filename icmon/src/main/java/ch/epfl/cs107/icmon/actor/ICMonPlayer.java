package ch.epfl.cs107.icmon.actor;/*
 *	Author:      Jeanne Bassier
 *	Date:        28/11/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.items.ICBall;
import ch.epfl.cs107.icmon.actor.items.ICCoin;
import ch.epfl.cs107.icmon.actor.npc.Garry;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.actor.npc.ProfOak;
import ch.epfl.cs107.icmon.actor.pokemon.*;
import ch.epfl.cs107.icmon.area.ICMonBehavior;
import ch.epfl.cs107.icmon.gamelogic.actions.LeaveAreaAction;
import ch.epfl.cs107.icmon.gamelogic.events.PokemonSelectionEvent;
import ch.epfl.cs107.icmon.gamelogic.fights.PokemonSelectionMenu;
import ch.epfl.cs107.icmon.gamelogic.mailbox.PassDoorMessage;
import ch.epfl.cs107.icmon.handler.ICMonFightableActor;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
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

    //Animation duration in frame number, final and static because it's a constant
    private final static int ANIMATION_DURATION = 8;

    //Handler for interactions, final because it won't change
    private final ICMonPlayerInteractionHandler handler = new ICMonPlayerInteractionHandler();

    //Sprite of the player
    private OrientedAnimation sprite;

    //Array of the two possible animations of the player, final because it won't change
    private final OrientedAnimation[] animations = {new OrientedAnimation("actors/player",ANIMATION_DURATION/2,Orientation.DOWN,this),new OrientedAnimation("actors/player_water",ANIMATION_DURATION/2,Orientation.DOWN,this)};

    //State of the game, final because it won't change
    private final ICMon.ICMonGameState gameState;

    //Dialog of the player
    private Dialog dialog;

    //Boolean to know if the player is in a dialog
    private boolean isInDialog;

    //Manager of the events of the game, final because it won't change
    private final ICMon.ICMonEventManager manager;

    //List of the pokemons of the player
    private final List<Pokemon> pokemons;

    //List of the pokemons that can be used in the arena, final because it won't change
    private final List<Pokemon> pokemonsForTheArena;

    //Boolean to know if the player is going left
    private  boolean isLeft=false;

    /**
     * Default ICMonPlayer constructor
     * @param owner (Area): the area where the player is, not null
     * @param orientation (Orientation): the orientation of the player, not null
     * @param coordinates (DiscreteCoordinates): the coordinates of the player, not null
     * @param spriteName (String): the name of the sprite of the player, not null
     * @param gameState (ICMon.ICMonGameState): the state of the game, not null
     * @param manager (ICMon.ICMonEventManager): the manager of the events of the game, not null
     */
    public ICMonPlayer(Area owner, Orientation orientation, DiscreteCoordinates coordinates, String spriteName, ICMon.ICMonGameState gameState, ICMon.ICMonEventManager manager) {
        super(owner, orientation, coordinates);
        sprite = new OrientedAnimation(spriteName, ANIMATION_DURATION / 2, orientation, this);
        resetMotion();
        this.gameState = gameState;
        this.manager= manager;
        pokemons= new ArrayList<>();
        pokemonsForTheArena=new ArrayList<>();
        pokemonsForTheArena.add(new Bulbizarre(owner,orientation,coordinates, false));
        pokemonsForTheArena.add(new Poussacha(owner,orientation,coordinates,false));
        pokemonsForTheArena.add(new Cobray(owner,orientation,coordinates,false));
        pokemonsForTheArena.add(new Latios(owner,orientation,coordinates,false));
        pokemonsForTheArena.add(new Nidoqueen(owner,orientation,coordinates,false));
        pokemonsForTheArena.add(new FireRed(owner,orientation,coordinates, false));
    }

    /**
     * Getter for the list of the pokemons of the player
     * @return (List<Pokemon>): a copy of the list of the pokemons of the player
     */
    public List<Pokemon> getPokemons(){
        return new ArrayList<>(pokemons);
    }

    /**
     * Getter for the list of the pokemons that can be used in the arena
     * @return (List<Pokemon>): a copy of the list of the pokemons that can be used in the arena
     */
    private List<Pokemon> getPokemonsForTheArena(){ return new ArrayList<>(pokemonsForTheArena);}

    /**
     * Add a pokemon to the list of the pokemons of the player
     * @param pokemon (Pokemon): the pokemon to add, not null
     */
    public void addPokemon(Pokemon pokemon){
        pokemons.add(pokemon);
    }

    /**
     * Draw the player and the dialog if the player is in a dialog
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
     * Update the player, its pokemons and the dialog if the player is in a dialog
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
            isLeft= keyboard.get(Keyboard.LEFT).isDown();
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
            if (pokemon.isDead()){
                new LeaveAreaAction(pokemon).perform();
                pokemons.remove(pokemon);
            }
        }
    }

    /**
     * Getter to know if the player is in a dialog
     * @return (boolean): true if the player is not in a dialog, false otherwise
     */
    public boolean isNotInDialog(){
        return !isInDialog;
    }

    /**
     * Orientate and Move this player in the given orientation if the given button is down
     * The pokemons follow the player
     * @param orientation (Orientation): given orientation, not null
     * @param b (Button): button corresponding to the given orientation, not null
     */
    private void moveIfPressed(Orientation orientation, Button b) {
        if (b.isDown()) {
            if (!isDisplacementOccurs()) {
                sprite.orientate(orientation);
                orientate(orientation);
                move(ANIMATION_DURATION);
                for (int i=0; i<pokemons.size(); ++i) {
                    if (isLeft) {
                        pokemons.get(i).changePosition(new DiscreteCoordinates(getCurrentMainCellCoordinates().x + i, getCurrentMainCellCoordinates().y - 2));}
                    else {
                        pokemons.get(pokemons.size()-(i+1)).changePosition(new DiscreteCoordinates(getCurrentMainCellCoordinates().x - i, getCurrentMainCellCoordinates().y - 2));}
                }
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
     * Getter to know if the player takes cell space
     * It is true in this case
     * return (boolean): true if the player takes cell space, false otherwise
     */
    @Override
    public boolean takeCellSpace() {
        return true;
    }

    /**
     * Getter for the list of the cells occupied by the player
     * @return (List<DiscreteCoordinates>): a list containing the coordinates of the cell occupied by the player
     */
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    /**
     * Getter for the list of the cells viewed by the player
     * @return (List<DiscreteCoordinates>): a list containing the coordinates of the cell viewed by the player
     */
    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates().jump(getOrientation().toVector()));
    }

    /**
     * Getter to know if the player wants cell interaction
     * It is true in this case
     * return (boolean): true if the player wants cell interaction, false otherwise
     */
    @Override
    public boolean wantsCellInteraction() {
        return true;
    }

    /**
     * Getter to know if the player wants view interaction
     * Depends on the key pressed by the player
     * return (boolean): true if the player presses the L key, false otherwise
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

    /**
     * Fight against a pokemon
     * @param actor (ICMonFightableActor): the actor that fights against the player, not null
     * @param pokemons (List<Pokemon>): the list of the pokemons that can be used by the player during the fight, not null
     */
    public void fight(ICMonFightableActor actor, List<Pokemon> pokemons){
        PokemonSelectionMenu selectionMenu = new PokemonSelectionMenu(pokemons);
        PokemonSelectionEvent event = new PokemonSelectionEvent(this, manager,gameState, selectionMenu, actor);
        event.start();
    }

    /**
     * Redirect the interaction to the handler of the player
     * @param other (Interactable). The other interactable entity, not null
     * @param isCellInteraction (boolean). Whether the interaction comes from a cell or not
     */
    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);
    }

    /**
     * Redirect the interaction to the ICMonInteractionVisitor
     * @param v (AreaInteractionVisitor). The visitor, not null
     * @param isCellInteraction (boolean). Whether the interaction comes from a cell or not
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    /**
     * Open a dialog with the given message
     * @param message (String): the message of the dialog, not null
     */
    public void openDialog(String message) {
        dialog = new Dialog(message);
        isInDialog = true;
    }

    /**
     * Nested class to handle the interactions of the player, final because it won't change
     */
    private final class ICMonPlayerInteractionHandler implements ICMonInteractionVisitor {

        /**
         * Interact with the given ICMonCell
         * Test if the player can walk on the cell and if it is the case, orientate the player in the right way
         * @param other (ICMonBehavior.ICMonCell): the ICMonCell to interact with, not null
         * @param isCellInteraction (boolean): true if the interaction is a cell interaction, false otherwise
         */
        @Override
        public void interactWith(ICMonBehavior.ICMonCell other, boolean isCellInteraction) {
            if (isCellInteraction) {
                if (other.walkingType() == ICMonBehavior.AllowedWalkingType.FEET) {
                    animations[0].orientate(getOrientation());
                    sprite =animations[0];
                } else if (other.walkingType() == ICMonBehavior.AllowedWalkingType.SURF) {
                    animations[1].orientate(getOrientation());
                    sprite = animations[1];
                }
            }
        }

        /**
         * Interact with the given ICBall
         * If the player wants view interaction, collect the ICBall
         * @param other (ICBall): the ICBall to interact with, not null
         * @param isCellInteraction (boolean): true if the interaction is a cell interaction, false otherwise
         */
        @Override
        public void interactWith(ICBall other, boolean isCellInteraction) {
            if (wantsViewInteraction()) {
                other.collect();
            }
        }

        /**
         * Interact with the given ICCoin
         * If the player wants view interaction, collect the ICCoin
         * Create a new Poussacha and add it to the list of the pokemons of the player
         * @param other (ICBall): the ICCoin to interact with, not null
         * @param isCellInteraction (boolean): true if the interaction is a cell interaction, false otherwise
         */
        @Override
        public void interactWith(ICCoin other, boolean isCellInteraction) {
            if (wantsViewInteraction()) {
                other.collect();
                Poussacha poussacha = new Poussacha(getOwnerArea(),getOrientation(),new DiscreteCoordinates(21,22),true);
                pokemons.add(poussacha);
                getOwnerArea().registerActor(poussacha);
            }
        }

        /**
         * Interact with the given Pokemon
         * If the player wants view interaction, fight against the Pokemon
         * @param other (Pokemon): the Pokemon to interact with, not null
         * @param isCellInteraction (boolean): true if the interaction is a cell interaction, false otherwise
         */
        @Override
        public void interactWith(Pokemon other, boolean isCellInteraction){
            if (wantsViewInteraction()) {
                fight(other, getPokemonsForTheArena());
            }
        }

        /**
         * Interact with the given ICShopAssistant
         * If the player wants view interaction, delegate the interaction to the gameState
         * @param other (ICShopAssistant): the ICShopAssistant to interact with, not null
         * @param isCellInteraction (boolean): true if the interaction is a cell interaction, false otherwise
         */
        @Override
        public void interactWith(ICShopAssistant other, boolean isCellInteraction) {
            if (wantsViewInteraction()) {
                gameState.acceptInteraction(other, isCellInteraction);
            }
        }

        /**
         * Interact with the given Door
         * If the player wants cell interaction, use the Game State to pass the door
         * @param other (Door): the Door to interact with, not null
         * @param isCellInteraction (boolean): true if the interaction is a cell interaction, false otherwise
         */
        @Override
        public void interactWith(Door other, boolean isCellInteraction) {
            if (isCellInteraction) {
                PassDoorMessage message = new PassDoorMessage(gameState, other);
                gameState.send(message);
            }
        }

        /**
         * Interact with the given ProfOak
         * If the player wants view interaction, delegate the interaction to the gameState
         * @param other (ProfOak): the ProfOak to interact with, not null
         * @param isCellInteraction (boolean): true if the interaction is a cell interaction, false otherwise
         */
        @Override
        public void interactWith(ProfOak other, boolean isCellInteraction) {
            if (wantsViewInteraction()) {
                gameState.acceptInteraction(other, isCellInteraction);
            }
        }

        /**
         * Interact with the given Garry
         * If the player wants view interaction, delegate the interaction to the gameState
         * @param other (Garry): the Garry to interact with, not null
         * @param isCellInteraction (boolean): true if the interaction is a cell interaction, false otherwise
         */
        @Override
        public void interactWith(Garry other, boolean isCellInteraction){
            if (wantsViewInteraction()) {
                gameState.acceptInteraction(other, isCellInteraction);
            }
        }
    }
}