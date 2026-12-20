import java.util.Scanner;

/*
각 시간당 위치를 표시
시간을 옮겨가며 비교 했을때 같은 위치에 있는 경우 cnt ++

int[] aTime // a시간 당 위치
int[] bTime // b시간 당 위치

먼저 멈춘 로봇은 아직 남은 시간 만큼 채워야 함


*/

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[] aTime = new int[2000001];
        int[] bTime = new int[2000001];

        int aCur = 0;
        int aIdx = 1;

        for (int i = 0; i < n; i++) {
            int t = sc.nextInt();
            char d = sc.next().charAt(0);
            // Please write your code here.
            for (int j = 0; j < t; j++) {
                if (d == 'L') {
                    aCur -= 1;
                } else {
                    aCur += 1;
                }
                aTime[aIdx] = aCur;
                aIdx++;
            }
        }

        int bCur = 0;
        int bIdx = 1;
        for (int i = 0; i < m; i++) {
            int t = sc.nextInt();
            char d = sc.next().charAt(0);
            // Please write your code here.

            for (int j = 0; j < t; j++) {
                if (d == 'L') {
                    bCur -= 1;
                } else {
                    bCur += 1;
                }
                bTime[bIdx] = bCur;
                bIdx++;
            }
        }

        // Please write your code here.

        if (aIdx < bIdx) { // a가 먼저 끝난경우
            for (int i = aIdx; i < bIdx; i++) {
                aTime[i] = aTime[aIdx - 1];
            }
        } else {
            for (int i = bIdx; i < aIdx; i++) {
                bTime[i] = bTime[bIdx - 1];
            }
        }

        int bigger = aIdx > bIdx ? aIdx : bIdx;
        int cnt =0;
        for(int i =1; i<bigger; i++){
            if(aTime[i] == bTime[i] && aTime[i-1] != bTime[i-1]){
                cnt++;
            }
        }

        System.out.println(cnt);
    }
}
