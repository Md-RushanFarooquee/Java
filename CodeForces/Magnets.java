import java.util.Scanner;

public class Magnets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String prev = sc.next();
        int count = 1;
        for(int i = 1; i<n;i++){
            String next = sc.next();
            if(!next.equals(prev)) count++;
            prev = next;
        }
        System.out.println(count);
    }
}
