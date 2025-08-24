/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pvh.controllers.api;

import com.pvh.dto.AccountDTO;
import com.pvh.dto.CustomerDTO;
import com.pvh.pojo.Customer;
import com.pvh.services.CustomerService;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author admin
 */
@RestController
@RequestMapping("/api")
public class ApiCustomerController {

    @Autowired
    private CustomerService customerService;

    // Lấy danh sách có thể có filter qua query param
    @GetMapping("/customers")
    public ResponseEntity<List<Customer>> getCustomers(@RequestParam Map<String, String> params) {
        List<Customer> customers = params.isEmpty()
                ? customerService.getAllCustomers()
                : customerService.getCustomers(params);
        return ResponseEntity.ok(customers);
    }

    // Lấy toàn bộ khách hàng (không filter)
    @GetMapping("/customers-all")
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    // Lấy 1 khách hàng theo ID
    @GetMapping("/customer/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Integer id) { 
        Customer customer = customerService.getCustomerById(id);
        if (customer != null) {
            return ResponseEntity.ok(customer);
        }
        return ResponseEntity.notFound().build();
    }

    // Cập nhật khách hàng (PUT)
    @PutMapping("/customer/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Integer id, @RequestBody Customer customer) {
        customer.setId(id);
        Customer updated = customerService.addOrUpdateCustomer(customer);
        return ResponseEntity.ok(updated);
    }

    // Xóa khách hàng theo ID
    @DeleteMapping("/customer/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Integer id) {
        boolean deleted = customerService.deleteCustomer(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    // Đăng ký khách hàng mới
    @PostMapping("/register-customer")
    public ResponseEntity<?> register(
            @ModelAttribute Customer customer,
            @RequestPart(value = "image", required = false) MultipartFile file) {
        if (file != null) {
            customer.setFile(file);
        }
        customer.setId(null); // ép buộc tạo mới
        Customer saved = customerService.addOrUpdateCustomer(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(new CustomerDTO(saved));
    }
}
