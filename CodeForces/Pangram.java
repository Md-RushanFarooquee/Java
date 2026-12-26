import java.util.Scanner;

public class Pangram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = sc.next();
        s = s.toLowerCase();
        if(n < 26) System.out.println("NO");
        else{
            boolean flag = true;
            int arr[] = count(s);
            for(int i =0;i<26;i++){
                if(arr[i] == 0){
                    flag = false;
                    break;
                }
            }
            if(flag) System.out.println("YES");
            else System.out.println("NO");
        }
    }
    public static int [] count(String s) {
        int count [] = new int[26];
        for(int i = 0;i<s.length();i++){
            count[s.charAt(i) - 'a']++;
        }
        return count;
    }
}
