package ch.epfl.cs107.icmon.gamelogic.fights;

import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;

/**
 * ???
 *
 * @author Hamza REMMAL (hamza.remmal@epfl.ch)
 */
public interface ICMonFightAction {

    /**
     * Getter for the name of the action
     * @return (String): the name of the action
     */
    String name();

    /**
     * Getter to know if the action can not be performed
     * @return (boolean): true if the action can not be performed, false otherwise
     */
    boolean cantDoAction(Pokemon target);

    /**
     * Performs the action
     * @param target (Pokemon): the target of the action
     * @param player (Pokemon): the player
     */
    default void doAction(Pokemon target, Pokemon player) {
    }
}
