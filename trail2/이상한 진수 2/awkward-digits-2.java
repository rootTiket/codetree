import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();
        // Please write your code here.

        int l = a.length();
        int min = 0;
        for(int i =0 ;i<l;i++){
            StringBuilder sb = new StringBuilder(a);
            sb.replace(i,i+1,a.charAt(i) == '0' ? "1" : "0");
            int ten = Integer.parseInt(sb.toString(),2);
            min = Math.max(ten, min);
        }

        System.out.println(min);
    }
}