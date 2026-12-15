import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char[] board = new char[2000001];
        int cur = 1000000;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            char d = sc.next().charAt(0);

            for(int j = 0 ; j < x ; j++){ // x번 반복 
                if(d == 'L'){
                    board[cur] = 'W';
                } else{
                    board[cur] = 'B';
                }

                if(j < x-1){
                    if(d == 'L'){
                        cur --;
                    }else{
                        cur++;
                    }
                }
            }
        }
        int white = 0;
        int black = 0;
        for(char c : board){
            if(c=='W'){
                white ++;
            }else if(c =='B'){
                black++;
            }
        }

        System.out.println(white + " " + black);
        // Please write your code here.
        /*
            BBBWWWW
        */
    }
}