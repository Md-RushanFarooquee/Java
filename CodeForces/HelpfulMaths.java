import java.util.Scanner;

public class HelpfulMaths {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int count1 = 0;
        int count2 = 0;
        int count3 = 0;
        String sum = "";
        for(int i = 0;i<s.length();i+=2){
            if(s.charAt(i) == '1') count1++;
            if(s.charAt(i) == '2') count2++;
            if(s.charAt(i) == '3') count3++;
        }
        for(int i = 0;i<count1;i++){
            String ch = "+1";
            if(i == 0){
            ch = "1";
            sum = sum.concat(ch);
            }
            else sum = sum.concat(ch);
        }
        for(int i = count1;i<count1 + count2;i++){
            String ch = "+2";
            if(i == 0){
            ch = "2";
            sum = sum.concat(ch);
            }
            else sum = sum.concat(ch);
        }
        for(int i = count1+count2;i<count1+count2+count3;i++){
            String ch = "+3";
            if(i == 0){
            ch = "3";
            sum = sum.concat(ch);
            }
            else sum = sum.concat(ch);
        }
        
        System.out.println(sum);
    }
}
