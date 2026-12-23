import java.util.ArrayList;
import java.util.Iterator;

public class Room {
    String name;
    ArrayList<Creature> creatures;

    // Constructor
    Room(String name) {
        this.name = name;
        this.creatures = new ArrayList<>();
    }

    void addCreature(Creature creature) {
        creatures.add(creature);
    }

    int getCreatureCount() {
        return creatures.size();
    }

    Creature getCreature(int index) {
        return creatures.get(index);
    }

    void describe() {
        System.out.println("===" + name + "===");
        for (Creature creature : creatures) {
            System.out.println(creature.name);
        }
    }

    void describeWithIterator() {
        Iterator<Creature> it = creatures.iterator();

        while (it.hasNext()) {
            Creature creature = it.next();
            System.out.println(creature.name);
        }
    }

    void dragonAlarm() {
        for (Creature creature : creatures) {
            if (creature instanceof Dragon) {
                ((Dragon) creature).breatheFire();
            }
        }
    }

}
