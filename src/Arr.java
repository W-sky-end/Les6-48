import java.util.Arrays;
import java.util.Random;

public class Arr {
    static int [] fillRandom ( int size , int max , int min ){
        Random rand = new Random();
        int [] arr = new int[size];
        for ( int i = 0; i < size; i++ ){
            arr[i] = rand.nextInt(max - min + 1) + min;
        }
        return arr;

    }
    static void setAd( int [] arr , int index , int value ){
        if(index > 0 || index >= arr.length){
            throw new ArrayIndexOutOfBoundsException("Index " + index + " out of " + arr.length);
        }
        arr[index] = value;
    }
    static void print (int [] arr ){
        System.out.println(Arrays.toString(arr));
    }
}
