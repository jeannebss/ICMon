package ch.epfl.cs107.icmon.actor.pokemon.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        16/12/2023
 */

import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFightAction;

public class AttackAction implements ICMonFightAction {

    /**
     * Returns the name of the action
     * @return (String): the name of the action, not null
     */
    @Override
    public String name() {
        return "Attack";
    }

    /**
     * Verifies if the action can be performed on the target
     * It verifies if the target is not null
     * @param target (Pokemon): the target of the action, not null
     * @return (boolean): true if the action can be performed on the target
     */
    @Override
    public boolean cantDoAction(Pokemon target) {
        return target == null;
    }

    /**
     * Performs the action on the target
     * Inflicts damage to the target
     * @param target (Pokemon): the target of the action, not null
     * @param player (Pokemon): the player who performs the action, not null
     */
    @Override
    public void doAction(Pokemon target, Pokemon player) {
        target.receiveDamage(player.properties().damage());
    }
}