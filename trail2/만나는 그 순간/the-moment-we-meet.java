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
        처음 위치에서 그 칸에 몇 초에 갔는지 체크해야함 
        */
        int SIZE = 2000001;
        int OFFSET = 1000000;
        int[] timeA = new int[SIZE];
        int[] timeB = new int[SIZE];

        int cur = 1000000;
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

        cur = 1000000;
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
        int min = Integer.MAX_VALUE;
        for(int i = 1; i<SIZE; i++){
            if(timeA[i] == timeB[i]){
                if(timeA[i] == 0) break;
                min = Math.min(i, min);
            }
        }

        if (min == Integer.MAX_VALUE) min = -1;

        System.out.println(min);

    }
}