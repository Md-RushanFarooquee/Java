import java.util.Scanner;

public class Hulk {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 1; i<=n;i++){
            String s = "";
            if(i % 2 == 0) s = "I love ";
            else s = "I hate ";
            if(i == n) System.out.print(s + "it");
            else System.out.print(s + "that ");
        }
    }
}
