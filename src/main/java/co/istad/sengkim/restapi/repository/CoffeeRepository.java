package co.istad.sengkim.restapi.repository;

import co.istad.sengkim.restapi.domain.Coffee;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class CoffeeRepository {

    List<Coffee> allCoffee = new ArrayList<>();
    public CoffeeRepository(){
        Coffee coffee1 = new Coffee(1, "Iced Americano", "0%", 2.50);
        Coffee coffee2 = new Coffee(2, "Caramel Macchiato", "75%", 4.25);
        Coffee coffee3 = new Coffee(3, "Cappuccino", "50%", 3.75);
        Coffee coffee4 = new Coffee(4, "Mocha Frappuccino", "100%", 5.10);
        Coffee coffee5 = new Coffee(5, "Vanilla Latte", "25%", 4.00);
        allCoffee.add(coffee1);
        allCoffee.add(coffee2);
        allCoffee.add(coffee3);
        allCoffee.add(coffee4);
        allCoffee.add(coffee5);
    }

    @Bean
    public List<Coffee> findAll(){
        return allCoffee;
    }
}
