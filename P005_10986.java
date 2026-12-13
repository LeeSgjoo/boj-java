import java.util.*;
import java.io.*;

/*

핵심 아이디어(O(N + M)):
구간 합 D[j] - D[i-1]이 M으로 나누어떨어지려면, 두 구간 합의 M으로 나눈 나머지가 같아야 합니다.

(D[j] - D[i-1]) % M == 0 ⇔ D[j] % M == D[i-1] % M

따라서 구간 합 배열 D를 만든 뒤 각 원소를 M으로 나눈 나머지(C[i] = D[i] % M)를 구하고, 같은 나머지끼리 2개를 고르는 조합 nC2 = n * (n - 1) / 2을 더해주면 됩니다.

여기에 D[i] % M == 0인 경우(즉, 1부터 i까지의 구간 자체가 바로 M으로 나누어떨어지는 경우)도 정답에 포함됩니다.


P005_10986
나머지 합 구하기
문제 <<문제 내에 답이 잇다! 생각 후 코딩>>
수 N개 A1, A2, ..., AN이 주어진다. 이때, 연속된 부분 구간의 합이 M으로 나누어 떨어지는 구간의 개수를 구하는 프로그램을 작성하시오.
    A[N] 배열 만들기
즉, Ai + ... + Aj (i ≤ j) 의 합이 M으로 나누어 떨어지는 (i, j) 쌍의 개수를 구해야 한다.
   구간 합 D[N]를 만들어서 그 구간합이 N으로 나누어 떨어지는 i,j 쌍을 골라내기
   (나눠야 하니까 int말고 double로 해야 할려나)
        => 주석에 *"나눠야 하니까 int 말고 double로 해야 할려나"*라고 적으셨는데,
        여기서는 실수 나눗셈이 아니라 정수 나눗셈의 나머지(%)를 구하는 문제이므로 double은 필요 없고 오히려 부동소수점 오차 위험만 생깁니다.
     이 중 배열로 i와 j를 순회하는 배열 안에서 개수 변수 int cnt를 조건문에 따라 카운팅 한다.
입력
첫째 줄에 N과 M이 주어진다. (1 ≤ N ≤ 106, 2 ≤ M ≤ 103)
둘째 줄에 N개의 수 A1, A2, ..., AN이 주어진다. (0 ≤ Ai ≤ 109)

출력
첫째 줄에 연속된 부분 구간의 합이 M으로 나누어 떨어지는 구간의 개수를 출력한다.

- - - - -

A[n] = a1, a2, ... , a(n-1), an
D[n]은 a1부터 an까지의 합, D[n] = D[n-1] + A[n]
=> (i<=j 일 때) i부터 j까지의 합 = > D[j] - D[i] + A[i] == D[j] - D[i - 1]

변수 n,m 입력받기
A배열 n+1만큼 크기로 선언하고 0번 인덱스는 무시하기
D배열 n+1만큼 크기로 선언하고 0번 인덱스는 무시하기
리드라인하고 토크나이저로 나누기
for(int i =1; i <= n; i++){
    넥스트 토큰으로 엘리먼트 채우기
}
for(int i =1; i <= n; i++){
    D[n] = D[n-1] + A[n]
}
int cnt = 0;

////// 아래 처럼하면 O(n제곱)d이라 주어진 n 범위대로 하면 시간 초과가 난다. ( o(n+n)이 되게 한다)
for(int i = 1; i <= n; i++){
    for(int j = 1; j <= n; j++){
        double Dsum(아이부터 제이까지의 구간합) = D[j] - D[i] + A[i];
        if(Dsum % m == 0){
            cnt++;
        }
    }
}
////////


배열 C를 해당 인덱스가 나머지가 되는 개수를 카운트하는 카운트 배열로 사용한다.
""""나머지 연산의 분배법칙에 의거하여 구간합i와 구간합j가 서로 m으로 나눈 나머지가 같을 경우 i부터 j까지의 구간합을 m으로 나눌 때 나누어 떨어진다."""""
그러므로 그 해당 인덱스의 수가 1보다 크면 그 인덱스의 엘리먼트 즉, 그 인덱스를 나머지로 가지는 구간합의 개수 중에서 2개를 무작위로 뽑아지는 경우의 수: 조합을 구하여서 그 만큼 카운트를 증가시키면 된다.

for( i = 0~n){
     remainder = D[i] % m;
     if(remainer가 애초에 나누어 떨어져서 0이면 0~i까지의 구간값이 나누어떨어지는 경우의 수로서 카운트를 증가시킨다)
     c[remainder]++
}

for( i = 0~m){
    c[i]가 2이상이면 c[i] 중 2개를 뽑는 경우의 수 구하기 = > cnt += c[i] * (c[i] -1) / 2
}

 */

public class P005_10986 {
    public static void main(String args[]) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        // 변수 n,m 입력받기
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        // A배열 n+1만큼 크기로 선언하고 0번 인덱스는 무시하기
        int[] A = new int[n+1];
        // D배열 n+1만큼 크기로 선언하고 0번 인덱스는 무시하기
            // N이 최대 1,000,000이고 원소 값이 최대 10^9일 수 있으므로
            // 누적 합 D[i]는 최대 10^15 수준까지 커집니다. int(~21억)를 훌쩍 넘으므로 구간 합 배열은 long[]으로 선언해야 오버플로우가 나지 않습니다.
        long[] D = new long[n+1];

        // 새로 리드라인한 거 토크나이저로 나누기
        st = new StringTokenizer(br.readLine());
        for(int i =1; i <= n; i++){
            A[i] = Integer.parseInt(st.nextToken());
        }
        // 구간 합 배열 정의 하기
        for(int i =1; i <= n; i++){
            D[i] = D[i-1] + A[i];
        }

        long cnt = 0;
        long[] c = new long[m]; // m으로 나눈 나머지는 어차피 m보다 작기 때문이다.
        for(int i = 1; i <= n; i++){
            long remainder = D[i] % m;
            // (remainer가 애초에 나누어 떨어져서 0이면 0~i까지의 구간값이 나누어떨어지는 경우의 수로서 카운트를 증가시킨다)
            if(remainder == 0){
                cnt++;
            }

            c[(int)remainder]++;

        }

        for(int i = 0; i < m; i++){
            // c[i]가 2이상이면 c[i] 중 2개를 뽑는 경우의 수 구하기 = > cnt += c[i] * (c[i] -1) / 2
            if(c[i] > 1){
                cnt += ((c[i] * (c[i] -1)) / 2);
            }
        }

        System.out.println(cnt);

    }
}