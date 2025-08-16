public class Calc {
    static int sum(int a, int b) {
        return a + b;
    }
    static int sub(int a, int b) {
        return a - b;
    }
    static int mul(int a, int b) {
        return a * b;
    }
    static int div(int a, int b) {
        if (b == 0)  throw new ArithmeticException("Division by zero");
        return a / b;
    }
}

