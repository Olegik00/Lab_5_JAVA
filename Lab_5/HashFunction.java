package Lab_5;

public abstract class HashFunction<K> {
    protected final int tableSize;

    public HashFunction(int tableSize) {
        this.tableSize = tableSize;
    }

    public abstract int hash(K key);
}
