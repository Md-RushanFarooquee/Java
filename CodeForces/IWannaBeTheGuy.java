import java.util.Scanner;

public class IWannaBeTheGuy {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean levels[] = new boolean[n+1];
        int p = sc.nextInt();
        for(int i = 1; i<p+1;i++){
            levels[sc.nextInt()] = true;
        }
        int q = sc.nextInt();
        for(int i = 1;i<q+1;i++){
            levels[sc.nextInt()] = true;
        }
        
        for(int i = 1; i<n+1;i++){
            if(levels[i] == false){
                System.out.println("Oh, my keyboard!");
                return;
            }
        }
        System.out.println("I become the guy.");
    }
}
