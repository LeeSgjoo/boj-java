/*
P004_11660
구간 합 구하기

2차원 배열A[i][j]의 구간합 D[i][j]: 원본 배열 A의 (0,0)부터 (x,y)까지의 사각형 영역 안에 있는 수의 합
D[1][j] = D[1][j-1] + A[1][j]
D[i][1] = D[j-1][1] + A[j][1]
D[0][0]은 없는 셈으로 친다.
==> D[i][j] = D[i-1][j] + D[i][j-1] - D[i-1][j-1] + A[i][j]
...
page 68에서 구한대로 공식을 적용하면
A(x1,y1)부터 A(x2,y2)까지의 사각형 영역의 합
= D[(x2,y2) - D(x1-1,y2) - D(x2, y1-1) + D(x1-1,y1-1)
이며 0,0으로부터 x2,y2의 구간합에서 (x1 <= x2, y1 <= y2임을 전제할 때) (x1,y1)지점의 바깥 부분은 제하고 중복되게 제한 부분을 도로 더해주는 방식이다.
x1==x2, y1==y2라고 할 때에도 계산은 성립한다.

1. 각 변수 입력 받기 n,m,x1,x2,y1,y2
2. 원본배열 만들기 (n, m 입력 받은 후에 n줄 만큼은 원본 배열의 엘리먼트 값들을 입력받는다)
3. 구간합 배열 만들기
4. 도출 횟수만큼 반복하여 영역합을 출력하기
 */

import java.util.*;
import java.io.*;

public class P004_11660 {
    public static void main(String args[]) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in)); // 여기서 한 번에 다 받는 듯
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n,m,x1,x2,y1,y2;
        //버퍼로 다시 입력받아야 할 듯, 토큰화 시켜야 함.
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        int[][] A = new int[n+1][n+1];
        int[][] D = new int[n+1][n+1];

        // 원본 배열 A[][] 만들기
        for (int i = 1; i < n+1; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 1; j < n+1; j++){
                A[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        // 구간합 배열 D[][] 만들기
        // D[i][j] = D[i-1][j] + D[i][j-1] - D[i-1][j-1] + A[i][j]
        for (int i = 1; i < n+1; i++){
            for(int j = 1; j < n+1; j++){
                D[i][j] = D[i-1][j] + D[i][j-1] - D[i-1][j-1] + A[i][j];
                        /*
                        자바에서 int형 배열을 생성하면 별도로 값을 넣지 않은 모든 칸이 빈값이 아니라 0으로 초기화됩니다.
                        따라서 i = 1, j = 1일 때 D[0][1] + D[1][0] - D[0][0] + A[1][1]은 곧 0 + 0 - 0 + A[1][1]이
                        되어 D[1][1] = A[1][1]로 정확히 계산됩니다.
                        */
            }
        }

        // m만큼 입력 받고 출력하기
        /*
        A(x1,y1)부터 A(x2,y2)까지의 사각형 영역의 합
        = D(x2,y2) - D(x1-1,y2) - D(x2, y1-1) + D(x1-1,y1-1)
         */
        for(int i = 0; i < m; i ++){
            st = new StringTokenizer(br.readLine());
            x1 = Integer.parseInt(st.nextToken());
            y1 = Integer.parseInt(st.nextToken());
            x2 = Integer.parseInt(st.nextToken());
            y2 = Integer.parseInt(st.nextToken());

            System.out.println( D[x2][y2] - D[x1-1][y2] - D[x2][y1-1] + D[x1-1][y1-1] );
        }
    }
}