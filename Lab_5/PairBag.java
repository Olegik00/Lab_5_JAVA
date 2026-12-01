package Lab_5;

public class PairBag {
    private final Bag bag; 

    public PairBag(int size) {
        this.bag = new Bag(size);
    }

    public void addPair(Pair<?, ?> pair) {
        bag.AddItem(pair);
    }

    public Pair<?, ?> deletePair() {
        return (Pair<?, ?>) bag.DeleteItem();
    }

    public Pair<?, ?> getPair() {
        return (Pair<?, ?>) bag.getItem();
    }

    public int getSize() {
        return bag.getSize();
    }
}
