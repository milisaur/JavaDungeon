public class Main {
    public static void main(String[] args) {

        Room library = new Room("Bibliothek");

        Dragon fennix = new Dragon("Fennix", 100);
        Dragon smaug = new Dragon("Smaug", 80);
        Creature grobnik = new Creature("Grobnik", 15);

        library.addCreature(fennix);
        library.addCreature(grobnik);
        library.addCreature(smaug);

        System.out.println(library.getCreatureCount());

        Creature first = library.getCreature(0);
        System.out.println(first.name);

        library.describe();

        library.describeWithIterator();

        Chest<String> chest = new Chest<>("Rubin");
        System.out.println(chest.getItem());

        chest.setItem("Smaragd");
        System.out.println(chest.getItem());

        Chest<Integer> coins = new Chest<>(42);
        System.out.println(coins.getItem());

        Creature attacker = fennix;
        attacker.attack(grobnik);
        System.out.println(grobnik.health);

        library.dragonAlarm();
    }
}
