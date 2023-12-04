package ch.epfl.cs107.icmon.gamelogic.actions;/*
 *	Author:      Jeanne Bassier
 *	Date:        30/11/2023
 */

public class LogAction implements Action{
    private String message;
    public void perform(){
        System.out.println(message);
    }
    public LogAction(String message){
        this.message=message;
    }
}
