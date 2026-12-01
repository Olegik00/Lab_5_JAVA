package Lab_5;

public class Bag {
    private final Object[] items;
    private int bagSize;

    public Bag(int size){
        this.items = new Object[size];
        this.bagSize = 0;
    }

    public void AddItem(Object item){
        if (bagSize >= items.length) {
            System.out.println("Мешок переполнен!");
            return;
        }
        int randomIndex = (int) Math.round(Math.random() * bagSize);
        for (int i = bagSize; i > randomIndex; i--) {
            items[i] = items[i - 1];
        }
        items[randomIndex] = item;
        bagSize++;
    }

    public Object DeleteItem(){
        if (bagSize == 0) {
            System.out.println("Мешок пуст!");
            return null;
        }
        int randomIndex = (int) Math.round(Math.random() * (bagSize - 1));
        Object removedItem = items[randomIndex];

        for (int i = randomIndex; i < bagSize - 1; i++) {
            items[i] = items[i + 1];
        }
        bagSize--;
        items[bagSize] = null;
        return removedItem;
    }

    public Object getItem() {
        if (bagSize == 0) {
            System.out.println("Мешок пуст!");
            return null;
        }
        
        int randomIndex = (int) Math.round(Math.random() * (bagSize - 1));
        return items[randomIndex];
    }


    public final int getSize(){
        return  bagSize;
    }
}
