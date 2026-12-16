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



        ## 처음 발상
        - 남은 부분의 가로 세로 길이의 최댓값을 구하고 둘을 곱하면 정답이 나오겠다고 생각함 
        -> 하지만 관통하는 경우 엣지 케이스를 고려하지 못해 정답이 아님( -5 -5 5 5 // -7 -1 8 2 ) 케이스의 경우
        세로 길이가 3,4로 쪼개져서 정답인 100 (전체를 덮어야 하므로) 이 아닌 70이 나옴 

        - 그래서케이스를 두 가지로 나눔
        1. 두 번째 직사각형이 가로나 세로 중 하나가 첫 번째 직사각형 안쪽에 들어감 → 첫 번째 직사각형 전체 넓이
        2. 일부만 걸침 → 덮이지 않은 칸 수의 (행 최댓값 × 열 최댓값)
        - 결과: 정답.

        ## 더 나은 발상
        - 남은 칸이 어떤 모양이든, 그 칸들을 감싸는 최소 직사각형은
        남은 칸 좌표의 minX, maxX, minY, maxY로 결정된다.
        - 넓이 = (maxX - minX + 1) × (maxY - minY + 1), 남은 칸이 없으면 0
        - 케이스 분기가 필요 없음

        ## 배운 점
        - 케이스 분기가 많아지면 더 일반적인 기준이 없는지 먼저 의심해보기
               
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