package Lab_5;

public class PersonHashFunction extends HashFunction<String> {
    public PersonHashFunction(int tableSize) {
        super(tableSize);
    }

    @Override
    public int hash(String lastName) {
        int sum = 0;
        for (char c : lastName.toUpperCase().toCharArray()) {
            sum += c;
        }
        return sum % tableSize;
    }
}
