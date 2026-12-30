import java.util.Scanner;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char[] board = new char[n];
        int[] positions = new int[n];
        Map<Integer, Character> map = new HashMap<>();
        int max = 0;
        for (int i = 0; i < n; i++) {
            int position = sc.nextInt();
            char ch = sc.next().charAt(0);

            positions[i] = position;
            map.put(position, ch);
        }

        Arrays.sort(positions);

        for(int i =0; i<n; i++){
            board[i] = map.get(positions[i]);
        }

        // Please write your code here.
        /*
        현재 구간이 다 같은 팻말 이거나 서로 정확히같은 수 일때를 찍고 싶음 
        가능한 사진의 최대 크기

        int max = Integer.MIN_VALUE;
        int[] board = new int[101];

        시작 지점 변경해 가면서 (outer for)
            크기 조정 j = 0-> n-i 
                int gc = 0;
                int hc = 0;
                for k = i -> i + j // 계산 시작
                    if(board[k] == 'G') gc ++;
                    else if(board[k] == 'H') hc ++;

                if(gc == hc) Math.max(j,max);
                else if(gc == 0 || hc == 0) Math.max(j,max);
                    
        // 이렇게하면 중간에 빈 구멍이 많아서 압축이 필요해보임 
        그래서 map과 postion이용해서 정렬하고 진행하는 방향을 고려
        */

        for(int i = 0;i<n;i++){
            int gc =0;
            int hc =0;
            for(int j = i; j<n ; j++){ 
                    if(board[j] == 'G') gc++;
                    else if (board[j] == 'H') hc++;

                if(gc == hc) { 
                    int r = positions[j] - positions[i];
                    max = Math.max(max,r);
                    }
                else if ((gc ==0) || (hc == 0)) {
                    int r = positions[j] - positions[i];
                    max = Math.max(max,r);
                }
            }
        }
        
        System.out.println(max);
        
    }
}