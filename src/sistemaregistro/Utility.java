package sistemaregistro;

import java.time.LocalDateTime;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Utility {
    
    public int getEntero(String mensaje){
        Scanner scn=new Scanner(System.in);
        try{
            System.out.print(mensaje);
            int valor=scn.nextInt();
           
            scn=null;
            return valor;
           
        }catch(InputMismatchException ex){
           
            System.out.println("Error al obtener valor");
            scn=null;
            return -1;
        }
    
    }
    public double getFlotante(String mensaje){
        Scanner scn=new Scanner(System.in);
        try{
            System.out.print(mensaje);
            double valor=scn.nextDouble();
            
          
            scn=null;
            return valor;
           
        }catch(InputMismatchException ex){
           
            System.out.println("Error al obtener valor");
        
            scn=null;
            return -1;
        }
    
    }
    
    public String getCadena(String mensaje){
        Scanner scn=new Scanner(System.in);
        try{
            System.out.print(mensaje);
            String valor=scn.nextLine();
            
            
            scn=null;
            return valor;
           
        }catch(InputMismatchException ex){
           
            System.out.println("Error al obtener valor");
          
            scn=null;
            return "";
        }
    
    }
    
    
    public Producto getCommonData(Producto pr){
        String marca=getCadena("Escribe marca: ");
        double precio=getFlotante("Escribe precio: ");
        String capacidad=getCadena("Escribe capacidad: ");
        int stock=getEntero("Escribe stock: ");
        LocalDateTime fechaRegistro=LocalDateTime.now();
        
        pr.setMarca(marca);
        pr.setCapacidad(capacidad);
        pr.setPrecio(precio);
        pr.setStock(stock);
        pr.setFechaRegistro(fechaRegistro);
        return pr;
    }
    
}
