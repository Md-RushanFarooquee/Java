import java.util.Scanner;

public class NewYearAndHurry {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int i = 1;
        int time = 0;
        while(i<=n){
            time += 5 * i;
            if(k + time > 240) break;
            i++;
        }
        System.out.println(i-1);
    }
}
