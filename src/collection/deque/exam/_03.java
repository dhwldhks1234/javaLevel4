package collection.deque.exam;

import java.util.*;

public class _03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        System.out.println(solution(str));
    }

    private static int solution(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        int a;
        int b;
        int answer;
        Deque<Integer> result = new ArrayDeque<>();

        for (char x : s.toCharArray()) {
            stack.push(x);
            if (x == 42) {
                a = stack.pop();
                b = stack.pop();
                result.push(b*a);
            } else if (x == 43) {
                a = stack.pop();
                b = stack.pop();
                result.push(b+a);
            } else if (x == 45) {
                a = stack.pop();
                b = stack.pop();
                result.push(b-a);
            } else if (x == 47) {
                a = stack.pop();
                b = stack.pop();
                result.push(b/a);
            }
        }
        answer = result.pop();
        return answer;
    }
}
/*
후위식 연산
- 후위식 연산식이 주어지면 연산한 결과를 출력하는 프로그램을 작성하시오.
- 만약 3*(5+2)-9 을 후위식연산으로 표현하면 352+*9- 로 표현되면 결과는 12이다.

입력 예제
352+*9-

(계산식)
352+*9-
37*9-
219-
12


출력 예제
12
*/