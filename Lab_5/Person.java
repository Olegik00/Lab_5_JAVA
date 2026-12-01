package Lab_5;

public class Person implements Searchable<String> {
    private final String lastName;
    private final int age;
    private final String phone;

    public Person(String lastName, int age, String phone) {
        this.lastName = lastName;
        this.age = age;
        this.phone = phone;
    }

    public String getLastName() {
        return lastName;
    }

    @Override
    public boolean contains(String value) {
        return this.lastName.equalsIgnoreCase(value);
    }

    @Override
    public String toString() {
        return lastName + " (" + age + " лет, тел: " + phone + ")";
    }
}
