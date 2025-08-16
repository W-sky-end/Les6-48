import java.util.Scanner;

public class Action {
    static void rucCalculator(Scanner sc) {
        int a = IO.readInt(sc, "A :");
        int b = IO.readInt(sc, "B :");
        String op = IO.readToken(sc, "Op : +,-,* or /  :");

        switch (op) {
            case "+" -> System.out.println(": " + Calc.sum(a, b));
            case "-" -> System.out.println(": " + Calc.sub(a, b));
            case "*" -> System.out.println(": " + Calc.mul(a, b));
            case "/" -> {
                try {
                    System.out.println(": " + Calc.div(a, b));
                } catch (ArithmeticException e) {
                    System.out.println(e.getMessage());
                }
            }
            default -> System.out.println("Error");
        }
    }
}