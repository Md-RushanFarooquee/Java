import java.util.Scanner;

public class Elephant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int dist = 0;
        int count = 0;
        while(dist < x){
            dist += 5;
            count++;
        }
        System.out.println(count);
    }
}
