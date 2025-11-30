[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/SNNNoZ86)
This is a simulation of the game Gwent, where there is 2 playes, a board, and cards, where each player has a side of the board to play. There are four type of cards, Melee, Siege, Ranged and Weather. Each card has its own section in the board, and each player has his own card sections on his side of the board. Some cards has effects that can change other cards stats. Only one weather card can be placed in each player side boards.

The program uses double dispatch to play in board, so when each card is placed calls a function called "PlayIn" that uses double dispatch to know in which zone the card should be placed. It also uses double dispatch to apply the effect in cards, so when a card with effects is placed, it calls a funcion called "abilityEffect" that uses this to know what effect should be applied to each cards.

It is organized by packages, so it's easy to know where its each class and their similars.

It has a controller, and a main object for giving the chance to actually play this simplified version.

In this version, you play against the computer always, with a deck of 25 random cards, and neither you or the computer can chose the card you want to play.

It counts with Factory, Observer, Proxy and State design patterns.

The game automatically knows when to finish a round/game.

Hope you enjoy!