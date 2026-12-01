package Lab_5;

import java.util.ArrayList;

public class DList<T1, T2> {
    private ArrayList<T1> list1;
    private ArrayList<ArrayList<T2>> list2;

    public DList() {
        list1 = new ArrayList<>();
        list2 = new ArrayList<>();
    }

    public void add(T1 value, ArrayList<T2> subList) {
        list1.add(value);
        list2.add(subList);
    }

    public ArrayList<T2> getByIndex(int i) {
        return list2.get(i);
    }

    public ArrayList<T2> getByValue(T1 value) {
        int i = list1.indexOf(value);
        if (i == -1) {
            return null;
        }
        return list2.get(i);
    }

    public void removeByIndex(int i) {
        list1.remove(i);
        list2.remove(i);
    }

    public void removeByValue(T1 value) {
        int i = list1.indexOf(value);
        if (i != -1) {
            list1.remove(i);
            list2.remove(i);
        }
    }

    public void print() {
        for (int i = 0; i < list1.size(); i++) {
            System.out.println(list1.get(i) + " ---> " + list2.get(i));
        }
    }
}
