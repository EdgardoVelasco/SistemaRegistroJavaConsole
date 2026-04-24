package sistemaregistro;

import java.time.LocalDateTime;

/**
 *
 * @author egar2
 */
public class Celular extends Producto{

    public Celular(String marca, double precio, String capacidad, int stock, LocalDateTime fechaRegistro) {
        super(marca, precio, capacidad, stock, fechaRegistro);
    }
    
    
    public Celular(){super(); }
    
}
