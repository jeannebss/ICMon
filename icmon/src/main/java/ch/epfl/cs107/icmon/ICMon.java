package ch.epfl.cs107.icmon;/*
 *	Author:      Jeanne Bassier
 *	Date:        28/11/2023
 */

import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.items.ICBall;
import ch.epfl.cs107.icmon.actor.items.ICCoin;
import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.icmon.area.maps.*;
import ch.epfl.cs107.icmon.gamelogic.events.*;
import ch.epfl.cs107.icmon.gamelogic.mailbox.ICMonMailBox;
import ch.epfl.cs107.icmon.gamelogic.mailbox.GamePlayMessage;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.AreaGame;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.*;
import ch.epfl.cs107.play.window.Keyboard;
import ch.epfl.cs107.play.window.Window;

import java.util.ArrayList;
import java.util.List;

public final class ICMon extends AreaGame {

    // The scale factor of the camera, final and static because it is a constant
    public final static float CAMERA_SCALE_FACTOR = 13.f;

    // The List of the areas' names, final because it should not change
    private final String[] areas = {"house", "town", "lab","arena"};

    // The player of the game
    private ICMonPlayer player;

    // The List of the current events, final because it should not change
    private final List<ICMonEvent> currentEvents = new ArrayList<>();

    // The List of the registered events, final because it should not change
    private final List<ICMonEvent> registeredEvents= new ArrayList<>();

    // The List of the unregistered events, final because it should not change
    private final List<ICMonEvent> unregisteredEvents= new ArrayList<>();

    // The List of the suspended events, final because it should not change
    private final List<ICMonEvent> eventsSuspended= new ArrayList<>();

    // The mailbox of the game, final because it should not change
    private final ICMonMailBox mailBox = new ICMonMailBox();

    // The event manager of the game, final because it should not change
    private final ICMonEventManager manager = new ICMonEventManager();

    /**
     * Creates the areas and the events of the game
     * Add the areas to the game
     * Init the first area
     * Create the events
     */
    private void createAreasAndEvents() {
        Town town = new Town();
        Lab lab = new Lab();
        Arena arena = new Arena();
        House house = new House();
        Shop shop = new Shop();

        addArea(town);
        addArea(lab);
        addArea(arena);
        addArea(house);
        addArea(shop);

        // The index of the current area
        int areaIndex = 0;
        initArea(areas[areaIndex]);

        events(town,lab);
    }

    /**
     * Begins the game
     * @param window (Window): display context. Not null
     * @param fileSystem (FileSystem): given file system. Not null
     * @return (boolean): true if the game has started, false otherwise
     */
    @Override
    public boolean begin(Window window, FileSystem fileSystem) {
        if (super.begin(window, fileSystem)) {
            createAreasAndEvents();
            //ICMonEvent event1 = new CollectItemEvent(new ICMonEventManager(),player,ball );
            //ICMonEvent event2 = new EndOfTheGameEvent(new ICMonEventManager(),player);
            //event1.onStart(new LogAction("CollectItemEvent started !"));
            //event1.onComplete(new LogAction("CollectItemEvent completed !"));
            //event1.onStart(new RegisterinAreaAction(getCurrentArea(),ball));
            //event2.onStart(new LogAction("EndOfTheGameEvent started !"));
            //event2.onComplete(new LogAction("EndOfTheGameEvent completed"));
            //event1.onComplete(new StartEventAction(event2));
            //event1.start();
            return true;
        }
        return false;
    }

    /**
     * Creates the events of the game
     * @param town (Town): the town of the game
     * @param lab (Lab): the lab of the game
     */
    public void events(Town town,Lab lab){
        ICBall ball = new ICBall(town, new DiscreteCoordinates(6,6));
        ICCoin coin = new ICCoin(town, new DiscreteCoordinates(21,21));
        ICMonChainedEvent event = new ICMonChainedEvent(manager,player, new IntroductionEvent(manager,player),new FirstInteractionWithProfOakEvent(manager,player,lab), new CollectItemEvent(manager,player,ball,coin,town), new FirstInteractionWithGarryEvent(manager,player),new EndOfTheGameEvent(manager,player));
        event.start();
    }

