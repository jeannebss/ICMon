package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        18/12/2023
 */

import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;

public class OpenDialogAction implements Action{
    private ICMonPlayer player;
    private String dialog;
    public OpenDialogAction(ICMonPlayer player,String dialog){
        this.player=player;
        this.dialog=dialog;
    }
    @Override
    public void perform(){
        player.openDialog(dialog);
    }
}
