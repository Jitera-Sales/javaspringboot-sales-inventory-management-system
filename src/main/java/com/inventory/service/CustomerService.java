package com.inventory.service;

import com.inventory.dto.CustomerDto;
import com.inventory.dto.PageResponseDto;
import com.inventory.entity.Customer;
import com.inventory.exception.ResourceNotFoundException;
import com.inventory.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CustomerService {

    private final CustomerRepository customerRepository;

    public PageResponseDto<CustomerDto.Response> getCustomers(int page, int size, String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("customerNo").ascending());
        Page<Customer> customers = search.isBlank()
                ? customerRepository.findAll(pageable)
                : customerRepository.searchCustomers(search, pageable);
        return PageResponseDto.from(customers.map(this::toResponse));
    }

    public CustomerDto.Response getCustomerById(String id) {
        return toResponse(findOrThrow(id));
    }

    @Transactional
    public CustomerDto.Response createCustomer(CustomerDto.CreateRequest req) {
        String id = "SD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Customer customer = buildFromRequest(id, req);
        return toResponse(customerRepository.save(customer));
    }

    @Transactional
    public CustomerDto.Response updateCustomer(String id, CustomerDto.UpdateRequest req) {
        findOrThrow(id);
        Customer customer = buildFromRequest(id, req);
        return toResponse(customerRepository.save(customer));
    }

    @Transactional
    public void deleteCustomer(String id) {
        findOrThrow(id);
        customerRepository.deleteById(id);
    }

    private Customer findOrThrow(String id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("顧客", id));
    }

    private Customer buildFromRequest(String id, CustomerDto.CreateRequest req) {
        return Customer.builder()
                .customerNo(id)
                .billingName(req.getBillingName())
                .billingAddress(req.getBillingAddress())
                .billingLandmark(req.getBillingLandmark())
                .billingCity(req.getBillingCity())
                .billingState(req.getBillingState())
                .billingZipcode(req.getBillingZipcode())
                .shippingName(req.getShippingName())
                .shippingAddress(req.getShippingAddress())
                .shippingLandmark(req.getShippingLandmark())
                .shippingCity(req.getShippingCity())
                .shippingState(req.getShippingState())
                .shippingZipcode(req.getShippingZipcode())
                .phone(req.getPhone())
                .email(req.getEmail())
                .mobileNo(req.getMobileNo())
                .faxNo(req.getFaxNo())
                .notes(req.getNotes())
                .build();
    }

    private CustomerDto.Response toResponse(Customer c) {
        return CustomerDto.Response.builder()
                .customerNo(c.getCustomerNo())
                .billingName(c.getBillingName())
                .billingAddress(c.getBillingAddress())
                .billingLandmark(c.getBillingLandmark())
                .billingCity(c.getBillingCity())
                .billingState(c.getBillingState())
                .billingZipcode(c.getBillingZipcode())
                .shippingName(c.getShippingName())
                .shippingAddress(c.getShippingAddress())
                .shippingLandmark(c.getShippingLandmark())
                .shippingCity(c.getShippingCity())
                .shippingState(c.getShippingState())
                .shippingZipcode(c.getShippingZipcode())
                .phone(c.getPhone())
                .email(c.getEmail())
                .mobileNo(c.getMobileNo())
                .faxNo(c.getFaxNo())
                .notes(c.getNotes())
                .build();
    }
}
