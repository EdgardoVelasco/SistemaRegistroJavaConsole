
package sistemaregistro;

import java.time.LocalDateTime;

/**
 *
 * @author egar2
 */
public class Computadora  extends Producto{
    private String ram;
    private String cpu;

    public Computadora(String ram, String cpu, String marca, double precio, String capacidad, int stock, LocalDateTime fechaRegistro) {
        super(marca, precio, capacidad, stock, fechaRegistro);
        this.ram = ram;
        this.cpu = cpu;
    }
    
    public Computadora(){super();}

    public String getRam() {
        return ram;
    }

    public void setRam(String ram) {
        this.ram = ram;
    }

    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    @Override
    public void imprimirInformacion() {
        super.imprimirInformacion();
        System.out.println("CPU: "+cpu);
        System.out.println("RAM: "+ram);
    }
    
    
    
    
}
