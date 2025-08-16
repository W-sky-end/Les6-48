import java.util.InputMismatchException;
import java.util.Scanner;

public class IO {
    static int readInt(Scanner sc, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Please enter an integer");
                sc.nextLine();
            }
        }
    }

    static String readToken(Scanner sc, String prompt) {
        System.out.print(prompt);
        return sc.next();
    }

}
