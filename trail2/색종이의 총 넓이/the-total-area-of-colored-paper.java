import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x = new int[n];
        int[] y = new int[n];
        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
            y[i] = sc.nextInt();
        }
        // Please write your code here.
        /*
        꼭짓점으로 부터 항상 8
        
        */
        int SIZE = 201;
        int OFFSET = 100;
        int[][] board = new int[SIZE][SIZE];
        for (int i = 0; i < n; i++) {
            for(int j = x[i]; j < x[i]+8;j++){
                for(int k = y[i]; k < y[i]+ 8;k++){
                    board[OFFSET+j][OFFSET+k] ++;
                }   
            }
        }
        int cnt = 0;
        for(int i =0; i<SIZE; i++){
         for(int j =0; j<SIZE; j++){
            if(board[i][j] > 0){
                cnt++;
            }
        }   
        }

        System.out.println(cnt);
    }
}