# ICMon: Java-based RPG Engine

**ICMon** is a 2D grid-based Role-Playing Game (RPG) developed as a first-year project at **EPFL (CS-107)**. This project implements fundamental **Object-Oriented Programming (OOP)** concepts through the creation of a Pokémon-inspired game engine.

## 🎮 Game Overview
The ultimate goal is to defeat your rival, **Garry**, who awaits in your house. To succeed, you must explore the world, interact with **Professor Oak** to obtain your first Pokémon, and collect essential items to prepare for battle.

### Controls
* **Arrow Keys**: Move the character.
* **L**: Interact with characters, objects, or Pokémon (long-range interaction).
* **Spacebar**: Advance through dialogue text and combat menus.
* **Enter**: Confirm choices during combat sequences.
* **R**: Reset the game to its initial state.

---

## 🛠 Architecture & Design
The project is built on a modular and decoupled architecture:
* **Finite State Machine (FSM)**: Manages combat logic transitions (Introduction ➔ Action Selection ➔ Execution ➔ Conclusion).
* **Visitor Pattern**: Used to handle interactions between entities without intrusive type testing.
* **Chained Event System**: Orchestrates the story scenario by triggering sequential game events.
* **Mailbox System**: An asynchronous communication system allowing the player to send requests (such as area transitions) to the game engine.

---

## ✨ Personal Extensions
Beyond the core requirements, I implemented several advanced features:

* **Pokémon Follower System**: Your Pokémon party physically appears on the map and follows the player's movements in real-time.
* **Expanded Roster**: Added three custom Pokémon—**Poussacha** (unlocked via a hidden gold coin), **Cobray**, and **FireRed**—each with unique combat statistics.
* **Training Arena**: A dedicated area where players can test strategies and Pokémon matchups before the final boss.
* **Economy & Items**: Implemented a gold coin (`ICCoin`) system for obtaining rare Pokémon and the `ICBall` for item collection.
* **Combat AI**: Enhanced action selection logic for opponents to provide a more challenging experience.

---

## 🗺 Quest Walkthrough
1. **Get Advice**: Speak with the Shop Assistant to locate the laboratory.
2. **First Pokémon**: Meet Professor Oak in the Lab to receive **Latios**.
3. **Gear Up**: Collect the **ICBall** from the lake and hunt for the hidden **Gold Coin**.
4. **Final Battle**: Return home to challenge Garry's **Nidoqueen**.

---

**Developer**: Individual Project - EPFL CS-107  
**Language**: Java  
**Graphics**: Resources inspired by Bulbapedia (Fair Use).
