package bg.dyurukov.learnk6.domain.repository;

import bg.dyurukov.learnk6.domain.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
