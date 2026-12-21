import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] dx = new int[]{0,0,1,-1}; // 위 아래 오 왼
        int[] dy = new int[]{1,-1,0,0}; 
        int curx = 0;
        int cury = 0;
        for (int i = 0; i < n; i++) {
            char direction = sc.next().charAt(0);
            int distance = sc.nextInt();
            // Please write your code here.
            if(direction == 'N'){
                curx += distance * dx[0];
                cury += distance * dy[0];
            }

            if(direction == 'S'){
                curx += distance * dx[1];
                cury += distance * dy[1];
            }

            if(direction == 'E'){
                curx += distance * dx[2];
                cury += distance * dy[2];
            }

            if(direction == 'W'){
                curx += distance * dx[3];
                cury += distance * dy[3];
            }
        }

        System.out.println(curx + " " + cury);
    }
}