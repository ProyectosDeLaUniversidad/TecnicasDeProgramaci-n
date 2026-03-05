
package com.mycompany.ejemploclasemavenpoo.model;
import lombok.AllArgsConstructor;
import lombok.Data;
import com.mycompany.ejemploclasemavenpoo.enums.OrderStatus;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
public class Order 
{
    private LocalDate orderDate;
    private OrderStatus status;
    private Cliente client;
    private List<OrderItem> items= new ArrayList<>();
    
    public void addItem(OrderItem item)
    {
        items.add(item);
    }
    
    public void removeItem(OrderItem item)
    {
        items.remove(item);
    }
    
    public double total()
    {
        double suma=0.0;
        for(OrderItem it:items)
        {
            suma +=it.subTotal();
        }
        return suma;
    }
    
    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("Fecha de orden: ");
        sb.append(orderDate + "\n");
        sb.append("Estado de la orden: ");
        sb.append(status + "\n");
        sb.append("Cliente: ");
        sb.append(client + "\n");
        sb.append("Items de la orden:\n");
        for (OrderItem item : items) 
        {
            sb.append(item + "\n");
        }
        sb.append("Total price: $");
        sb.append(String.format("%.2f", total()));
        return sb.toString();
    }

}
