public class Main {
    public static void main(String[] args) {
        Food food = new Food("Burger", 25000, 500);
        Toy toy = new Toy("Robot Car", 100000, 7);
        Book book = new Book("Belajar Java", 150000, "Revan Permana");

        System.out.println("=== Food ===");
        food.display();
        System.out.println();

        System.out.println("=== Toy ===");
        toy.display();
        System.out.println();

        System.out.println("=== Book ===");
        book.display();
    }
}
