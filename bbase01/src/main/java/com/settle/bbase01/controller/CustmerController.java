package com.settle.bbase01.controller;


import com.settle.bbase01.service.CustomerService;
import com.settle.bbase01.vo.CustomerVo;
import com.settle.bbase01.dto.CustomerDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class CustmerController {
        
    private final CustomerService customerService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getCustomers(
        @RequestParam(required = false) String name,
        @RequestParam(defaultValue = "1") int page,
        @RequestParam(defaultValue = "5") int size
        ) {
            int offset = (page - 1) * size;
            Map<String, Object> params = new java.util.HashMap<>();
            if (name != null && !name.isEmpty()) {
                params.put("name", name);
            }
            params.put("offset", offset);
            params.put("limit", size);

            Map<String, Object> result = customerService.getCustomers(params);
            return ResponseEntity.ok(result);
    }
    @GetMapping("/all")
    public ResponseEntity<List<CustomerDto>> getAllCustomers() {
        List<CustomerDto> customers = customerService.getAllCustomers();
        return ResponseEntity.ok(customers);
    }
    @PostMapping
    public ResponseEntity<Void> createCustomer(@RequestBody CustomerVo customerVo) {
        customerService.createCustomer(customerVo);
        return ResponseEntity.ok().build();
    }
    @PutMapping
    public ResponseEntity<Void> modifyCustomer(@RequestBody CustomerVo customerVo) {
        customerService.modifyCustomer(customerVo);
        return ResponseEntity.ok().build();
    }
    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> removeCustomer(@PathVariable String customerId) {
        customerService.removeCustomer(customerId);
        return ResponseEntity.ok().build();
    }

}
