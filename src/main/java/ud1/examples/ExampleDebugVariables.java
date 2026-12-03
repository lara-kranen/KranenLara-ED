package ud1.examples;

public class ExampleDebugVariables {
    public static void main(String[] args) {
        int x = 5;
        int y = 10;
        String message = "Debugging in progress";
        double pi = 3.14159;
        boolean isActive = true;

        int sum = x + y;    //Breakpoint here
        System.out.println(message);
        System.out.println("Sum: " + sum);

        for (int i = 0; i < 3; i++) {
            System.out.println("Iteration: " + i);
        }
    }
}
