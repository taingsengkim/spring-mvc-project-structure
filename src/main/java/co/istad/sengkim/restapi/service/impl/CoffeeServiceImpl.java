package co.istad.sengkim.restapi.service.impl;

import co.istad.sengkim.restapi.domain.Coffee;
import co.istad.sengkim.restapi.dto.CoffeeResponse;
import co.istad.sengkim.restapi.dto.CreateCoffeeRequest;
import co.istad.sengkim.restapi.repository.CoffeeRepository;
import co.istad.sengkim.restapi.service.CoffeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.random.RandomGenerator;

@Slf4j
@Service
public class CoffeeServiceImpl implements CoffeeService {
    private final List<Coffee> coffeeRepository;

    public CoffeeServiceImpl(List<Coffee> coffeeRepository) {
        this.coffeeRepository = coffeeRepository;
    }

//    @Override
//    public List<CoffeeResponse> getCoffee() {
//        List<Coffee> coffees = coffeeRepository.findAll();
//        return coffees.stream().filter((d)->d.getId() > 2 ).map(
//                (d)->new CoffeeResponse(d.getName(),d.getDescription(),d.getPrice())
//        ).toList();
//    }

    @Override
    public List<CoffeeResponse> getCoffee() {
        List<Coffee> coffees = coffeeRepository;
        return coffees.stream().map(
                (d)->new CoffeeResponse(d.getName(),d.getDescription(),d.getPrice())
        ).toList();
    }

    @Override
    public CoffeeResponse getCoffeeById(Integer id) {
        return coffeeRepository.stream().filter(d->d.getId().equals(id)).
                map(d->new CoffeeResponse(d.getName(),d.getDescription(),d.getPrice())).
                findFirst().orElseThrow(()->new RuntimeException("Id not found!"));
    }

    @Override
    public List<CoffeeResponse> searchCoffeesByName(String name,Double price) {
        return coffeeRepository.stream().filter(d->d.getName().toLowerCase().contains(name.toLowerCase().trim()) || d.getPrice().equals(price) )
                .map(d->new CoffeeResponse(d.getName(),d.getDescription(),d.getPrice())).toList();
    }

    @Override
    public CoffeeResponse createCoffee(CreateCoffeeRequest createCoffeeRequest) {
        Coffee coffee = new Coffee();
        coffee.setId(new Random().nextInt(6));
        coffee.setName(createCoffeeRequest.name());
        coffee.setDescription(createCoffeeRequest.description());
        coffee.setPrice(createCoffeeRequest.price());
        coffeeRepository.add(coffee);
        return new CoffeeResponse(createCoffeeRequest.name(),createCoffeeRequest.description(),createCoffeeRequest.price());
    }
}
