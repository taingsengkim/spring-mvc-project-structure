package co.istad.sengkim.restapi.service;

import co.istad.sengkim.restapi.domain.Coffee;
import co.istad.sengkim.restapi.dto.CoffeeResponse;
import co.istad.sengkim.restapi.dto.CreateCoffeeRequest;
import co.istad.sengkim.restapi.dto.UpdateCofeeRequest;

import java.util.List;

public interface CoffeeService {
    List<CoffeeResponse> getCoffee();
    CoffeeResponse getCoffeeById(Integer id);
    List<CoffeeResponse> searchCoffeesByName(String name,Double price);
    CoffeeResponse createCoffee(CreateCoffeeRequest createCoffeeRequest);
    CoffeeResponse updateById(Integer id, UpdateCofeeRequest updateCofeeRequest);
    void deleteById(Integer id);
}
