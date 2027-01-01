import java.util.Scanner;

public class PoliceRecruits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int count = 0;
        int police = 0;
        for(int i = 0;i<t;i++){
            int n = sc.nextInt();
            if(n > 0) police +=n;
            else if(n < 0 && police > 0) police--;
            else count++;
        }
        System.out.println(count);
    }
}
