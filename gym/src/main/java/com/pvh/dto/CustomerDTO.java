package com.pvh.dto;

import com.pvh.pojo.Customer;
import java.util.Date;
import com.pvh.dto.AccountDTO;

/**
 * DTO cho Customer kế thừa từ AccountDTO
 */
public class CustomerDTO extends AccountDTO {

    private Date expiryDate;

    // Constructor từ entity Customer
    public CustomerDTO(Customer customer) {
        super(customer); // Gọi constructor AccountDTO(Account acc)
        if (customer != null) {
            this.expiryDate = customer.getExpiryDate();
        }
    }

    // Getter & Setter
    public Date getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }
}
