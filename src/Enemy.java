import java.util.ArrayList;



public class Enemy {
    // Members
    private String name;
    private int strength;

    // Constructors
    public Enemy(String name, int strength){
        this.name = name;
        this.strength = strength;
    }

    // Get
    public String getName(){
        return this.name;
    }

    public int getStrength(){
        return this.strength;
    }

    // Set
    public void setName(String name){
        this.name = name;
    }

    public void setStrength(int strength){
        this.strength = strength;
    }
}
