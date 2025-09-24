package poly.ex.pay1;

public class PayMainTest {
    public static void main(String[] args) {
        PayService payService = new PayService();

        PayBase KakaoPay = new KakaoPay();
        payService.setPayBase(KakaoPay);
        payService.processPay(5000);

        PayBase NaverPay = new NaverPay();
        payService.setPayBase(NaverPay);
        payService.processPay(5000);
    }
}
