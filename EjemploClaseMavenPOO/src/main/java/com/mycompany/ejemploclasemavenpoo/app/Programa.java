
package com.mycompany.ejemploclasemavenpoo.app;
import com.mycompany.ejemploclasemavenpoo.enums.OrderStatus;
import com.mycompany.ejemploclasemavenpoo.model.Cliente;
import com.mycompany.ejemploclasemavenpoo.model.Order;
import com.mycompany.ejemploclasemavenpoo.model.OrderItem;
import com.mycompany.ejemploclasemavenpoo.model.Product;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Programa {

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite los datos del cliente: ");
        System.out.println("Nombre: ");
        String nombre = sc.nextLine();
        System.out.println("Email: ");
        String email = sc.nextLine();
        System.out.println("Birth date (YYYY-MM-DD): "); //ISODate
        String fechaNacimientoString = sc.nextLine();
        LocalDate fechaNacimiento = LocalDate.parse(fechaNacimientoString);
        
        Cliente client = new Cliente(nombre, email, fechaNacimiento);
        
        System.out.println("Digite los datos de la orden: ");
        System.out.println("Estado: ");
        
        OrderStatus estado = OrderStatus.valueOf(sc.next());
        
        Order orden = new Order(LocalDate.now(),estado,client,new ArrayList<>());
        
        System.out.println("¿Cuantos articulos a este pedido? ");
        int numItems = sc.nextInt();
        for(int i=1;i<=numItems;i++)
        {
            System.out.println("Digite #"+i+" dato del item");
            System.out.print("Nombre del producto: ");
            sc.nextLine();
            String nombreProducto =sc.nextLine();
            System.out.print("Precio del producto: ");
            double precioProducto=sc.nextDouble();
            System.out.print("Cantidad de productos: ");
            int cantidadProductos = sc.nextInt();
             
            Product product = new Product(nombreProducto,precioProducto);
            OrderItem orderItem = new OrderItem(cantidadProductos,precioProducto,product);
            orden.addItem(orderItem);
        }
        System.out.println("Resumen de la orden: ");
        System.out.println(orden);
        sc.close();
    }
    
}
