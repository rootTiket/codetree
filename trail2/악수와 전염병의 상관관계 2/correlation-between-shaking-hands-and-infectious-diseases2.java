import java.util.Scanner;
/*
개발자 N명
T개 악수기록
P번 개발자로 시작 
앞으로 옮길 수 있는 횟수 K번 

입력 순서 
N K P T 

t초에 x번, y번 악수 나눔 

예제 풀이 
4명 개발자 2번 전염 가능하고 2번으로 시작함 

7초에 1,2 악수함 -> 1 감염 안됨
5초에 2,3 악수함 -> 3 감염
6초에 2,4 악수함 -> 4 감염됨

2,3,4 감염

흐름 설계 
int[] dev = new int[N]; // dev[i] 는 i번 개발자가 몇초에 감염됐는지 기록
int[] hCount = new int[N] // hCount[i] 는 i번 개발자가 앞으로 감염시킬 수 있는 횟수

int[][] arr = int[250][2];
int[] hCount = new int[N] // hCount[i] 는 i번 개발자가 앞으로 감염시킬 수 있는 횟수

[7][0] = 1
[7][1] = 2


// 최초 감염자
dev[P] = 1;
hCount[P] = K;

for(int i -> T){
    arr[shakes[i][0]][0] = shakes[i][1];
    arr[shakes[i][0]][1] = shakes[i][2];
}

for(int i -> 250){
    if(arr[i][0] != 0){ // 안에 데이터가 있는경우 
        if(hCount[arr[i][0]] > 0 && hCount[arr[i][1]] <= 0){ // 앞에 있는 애만 감염이 가능할때
            dev[arr[i][1]] = 1; // 감염 기록
            hCount[arr[i][1]] = K;
            hCount[arr[i][0]] --;
        } else if(hCount[arr[i][0]] <= 0 && hCount[arr[i][1]] > 0) { // 뒤에 있는 애만 감염 가능할 때
            dev[arr[i][0]] = 1; // 감염 기록
            hCount[arr[i][0]] = K;
            hCount[arr[i][1]] --;
        } else if(hCount[arr[i][0]] > 0 && hCount[arr[i][1]] > 0) { // 둘 다 가능할때
            hCount[arr[i][0]] --;
            hCount[arr[i][1]] --;
        } // 이 외에는 감염이 불가능한 상태이므로 기록하지 않음
    }
}


*/
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();
        int P = sc.nextInt();
        int T = sc.nextInt();
        int[][] shakes = new int[T][3];
        for (int i = 0; i < T; i++) {
            shakes[i][0] = sc.nextInt();
            shakes[i][1] = sc.nextInt();
            shakes[i][2] = sc.nextInt();
        }
        // Please write your code here.

        int[] dev = new int[N]; // dev[i] 는 i번 개발자가 몇초에 감염됐는지 기록
        int[] hCount = new int[N]; // hCount[i] 는 i번 개발자가 앞으로 감염시킬 수 있는 횟수
        int[][] arr = new int[251][2]; 
        
        dev[P-1] = 1;
        hCount[P-1] = K;

        for(int i =0; i<T; i++){
            arr[shakes[i][0]][0] = shakes[i][1];
            arr[shakes[i][0]][1] = shakes[i][2];
        }

        for(int i =0; i<=250; i++){
            if(arr[i][0] != 0){ // 안에 데이터가 있는경우 
                if(hCount[arr[i][0]-1] > 0 && dev[arr[i][1] -1] == 0){ // 앞에 있는 애만 감염이 가능할때
                    dev[arr[i][1] -1] = 1; // 감염 기록
                    hCount[arr[i][1] -1] = K;
                    hCount[arr[i][0] -1] --;
            } else if(dev[arr[i][0] -1] == 0 && hCount[arr[i][1]-1] > 0) { // 뒤에 있는 애만 감염 가능할 때
                    dev[arr[i][0] -1] = 1; // 감염 기록
                    hCount[arr[i][0] -1 ] = K;
                    hCount[arr[i][1] -1] --;
            } else if(hCount[arr[i][0] -1] > 0 || hCount[arr[i][1] -1] > 0) { // 둘 다 가능할때
                    hCount[arr[i][0] -1] --;
                    hCount[arr[i][1] -1] --;
            }
            }
        }

        for(int i =0; i< N; i++){
            System.out.printf("%d",dev[i]);
        }
    }
}