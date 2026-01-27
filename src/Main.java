
void main() {
        Product product1 = new Product(1, "Книга", 200, "Книги");
        Product product2 = new Product(2, "Молоко", 200, "Книги");
        Product product3 = new Product(1, "Молоко", 200, "Книги");
        Product product4 = new Product(1, "Молоко", 200, "Колбасы");

        System.out.println(product1.toString());
        System.out.println(product1.equals(product2));
        System.out.println(product1.equals(product3));
        System.out.println(product1.equals(product4));



        Product [] basket1 =  {product1, product2, product3, product4};
        Product [] basket2 =  {product1, product2, product3, product4};
        Product [] basket3 =  {product1, product2, product3};

        Order order1 = new Order("Покупатель1", basket1);
        Order order2 = new Order("Покупатель1", basket2);
        Order order3 = new Order("Покупатель1", basket3);

        System.out.println(order1.toString());
        System.out.println(order1.equals(order2));
        System.out.println(order1.equals(order3));




}
