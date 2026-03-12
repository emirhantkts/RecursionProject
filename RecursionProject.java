public class RecursionProject {

    // 1. Problem
    public static int F1(int x, int y) {
        if (x < y) return F1(x + 1, y - 2) + 3;
        else if (x == y) return x * x + y * y;
        else return F1(y - 1, x) - 1;
    }

    // 2. Problem
    public static int F2(int x) {
        if (x > 7) return F2(x - 5) - 3;
        else if (x > 3) return F2(x + 2) + 2;
        else return x + 5;
    }

    // 3. Problem
    public static int F3(int x, int y) {
        if (x > y) {
            int a = F3(x - 4, y + 3);
            int b = F3(y, x);
            return Math.max(a, b);
        } else {
            return x * y;
        }
    }

    // 4. Problem
    public static int F4(int x) {
        if (x % 2 == 0) return F4(x / 2 - 1) + 3;
        else if (x > 0) return 2 * F4(x - 3) - 5;
        else return x * x - 3;
    }

    // 5. Problem
    public static int F5(int n) {
        if (n == 1) return 8;
        return 2 * F5(n - 1) - 4;
    }

    // 6. Problem
    public static int F6(int x, int y) {
        if (x >= y) return F6(x - y, y + 2) + y;
        else return x * x - y;
    }

    // 7. Problem
    public static int F7(int n) {
        if (n == 1) return 1;
        return F7(n - 1) + 5;
    }

    // 8. Problem
    public static int F8(int x) {
        if (x >= 10) return F8(x - 5) - 2;
        else if (x >= 7) return F8(x + 4) + 6;
        else return x - 4;
    }

    // Main Program
    public static void main(String[] args) {

        System.out.println("1) F(8,12) = " + F1(8,12));
        System.out.println("2) F(f(f(f(f(10))))) = " + F2(F2(F2(F2(F2(10))))));
        System.out.println("3) F(30,12) = " + F3(30,12));
        System.out.println("4) F(32) = " + F4(32));
        System.out.println("5) F(5) = " + F5(5));
        System.out.println("6) F(35,8) = " + F6(35,8));

        // 7. Problem, adding manually
        int sum = 0;
        for (int i = 1; i <= 10; i++) sum += F7(i);
        System.out.println("7) Sum f(1) to f(10) = " + sum);

        System.out.println("8) F(F(F(F(18)))) = " + F8(F8(F8(F8(18)))));
    }
}


/*
 * 1) F(8,12) = 136
2) F(f(f(f(f(10))))) = 7
3) F(30,12) = 396
4) F(32) = 10
5) F(5) = 68
6) F(35,8) = 41
7) Sum f(1) to f(10) = 235
8) F(F(F(F(18)))) = -6
*/
