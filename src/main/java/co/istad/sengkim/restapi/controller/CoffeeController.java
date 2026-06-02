package co.istad.sengkim.restapi.controller;


import co.istad.sengkim.restapi.domain.Coffee;
import co.istad.sengkim.restapi.dto.CoffeeResponse;
import co.istad.sengkim.restapi.dto.CreateCoffeeRequest;
import co.istad.sengkim.restapi.dto.UpdateCofeeRequest;
import co.istad.sengkim.restapi.service.CoffeeService;
import com.oracle.svm.core.annotate.Delete;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/coffees")
@Slf4j
public class CoffeeController {
    private final CoffeeService coffeeService;
    public CoffeeController(CoffeeService coffeeService){
        this.coffeeService = coffeeService;
    }

    @GetMapping
    public List<CoffeeResponse> getCoffee(){
        return coffeeService.getCoffee();
    }


    @GetMapping("/{id}")
    public CoffeeResponse getCoffeeById(@PathVariable Integer id){
        log.info("GET id : {}",id);
        return coffeeService.getCoffeeById(id);
    }

    @GetMapping("/search")
    public List<CoffeeResponse> searchCoffeesByName(@RequestParam String name,
                                                    @RequestParam (required = false,defaultValue = "0") Double price){
        log.info("Reqeust Params , Name : {} , Price : {}",name,price);
        //price is just testing
        return coffeeService.searchCoffeesByName(name,price);
    }


    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public CoffeeResponse createCoffee(@Valid @RequestBody CreateCoffeeRequest createCoffeeRequest){
        log.info("CREATED : {}",createCoffeeRequest);
        return coffeeService.createCoffee(createCoffeeRequest);
    }

    @PutMapping("/{id}")
    public CoffeeResponse updateCoffee(@PathVariable Integer id, @Valid @RequestBody UpdateCofeeRequest updateCofeeRequest){
        log.info("UPDATED : {}",updateCofeeRequest);
        return coffeeService.updateById(id,updateCofeeRequest);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteCoffee(@PathVariable Integer id){
        log.info("DELTE COFFEE ID  : {}",id);
        coffeeService.deleteById(id);
    }
}
