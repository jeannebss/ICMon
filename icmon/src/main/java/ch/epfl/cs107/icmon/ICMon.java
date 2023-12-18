package ch.epfl.cs107.icmon;/*
 *	Author:      Jeanne Bassier
 *	Date:        28/11/2023
 */

import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.items.ICBall;
import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.icmon.area.maps.*;
import ch.epfl.cs107.icmon.gamelogic.actions.*;
import ch.epfl.cs107.icmon.gamelogic.events.*;
import ch.epfl.cs107.icmon.gamelogic.mailbox.ICMonMailBox;
import ch.epfl.cs107.icmon.gamelogic.mailbox.GamePlayMessage;
import ch.epfl.cs107.icmon.gamelogic.mailbox.PassDoorMessage;
import ch.epfl.cs107.icmon.gamelogic.mailbox.SuspendWithEvent;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.AreaGame;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.Actor;
import ch.epfl.cs107.play.engine.actor.Dialog;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Keyboard;
import ch.epfl.cs107.play.window.Window;

import java.util.ArrayList;
import java.util.List;

public final class ICMon extends AreaGame {

    /** ??? */
    public final static float CAMERA_SCALE_FACTOR = 13.f;
    /** ??? */
    private final String[] areas = {"house", "town", "lab","arena"};
    /** ??? */
    private ICMonPlayer player;
    /** ??? */
    private int areaIndex;
    /** ??? */
    private List<ICMonEvent> currentEvents = new ArrayList<>();
    private List<ICMonEvent> registeredEvents= new ArrayList<>();;
    private List<ICMonEvent> unregisteredEvents= new ArrayList<>();;
    /** ??? */
    private ICMonGameState gameState;
    //private final ICMonEventManager eventManager = new ICMonEventManager();
    private ICMonMailBox mailBox = new ICMonMailBox();
    private ICMonEventManager manager = new ICMonEventManager();
    /**
     * ???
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

        areaIndex = 0;
        initArea(areas[areaIndex]);

        events(town,lab);
    }

    /**
     * ???
     * @param window (Window): display context. Not null
     * @param fileSystem (FileSystem): given file system. Not null
     * @return ???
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
    public void events(Town town,Lab lab){
        ICBall ball = new ICBall(town, new DiscreteCoordinates(6,6));
        ICMonChainedEvent event = new ICMonChainedEvent(manager,player, new IntroductionEvent(manager,player),new FirstInteractionWithProfOakEvent(manager,player,lab), new CollectItemEvent(manager,player,ball,town), new FirstInteractionWithGarryEvent(manager,player),new EndOfTheGameEvent(manager,player));
        event.start();
    }

    /**
     * ???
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
     * ???
     */
    @Override
    public void end() {
    }

    /**
     * ???
     * @return ???
     */
    @Override
    public String getTitle() {
        return "ICMon";
    }

    /**
     * ???
     * @param areaKey ???
     */
    private void initArea(String areaKey) {
        gameState = new ICMonGameState();
        ICMonArea area = (ICMonArea) setCurrentArea(areaKey, true);
        DiscreteCoordinates coords = area.getPlayerSpawnPosition();
        player = new ICMonPlayer(area, Orientation.DOWN, coords, "actors/player", gameState, manager);
        player.enterArea(area, coords);
        player.centerCamera();
    }
    /**
     * ???
     */
    private void switchArea(String areaName, DiscreteCoordinates coordinates) {
        for (Pokemon pokemon : player.getPokemons()){
            pokemon.leaveArea();
        }
        player.leaveArea();
        ICMonArea currentArea = (ICMonArea) setCurrentArea(areaName, false);
        for (Pokemon pokemon : player.getPokemons()){
            pokemon.enterArea(currentArea,new DiscreteCoordinates(coordinates.x, coordinates.y+2));
        }
        player.enterArea(currentArea,coordinates );
    }
    public class ICMonGameState implements ICMonInteractionVisitor {
        private ICMonGameState(){}
        public void acceptInteraction(Interactable interactable , boolean isCellInteraction){
            for(var event : ICMon.this.currentEvents)
                interactable.acceptInteraction(event, isCellInteraction);
        }
        public void send(GamePlayMessage message){
            mailBox.postMessage(message);
            //if (message instanceof PassDoorMessage){switchArea();}
        }
        public void passDoor(Door door){
            switchArea(door.getDestinationArea(), door.getArrivalCoordinates());
        }
        public void requestThePause(){
            requestPause();
        }
        public void requestTheResume(){
            requestResume();
        }
        public void setThePauseMenu(ICMonEvent event){

            if (event instanceof PokemonFightEvent) {
                PokemonFightEvent pokemonEvent = (PokemonFightEvent) event;
                setPauseMenu(pokemonEvent.getPauseMenu());
            } else if (event instanceof PokemonSelectionEvent){
                PokemonSelectionEvent pokemonEvent = (PokemonSelectionEvent) event;
                setPauseMenu(pokemonEvent.getPauseMenu());
            }
        }
        public void suspendOtherEvents(){
            for (ICMonEvent event : currentEvents){
                new SuspendEventAction(event).perform();
            }
        }
        public void resumeOtherEvents(){
            for (ICMonEvent event : currentEvents){
                new ResumeEventAction(event).perform();
            }
        }
    }
    public class ICMonEventManager{
        public ICMonEventManager(){}
        public void registerEvent(ICMonEvent event){
            registeredEvents.add(event);
        }
        public void unRegisterEvent(ICMonEvent event){
            unregisteredEvents.add(event);
        }
    }
}
