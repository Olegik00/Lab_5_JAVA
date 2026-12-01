package Lab_5;

import java.util.ArrayList;

public class GenericPairBag<T1, T2> {
    private final ArrayList<Pair<T1, T2>> list;

    public GenericPairBag() {
        this.list = new ArrayList<>();
    }

    public void addPair(Pair<T1, T2> pair) {
        int randomIndex = (int) Math.round(Math.random() * list.size());
        list.add(randomIndex, pair);
    }

    public Pair<T1, T2> deletePair() {
        if (list.isEmpty()) {
            System.out.println("Мешок пуст!");
            return null;
        }
        int randomIndex = (int) Math.round(Math.random() * (list.size() - 1));
        return list.remove(randomIndex);
    }

    public Pair<T1, T2> getPair() {
        if (list.isEmpty()) {
            System.out.println("Мешок пуст!");
            return null;
        }
        int randomIndex = (int) Math.round(Math.random() * (list.size() - 1));
        return list.get(randomIndex);
    }

    public int getSize() {
        return list.size();
    }
}
