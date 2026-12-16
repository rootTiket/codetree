import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rect1_x1 = sc.nextInt();
        int rect1_y1 = sc.nextInt();
        int rect1_x2 = sc.nextInt();
        int rect1_y2 = sc.nextInt();
        int rect2_x1 = sc.nextInt();
        int rect2_y1 = sc.nextInt();
        int rect2_x2 = sc.nextInt();
        int rect2_y2 = sc.nextInt();
        // Please write your code here.
        /*
        남아있는 직사각형을 모두 덮기 위해서는 남은 직사각형의 가장 긴 길이를 구해야함 
        가로, 세로의 최댓값을 각각 구해보기

        세로의 최댓값
        for(i -> n) *n은 보드 의 가로길이
            cnt = 0;
            for(j -> m) *n은 보드의 세로길이
                if(board[j][i] == 1){
                cnt ++
                }

            vertical = Math.max(cnt,vertical);

        가로의 최댓값
        for(i -> n) *n은 보드 의 세로길이
            cnt = 0;
            for(j -> m) *n은 보드의 가로길이
                if(board[i][j] == 1){
                cnt ++
                }
            horizon = Math.max(cnt,horizon);


               
        */
        int SIZE = 2001;
        int OFFSET = 1000;
        int[][] board = new int[SIZE][SIZE];

        for(int i = rect1_x1; i< rect1_x2; i++){
            for(int j = rect1_y1; j< rect1_y2; j++){
                board[i+OFFSET][j+OFFSET] ++;
        }   
        }

        for(int i = rect2_x1; i< rect2_x2; i++){
            for(int j = rect2_y1; j< rect2_y2; j++){
                if(board[i+OFFSET][j+OFFSET] == 1){
                    board[i+OFFSET][j+OFFSET] --;
                }
        }   
        }

        int vertical = -1;
        int horizon = -1;

        if((rect1_x1 < rect2_x1 && rect1_x2 > rect2_x2) || (rect1_y1 < rect2_y1 && rect1_y2 > rect2_y2))
        {
            int v = rect1_x2 - rect1_x1;
            int h = rect1_y2 - rect1_y1;

            System.out.println(v * h);
        } else{
        for(int i =0; i<SIZE; i++){
            int cnt = 0;
            for(int j =0; j<SIZE; j++){
                if(board[i][j] == 1){
                    cnt++;
                }
            }   
            horizon = Math.max(horizon, cnt);
        }

        for(int i =0; i<SIZE; i++){
            int cnt = 0;
            for(int j =0; j<SIZE; j++){
                if(board[j][i] == 1){
                    cnt++;
                }
            }   
            vertical = Math.max(vertical, cnt);
        }

        System.out.println(horizon * vertical);
        }
    }
}