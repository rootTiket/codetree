import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int SIZE = 10002;
        char[] board = new char[SIZE];
        for (int i = 0; i < n; i++) {
            int pos = sc.nextInt();
            char c = sc.next().charAt(0);
            
            board[pos] = c;
        }
        // Please write your code here.
        int max = 0;
        for(int start = 1; start < SIZE - k ; start ++){
            int sum = 0;

            for(int i = start; i<= start+k; i++){
                if(board[i] == 'G') {sum +=1;}
                else if(board[i] == 'H') {sum+=2;}
            }

            max =  Math.max(max,sum);
        }

        System.out.println(max);
        
    }
}