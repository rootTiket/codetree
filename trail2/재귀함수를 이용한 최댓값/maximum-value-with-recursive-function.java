import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        // Please write your code here.

        System.out.println(getMax(0, arr));
    }

    public static int getMax(int i, int[] arr){
        if(i == arr.length -1) return arr[i];

        return Math.max(arr[i], getMax(i+1, arr));
    }
}