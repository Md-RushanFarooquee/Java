import java.util.Scanner;

public class Lucky {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i = 0;i<t;i++){
            String s = sc.next();
            int first = 0,last = 0;
            for(int j = 0;j<3;j++){
                first += s.charAt(j) - '0';
            }
            for(int j = 3;j<6;j++){
                last += s.charAt(j) - '0';
            }
            if(first == last) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
