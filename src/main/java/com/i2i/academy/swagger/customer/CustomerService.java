package com.i2i.academy.swagger.customer;

import com.i2i.academy.swagger.error.ConflictException;
import com.i2i.academy.swagger.error.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CustomerService {

    private final CustomerRepository repository;
    private final CustomerMapper mapper;

    public CustomerService(CustomerRepository repository, CustomerMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public CustomerResponse create(CustomerRequest request) {
        ensureEmailIsAvailable(request.email(), null);
        Customer savedCustomer = repository.save(mapper.toEntity(request));
        return mapper.toResponse(savedCustomer);
    }

    public CustomerResponse getById(Long id) {
        return mapper.toResponse(findById(id));
    }

    public List<CustomerResponse> getAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Transactional
    public CustomerResponse update(Long id, CustomerRequest request) {
        Customer customer = findById(id);
        ensureEmailIsAvailable(request.email(), id);
        customer.update(request.firstName(), request.lastName(), request.email(), request.phone());
        return mapper.toResponse(repository.save(customer));
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(findById(id));
    }

    private Customer findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
    }

    private void ensureEmailIsAvailable(String email, Long currentCustomerId) {
        boolean exists = currentCustomerId == null
                ? repository.existsByEmailIgnoreCase(email)
                : repository.existsByEmailIgnoreCaseAndIdNot(email, currentCustomerId);

        if (exists) {
            throw new ConflictException("Email is already in use: " + email);
        }
    }
}
