import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        
        // Please write your code here.
        int cnt = 0;
        int max = -1;

        for(int i =0; i<n; i++){
            cnt ++;
            if(i+1 >=n){
                max = Math.max(max,cnt);
                break;
            }
            
            if(arr[i+1]*arr[i] < 0){
                max = Math.max(max,cnt);
                cnt = 0;
            }
        }

        System.out.println(max);
    }
}