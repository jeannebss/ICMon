package ch.epfl.cs107.icmon.handler;

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.area.ICMonBehavior;
import ch.epfl.cs107.icmon.gamelogic.events.PokemonFightEvent;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFight;
import ch.epfl.cs107.play.engine.actor.Entity;

public interface ICMonFightableActor {
    //default void interactWith(Pokemon other, boolean isCellInteraction){}
    //default void interactWith(Entity other, boolean isCellInteraction){}
    public void leaveArea();
}
