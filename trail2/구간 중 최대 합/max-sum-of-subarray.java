import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        // Please write your code here.
        int max = Integer.MIN_VALUE;
        for(int start = 0; start <n-k+1; start++){
            int sum = 0;
            // System.out.println("start: " + start +  )
            for(int i = start; i<start+ k;i++){
                sum += arr[i];
            }
            max = Math.max(sum,max);
        }

        System.out.println(max);
    }
}