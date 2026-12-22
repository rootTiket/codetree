import java.util.Scanner;
import java.util.jar.Pack200;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // Please write your code here.
        /*
        맨 오른쪽 아래부터 반시계로 들어가는 모양새면 되지 않을까? 
        */
        int curx =n-1;
        int cury =n-1;
        int curNum = n*n;
        int[][] board = new int[n][n];
        board[cury][curx] = curNum;
        int[] dy = new int[]{0,-1,0,1}; // 왼쪽 위 오른 아래
        int[] dx = new int[]{-1,0,1,0};
        int dir = 0;

        for(int i = 1; i<n*n;i++){
            curNum --;
            int nx = curx + dx[dir];
            int ny = cury + dy[dir];
            
            if(nx < 0 || nx >=n || ny <0 || ny >=n || board[ny][nx] != 0){
                dir = (dir + 1) %4;
            }

            curx = curx + dx[dir];
            cury = cury + dy[dir];
            board[cury][curx] = curNum;
        }


        for(int i =0; i<n; i++){
         for(int j =0; j<n; j++){
           System.out.printf("%d ", board[i][j]); 
        }   
        System.out.println();
        }
    }
}