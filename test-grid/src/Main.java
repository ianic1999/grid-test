

public class Main {
    public static void main(String[] args) {
        Cow parent = new Cow(1, "Cow");
        CowContainer container = new CowContainer(parent);
        container.giveBirth(1, 2, "Child1");
        container.giveBirth(1, 3, "Child2");
        container.giveBirth(3, 4, "Child4");

        container.printFarm();
    }
}
