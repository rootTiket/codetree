import java.util.Scanner;

public class Main {
    // 위(0), 오른(1), 아래(2), 왼(3)
    static int[] dy = {-1, 0, 1, 0};
    static int[] dx = {0, 1, 0, -1};

    // 진행 방향 → 반사 후 방향
    static int[] slash     = {1, 0, 3, 2}; // '/'
    static int[] backslash = {3, 2, 1, 0}; // '\'
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char[][] grid = new char[n][n];
        for (int i = 0; i < n; i++) {
            String s = sc.next();
            for (int j = 0; j < n; j++) {
                grid[i][j] = s.charAt(j);
            }
        }
        int startNum = sc.nextInt();
        // Please write your code here.
        /*
        \ : 
        아래 ->오른쪽
        오른쪽 -> 위
        왼 -> 아래
        위 -> 왼

        / :
        아래 -> 왼
        왼 -> 위
        위 -> 오
        오 -> 아래

        위 아래 오 왼

        int result = 0;
        int[][] board = new int[n][n];
        int[][] dy = new int[]{1,0,-1,0};
        int[][] dx = new int[]{0,-1,0,1};

        int dir = startNum-1 % 4; // 시작 방향 설정
        int startx = startNum-1 % n; 
        int starty = startNum-1 // n; 

        1 0,0
        2 0,1
        3 0 2
        4 0 2
        5 1,2
        6 2,2
        7 2,2
        8 2,1
        9 2,0
        10 2,0
        11 1,0
        12 0,0
        
        int x = 0;
        int y = 0;
        int[] starts = new int[4*n];
        int defaultDir = 0;
        for(int i = 0 -> n*n){
            //nx, ny 가 범위 벗어나면 오른쪽으로 회전 
            starts[i] = {x,y}
        }
        // 로직 시작 -> 반드시 빛은 바깥으로 나간다고 가정하고 코드를 작성 
        while true
        result ++;

        if("\") -> 
            if 현재 방향 == 아래
                방향 = 오른
            ...

        if("/") -> 
            ...

        ny = y+ dy[dir];
        nx = x+ dx[dir];

        if ny 범주 넘어가면 
            출력
            break; 

        x = nx;
        y = ny;
        */
        int[][] starts = new int[4 * n][3]; // {y, x, dir}
        int y = 0, x = 0, walk = 1;
        for (int i = 0; i < 4 * n; i++) {
            starts[i] = new int[]{y, x, (walk + 1) % 4};
            int ny = y + dy[walk], nx = x + dx[walk];
            if (ny < 0 || ny >= n || nx < 0 || nx >= n) {
                walk = (walk + 1) % 4;
            } else {
                y = ny; x = nx;
            }
        }

        // 2. 레이저 시뮬레이션
        y = starts[startNum - 1][0];
        x = starts[startNum - 1][1];
        int dir = starts[startNum - 1][2];
        int count = 0;

        while (y >= 0 && y < n && x >= 0 && x < n) {
            dir = (grid[y][x] == '/') ? slash[dir] : backslash[dir];
            count++;
            y += dy[dir];
            x += dx[dir];
        }

        System.out.println(count);
    }


}