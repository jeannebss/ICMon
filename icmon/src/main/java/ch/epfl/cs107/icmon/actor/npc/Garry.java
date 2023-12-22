package ch.epfl.cs107.icmon.actor.npc;/*
 *	Author:      Jeanne Bassier
 *	Date:        18/12/2023
 */

import ch.epfl.cs107.icmon.actor.pokemon.Nidoqueen;
import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.handler.ICMonFightableActor;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

public class Garry extends NPCActor implements ICMonFightableActor {

    //Garry's pokemon, final because it never changes
    private final Nidoqueen pokemon;

    /**
     * Default Garry constructor
     * @param area        (Area): Owner area. Not null
     * @param orientation (Orientation): Initial orientation of the entity in the Area. Not null
     * @param coordinates (Coordinate): Initial position of the entity in the Area. Not null
     */
    public Garry(Area area, Orientation orientation, DiscreteCoordinates coordinates) {
        super(area, orientation, coordinates, "actors/garry");
        pokemon = new Nidoqueen(area, orientation, new DiscreteCoordinates(1,5), true);
        pokemon.enterArea(area,new DiscreteCoordinates(1,5));
    }

    /**
     * Redirects the interaction to the ICMonInteractionVisitor
     * @param v (AreaInteractionVisitor) : the visitor
     * @param isCellInteraction (boolean) : true if the interaction is there is a Cell Interaction, false otherwise.
     */
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    /**
     * Getter for garry's pokemon
     * @return (Pokemon) : the pokemon
     */
    public Pokemon getPokemon(){
        return pokemon;
    }
}