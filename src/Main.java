public class Main {
    public static void main(String[] args) {
        System.out.println("Starting program...");
        int n = 5;
        int result = factorial(n);
        System.out.println("Factorial of " + n + " is " + result);
        System.out.println("Done.");
    }

    // Simple factorial - a good place to set a breakpoint and step into
    private static int factorial(int n) {
        System.out.println("Calculating factorial of " + n);
        int res = 1;
        for (int i = 1; i <= n; i++) {
            res *= i;
            System.out.println("i=" + i + " res=" + res);
        }
        return res;
    }
}
