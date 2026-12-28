import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.
        /*
        if(n == 2) return 2;
        if(n == 1) return 1;
        if(n%2 ==0){
            return n + func(n-2);
        }else{
            return n + func(n-2);
        }
        */

        System.out.println(func(n));
    }

    public static int func(int n){
        if(n == 2) return 2;
        if(n == 1) return 1;
        if(n%2 ==0){
            return n + func(n-2);
        }else{
            return n + func(n-2);
        }
    }
}