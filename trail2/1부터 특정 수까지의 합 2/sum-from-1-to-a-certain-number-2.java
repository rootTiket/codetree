import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.
        System.out.println(sum(1,n));
    }

    public static int sum(int i , int max){
        if(i == max) return i;

        return i + sum(i+1, max);
    }
}