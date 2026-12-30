import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        // Please write your code here.
        /*
        1 -> n까지 숫자 선택 가능

        */
        int cnt = 0;

        for(int i = 1; i<= n; i++){
            for(int j = 1; j<=n;j++){
                for(int k = 1; k<=n;k++){
                    int f = Math.abs(a-i);
                    int s = Math.abs(b-j);
                    int t = Math.abs(c-k);

                    if(f > 2 && s >2 && t>2){
                        cnt++;
                    }
                }
            }
        }

        int m = n * n * n;

        System.out.println(m-cnt);
    }
}