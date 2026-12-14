import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] start = new int[n];
        int[] end = new int[n];
        int[] board = new int[101];
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            start[i] = sc.nextInt();
            end[i] = sc.nextInt();
        }
        // Please write your code here.
        // 심플하게 우선 다 해보는 방법 
        // start end 가 있고 
        // for int i < n 
        // flag = false
        // j start[i] -> end[i] ;
        // if (board[j] == 1) 이미 채워져 있었다면 flag = true
        // board[j] = 1;
        // if flag == true cnt ++

        for(int i =0; i<n; i++){
            boolean flag = false;
            for(int j = start[i]; j<= end[i]; j++){
                board[j] ++;                
            }
        }
        int m = -1;
        for(int i =0; i<101; i++){
            int v = board[i];
            m = Math.max(m,v);
        }

        System.out.println(m);
    }
}