import java.util.Arrays;
import java.util.Scanner;

public class IsYourHorseshoeOnTheOtherHoof {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        int arr[] = new int[4];

        for(int i = 0; i<4;i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        for(int i =0; i<4-1;i++){
            if(arr[i] == arr[i+1]){
                count++;
            }
        }
        System.out.println(count);
    }
}
