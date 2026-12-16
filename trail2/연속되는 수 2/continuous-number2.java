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
        int cnt = 0;
        int max = -1;
        for(int i =0; i<n;i++){
            cnt ++;
            if (i+1 >=n) {
                max = Math.max(cnt, max); break;
            }
            if (arr[i] != arr[i+1]) {
                max = Math.max(cnt, max);
                cnt = 0;
            }   
        }
        System.out.println(max);
}
}