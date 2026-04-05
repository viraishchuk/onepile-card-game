# Onepile Card Game

A command-line implementation of the Onepile solitaire card game, where the goal is to reduce a full 53-card deck (including a Joker) down to as few piles as possible.

## Why I built it

This was my individual assignment for CS module at Aberystwyth University. The problem was to design and implement a working card game in Java using object-oriented principles — inheritance, polymorphism, and file I/O — from scratch.

## Tech stack

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=flat&logo=openjdk&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IDE-IntelliJ%20IDEA-000000?style=flat&logo=intellijidea&logoColor=white)
![JavaDoc](https://img.shields.io/badge/Docs-JavaDoc-4A90E2?style=flat)

## How to run

**Requirements:** Java 17 or later

```bash
# 1. Clone the repository
git clone https://github.com/viraishchuk/onepile-card-game.git
cd onepile-card-game

# 2. Compile all source files
javac src/*.java -d out/

# 3. Run the game
java -cp out/ OnePileGame
```

## How to play

When you launch the game you are shown a numbered menu:

```
MENU
1.  Show the full pack
2.  Shuffle the cards
3.  Deal a card
4.  Move last pile onto previous one
5.  Move last pile back over two piles
6.  Amalgamate piles in the middle
7.  Show all cards in play
8.  Play for me once
9.  Play for me multiple times
10. Show top ten results
11. Quit the game
```

**Rules:**
- Deal cards one at a time to build a row of piles.
- You can merge the last pile onto the pile directly before it, or jump it back over exactly two piles, if the top cards share the same **suit** or **rank**.
- Drawing the Joker gives you a special choice: reshuffle the remaining deck or discard the Joker.
- Your score (number of remaining piles) is saved to the leaderboard when you quit.
- Fewer piles = better score. Reaching 1 pile is a win.

**Example session:**

```
Cards in play:
1    2    3    4
AC   2D   2H   KS

> Move last pile back over two piles
Moved pile 4 onto pile 1
```

## Class structure

| Class | Role |
|---|---|
| `AllCards` | Abstract base for all card types |
| `BasicCard` | Standard 52-card with `Suit` and `Rank` enums |
| `Joker` | Special card with reshuffle ability |
| `BackOfCard` | Placeholder card type |
| `Deck` | Holds and manages the ordered/shuffled card list |
| `Pile` | A stack of cards at one position in play |
| `Game` | Core game logic — dealing, moving, combining |
| `GameResult` | Stores one completed game's outcome |
| `ResultManager` | Persists and loads results from `game_results.txt` |
| `OnePileGame` | Entry point and CLI menu loop |

## What I learned

Designing the card hierarchy around an abstract `AllCards` class made it straightforward to add the Joker as a special case without touching the core matching logic — that was a practical lesson in why polymorphism matters. I also learned how tricky file I/O error handling is when the data file may not exist yet on first run.

Built by Vira Ishchuk · Aberystwyth University · BSc Computer Science · Year 2
