
package com.mycompany.actividad3;

import java.util.ArrayList;
import java.util.Scanner;

public class Actividad3 {

    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        Cliente cliente01, cliente02, cliente03, cliente04, cliente05, cliente06, cliente07, cliente08, cliente09;
        
        cliente01 = new Cliente("Huber Arroyave","M","AXM-145","Chevrolet",2011,"09-04-2022","Luis Figo",9304195);
        cliente02 = new Cliente("Evelyn Rodriguez", "F","PUO-987","Renault",2012,"08-02-2022","Benito Bueno",890000);
        cliente03 = new Cliente("Lina Maria Martinez", "F","RET-671","Hyundai",2010,"24-07-2022","Luis Figo",100000);
        cliente04 = new Cliente("William Londoño", "M","HUR-792","Chevrolet",2014,"30-03-2022","Benito Bueno",564798);
        cliente05 = new Cliente("Carlos Urrego", "M","NAR-145","Renault",2018,"06-01-2022","Luis Figo",1567820);
        cliente06 = new Cliente("Juan Diego Montoya", "M","AZM-756","Hyundai",2015,"15-06-2022","Luis Figo",764598);
        cliente07 = new Cliente("Ana Urrego", "F", "XMJ-994","Renault",2012,"01-02-2022","Benito Bueno",201453);
        cliente08 = new Cliente("Libardo Jimenez", "M","RAE-123","Chevrolet",2011,"22-04-2022","Luis Figo",367899);
        cliente09 = new Cliente("Laura Medina", "F","QSA-684","Mazda",2010,"01-08-2022","Benito Bueno",150000);
        
        ArrayList <Cliente> clientes = new ArrayList(); 
          
        clientes.add(cliente01);
        clientes.add(cliente02);
        clientes.add(cliente03);
        clientes.add(cliente04);
        clientes.add(cliente05);
        clientes.add(cliente06);
        clientes.add(cliente07);
        clientes.add(cliente08);
        clientes.add(cliente09);
         
