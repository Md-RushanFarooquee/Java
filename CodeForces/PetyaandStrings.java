import java.util.Scanner;
public class PetyaandStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.next();
        String s2 = sc.next();
        int flag = 0;
        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();
        for(int i = 0; i<s1.length();i++){
            if((int)s1.charAt(i) > (int)s2.charAt(i)) {
                flag = 1;
                break;
            }
            if((int)s1.charAt(i) < (int)s2.charAt(i)) {
                flag = 2;
                break;
            }
        }
        if(flag == 0) System.out.println(0);
        if(flag == 1) System.out.println(1);
        if(flag == 2) System.out.println(-1);
        
    }
}