    /**
     * Updates the game
     * Handles the events
     * Checks if the player wants to restart the game
     * Processes the messages of the mailbox
     * @param deltaTime elapsed time since last update, in seconds, non-negative
     */
    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
        currentEvents.removeAll(unregisteredEvents);
        currentEvents.addAll(registeredEvents);
        registeredEvents.clear();
        unregisteredEvents.clear();
        Keyboard keyboard = getCurrentArea().getKeyboard() ;
        if (keyboard.get(Keyboard.R).isPressed()){
            this.begin(getWindow(),getFileSystem());
        }
        for (ICMonEvent event : currentEvents){
            event.update(deltaTime);}
        mailBox.process();
        mailBox.clear();
    }

    /**
     * Ends the game
     */
    @Override
    public void end() {
    }

    /**
     * Getter for the title of the game
     * @return (String): the title of the game
     */
    @Override
    public String getTitle() {
        return "ICMon";
    }

    /**
     * Initializes the area
     * @param areaKey (String): the name of the area to set
     */
    private void initArea(String areaKey) {
        ICMonGameState gameState = new ICMonGameState();
        ICMonArea area = (ICMonArea) setCurrentArea(areaKey, true);
        DiscreteCoordinates coords = area.getPlayerSpawnPosition();
        player = new ICMonPlayer(area, Orientation.DOWN, coords, "actors/player", gameState, manager);
        player.enterArea(area, coords);
        player.centerCamera();
    }

    /**
     * Switches the area
     * Applies to the player and its pokemons if there are some
     * @param areaName (String): the name of the area to switch to
     * @param coordinates (DiscreteCoordinates): the coordinates of the player in the new area
     */
    private void switchArea(String areaName, DiscreteCoordinates coordinates) {
        for (Pokemon pokemon : player.getPokemons()){
            pokemon.leaveArea();
        }
        player.leaveArea();
        ICMonArea currentArea = (ICMonArea) setCurrentArea(areaName, false);
        for (int i=0; i<player.getPokemons().size();++i){
            player.getPokemons().get(i).enterArea(currentArea,new DiscreteCoordinates(coordinates.x+i, coordinates.y-1));
        }
        player.enterArea(currentArea,coordinates);
    }

    // Nested class for the game state
    public class ICMonGameState implements ICMonInteractionVisitor {

        // Default constructor
        private ICMonGameState(){}

        /**
         * For each event in the current events list, checks if the interactable accepts the interaction
         * @param interactable (Interactable): the interactable to interact with
         * @param isCellInteraction (boolean): true if the interaction is a cell interaction, false otherwise
         */
        public void acceptInteraction(Interactable interactable , boolean isCellInteraction){
            for(var event : ICMon.this.currentEvents)
                interactable.acceptInteraction(event, isCellInteraction);
        }

        /**
         * Sends a message to the mailbox
         * @param message (GamePlayMessage): the message to send
         */
        public void send(GamePlayMessage message){
            mailBox.postMessage(message);
        }

        /**
         * Makes the player pass the door
         * By switching the area
         * @param door (Door): the door to pass
         */
        public void passDoor(Door door){
            switchArea(door.getDestinationArea(), door.getArrivalCoordinates());
        }

        /**
         * Requests the pause of the game
         */
        public void requestThePause(){
            requestPause();
        }

        /**
         * Requests the resume of the game
         */
        public void requestTheResume(){
            requestResume();
        }

        /**
         * Sets the pause menu of the game
         * @param event (ICMonEvent): the event that has the pause menu to set
         */
        public void setThePauseMenu(ICMonEvent event){

            if (event instanceof PokemonFightEvent) {
                PokemonFightEvent pokemonEvent = (PokemonFightEvent) event;
                setPauseMenu(pokemonEvent.getPauseMenu());
            } else if (event instanceof PokemonSelectionEvent){
                PokemonSelectionEvent pokemonEvent = (PokemonSelectionEvent) event;
                setPauseMenu(pokemonEvent.getSelectionMenu());
            }
        }

        /**
         * Suspends the current events
         * Add them to the eventsSuspended list
         * * @param event (ICMonEvent): the event that suspends the other events
         */
        public void suspendOtherEvents(ICMonEvent event){
            for (ICMonEvent icMonEvent : currentEvents) {
                if (icMonEvent != event) {
                    icMonEvent.suspend();
                    eventsSuspended.add(icMonEvent);
                }
            }
        }

        /**
         * Resumes the suspended events
         * @param event (ICMonEvent): the event that resumes the other events
         */
        public void resumeOtherEvents(ICMonEvent event){
            for(ICMonEvent e: eventsSuspended){
                if(e!=event){
                    e.resume();
                }
            }
        }
    }

    // Nested class for the event manager
    public class ICMonEventManager{

        // Default constructor
        public ICMonEventManager(){}

        /**
         * Registers an event by adding it to the registered events list
         * @param event (ICMonEvent): the event to register
         */
        public void registerEvent(ICMonEvent event){
            registeredEvents.add(event);
        }

        /**
         * Unregisters an event by adding it to the unregistered events list
         * @param event (ICMonEvent): the event to unregister
         */
        public void unRegisterEvent(ICMonEvent event){
            unregisteredEvents.add(event);
        }
    }
}