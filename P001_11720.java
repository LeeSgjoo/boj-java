// 001_11720번
/*
숫자의 합 구하기
    n개의 숫자가 공백없이 쓰여 있다. 이 숫자를 모두 합해 출력하는 프로그램을 작성하시오.
    입력: 1번째 줄에 숫자의 개수 N(1<= N <= 100), 2번째 줄에 숫자 N개가 공백없이 주어진다.
    출력: 입력으로 주어진 숫자 N개의 합을 출력한다.
 */
import java.util.*;

public class P001_11720{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        long cnt = sc.nextLong();
        long s = 0;
        String sNum = sc.next();
        char[] cNum = sNum.toCharArray();

        for(int i =0; i < cNum.length; i++){
            s+= (cNum[i] - '0');
        }

        System.out.println(s);
    }
}

/*
    <memo>
    • sc.next() 사용 시: "Hello"만 변수에 저장되고, 뒤의 " World\n"은 입력 버퍼에 남습니다.
    • sc.nextLine() 사용 시: "Hello World" 전체가 변수에 저장되고, 엔터(\n)까지 비워집니다.

    자바에서 length는 배열의 크기, length()는 문자열의 길이, size()는 컬렉션(리스트, 맵 등)의 요소 개수를 구할 때 사용

    char 문자에 - '0'을 하면 바로 실제 숫자 값으로 변환되며, 연산 결과의 자료형은 int
    자바에서는 더 작은 범위의 타입(int)을 더 큰 범위의 타입(long)에 대입하거나 더할 때 자동 형변환(Widening Casting)이 일어남
 */