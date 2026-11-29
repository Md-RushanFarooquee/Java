import java.util.Scanner;

public class BoyOrGirl {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int dublicateCount = 0;
        for(int i = 0; i<s.length();i++){
            for(int j = 0; j<i;j++){
                if(s.charAt(i) == s.charAt(j)){
                    dublicateCount++;
                    break;
                }
            }
        }
        int chCount = s.length() - dublicateCount;
        if(chCount % 2 == 0) System.out.println("CHAT WITH HER!");
        else System.out.println("IGNORE HIM!");
    }
}
