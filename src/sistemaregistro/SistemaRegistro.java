
package sistemaregistro;

import java.util.ArrayList;


public class SistemaRegistro {

    public static void main(String[] args) {
        Almacen a1=new Almacen(new ArrayList<>());
        Utility util=new Utility();
        
        int opc=0;
        
        do{
            System.out.println("-*-*-*-*-*Sistema Registro -*-*-*-*-*");
            System.out.println("1. Registrar Producto");
            System.out.println("2. Mostrar Producto");
            System.out.println("4. Salir");
            opc=util.getEntero("Selecciona opción: ");
            
            switch(opc){
                case 1:
                    System.out.println("-*-*-*Datos Producto-*-*-*");
                    System.out.println("1. Lavadora");
                    System.out.println("2. Computadora");
                    System.out.println("3. Celular");
                    int opc2=util.getEntero("Selecciona opción: ");
                    switch(opc2){
                        case 1:
                            System.out.println("Registro lavadora!!!!");
                            Producto lav1=new Lavadora();
                            lav1=util.getCommonData(lav1);
                            a1.insertProducto(lav1);
                            break;
                            
                        case 2:
                            System.out.println("Computadora!!!!");
                            Producto compu=new Computadora();
                            compu=util.getCommonData(compu);
                            Computadora c=(Computadora)compu;
                           
                            String cpu=util.getCadena("Escribe cpu: ");
                            String ram=util.getCadena("Escribe ram: ");
                            c.setCpu(cpu);
                            c.setRam(ram);
                            
                            a1.insertProducto(c);
                            break;
                            
                        case 3:
                            System.out.println("Celular!!!!");
                            Producto celu=new Celular();
                            celu=util.getCommonData(celu);
                            a1.insertProducto(celu);
                            break;
                            
                        default:
                            System.out.println("No existe opción!!!!");
                            
                    }
                    break;
                    
                case 2: 
                    System.out.println("-*-*-*Mostrar Productos-*-*-*-*");
                    a1.mostrarProductos();
                    break;
            
            }
            
        
        }while(opc!=4);

    }
    
}
