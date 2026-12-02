import java.util.Arrays;
import java.util.Scanner;
 
public class Convergence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i = 0;i<t;i++){
            int n = sc.nextInt();
            int arr []= new int[n];
            for(int j = 0;j<n;j++){
                arr[j] = sc.nextInt();
            }
            Arrays.sort(arr);
            int call = 0;
            int start = 0;
            int end = n - 1;
            while(start < end){
                if(arr[start ] != arr[end]){
                    call++;
                }
                start++;
                end--;
            }
            System.out.println(call);
        }
    }
}