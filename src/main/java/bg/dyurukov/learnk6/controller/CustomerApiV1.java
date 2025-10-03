package bg.dyurukov.learnk6.controller;

import bg.dyurukov.learnk6.domain.model.Customer;
import bg.dyurukov.learnk6.domain.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.function.Function;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/customers")
class CustomerApiV1 {

    private final CustomerRepository customerRepository;

    @GetMapping
    Page<CustomerDto> getCustomers(Pageable pageable) {
        return customerRepository.findAll(pageable)
                .map(this::mapToDto);
    }

    @PostMapping
    CustomerDto createCustomer(@RequestBody CustomerCreationDto customer) {
        Function<CustomerCreationDto, Customer> persist = dto -> customerRepository.save(new Customer(null, dto.firstName(), dto.lastName()));

        return persist.andThen(this::mapToDto).apply(customer);
    }

    private CustomerDto mapToDto(Customer entity) {
        return new CustomerDto(entity.getId(), entity.getFirstName(), entity.getLastName());
    }

    public record CustomerDto(long id, String firstName, String lastName) {}
    public record CustomerCreationDto(String firstName, String lastName) {}
}
