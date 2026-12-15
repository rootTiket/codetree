import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ax1 = sc.nextInt();
        int ay1 = sc.nextInt();
        int ax2 = sc.nextInt();
        int ay2 = sc.nextInt();
        int bx1 = sc.nextInt();
        int by1 = sc.nextInt();
        int bx2 = sc.nextInt();
        int by2 = sc.nextInt();
        int mx1 = sc.nextInt();
        int my1 = sc.nextInt();
        int mx2 = sc.nextInt();
        int my2 = sc.nextInt();
        // Please write your code here.
        int SIZE = 2001;
        int OFFSET = 1000;
        int[][] board = new int[SIZE][SIZE];
        for(int i = ax1; i<ax2 ;i ++){
            for(int j = ay1; j<ay2 ; j++){
                board[i+OFFSET][j+OFFSET] ++;
            }
        }
        for(int i = bx1; i<bx2 ; i++){
            for(int j = by1; j<by2 ; j++){
                board[i+OFFSET][j+OFFSET] ++;
            }
        }

        for(int i = mx1; i<mx2 ; i++){
            for(int j = my1; j<my2 ; j++){
                board[i+OFFSET][j+OFFSET]--;
            }
        }
        int cnt = 0;
        for(int i = 0; i<SIZE ; i++){
            for(int j = 0; j<SIZE ; j++){
                if(board[i][j] == 1){
                   cnt ++; 
                }
            }
        }

        System.out.println(cnt);
    }
}