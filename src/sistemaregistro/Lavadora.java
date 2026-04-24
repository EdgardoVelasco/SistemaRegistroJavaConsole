
package sistemaregistro;

import java.time.LocalDateTime;


public class Lavadora extends Producto{

    public Lavadora(String marca, double precio, String capacidad, int stock, LocalDateTime fechaRegistro) {
        super(marca, precio, capacidad, stock, fechaRegistro);
    }
    public Lavadora(){
      super();
    }
    
    
    
}
