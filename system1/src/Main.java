import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.println("Testing multiplication methods:");
        System.out.println("multiplyByAdding(4, 5): " + multiplyByAdding(4, 5));
        System.out.println("multiplyByDividing(4, 5): " + multiplyByDividing(4, 5));
        System.out.println("multiplyRecursive(4, 5): " + multiplyRecursive(4, 5));
        System.out.println("multiplyWithLogs(4, 5): " + multiplyWithLogs(4, 5));
        System.out.println("multiplyByShifting(2, 4): " + multiplyByShifting(2, 4));

        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();

        System.out.println(multiplyByAdding(a, b));
        System.out.println(multiplyByDividing(a, b));
        System.out.println(multiplyRecursive(a, b));
        System.out.println(multiplyWithLogs(a, b));

        if (Math.log10(b)/Math.log10(2)%1==0) {
            System.out.println(multiplyByShifting(a, b));
        }
    }

    static int multiplyByAdding(int a, int b){
        int result = 0;
        for (int i = 0; i < b; i++) {
            result += a;
        }
        return result;
    }

    static int multiplyByDividing(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return (int)(a / (1 / (double) b));
    }

    static int multiplyRecursive(double a, double b) {
        if (a == 0 || b == 0) {
            return 0;
        } else if (b > 0) {
            return (int) (a + multiplyRecursive(a, b - 1));
        }
        return -multiplyRecursive(a, -b);
    }

    public static int multiplyWithLogs(int a, int b) {
        if (a == 0 || b == 0) return 0;
        double result = Math.pow(10, (Math.log10(Math.abs(a)) + Math.log10(Math.abs(b))));
        int sign = (a < 0) ^ (b < 0) ? -1 : 1;
        return (int) Math.round(result) * sign;
    }

    public static int multiplyByShifting(int a, int b){
        double power = Math.log10(b)/Math.log10(2);
        return (a << (int)power);
    }
}