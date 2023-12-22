package ch.epfl.cs107.icmon.actor.pokemon.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        16/12/2023
 */

import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFightAction;

public class RunAwayAction implements ICMonFightAction {

    /**
     * Returns the name of the action
     * @return (String): the name of the action, not null
     */
    @Override
    public String name() {
        return "Run Away";
    }

    /**
     * Verify if the action can be done
     * Here the action can never be done
     * @param target (Pokemon): the target of the action, not null
     * @return (boolean): true if the action can be done, false otherwise
     */
    @Override
    public boolean cantDoAction(Pokemon target) {
        return true;
    }
}