package ud1.exercises;
public class DebugMethods {
    public static void main(String[] args) {
        int a = 12, b = 4;
        suma(a, b); resta(a, b);
    }
    public static void suma(int a, int b) {
        int result = a + b;
        System.out.printf("%d + %d = %d\n", a, b, result);
    }
    public static void resta(int a, int b) {
        int result = a - b;
        System.out.printf("%d - %d = %d\n", a, b, result);
    }
}