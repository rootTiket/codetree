import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();
        int C = sc.nextInt();
        char[][] grid = new char[R][C];
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                grid[i][j] = sc.next().charAt(0);
            }
        }
        // Please write your code here.
        /*
        항상 왼쪽 상단부터 시작
        항상 오른쪽 하단으로 

        시작 위치가 W 면 i+1 j 범위 부터 B를 찾음 같은 행 열 일경우 통과
        무조건 시작위치는 0,0 이므로
        int cnt = 0;
        char curWord ;
        for(int i = 1; i<R;i++){ // 첫 번째 건널 곳 찾기
            for(int j = 1; j< C; j++){
                if(curWord == grid[i][j]) continue;
                curWord = grid[i][j];

                for(int k = i+1; k< R; k++){ // 두 번째 건널 곳 찾기 
                    for(int l = j+1; l< C; l++){
                      if(curWord == grid[k][l]) continue;  
                      cnt++;
                }
            }
        }
        */
        int cnt = 0;
        char curWord = grid[0][0];
        for(int i = 1; i<R;i++){ // 첫 번째 건널 곳 찾기
            for(int j = 1; j< C; j++){
                if(curWord == grid[i][j]) continue;
                char w = grid[i][j];

                for(int k = i+1; k< R; k++){ // 두 번째 건널 곳 찾기 
                    for(int l = j+1; l< C; l++){
                      if(w == grid[k][l]) continue;  
                      if(R-k-1 < 1 || C-l-1 < 1) continue;
                      if(grid[R-1][C-1] != grid[k][l]) cnt++;
                }
            }
        }
    }

    System.out.println(cnt);
}
}