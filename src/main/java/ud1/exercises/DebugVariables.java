package ud1.exercises;
import java.util.Locale; import java.util.Scanner;
public class DebugVariables {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("Introdueix primer número: "); int x = in.nextInt();
        System.out.print("Introdueix segon número: "); int y = in.nextInt();
        int s = x + y; int r = x - y; int m = x * y; int d = x / y; int mod = x % y;
        boolean b1 = x > y; boolean b2 = y % 2 == 0;
        boolean n = !b1; boolean a = b1 && b2; boolean o = b1 || b2; boolean xo = b1 ^ b2;
        }
}
