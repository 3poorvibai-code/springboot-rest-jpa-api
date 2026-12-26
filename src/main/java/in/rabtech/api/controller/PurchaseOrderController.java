package in.rabtech.api.controller;

import in.rabtech.api.entity.PurchaseOrder;
import in.rabtech.api.service.PurchaseOrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class PurchaseOrderController {
    private final PurchaseOrderService service;
    public PurchaseOrderController(PurchaseOrderService service) { this.service = service; }

    @GetMapping public List<PurchaseOrder> getAll() { return service.findAll(); }
    @GetMapping("/{id}") public PurchaseOrder getById(@PathVariable Long id) { return service.findById(id); }
    @PostMapping("/customer/{customerId}") @ResponseStatus(HttpStatus.CREATED)
    public PurchaseOrder create(@PathVariable Long customerId, @Valid @RequestBody PurchaseOrder order) {
        return service.create(customerId, order);
    }
    @PutMapping("/{id}") public PurchaseOrder update(@PathVariable Long id, @Valid @RequestBody PurchaseOrder order) {
        return service.update(id, order);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
