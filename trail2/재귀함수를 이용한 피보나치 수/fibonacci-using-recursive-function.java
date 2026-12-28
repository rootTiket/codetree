import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.
        /*
        f1 = 1;
        f2 = 1;
        f3 = f1 + f2;
        f4 = f2 + f3;


        fn = fn-2 + fn -1
        */
        System.out.println(fibo(n));
    }

    public static int fibo(int n){
        if(n == 1) return 1;
        if(n == 2) return 1;
        return fibo(n-2) + fibo(n-1);
    }
}