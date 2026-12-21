import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] arr = new int[n][n];
        int[] dy = new int[]{-1,1,0,0};
        int[] dx = new int[]{0,0,1,-1};
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        // Please write your code here.

        int result = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int curx = j;
                int cury = i;
                int cnt = 0;

                for(int k =0; k<4 ; k++){
                    int ny = cury + dy[k];
                    int nx = curx + dx[k];

                    if(nx >= n || nx < 0 || ny >=n || ny <0 || arr[ny][nx] == 0) continue;
                    cnt ++;
                }

                if(cnt >= 3){
                    result ++;
                }
            }
        }

        System.out.println(result);
    }
}