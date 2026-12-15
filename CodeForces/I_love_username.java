import java.util.Scanner;

public class I_love_username {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        int first = sc.nextInt();
        int min = first;
        int max = first;
        for(int i = 1;i<n;i++){
            int score = sc.nextInt();
            if(score > max){
                count++;
                max = score;
            }
            else if(score < min) {
                count++;
                min = score;
            }
            
        }
        System.out.println(count);
    }
}
