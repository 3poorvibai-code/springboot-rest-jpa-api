package in.rabtech.api.service;

import in.rabtech.api.entity.Customer;
import in.rabtech.api.exception.ResourceNotFoundException;
import in.rabtech.api.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class CustomerService {
    private final CustomerRepository repository;
    public CustomerService(CustomerRepository repository) { this.repository = repository; }

    @Transactional(readOnly = true)
    public List<Customer> findAll() { return repository.findAll(); }

    @Transactional(readOnly = true)
    public Customer findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id));
    }

    public Customer create(Customer customer) { return repository.save(customer); }

    public Customer update(Long id, Customer input) {
        Customer existing = findById(id);
        existing.setName(input.getName());
        existing.setEmail(input.getEmail());
        return repository.save(existing);
    }

    public void delete(Long id) { repository.delete(findById(id)); }

    @Transactional(readOnly = true)
    public List<Customer> search(String keyword) { return repository.searchByName(keyword); }
}
