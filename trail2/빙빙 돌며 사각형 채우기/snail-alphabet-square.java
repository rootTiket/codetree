import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        // Please write your code here.
        /*
        65 시작 부터 90까지
        */
        int[] dy = new int[]{0,1,0,-1};
        int[] dx = new int[]{1,0,-1,0};
        char[][] board = new char[n][m];
        int word = 'A';
        board[0][0] = (char)word;
        int curx =0;
        int cury =0;
        int dir = 0;
        for(int i = 1; i< n*m;i++){
            word ++;
            if(word > 'Z') word = 'A';

            int nx = curx + dx[dir];
            int ny = cury + dy[dir];
            if(nx < 0 || nx >= m || ny < 0 || ny>=n || board[ny][nx] != 0) {
                // 방향 전환
                dir = (dir+1) % 4;
            }
            curx = curx + dx[dir];
            cury = cury + dy[dir];
            board[cury][curx] = (char)word;
        }

        for(int i =0; i<n; i++){
            for(int j =0;j<m;j++){
                System.out.printf("%c ", board[i][j]);
            }
            System.out.println();
        }
    }
}