import java.util.Arrays;
import java.util.Objects;

public class Order {
    private String customer;
    private Product[] basket;


    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = basket;
    }

    @Override
    public String toString() {
        return Arrays.toString(basket);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Order order = (Order) o;
        boolean a = true;
        if (order.basket.length != basket.length) return false;
        for (int i = 0; i < basket.length; i++) {
            if (order.basket[i].equals(basket[i])) {
                a = true;
            } else {
                a = false;
                break;
            }
        }
        return a && Objects.equals(customer, order.customer);

    }
}