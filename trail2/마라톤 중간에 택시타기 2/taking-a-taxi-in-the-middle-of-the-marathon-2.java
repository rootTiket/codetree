import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x = new int[n];
        int[] y = new int[n];
        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
            y[i] = sc.nextInt();
        }
        // Please write your code here.
        /*
        처음과 마지막 체크포인트는 건너뛰면 안됨 


        int min = Integer.Max
        for(int i = 1; i<n-1;i++){ // 건너뛸 체크포인트
            int dis = 0;
            for(int j = 0 -> n-1){
                if(j == i) continue;
                dis += Math.abs(y[j+1],y[j])+ Math.abs(x[j+1] - x[j]);
            }

            min = Math.min(min, dis);
        }
        */
        int min = Integer.MAX_VALUE;

        for(int i = 1; i<n-1;i++){
            int dis = 0;
            for(int j =0; j<n-1;j++){
                if(j==i) continue;

                dis += Math.abs(y[j+1 == i ? j+2 : j+1] - y[j])+ Math.abs(x[j+1 == i ? j+2 : j+1] - x[j]);
            }
            min = Math.min(dis, min);
        }

        System.out.println(min);
    }
}