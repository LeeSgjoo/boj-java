/*
문제
수 N개가 주어졌을 때, i번째 수부터 j번째 수까지 합을 구하는 프로그램을 작성하시오.

입력
첫째 줄에 수의 개수 N과 합을 구해야 하는 횟수 M이 주어진다. 둘째 줄에는 N개의 수가 주어진다. 수는 1,000보다 작거나 같은 자연수이다. 셋째 줄부터 M개의 줄에는 합을 구해야 하는 구간 i와 j가 주어진다.

출력
총 M개의 줄에 입력으로 주어진 i번째 수부터 j번째 수까지 합을 출력한다.

제한
1 ≤ N ≤ 100,000
1 ≤ M ≤ 100,000
1 ≤ i ≤ j ≤ N

    n,m을 입력받고 그 크기만큼의 숫자 A배열과 구간합 S베열을 만듦
    n만큼 반복해서 A배열의  엘리먼트를 다 채우고  채움과 동시에 구간 합을 계산해서 구간합 배열 엘리먼트도 채운다.
    m만큼 반복하는 반복문 안에 i와 j를 그때 그때마다 새롭게 입력받는다. 그리고 바로 구간합을 계산하여 출력한다. S[j] - S[i-1]

 */
import java.util.*;

public class P003_11659 {
    public static void main(String args[]) {
        int n, m, i, j;~
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        int[] A = new int[n+1];
        int[] S = new int[n+1];
        for (int k = 1; k <= n; k++) {
            if (k == 1) {
                A[k] = sc.nextInt();
                S[k] = A[k];
                continue;
            }
            A[k] = sc.nextInt();
            S[k] = S[k - 1] + A[k];
        }

        for (int t = 0; t < m; t++) {
            i = sc.nextInt();
            j = sc.nextInt();
            System.out.println(S[j] - S[i - 1]);
        }
    }
}

/*
가장 치명적인 버그는 구간 합 배열 S의 인덱스 기준(0-based vs 1-based)이 어긋난 점입니다.
이대로 실행하면 j == n일 때 ArrayIndexOutOfBoundsException이 발생하고, i == 1일 때는 S[0](첫 번째 원소)을 빼버려 답이 틀립니다.

1. 핵심 버그: 인덱스 범위 불일치
문제에서 입력하는 i, j는 1부터 시작하는 순서(1 ≤ i ≤ j ≤ N)인데, 배열 S는 크기 n(0 ~ n-1)으로 만들었습니다.
 */