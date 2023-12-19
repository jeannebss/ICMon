package ch.epfl.cs107.icmon.actor.pokemon.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        16/12/2023
 */

import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFightAction;

public class AttackAction implements ICMonFightAction {

    @Override
    public String name() {
        return "Attack";
    }

    public boolean doAction(Pokemon target) {
        return target != null;
    }

    public void doAction(Pokemon target, Pokemon player) {
        target.receiveDamage(player.properties().damage());
    }
}
