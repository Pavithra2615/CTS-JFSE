
import java.util.Scanner;

public class RecursiveFibonacci {

    int fibonacci(int n) {

        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        RecursiveFibonacci obj = new RecursiveFibonacci();

        System.out.println("Fibonacci number = " + obj.fibonacci(n));

        sc.close();
    }
}
    

