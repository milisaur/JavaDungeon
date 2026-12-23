public class Dragon extends Creature {

    Dragon(String name, int maxHealth) {
        super(name, maxHealth);
    }

    @Override
    void attack(Creature target) {
        target.takeDamage(20);
    }

    void breatheFire() {
        System.out.println("Feuer!");
    }
}
