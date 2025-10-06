public class Player {
    // Members
    private int health;
    private int combinedStrength;

    // Constructors
    // Default
    public Player(){
        this.health = 40;
        this.combinedStrength = 0;
    }

    public Player(int health, int combinedStrength){
        this.health = health;
        this.combinedStrength = combinedStrength;
    }

    // Get
    public int getHealth(){
        return  this.health;
    }

    public int getCombinedStrength(){
        return this.combinedStrength;
    }

    // Set
    public void setHealth(int health){
        this.health = health;
    }

    public void setCombinedStrength(int combinedStrength){
        this.combinedStrength = combinedStrength;
    }
}
