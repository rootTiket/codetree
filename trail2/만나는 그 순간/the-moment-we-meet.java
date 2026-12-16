import java.util.Scanner;

public class Main {
    public static char[] d = new char[1000];
    public static int[] t = new int[1000];
    public static char[] d2 = new char[1000];
    public static int[] t2 = new int[1000];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        for (int i = 0; i < n; i++) {
            d[i] = sc.next().charAt(0);
            t[i] = sc.nextInt();
        }

        for (int i = 0; i < m; i++) {
            d2[i] = sc.next().charAt(0);
            t2[i] = sc.nextInt();
        }

        // Please write your code here.

        /*
        [추가 개선 진행한 풀이]
        */
        int SIZE = 1000001;
        int[] timeA = new int[SIZE];
        int[] timeB = new int[SIZE];

        int cur = 0;
        int time = 0;
        for (int i = 0; i < n; i++) {
            for(int j = 0 ; j<t[i]; j++){
                if(d[i] == 'L'){
                    cur --;
                    time++;
                    timeA[time] = cur;
                }else{
                    cur ++;
                    time++;
                    timeA[time] = cur;
                }
            }
        }

        cur = 0;
        time = 0;

        for (int i = 0; i < m; i++) {
            for(int j = 0 ; j<t2[i]; j++){
                if(d2[i] == 'L'){
                    cur --;
                    time++;
                    timeB[time] = cur;
                }else{
                    cur ++;
                    time++;
                    timeB[time] = cur;
                }
            }
        }
        int min = -1;
        for(int i = 1; i<= time; i++){
            if(timeA[i] == timeB[i]){
                min = i;
                break;
            }
        }

        System.out.println(min);


        /*
        [처음 풀이]
        -> 생각없이 좌표를 배열로 두고 풀었었음. 해당 좌표에 몇 초에 있었는지 표시하려했는데 이러면 그 좌표를 다시 갔을때
        시간이 갱신되기 때문에 풀 수 가 없음 

        [개선 풀이]
        -> 시간을 배열로 두고 그 시간에 어느 위치에 있었는지 표시하게 함 
        처음 위치에서 그 칸에 몇 초에 갔는지 체크해야함 

        헤맨점: timeB[time] = cur; 이렇게 위치에 넣어야 했는데 시간에 시간을 넣어서 한번 좀 해멨음. 
        다음부터 조건을 제대로 읽고 미리 풀이를 설계해야 할 듯함

        추가 개선: 
        1. 굳이 OFFSET이 필요하지 않음. 
        2. T * N(M) 의 최댓값 만큼만 배열을 선언해도됨. 처음 풀이에서 좌표로 표시하려고 해서 배열이 무리하게 커졌음 
        3. cur 의 기본값을 0으로 둬도 됨. 왜냐면 배열 인덱스가 아니기 때문에

        */
        // int SIZE = 2000001;
        // int OFFSET = 1000000;
        // int[] timeA = new int[SIZE];
        // int[] timeB = new int[SIZE];

        // int cur = 1000000;
        // int time = 0;
        // for (int i = 0; i < n; i++) {
        //     for(int j = 0 ; j<t[i]; j++){
        //         if(d[i] == 'L'){
        //             cur --;
        //             time++;
        //             timeA[time] = cur;
        //         }else{
        //             cur ++;
        //             time++;
        //             timeA[time] = cur;
        //         }
        //     }
        // }

        // cur = 1000000;
        // time = 0;

        // for (int i = 0; i < m; i++) {
        //     for(int j = 0 ; j<t2[i]; j++){
        //         if(d2[i] == 'L'){
        //             cur --;
        //             time++;
        //             timeB[time] = cur;
        //         }else{
        //             cur ++;
        //             time++;
        //             timeB[time] = cur;
        //         }
        //     }
        // }
        // int min = Integer.MAX_VALUE;
        // for(int i = 1; i<SIZE; i++){
        //     if(timeA[i] == timeB[i]){
        //         if(timeA[i] == 0) break;
        //         min = Math.min(i, min);
        //     }
        // }

        // if (min == Integer.MAX_VALUE) min = -1;

        // System.out.println(min);

    }
}