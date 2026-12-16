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
        꼭짓점으로 부터 항상 길이가 8

        실수 한점
        처음 생각: 길이가 8 이니까 시작지점 -> 8까지로 잡아야 겟다 
        for(int j = x[i]; j < 8;j++){
                for(int k = y[i]; k < 8;k++){
                    board[OFFSET+j][OFFSET+k] ++;
                }   
            }

        하지만 시작 지점이 바뀌면 종료지점도 함께 바뀌어야 했음 
        
        항상 왼쪽 아래 시작이니까 범위를 시작지점 + 8 로 잡아야 함 
        x -> x+8까지
        y -> x+8까지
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