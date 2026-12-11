import java.util.*;

/*
P002_1546
평균 구하기
점수의 최댓값을 M이라고 하면 모든 점수를 m으로 나누고 100을 곱해서 변형시킴. 그리고 새로운 점수들의 평균을 출력하면 됨
입력혁은 점수 개수 N과 점수들이 입력될 거임. 적어도 점수 한 개 이상은 0보다 크다고 함(최댓값 0으로 초기화)

a b c
평균은 (a/m*100 + b/m*100 + c/m*100) / 3 = (a+b+c) /M*100/n으로 계산 가능

개수 부터 입력 받고 개수만큼 어레이 만들어서 개수만큼 점수 입력 받으면서 최댓값을 가려내기
위 공식대로 계산해서 출력하기
 */

public class P002_1546{
    public static void main(String args[]){
        int n;
        int m = 0;
        double sum = 0.0;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int[] s = new int[n];
        for(int i = 0; i < n; i ++){
            s[i] = sc.nextInt();
            if(s[i] >= m){
                m = s[i];
            }
        }
        for(int i = 0; i < n; i++){
            sum += s[i];
        }
        System.out.println(sum/m*100/n);

    }
}