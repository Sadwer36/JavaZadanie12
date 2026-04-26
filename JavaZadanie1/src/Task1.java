import java.util.function.Predicate;

public class Task1 {

    public static void run() {
        Predicate<String> notNull = s -> s != null;
        Predicate<String> notEmpty = s -> !s.isEmpty();
        Predicate<String> validString = notNull.and(notEmpty);

        System.out.println(validString.test("Здарова"));
    }
}