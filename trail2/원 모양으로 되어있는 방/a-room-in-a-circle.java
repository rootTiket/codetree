import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        // Please write your code here.
        /*
        // 예외조건은 2 -> 3 -> 4 -> 5 -> 1 << 인덱스로 치환하면 
        1 -> 2 -> 3 -> 4 -> 0

        int min 
        for(int i -> n){ // 모든 지점에서 하나씩 시작 할 수 있다고 가정 
            int dist = 0; // 거리의 초기값
            int sum = 0;
            int next = i;

            for(int j = 0 -> n){ // 시작 지점을 제외하고 거리랑 곱하기
                
                sum += arr[next] * dist; // 거리 합 더하기
                next = (next + 1) % 5;
                dist ++;
            }

            // 최소 갱신
        }
        */

        int min = Integer.MAX_VALUE;
        for(int i =0; i< n; i++){
            int dist = 0;
            int sum =0;
            int next = i;

            for( int j =0; j< n; j++){
                sum += arr[next] * dist;
                next = (next+1)%n;
                dist++;
                /*
                이 부분은 next변수를 없애고 
                sum += arr[(i+j) % n] * j 로 표현이 가능 
                왜냐하면 i+j -> i에서 j만큼 떨어져있다고 하는거고, 내부 for문에서 j를 1씩 늘려주고 있기 때문
                초깃값에서도 0+0 이므로 문제가 안됨. (제자리 인 경우)

                */
            }

            min = Math.min(min,sum);
        }
        System.out.println(min);

    }
}