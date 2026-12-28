import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.

        System.out.println(func(n));
    }

    public static int func(int n){
        if(n==1) return 1;
        if(n==2) return 2;

        return func(n/3) + func(n-1);
    }
    /*
    7 -> 2 + func(6);
    func6 -> func(2) + func(5) = 2+ func(5);

    */
}