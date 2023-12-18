package ch.epfl.cs107.icmon;/*
 *	Author:      Jeanne Bassier
 *	Date:        28/11/2023
 */

import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.items.ICBall;
import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.icmon.area.maps.Arena;
import ch.epfl.cs107.icmon.area.maps.Lab;
import ch.epfl.cs107.icmon.area.maps.Town;
import ch.epfl.cs107.icmon.gamelogic.actions.*;
import ch.epfl.cs107.icmon.gamelogic.events.*;
import ch.epfl.cs107.icmon.gamelogic.mailbox.ICMonMailBox;
import ch.epfl.cs107.icmon.gamelogic.mailbox.GamePlayMessage;
import ch.epfl.cs107.icmon.gamelogic.mailbox.PassDoorMessage;
import ch.epfl.cs107.icmon.gamelogic.mailbox.SuspendWithEvent;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.AreaGame;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.engine.actor.Actor;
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
    private final String[] areas = {"town", "lab"};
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
    private void createAreas() {
        addArea(new Town());
        addArea(new Lab());
        addArea(new Arena());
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
            createAreas();
            areaIndex = 0;
            initArea(areas[areaIndex]);
            ICBall ball = new ICBall(getCurrentArea(),new DiscreteCoordinates(6,6));
            ICMonEvent event1 = new CollectItemEvent(new ICMonEventManager(),player,ball );
            ICMonEvent event2 = new EndOfTheGameEvent(new ICMonEventManager(),player);
            event1.onStart(new LogAction("CollectItemEvent started !"));
            event1.onComplete(new LogAction("CollectItemEvent completed !"));
            event1.onStart(new RegisterinAreaAction(getCurrentArea(),ball));
            event2.onStart(new LogAction("EndOfTheGameEvent started !"));
            event2.onComplete(new LogAction("EndOfTheGameEvent completed"));
            event1.onComplete(new StartEventAction(event2));
            event1.start();
            return true;
        }
        return false;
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
    private void switchArea() {
        player.leaveArea();
        areaIndex = (areaIndex == 0) ? 1 : 0;
        ICMonArea currentArea = (ICMonArea) setCurrentArea(areas[areaIndex], false);
        player.enterArea(currentArea, currentArea.getPlayerSpawnPosition());
    }
    public class ICMonGameState implements ICMonInteractionVisitor {
        private ICMonGameState(){}
        private Pokemon currentChoice;
        public void acceptInteraction(Interactable interactable , boolean isCellInteraction){
            for(var event : ICMon.this.currentEvents)
                interactable.acceptInteraction(event, isCellInteraction);
        }
        public void send(GamePlayMessage message){
            mailBox.postMessage(message);
            //if (message instanceof PassDoorMessage){switchArea();}
        }
        public void passDoor(Door door){
            player.leaveArea();
            ICMonArea currentArea = (ICMonArea) setCurrentArea(door.getDestinationArea(), false);
            player.enterArea(currentArea, door.getArrivalCoordinates());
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
                currentChoice = ((PokemonSelectionEvent) event).getPauseMenu().getCurrentChoice();
            }
        }
        public Pokemon getCurrentChoice(){
            return currentChoice;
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
