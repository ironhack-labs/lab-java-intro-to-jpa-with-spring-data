package com.ironhack.labjavaintrotojpawithspringjpasolutions.repository;

import com.ironhack.labjavaintrotojpawithspringjpasolutions.Enum.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ironhack.labjavaintrotojpawithspringjpasolutions.model.Customer;
import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
List<Customer> findByStatus(Status status);
}
