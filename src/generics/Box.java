package generics;

public class Box <T,U>{
    private T Item1;
    private U Item2;

    public Box(T item1, U item2) {
        Item1 = item1;
        Item2 = item2;
    }

    public T getItem1() {
        return Item1;
    }

    public U getItem2() {
        return Item2;
    }

    public void displayItems() {
        System.out.println("Item 1: " + getItem1() + ", Item 2: " + getItem2());
    }
}
