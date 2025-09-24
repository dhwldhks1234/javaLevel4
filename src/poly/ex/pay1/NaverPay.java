package poly.ex.pay1;

public class NaverPay implements PayBase{

    @Override
    public String option() {
        return "naverPay";
    };

    @Override
    public int pay(int amount) {
        return amount;
    }
}
