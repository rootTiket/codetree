import java.util.Scanner;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int k = sc.nextInt();
        int[] penalizedPerson = new int[m];
        for (int i = 0; i < m; i++) {
            penalizedPerson[i] = sc.nextInt();
        }
        // Please write your code here.
        /*
        학생 이름 1-n 
        K번 벌칙 받으면 벌금 
        M번 진행함
        벌칙 없으면 -1 

        int[] person = new int[n+1];
        Arrays.fill(arr,k);
            

        for int i -> m 
            person[penalizedPerson[i]] --;
            if(person[penalizedPerson[i]] == 0)
                result
                break;
        */

        int[] person = new int[n+1];
        Arrays.fill(person,k);

        int target = -1;

        for(int p : penalizedPerson){
            person[p] --;
            if(person[p] == 0){
                target = p;
                break;
            }
        }

        System.out.println(target);

    }
}