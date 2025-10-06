import java.util.ArrayList;
import java.util.Scanner;

// Selecting monster
// Random number 0-9 for array index to pick random monster
// Dragon - 10%
// Witch - 20%
// Goblin - 30%
// Skeleton - 40%

// Name - Strength
// Skeleton - 2
// Goblin - 5
// Witch - 8
// Dragon - 10

public class GameController {
    private ArrayList<Enemy> enemies; // Fixed list
    private ArrayList<Enemy> monsters; // Monsters in dungeon
    private Player player;
    private int totalMonsters;

    // Constructor
    public GameController(){
        this.player = new Player();
        this.totalMonsters = 0;
        this.enemies = new ArrayList<>();
        this.monsters = new ArrayList<>();

        Enemy skeleton = new Enemy("Skeleton", 2);
        Enemy goblin = new Enemy("Goblin", 5);
        Enemy witch = new Enemy("Witch", 8);
        Enemy dragon = new Enemy("Dragon", 10);

        // 1 Dragon
        enemies.add(dragon);
        // 2 Witches
        enemies.add(witch);
        enemies.add(witch);
        // 3 Goblins
        enemies.add(goblin);
        enemies.add(goblin);
        enemies.add(goblin);
        // 4 Skeleton
        enemies.add(skeleton);
        enemies.add(skeleton);
        enemies.add(skeleton);
        enemies.add(skeleton);
    }

    // Get
    public ArrayList<Enemy> getMonsters(){
        return this.monsters;
    }

    public int getTotalMonsters(){
        return this.totalMonsters;
    }

    // Set
    public void setMonsters(int index){
        this.monsters.add(enemies.get(index));
    }

    public void setTotalMonsters(int totalMonsters){
        this.totalMonsters = totalMonsters;
    }

    // Methods
    public void startGame(){
        // Add monsters for game
        this.generateDungeon();
        // Play through dungeon
        this.playDungeon();
    }

    public void generateDungeon(){
        addRandomMonster();
        Scanner input = new Scanner(System.in);
        System.out.println("There are " + getTotalMonsters() + " in the dungeon.");
        System.out.print("Can you handle another? y/n: ");

        String response = input.nextLine();

        while(response.contains("y")){
            addRandomMonster();
            System.out.println("There are " + getTotalMonsters() + " in the dungeon.");
            System.out.print("Can you handle another? y/n: ");
            response = input.nextLine();
        }

        // Check monster array
//        System.out.println("Monsters in Dungeon: ");
//        for(Enemy enemy : monsters){
//            System.out.println(enemy.getName());
//        }
    }

    public void playDungeon(){
        System.out.println("\n");
        for(Enemy monster : monsters){
            System.out.println("Player attacks " + monster.getName() + " and loses " + monster.getStrength() + " health!");
            if((player.getHealth() - monster.getStrength()) > 0){
                player.setHealth(player.getHealth() - monster.getStrength());
                System.out.println("Current health: " + player.getHealth());
                player.setCombinedStrength(player.getCombinedStrength() + monster.getStrength());
            } else {
                System.out.println("You have died!");
                break;
            }
        }

        if(player.getHealth() > 0){
            System.out.println("\nYou successfully killed " + monsters.toArray().length + " monsters!");
            System.out.println("You're score is: " + player.getCombinedStrength());
        }
    }

    public void addRandomMonster(){
        setMonsters((int) (Math.random() * 10));
        setTotalMonsters(getTotalMonsters() + 1);
    }
}
