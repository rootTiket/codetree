import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int t = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        // Please write your code here.
        /*
        더 간단한 풀이
        매 번 max를 갱신하기
        조건에 맞는 경우 cnt를 늘리고 -> max 갱신 
        아닌경우 0으로 초기화 후 갱신 -> 그래도 max이므로 0으로 갱신되지 않음
        */
        int cnt = 0;
        int max = -1;

        for (int i = 0; i < n; i++){
            if(arr[i] > t) {
                cnt ++;
            }else{
                cnt = 0;
            }
            max = Math.max(cnt,max);
        }

        System.out.println(max);
        
        
        /*
        [1번 풀이]
        1. 자신이 t보다 작음 -> continue 
        2. 자신이 t보다 큰 경우 
            1. cnt ++ 
            2. 다음이 overflow 인 경우 -> 바로 max 구하기
            2. 자신의 다음 순서가 t보다 작은경우 -> max 구함 


        // */
        // int cnt = 0;
        // int max = 0;

        // for (int i = 0; i < n; i++){
        //     if(arr[i]<= t) continue;
        //     cnt ++;
        //     if(i+1 >= n){
        //         max = Math.max(cnt,max);
        //         break;
        //     }
        //     if(arr[i+1] <= t) {
        //         max = Math.max(cnt, max);
        //         cnt = 0;
        //     }
        // }

        // System.out.println(max);
    }
}