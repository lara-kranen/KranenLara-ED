package ud1.exercises;
import java.util.Scanner;
public class DebugRockPaperScissors {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String p1 = in.nextLine(); // "pedra", "paper", "tisores"
        String p2 = in.nextLine();
        if (p1.equals(p2)) System.out.println("Empat!");
        else if (p1.equals("paper")) {
            if (p2.equals("pedra")) System.out.println("Guanya jugador 1!");
            else System.out.println("Guanya jugador 2!");
        } else if (p1.equals("pedra")) {
            if (p2.equals("paper")) System.out.println("Guanya jugador 2!");
            else System.out.println("Guanya jugador 1!");
        } else {
            if (p2.equals("pedra")) System.out.println("Guanya jugador 2!");
            else System.out.println("Guanya jugador 1!");
        }
    }
}