        int opc = menu();
        switch(opc){
            case 1 -> {
                for (int i=0; i< clientes.size();i++){
                    if (clientes.get(i).getGenero().equals("F")&& clientes.get(i).getValor()> 350000) {
                        System.out.println(clientes.get(i).getMarca());
                    }
                }
            }
            case 2 -> {
                for (int i=0; i< clientes.size();i++){
                    if ("Luis Figo".equals(clientes.get(i).getMecanico())) {
                        System.out.println(clientes.get(i).getNombre());
                    }
                }
            }
            case 3 -> {
                int cont=0;
                double porc;
                for (int i=0; i< clientes.size();i++){
                    if (clientes.get(i).getMarca().equals("Renault")&& clientes.get(i).getModelo()== 2012){
                        cont++;
                    }
                }
                porc = (double) cont/clientes.size()*100;
                System.out.println("El porcentaje de total de RENAULT modelo 2012 es: "+porc+"%");
            }

            case 4 -> {
                double may=0;
                for (int i=0; i< clientes.size();i++){
                    if (clientes.get(i).getValor()>may) {
                        may = clientes.get(i).getValor();
                        if (clientes.get(i).getValor()==may) {
                            System.out.println(clientes.get(i).darInformacion());
                        }
                    }
                }
            }
            case 5 -> {
                double menor = 999999999;
                for (int i=0; i< clientes.size();i++){
                    if (clientes.get(i).getModelo()==2010 && clientes.get(i).getGenero().equals("F")) {
                        if (clientes.get(i).getValor()<menor) {
                            menor = clientes.get(i).getValor();
                            if (clientes.get(i).getValor()==menor) {
                                System.out.println(clientes.get(i).getNombre());
                            }
                        }
                    }
                }
            }
            case 6 -> {
                double sum2 = 0;
                for (int i=0; i< clientes.size();i++){
                    if (clientes.get(i).getMecanico().equals("Benito Bueno")) {
                        sum2 += clientes.get(i).getValor();
                    }
                }
                System.out.println("Total de dinero pagado al mecanico Benito Bueno: "+sum2);
            }
            case 7 -> {
                double acumu = 0, promedi;
                for (int i=0; i< clientes.size();i++){
                    acumu +=clientes.get(i).getValor();
                }
                promedi = acumu/clientes.size();
                System.out.println("el promedio pagado de las reparaciones es: "+promedi);
            }

            case 8 -> {
                double prom, acum = 0;
                int contad = 0;
                for (int i=0; i< clientes.size();i++){
                    if (clientes.get(i).getGenero().equals("F") && clientes.get(i).getMarca().equals("Hyundai")) {
                        acum += clientes.get(i).getValor();
                        contad++;
                    }
                }
                prom = acum/contad;
                System.out.println("El promedio pagado por las mujeres con vehiculos Hyundai es: "+prom);
            }


            case 9 -> {
                int cantHom = 0, cantMuje = 0;
                for (int i=0; i< clientes.size();i++){
                    if (clientes.get(i).getGenero().equals("M")) {
                        cantHom++;    
                    }
                    else
                        cantMuje++;
                }
                System.out.println("Cantidad de hombres "+cantHom +", cantidad de mujeres "+cantMuje);
            }
            case 10 -> {
                double total = 0;
                int cant1 = 0;
                System.out.println("Digite el nombre : ");
                String aNom = lector.nextLine();
                for (int i=0; i< clientes.size();i++){
                    if(clientes.get(i).getNombre().equals(aNom)) {
                        total+=clientes.get(i).getValor();
                        cant1++;
                        System.out.println("Vehiculo: "+clientes.get(i).getMarca()+" cobro: "+clientes.get(i).getValor());
                    }
                }
                System.out.println("Cantidad de vehiculos: "+cant1 +" para un monto total de: "+total);
            }
            case 11 -> {
                int conte = 0;
                double porcent;
                for (int i=0; i< clientes.size();i++){
                    if (clientes.get(i).getValor()> 4000000) {
                        conte++;
                    }
                }
                porcent = (double) conte/clientes.size()*100;
                System.out.println("Cantidad: "+conte +" porcentaje "+porcent +" de autos con repacion con valor superior a 4 SMLV");
            }
            case 12 -> {
                System.out.println("Digite la placa: ");
                String placa = lector.nextLine();
                for (int i=0; i< clientes.size();i++){
                    if(clientes.get(i).getPlaca().equals(placa)) {
                        clientes.get(i).setValor(clientes.get(i).getValor()*0.15);
                        System.out.println("valor final a pagar: "+clientes.get(i).getValor());
                    }
                }
            }    
            case 13 -> {
                double monTotal = 0;
                System.out.println("Digite el nombre : ");
                String aNom1 = lector.nextLine();
                for (int i=0; i< clientes.size();i++){
                    if(clientes.get(i).getNombre().equals(aNom1)) {
                        monTotal+=clientes.get(i).getValor(); 
                    }
                }
                System.out.println("Monto total en reparaciones: "+monTotal);
            }
            case 14 -> {
                double menor = 999999999;
                for (int i=0; i< clientes.size();i++){
                    if (clientes.get(i).getValor()<menor) {
                        menor = clientes.get(i).getValor();                        
                    }
                }
                for (int i=0; i< clientes.size();i++){
                    if (clientes.get(i).getValor()==menor) {
                    System.out.println(clientes.get(i).darInformacion());
                    }
                }
            }
        }

    }
            
    static int menu(){
        int opcion;
        Scanner lector = new Scanner(System.in);
        
        System.out.println("\n\t ... MENÚ DE OPCIONES ...");
        System.out.println("1. Listar todos los vehiculos de las mujeres con valor de reparación mayor a 350000");
        System.out.println("2. Listar todos los clientes atendidos por Luis Figo");
        System.out.println("3. Porcentaje carros Renault modelo 2012");
        System.out.println("4. Cliente con mayor valor por reparacion");
        System.out.println("5. Nombre de la mujer con menor valor pagado por reparación en los autos modelo 2010");
        System.out.println("6. Total pagado a 'Benito Bueno'");
        System.out.println("7. Promedio pagado por reparaciones de todos los clientes");
        System.out.println("8. Promedio pagado por reparaciones de todos los clientes mujeres con vehiculos 'Hyundai'");
        System.out.println("9. Cantidad de clientes mujeres y hombres");
        System.out.println("10. Cantidad de vehiculos y el valor de esas reparaciones dado el nombre del cliente ");
        System.out.println("11. Cantidad y porcentaje de vehiculos cuyo valor es superior a 4 SMLV");
        System.out.println("12. Dada la placa de un vehiculo cambiar el valor de la reparación por el 15% del valor de sus reparaciones");
        System.out.println("13. Dado el nombre de un cliente muestre el total pagado por todas las reparaciones");
        System.out.println("14. Mostrar los datos del cliente con menor precio por reparación");
            
        do{
            System.out.print("Ingrese la opción(1 a 14): ");
            opcion = lector.nextInt();
        }
        while(opcion < 1 || opcion > 14);
        return opcion;
    }
}       

