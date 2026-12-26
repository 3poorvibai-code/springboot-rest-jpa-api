package in.rabtech.api.service;

import in.rabtech.api.entity.Customer;
import in.rabtech.api.entity.PurchaseOrder;
import in.rabtech.api.exception.ResourceNotFoundException;
import in.rabtech.api.repository.CustomerRepository;
import in.rabtech.api.repository.PurchaseOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class PurchaseOrderService {
    private final PurchaseOrderRepository orders;
    private final CustomerRepository customers;
    public PurchaseOrderService(PurchaseOrderRepository orders, CustomerRepository customers) {
        this.orders = orders; this.customers = customers;
    }

    @Transactional(readOnly = true)
    public List<PurchaseOrder> findAll() { return orders.findAll(); }

    @Transactional(readOnly = true)
    public PurchaseOrder findById(Long id) {
        return orders.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found: " + id));
    }

    public PurchaseOrder create(Long customerId, PurchaseOrder input) {
        Customer customer = customers.findById(customerId)
            .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + customerId));
        input.setCustomer(customer);
        return orders.save(input);
    }

    public PurchaseOrder update(Long id, PurchaseOrder input) {
        PurchaseOrder existing = findById(id);
        existing.setDescription(input.getDescription());
        existing.setAmount(input.getAmount());
        return orders.save(existing);
    }

    public void delete(Long id) { orders.delete(findById(id)); }
}
