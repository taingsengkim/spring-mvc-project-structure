package co.istad.sengkim.restapi.service.impl;

import co.istad.sengkim.restapi.domain.Coffee;
import co.istad.sengkim.restapi.dto.CoffeeResponse;
import co.istad.sengkim.restapi.repository.CoffeeRepository;
import co.istad.sengkim.restapi.service.CoffeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class CoffeeServiceImpl implements CoffeeService {
//    private final CoffeeRepository coffeeRepository;
//    public CoffeeServiceImpl(CoffeeRepository coffeeRepository){
//        this.coffeeRepository = coffeeRepository;
//    }

    private CoffeeRepository coffeeRepository;
    @Autowired
    public void setCoffeeRepository(CoffeeRepository coffeeRepository){
        this.coffeeRepository = coffeeRepository;
    }

    @Override
    public List<CoffeeResponse> getCoffee() {
        List<Coffee> coffees = coffeeRepository.findAll();
        return coffees.stream().filter((d)->d.getId() > 2 ).map(
                (d)->new CoffeeResponse(d.getName(),d.getDescription(),d.getPrice())
        ).toList();
    }

    @Override
    public CoffeeResponse getCoffeeById(Integer id) {
        return coffeeRepository.findAll().stream().filter(d->d.getId().equals(id)).
                map(d->new CoffeeResponse(d.getName(),d.getDescription(),d.getPrice())).
                findFirst().orElseThrow(()->new RuntimeException("Id not found!"));
    }

    @Override
    public List<CoffeeResponse> searchCoffeesByName(String name,Double price) {
        return coffeeRepository.findAll().stream().filter(d->d.getName().toLowerCase().contains(name.toLowerCase().trim()) && d.getPrice().equals(price) )
                .map(d->new CoffeeResponse(d.getName(),d.getDescription(),d.getPrice())).toList();
    }
}
