package com.sales.tracker.services;

import com.sales.tracker.entities.Customer;
import com.sales.tracker.entities.Order;
import com.sales.tracker.entities.OrderItem;
import com.sales.tracker.entities.Product;
import com.sales.tracker.enumerated.OrderStatus;
import com.sales.tracker.repositories.CustomerRepo;
import com.sales.tracker.repositories.OrderItemRepo;
import com.sales.tracker.repositories.OrderRepo;
import com.sales.tracker.repositories.ProductRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Random;

@Component
public class SeedRunner implements CommandLineRunner { //runs when app starts
    private final CustomerRepo customers;
    private final ProductRepo products;
    private final OrderRepo orders;
    private final OrderItemRepo items;

    public SeedRunner(CustomerRepo customers,  ProductRepo products, OrderRepo orders, OrderItemRepo items) {
        this.customers = customers;
        this.products = products;
        this.orders = orders;
        this.items = items;
    }

    @Override
    public void run(String... args) throws Exception { // "run(String... args)" is from CommandLineRunner, executes once after spring boot initializes
        if (orders.count() > 0) return; //checks if orders are already present in the DB, prevents duplicating extra data every restart

        //Creating Customer objects and save them into the DB with JPA
        var kpTech = customers.save(new Customer("KP Tech", "Kevin"));
        var russTech  = customers.save(new Customer("Russ Tech", "Russ"));
        var andrewTech  = customers.save(new Customer("Andrew Tech", "Andrew"));
        var joshTech  = customers.save(new Customer("Josh Tech", "Josh"));
        var chaeTech  = customers.save(new Customer("Chae Tech", "Chae"));

        //Creating Product objects and save them into DB with JPA
        var p1 = products.save(new Product("Ryzen 9950X3D", "Component", new BigDecimal("604.99")));
        var p2 = products.save(new Product("Ryzen 5600", "Component", new BigDecimal("179.99")));
        var p3 = products.save(new Product("RTX 5070", "Component", new BigDecimal("599.99")));
        var p4 = products.save(new Product("ASUS Monitor", "Peripheral", new BigDecimal("129.99")));
        var p5 = products.save(new Product("HyperX Keyboard", "Peripheral", new BigDecimal("89.99")));
        var p6 = products.save(new Product("Razer Mouse", "Peripheral", new BigDecimal("139.99")));

        //Setting up random generator
        var rng = new Random(69); //random num generator
        var customerList = List.of(kpTech, russTech, andrewTech, joshTech, chaeTech); //to pick random customer later
        var productList = List.of(p1, p2, p3, p4, p5, p6); //to pick random product later
        var today = LocalDate.now();

        // loop 40 times, this loop creates 40 RANDOM orders (see below)
        for (int i = 1; i <= 40; i++) {
            var cust = customerList.get(rng.nextInt(customerList.size())); //pick random customer from the customerList
            var daysAgo = rng.nextInt(90); //Picks random date within last 90 days
            var date = today.minusDays(daysAgo); // ^^

            //randomly assign a status
            var status = switch (rng.nextInt(4)) {
                case 0 -> OrderStatus.OPEN;
                case 1 -> OrderStatus.SHIPPED;
                case 2 -> OrderStatus.PAID;
                default -> OrderStatus.CANCELLED;
            };

            //Create an Order object with an order number, links the random date, status, and customer we got earlier in the loop. Then save it to DB
            var order = orders.save(new Order("NO-" + (1000 + i), date, status, cust));


            int itemsCount = 1 + rng.nextInt(5); //1-5 items per order
            for (int j = 0; j < itemsCount; j++) { // for each item:
                var prod = productList.get(rng.nextInt(productList.size())); //pick random product
                int qty = 1 +  rng.nextInt(10); //pick random quantity of that product

                var unit = prod.getUnitPrice(); //get the unit price of the product we randomly got
                items.save(new OrderItem(order, prod, qty, unit)); //save as an orderItem
            }
        }

        System.out.println("Seeded customers: " + customers.count() + ", products: " + products.count() + ", orders: " + orders.count() + ", items: " + items.count());
    }
}
