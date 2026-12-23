public class Chest<T> {
    T item;

    Chest(T item) {
        this.item = item;
    }

    T getItem() {
        return item;
    }

    void setItem(T newItem) {
        item = newItem;
    }
}
