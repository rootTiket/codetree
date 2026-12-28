import java.util.Scanner;
public class Main {
    public static int cnt = 0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.

        process(n);
    }

    public static int process(int n){
        if (n == 1) {
            System.out.println(cnt);
            return 1;
            }
        if(n%2 == 0){ 
            cnt++;
            return process(n/2);}
        else { 
            cnt++;
            return process(n/3);
            }  
    }
}