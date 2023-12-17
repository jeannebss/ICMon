package ch.epfl.cs107.icmon.actor.pokemon.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        16/12/2023
 */

import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFightAction;

public class RunAwayAction implements ICMonFightAction {
    @Override
    public String name() {
        return "Run Away";
    }

    @Override
    public boolean doAction(Pokemon target) {
        return false;
    }

    @Override
    public void doAction(Pokemon target, Pokemon player) {

    }
}
