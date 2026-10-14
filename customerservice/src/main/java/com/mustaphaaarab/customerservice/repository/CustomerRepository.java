package com.mustaphaaarab.customerservice.repository;
import com.mustaphaaarab.customerservice.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
