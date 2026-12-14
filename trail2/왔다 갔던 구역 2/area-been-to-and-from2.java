import java.util.*;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] board = new int[2001];
        int start = 1000;
        for (int i = 0; i < N; i++) {
            int x = sc.nextInt();
            char dir = sc.next().charAt(0);
            // Please write your code here.
            for(int j = 0; j< x; j++){
                if (dir == 'R') {
                    board[start]++;
                    start++;
                } else {
                    start--;
                    board[start]++;
            }
            }
        }
        int cnt = 0;
        for(int i =0; i< 2000; i++){
            if(board[i]>=2){
                cnt++;
            }
        }

        System.out.println(cnt);
    }
}