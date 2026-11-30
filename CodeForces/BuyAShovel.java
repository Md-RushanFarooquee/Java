import java.util.Scanner;
 
public class BuyAShovel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int r = sc.nextInt();
        int count = 1;
        while((k*count)% 10 != 0 && (k*count)% 10 != r){
            count++;
        }
        System.out.println(count);
    }
}