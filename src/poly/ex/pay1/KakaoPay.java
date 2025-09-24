package poly.ex.pay1;

public class KakaoPay implements PayBase{

    @Override
    public String option() {
        return "kakaoPay";
    };

    @Override
    public int pay(int amount) {
        return amount;
    }
}
