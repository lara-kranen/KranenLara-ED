package ud1.exercises;
public class DebugCollatz {
    public static void main(String[] args) {
        int n = 27, counter = 0;
        while (n != 1) {
            if (n % 2 == 0) n = n / 2;
            else n = 3 * n + 1;
            counter++;
        }
        System.out.println("Passos fins arribar a 1: " + counter);

        //Després de 12 iteracions, n = 322
    }
}