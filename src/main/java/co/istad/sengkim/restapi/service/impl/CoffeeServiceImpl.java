package co.istad.sengkim.restapi.service.impl;

import co.istad.sengkim.restapi.domain.Coffee;
import co.istad.sengkim.restapi.dto.CoffeeResponse;
import co.istad.sengkim.restapi.repository.CoffeeRepository;
import co.istad.sengkim.restapi.service.CoffeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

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

        return coffees.stream().filter((d)->d.getCode() > 2 ).map(
                (d)->new CoffeeResponse(d.getName(),d.getDescription())
        ).toList();
    }
}
