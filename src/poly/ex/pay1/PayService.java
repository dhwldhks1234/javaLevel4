package poly.ex.pay1;

public class PayService {

    private PayBase payBase;

    public void setPayBase(PayBase payBase) {
        this.payBase = payBase;
    }

    public void processPay(int amount) {
        boolean result;
        System.out.println("결제를 시작합니다: option=" + payBase.option() + ", amount=" + payBase.pay(amount));
        System.out.println(payBase.option() + " 시스템에 연결합니다.");
        System.out.println(amount + "원 결제를 시도합니다");

        if(payBase == null) {
            System.out.println("결제 수단이 없습니다.");
            result = false;
            } else {
            result = true;
        }
        if (result) {
            System.out.println("결제가 성공했습니다.");
        } else {
            System.out.println("결제가 실패했습니다.");
        }
    }
}
