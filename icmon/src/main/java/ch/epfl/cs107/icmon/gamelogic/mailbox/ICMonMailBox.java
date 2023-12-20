package ch.epfl.cs107.icmon.gamelogic.mailbox;/*
 *	Author:      Jeanne Bassier
 *	Date:        04/12/2023
 */

import java.util.ArrayList;
import java.util.List;

public class ICMonMailBox {

    // List of messages, final because it won't change
    private final List<GamePlayMessage> messages;

    /**
     * Default ICMonMailBox constructor
     */
    public ICMonMailBox() {
        this.messages = new ArrayList<>();
    }

    /**
     * Adds a message to the list of messages
     *
     * @param message (GamePlayMessage): the message to add
     */
    public void postMessage(GamePlayMessage message) {
        messages.add(message);
    }

    /**
     * Processes all the messages
     */
    public void process(){
        for (GamePlayMessage message : messages){
            message.process();
        }
    }

    /**
     * Clears the list of messages
     */
    public void clear(){
        messages.clear();
    }
}