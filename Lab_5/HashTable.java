package Lab_5;

import java.util.ArrayList;

public class HashTable<T extends Searchable<K>, K> {
    private final ArrayList<T>[] table;
    private final HashFunction<K> hashFunction;

    @SuppressWarnings("unchecked")
    public HashTable(int size, HashFunction<K> hashFunction) {
        this.table = new ArrayList[size];
        for (int i = 0; i < size; i++) {
            this.table[i] = new ArrayList<>();
        }
        this.hashFunction = hashFunction;
    }

    public void add(K key, T item) {
        int index = hashFunction.hash(key);
        table[index].add(item);
    }

    public T find(K key) {
        int index = hashFunction.hash(key);
        for (T item : table[index]) {
            if (item.contains(key)) {
                return item;
            }
        }
        return null;
    }

    public void printTable() {
        for (int i = 0; i < table.length; i++) {
            System.out.println("Ячейка [" + i + "]: " + table[i]);
        }
    }
}
