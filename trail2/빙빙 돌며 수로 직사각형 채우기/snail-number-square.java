import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] dy = new int[]{0,1,0,-1};
        int[] dx = new int[]{1,0,-1,0};
        int n = sc.nextInt();
        int m = sc.nextInt();
        // Please write your code here.
        int[][] board = new int[n][m];
        int dir = 0;
        int x = 0;
        int y = 0;
        board[0][0] = 1;

        for(int i = 2; i<= n*m; i++){
            int nx = x + dx[dir]; int ny = y + dy[dir];

            if(nx < 0 || nx >= m || ny <0 || ny >= n || board[ny][nx] != 0){
                dir = (dir + 1) % 4;
            }

            x = x + dx[dir];
            y = y + dy[dir];
            board[y][x] = i;
        }

        for(int i = 0; i<n; i++){
            for(int j =0; j<m; j++){
                System.out.printf("%d ", board[i][j]);
            }
            System.out.println();
        }
    }
}