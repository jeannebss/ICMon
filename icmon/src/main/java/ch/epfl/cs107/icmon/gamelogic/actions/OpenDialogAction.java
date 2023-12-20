package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        18/12/2023
 */

import ch.epfl.cs107.icmon.actor.ICMonPlayer;

public class OpenDialogAction implements Action{

    //Player from which the action is performed
    private final ICMonPlayer player;

    //Dialog to open
    private final String dialog;

    /**
     * Default OpenDialogAction constructor
     * @param player (ICMonPlayer): player from which the action is performed
     * @param dialog (String): dialog to open
     */
    public OpenDialogAction(ICMonPlayer player,String dialog){
        this.player=player;
        this.dialog=dialog;
    }

    /**
     * Perform the action by opening the dialog
     */
    @Override
    public void perform(){
        player.openDialog(dialog);
    }
}
