package poly.ex.pay2;

import java.util.Scanner;

public class PayMain3 {
    public static void main(String[] args) {
        PayService payService = new PayService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("결제수단을 입력하세요.");
            String option = sc.next();
            if (option.equals("exit")) {
                System.out.println("프로그램을 종료합니다.");
                return;
            }
            System.out.println("결제금액을 입력하세요.");
            int amount = sc.nextInt();
            sc.nextLine();

            payService.processPay(option, amount);
        }
    }
}