# Adventure Quest Game

A simple text-based RPG game written in Java where players create characters and embark on adventures.

## Features

### Character Creation
- Players enter their name
- Choose from 3 classes:
    - **Warrior**: High health (100) and defense (20), moderate attack (15)
    - **Mage**: High attack (25), low health (70), low defense (10)
    - **Rogue**: Balanced stats - health (80), attack (20), defense (15)

### Main Game Loop
The game runs continuously with a turn-based system until the player dies or quits.

#### Available Actions (Menu):
1. **Explore** - Venture into the unknown and encounter enemies
    - Takes random damage (5-20 HP)
    - Game ends if health reaches 0

2. **Rest** - Recover health during your journey
    - Restores 30% of maximum health
    - Capped at maximum health

3. **Check Stats** - View your current character information
    - Name, class, current/max health
    - Attack and defense values
    - Current turn number

4. **Quit** - Exit the game gracefully

### Visual Elements
- **Health Bar**: Displays health visually using filled (█) and empty (░) symbols
- **Turn Counter**: Tracks progression through the game
- **Status Messages**: Feedback on player actions and events

## How to Run

### Compile:
```bash
cd /Users/jay/projects/JavaProjectIdea/src/Java
javac WelcomeNote.java Game.java


Welcome to Adventure Quest!
Embark on an epic journey through mysterious lands...
Please enter your name: Hero
Hello, Hero! Let the adventure begin!

--- Character Creation ---
Choose your class:
1. Warrior (High health and defense)
2. Mage (High attack, low health)
3. Rogue (Balanced attack and health)
Enter the number of your choice: 1

Character Summary:
Name: Hero
Class: Warrior
Health: 100
Attack: 15
Defense: 20

--- Turn 1 ---
Health: [████████████████████] 100/100

What do you do?
1. Explore
2. Rest
3. Check Stats
4. Quit
Enter your choice (1-4): 1

You venture into the unknown...
You encountered a monster! You took 12 damage.