# Dungeon Game - Java
## Based on "Welcome to the Dungeon" by IELLO & Oink Games

### User flow/ Given spec to follow
1. A number of monsters are created, each of which has a name and a strength value
2. A player is created, with a fixed starting health value
3. A monster is chosen at random, and added to the dungeon
4. The player is shown how many monsters are in the dungeon, and asked if they think
   they’ll be able to handle another one
5. Steps 3 & 4 are repeated until the player decides that’s enough
6. The player proceeds through the dungeon, with the player’s health reduced by the
   strength value of each monster encountered
7. If the player’s health drops to 0 or below, they die and lose the game
8. If the player makes it through all the monsters without dying, they win, and their score
   for the game is the total strength of the monsters defeated

### Chances of each monster
- Dragon - 10%
- Witch - 20%
- Goblin - 30%
- Skeleton - 40%