public class Main {
    public static void main(String[] args) {

        Printable printable = () -> System.out.println("Привет!");
        printable.print();

        Task1.run();
        Task2.run();
    }
}