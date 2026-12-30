import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] num = new int[n];
        int[] count1 = new int[n];
        int[] count2 = new int[n];
        for (int i = 0; i < n; i++) {
            num[i] = sc.nextInt();
            count1[i] = sc.nextInt();
            count2[i] = sc.nextInt();
        }
        // Please write your code here.
        /*
        for int i = 123 -> i <999 ; i++{
            if checkSame == true -> continue;
            boolean flag = true;
            for(int j = 0 -> j <n){
                boolean c = check(i,num[j],count1[j],count2[j]); // 맞을경우 true 아닌경우 false;

                if(c == false) flag = false;
            }

            if(flag == true) cnt++;
        }
        */
        int cnt = 0;
        for(int i = 123 ; i<999; i++){
            if(checkSame(i) == true) {
                continue;
            }

            boolean flag = true;

            for(int j =0; j<n;j++){
                boolean c = check(i,num[j], count1[j], count2[j]);
                if(c == false) flag = false;
            }

            if(flag == true) cnt++;
        }

        System.out.println(cnt);
    }

    public static boolean checkSame(int i){
        int f = i%10;
        int s = i/10%10;
        int t = i/100%10;

        if (f == 0 || s == 0 || t==0) return true;
        if(f == s || s==t || f==t) {return true;}
        
        return false;
    }

    public static boolean check(int i, int num, int count1, int count2){
        int[] arr1 = new int[3];
        arr1[0] = i%10;
        arr1[1] = i/10%10;
        arr1[2] = i/100%10;


        int[] arr2 = new int[3];
        arr2[0] = num%10;
        arr2[1] = num/10%10;
        arr2[2] = num/100%10;

        int c1 = 0;
        int c2 = 0;

        // count1 확인
        if(arr1[0] == arr2[0]) c1 ++;
        if(arr1[1] == arr2[1]) c1 ++;
        if(arr1[2] == arr2[2]) c1 ++;

        for(int o =0; o<3; o++){
            for(int j =0; j<3;j++){
                if((o != j )&& (arr1[o] == arr2[j])) c2++;
            }
        }

        if(count1 == c1 && count2 == c2) return true;

        return false;

    }
}