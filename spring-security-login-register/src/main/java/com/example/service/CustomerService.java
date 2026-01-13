package com.example.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.entity.Customer;
import com.example.repository.CustomerRepository;

@Service
public class CustomerService implements UserDetailsService {

    @Autowired
    private BCryptPasswordEncoder pwdEncoder;

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Customer customer = customerRepository.findByEmail(email);
        if (customer == null) {
            throw new UsernameNotFoundException("Customer not found with email: " + email);
        }
        return new User(customer.getEmail(), customer.getPwd(), Collections.emptyList());
    }

    public boolean saveCustomer(Customer c) {
        c.setPwd(pwdEncoder.encode(c.getPwd()));
        Customer savedCustomer = customerRepository.save(c);
        return savedCustomer.getId() != null;
    }
}
