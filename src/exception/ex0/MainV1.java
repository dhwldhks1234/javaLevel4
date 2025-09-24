package exception.ex0;

import java.util.Scanner;

public class MainV1 {
    public static void main(String[] args) {
//        NetworkServiceV1_1 networkService = new NetworkServiceV1_1();
//        NetworkServiceV1_2 networkService = new NetworkServiceV1_2();
        NetworkServiceV1_3 networkService = new NetworkServiceV1_3();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("전송할 문자: ");
            String input = sc.nextLine();
            if (input.equals("exit")) {
                break;
            }
            networkService.sendMessage(input);
            System.out.println();
        }

        System.out.println("프로그램을 정상 종료합니다.");
    }
}
/*
문제점
- 사용후 반드시 disconnect()를 호출해서 연결을 해제 해야 하는데, 그것이 안되고 있다.
*/