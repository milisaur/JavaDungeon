public class Creature {
    String name;
    int health;
    int maxHealth;

    Creature(String name, int maxHealth) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
    }

    void attack() {

    }

    void takeDamage(int damage) {
        health = health - damage;
    }

    boolean isAlive() {
        return health > 0;
    }

}
