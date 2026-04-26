import java.util.function.Predicate;

public class Task2 {

    public static void run() {
        Predicate<String> startsWithJorN = s -> s.startsWith("J") || s.startsWith("N");
        Predicate<String> endsWithA = s -> s.endsWith("A");

        Predicate<String> checkString = startsWithJorN.and(endsWithA);

        System.out.println(checkString.test("JAVA"));
        System.out.println(checkString.test("ДЖАВА"));
        System.out.println(checkString.test("ЖАБА"));
    }
}