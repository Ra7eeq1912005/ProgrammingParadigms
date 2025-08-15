import java.util.*;
import java.util.stream.IntStream;

public class App {
    List<Coupon> coupons = new ArrayList<>();

    public static void main(String[] args) throws Exception {
       // System.out.println("Hello, World!");
       App app = new App();
       app.setCount(5);
    }

    public void setCount(int desired) {
        int actual = coupons.size();
        if (desired > actual)
            addCoupons(desired - actual);
        if (desired < actual)
            removeCoupons(actual - desired);
    }

    public void addCoupons(int amount) {
    IntStream.range(0, amount)
        .mapToObj(coupons -> Util.createCoupon())
        .forEach(coupons::add);
}

    public void removeCoupons(int amount) {
         IntStream.range(0,amount).mapToObj(coupon->Util.createCoupon())
         .forEach(coupon->coupons.remove(coupon));
    }
}