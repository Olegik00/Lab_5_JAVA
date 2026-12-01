package Lab_5;

public class GPairBag<T1, T2> {
    private final PairBag pairBag;

    public GPairBag(int size) {
        this.pairBag = new PairBag(size);
    }

    public void addPair(Pair<T1, T2> pair) {
        pairBag.addPair(pair);
    }

    @SuppressWarnings("unchecked")
    public Pair<T1, T2> deletePair() {
        return (Pair<T1, T2>) pairBag.deletePair();
    }

    @SuppressWarnings("unchecked")
    public Pair<T1, T2> getPair() {
        return (Pair<T1, T2>) pairBag.getPair();
    }

    public int getSize() {
        return pairBag.getSize();
    }
}