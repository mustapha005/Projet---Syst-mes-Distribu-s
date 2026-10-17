package com.mustaphaaarab.customerservice;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.mustaphaaarab.customerservice.entities.Customer;
import com.mustaphaaarab.customerservice.service.CustomerService;


@SpringBootApplication
public class CustomerserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerserviceApplication.class, args);
	}

	@Bean 
	CommandLineRunner commandeLineRunner(CustomerService customerService) {
		return args -> {
			List<String> names = List.of("Mustapha Aarab", "Mounir", "Yassine");
			names.forEach(name->{
				customerService.saveCustomer(Customer.builder()
						.name(name)
						.email(name.toLowerCase(java.util.Locale.ROOT).replace(" ", ".") + "@example.com")
						.build());
			});
	};
}
}