// public class Fibonacci {

//    public static int sumFibonacci(int n) {
//         if(n == 0 || n == 1) {
//             return 1;
//         }
//         int f1 = sumFibonacci(n-1);
//         int f2 = sumFibonacci(n-2);
//         int fsum = f1 + f2;
//         return fsum;
//     }

//     public static void main(String[] args) {
//         int n = 7;
//         System.out.println(sumFibonacci(n));
//     }
// }

public class Fibonacci {

    // Method to calculate the nth Fibonacci number
    public static int fibonacci(int n) {
        if (n == 0) return 0; // F(0) = 0
        if (n == 1) return 1; // F(1) = 1
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Method to calculate the sum of first n Fibonacci numbers
    public static int sumFibonacci(int n) {
        if (n == 0) return 0; // Sum of first 0 numbers is 0
        return fibonacci(n) + sumFibonacci(n - 1); // current fib + sum of previous
    }

    public static void main(String[] args) {
        int n = 7;
        // System.out.println("Sum of first " + n + " Fibonacci numbers: " + sumFibonacci(n));
        System.out.println("Fibonacci number at position " + n + ": " + fibonacci(n));
    }
}
