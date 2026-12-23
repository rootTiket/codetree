import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String A = sc.next();
        // Please write your code here.
        /*
        for(int i -> a.length){
            if(a[i] == ')') continue // 닫는 괄호로 시작하면 그냥 넘어감
            for(int j = i+1 -> a.length){
                if(a[j] == ')') System.out.println("(" + "i+1" +","+"j+1");
            }
        }
        */

        int n = A.length();
        int cnt = 0;

        for(int i = 0; i<n-1;i++){
            if(A.charAt(i) == ')') continue;

            for(int j = i+1; j <n ; j++){
                if(A.charAt(j) == ')'){
                    cnt ++;
                }
            }
        }

        System.out.println(cnt);
    }
}