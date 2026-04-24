
package sistemaregistro;

public interface IFuncion {
    boolean insertProducto(Producto pr);
    void  mostrarProductos();
    boolean eliminarProducto(String marca);
    Producto buscarProducto(String marca);
    
}
