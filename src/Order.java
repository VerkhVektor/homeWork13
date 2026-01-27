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

        if (order.basket != null &&  basket != null) {
            return true;
        } else if (order.basket == null &&  basket == null) {
            System.out.println("Оба массива пустые, значит равны?");
            return true;
        } else if (order.basket == null ||  basket == null) {
            return false;
        }

        if (order.basket.length != basket.length) return false;
        boolean a = true;
        for (int i = 0; i < basket.length; i++) {
            if (order.basket[i] == null || basket[i] == null) {
                a =  false;
                break;
            }
            if (!order.basket[i].equals(basket[i])) {
                a = false;
                break;
            }
        }
        return a && Objects.equals(customer, order.customer);

    }
}