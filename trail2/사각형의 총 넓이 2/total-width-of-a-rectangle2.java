import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x1 = new int[n];
        int[] y1 = new int[n];
        int[] x2 = new int[n];
        int[] y2 = new int[n];
        int OFFSET = 100;
        int SIZE = 201;
        for (int i = 0; i < n; i++) {
            x1[i] = sc.nextInt();
            y1[i] = sc.nextInt();
            x2[i] = sc.nextInt();
            y2[i] = sc.nextInt();
        }
        // Please write your code here.
        int[][] board = new int[SIZE][SIZE];
        /*
        board 안을 x1 y1 파악해서 쭉 ++ 하게 함
        2인 것들을 골라서 cnt++ 리턴
        */

        for(int i =0; i<n; i++){
            for(int j = x1[i]; j<x2[i]; j++){
                for(int k = y1[i]; k<y2[i]; k++){
                    board[j + OFFSET][k + OFFSET]++;
                }
            }
        }
        int cnt = 0;
        for(int i = 0; i<SIZE; i++){
         for(int j = 0; j<SIZE; j++){
            if(board[i][j] > 0){
                cnt ++;
            }
        }   
        }

        System.out.println(cnt);
    }
}