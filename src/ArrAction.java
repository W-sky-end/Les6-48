import java.util.Scanner;

public class ArrAction {
    static void arrAction(Scanner sc) {
        int [] arr = Arr.fillRandom(10,100,1);
        Arr.print(arr);
        int idx = IO.readInt(sc, "Index (0-9): ");
        int val = IO.readInt(sc, "Value: ");
        try{
            Arr.setAd(arr,idx,val);
            Arr.print(arr);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Remember the size is 10 and max value is 1/100");
            sc.nextLine();
        }
    }
}
