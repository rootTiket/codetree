import java.util.Scanner;

public class Main {
    static final int SIZE = 200001;
    static final int OFFSET = 100000;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x = new int[n];
        char[] dir = new char[n];

        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
            dir[i] = sc.next().charAt(0);
        }

        char[] board = new char[SIZE];
        int[] whiteCnt = new int[SIZE];
        int[] blackCnt = new int[SIZE];
        int cur = OFFSET;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < x[i]; j++) {
                if (dir[i] == 'L') {
                    board[cur] = 'W';
                    whiteCnt[cur]++;
                } else {
                    board[cur] = 'B';
                    blackCnt[cur]++;
                }

                if (j < x[i] - 1) {
                    cur += (dir[i] == 'L') ? -1 : 1;
                }
            }
        }

        int white = 0, black = 0, gray = 0;
        for (int i = 0; i < SIZE; i++) {
            if (whiteCnt[i] >= 2 && blackCnt[i] >= 2) gray++;
            else if (board[i] == 'W') white++;
            else if (board[i] == 'B') black++;
        }

        System.out.println(white + " " + black + " " + gray);
    }
}