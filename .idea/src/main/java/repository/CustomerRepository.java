package repository;

import com.example.airlinelab.model.Customer;
import com.example.airlinelab.enums.CustomerStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    // Trova i clienti in base allo status
    List<Customer> findByStatus(CustomerStatus status);
}