package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        30/11/2023
 */

public class LogAction implements Action{

    // Message to print, final because it won't change
    private final String message;

    /**
     * Constructor for LogAction
     * @param message (String): message to print
     */
    public LogAction(String message){
        this.message=message;
    }

    /**
     * Prints a message
     */
    @Override
    public void perform(){
        System.out.println(message);
    }
}