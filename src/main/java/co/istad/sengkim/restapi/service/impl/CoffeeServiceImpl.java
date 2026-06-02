package co.istad.sengkim.restapi.service.impl;

import co.istad.sengkim.restapi.domain.Coffee;
import co.istad.sengkim.restapi.dto.CoffeeResponse;
import co.istad.sengkim.restapi.dto.CreateCoffeeRequest;
import co.istad.sengkim.restapi.dto.UpdateCofeeRequest;
import co.istad.sengkim.restapi.repository.CoffeeRepository;
import co.istad.sengkim.restapi.service.CoffeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.random.RandomGenerator;

@Slf4j
@Service
public class CoffeeServiceImpl implements CoffeeService {
    private final CoffeeRepository coffeeRepository;

    public CoffeeServiceImpl(CoffeeRepository coffeeRepository) {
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
        List<Coffee> coffees = coffeeRepository.findAll();
        return coffees.stream().map(
                (d)->new CoffeeResponse(d.getName(),d.getDescription(),d.getPrice())
        ).toList();
    }

    @Override
    public CoffeeResponse getCoffeeById(Integer id) {
        return coffeeRepository.findAll().stream().filter(d->d.getId().equals(id)).
                map(d->new CoffeeResponse(d.getName(),d.getDescription(),d.getPrice())).
                findFirst().orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Id not found!"));
    }

    @Override
    public List<CoffeeResponse> searchCoffeesByName(String name,Double price) {
        return coffeeRepository.findAll().stream().filter(d->d.getName().toLowerCase().contains(name.toLowerCase().trim()) || d.getPrice().equals(price) )
                .map(d->new CoffeeResponse(d.getName(),d.getDescription(),d.getPrice())).toList();
    }

    @Override
    public CoffeeResponse createCoffee(CreateCoffeeRequest createCoffeeRequest) {
        Coffee coffee = new Coffee();
        coffee.setId(new Random().nextInt(6));
        coffee.setName(createCoffeeRequest.name());
        coffee.setDescription(createCoffeeRequest.description());
        coffee.setPrice(createCoffeeRequest.price());
        coffeeRepository.findAll().add(coffee);
        return new CoffeeResponse(createCoffeeRequest.name(),createCoffeeRequest.description(),createCoffeeRequest.price());
    }

    @Override
    public CoffeeResponse updateById(Integer id, UpdateCofeeRequest updateCofeeRequest) {
        // Validate Coffee Id Exist or not!
        return coffeeRepository.findAll().stream().filter(
                        d->d.getId().equals(id)
                ).findFirst()
                .map(newCoffee->{
                    newCoffee.setName(updateCofeeRequest.name());
                    newCoffee.setDescription(updateCofeeRequest.description());
                    newCoffee.setPrice(updateCofeeRequest.price());

                    return new CoffeeResponse(newCoffee.getName(), newCoffee.getDescription(),newCoffee.getPrice());
                }
                )
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,String.format("Coffee Not Found With This ID : %d !",id)));
    }

    @Override
    public void deleteById(Integer id) {
        Coffee coffee = coffeeRepository.findAll().stream()
                .filter(d->d.getId().equals(id))
                .findFirst()
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NO_CONTENT,String.format("Coffee with ID : %d has been deleted",id)));
        coffeeRepository.findAll().remove(coffee);
    }
}
