
package com.mycompany.ejemploclasemavenpoo.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderItem 
{
    private int quantity;
    private double price;
    private Product product;
    
    public double subTotal()
    {
        return quantity*price;
    }
    
}
