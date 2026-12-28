import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        // Please write your code here.
        /*
        [1,1] 등은 모두 해당 되므로 기본적으로 n만큼을 나중에 더하기
        기본 구간 크기를 2로 두고 시작
        for gap = 2 -> gap <= n
            for start = 0 -> start <= n - gap
             int sum = 0;
             for int i = start ; i<start + gap; i++
                sum += arr[i];
             int avg = sum / gap;

             for int i = start ; i<start + gap; i++
                if(avg == arr[i]) cnt ++;

        */

        int cnt = 0;
        for(int gap =2 ; gap <=n; gap++){
            for (int start = 0; start <=n-gap; start++){
                int sum = 0;
                for (int i = start ; i<start + gap; i++){
                    sum += arr[i];
                }
                double avg = (double) sum / (double) gap;

                for (int i = start ; i<start+gap; i++){
                    if(avg == (double) arr[i]) {
                        cnt ++;
                        break;
                        }
                }
            }
        }

        System.out.println(cnt + n);
    }
}