import java.util.Scanner;

public class Games {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr [] = new int[n * 2];
        for(int i = 0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        int count = 0;
        for(int i = 0; i<arr.length;i+=2){
            for(int j = i+3;j<arr.length;j+=2){
                if(arr[i] == arr[j]) count++;
            }
        }
        for(int i = 1; i<arr.length;i+=2){
            for(int j = i+1;j<arr.length;j+=2){
                if(arr[i] == arr[j]) count++;
            }
        }
        System.out.println(count);
    }
}
