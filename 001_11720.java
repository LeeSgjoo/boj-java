// 001_11720번
/*
숫자의 합 구하기
    n개의 숫자가 공백없이 쓰여 있다. 이 숫자를 모두 합해 출력하는 프로그램을 작성하시오.
    입력: 1번째 줄에 숫자의 개수 N(1<= N <= 100), 2번째 줄에 숫자 N개가 공백없이 주어진다.
    출력: 입력으로 주어진 숫자 N개의 합을 출력한다.
 */
import java.util.*;

public class 001_11720{
    public class void main(String[] args){
        Scanner sc = new Scanner(System.in);
        long cnt = sc.nextLong();
        long s = 0;
        String input = sc.nextLine();

        for(int i =0; i < input.size(); i++){
            s += Integer.parseInt(input[i]);
        }

        System.out.println(s);
    }
}