import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        // Please write your code here.
        /*
        int min; // 최솟값 담을 값
        for(int i -> n){ // 어느 집에 갈까
            int target = i;
            int sum = 0;
            for(int j -> n){ // 거리 구하기
                dis = Math.abs(j-i);
                sum += dis * a[j];
            }

            min = Math.min(min,target);
        }
        */
        int min = Integer.MAX_VALUE;
        for(int i =0; i<n;i++){
            int target = i;
            int sum = 0;
            for (int j =0; j<n;j++){
                int dis = Math.abs(i-j);
                sum += a[j] * dis;
            }

            min = Math.min(min,sum);
        }

        System.out.println(min);
    }
}