package ch.epfl.cs107.icmon.gamelogic.mailbox;/*
 *	Author:      Jeanne Bassier
 *	Date:        04/12/2023
 */

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.play.engine.Game;

import java.util.ArrayList;
import java.util.List;

public class ICMonMailBox {
    private List<GamePlayMessage> messages;

    public ICMonMailBox() {
        this.messages = new ArrayList<>();
    }

    public void postMessage(GamePlayMessage message) {
        messages.add(message);
    }
    public void process(){
        for (GamePlayMessage message : messages){
            message.process();
        }
    }
    public void clear(){
        messages.clear();
    }

    public List<GamePlayMessage> getMessages() {
        return messages;
    }
}
