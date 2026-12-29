import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] candies = new int[n];
        int[] positions = new int[n];
        for (int i = 0; i < n; i++) {
            candies[i] = sc.nextInt();
            positions[i] = sc.nextInt();
        }
        // Please write your code here.
        /*
        바구니 사탕 개수, 위치 주어짐 
        위치 -> 최대 100
        개수 -> 최대 100
        구간 K

        int[] board = new int[101];

        int max = Integer.MIN_VALUE
        for(int i = c+k -> c-k){
            int sum = 0;
            for(int j = i-k -> j < i+k){

            }
        }
        */

        int[] board = new int[101];
        for(int i =0; i< n; i++){
            board[positions[i]] += candies[i];
        }

        int max = Integer.MIN_VALUE;
        for(int i = 0 ; i <= 100 ;i++){
            int from = Math.max(i-k,0);
            int to = Math.min(i+k,100);
            int sum = 0;
            for(int j = from; j<= to ; j++){
                sum += board[j];
            }

            max = Math.max(sum, max);
        }

        System.out.println(max);
    }
}