@DeprecatedEx(message = "Используйте NewClass")
public class Test {

    @DeprecatedEx(message = "Используйте newMethod()")
    public void oldMethod() {
        System.out.println("Old method");
    }

    public void normalMethod() {
        System.out.println("Normal method");
    }
}