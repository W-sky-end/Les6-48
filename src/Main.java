import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("Menu : " + "\n1.Calculate" + "\n2.Array Demo" + "\n3.Exit");
            int choice = IO.readInt(sc,"Your Choice");
            if (choice == 1) Action.rucCalculator(sc);
            else if(choice == 2) ArrAction.arrAction(sc);
            else if(choice == 3) running = false;
            else System.out.println("Invalid Choice");
        }
        sc.close();
    }
}
