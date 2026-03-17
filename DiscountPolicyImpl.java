public class DiscountPolicyImpl implements DiscountPolicy {
    private double rate;

    public DiscountPolicyImpl(double rate) {
        this.rate = rate;
    }

    @Override
    public Double calculateDiscount(double amount) {
        return amount * rate;
    }
}
