package sistemaregistro;

import java.util.ArrayList;

/**
 *
 * @author egar2
 */
public class Almacen  implements IFuncion{
    private ArrayList<Producto> productos;

    public Almacen(ArrayList<Producto> productos) {
        this.productos = productos;
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public void setProductos(ArrayList<Producto> productos) {
        this.productos = productos;
    }

    @Override
    public boolean insertProducto(Producto pr) {
        if(productos.add(pr)){
            System.out.println("Producto insertado!");
            return true;
        }else{
            System.out.println("Error al insertar!!!");
            return false;
        }
        
    }

    @Override
    public void mostrarProductos() {
        System.out.println("-*-*-*Productos de Almacen-*-*-*-*");  
        for(Producto tmp: productos){
            tmp.imprimirInformacion();
            System.out.println();
        }
        System.out.println("-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*");
    }

    @Override
    public boolean eliminarProducto(String marca) {
        
        Producto buscar=null;
        
        for(Producto tmp:productos){
            if(tmp.getMarca().equals(marca)){
                buscar=tmp;
                break;
            }
        }
        
        if(buscar!=null){
            productos.remove(buscar);
            System.out.println("Eliminado!!!!");
            return true;
        }else{
            System.out.println("Producto no existe!!!!");
            return false;
        }


    }

    @Override
    public Producto buscarProducto(String marca) {
        Producto buscar=null;
        
        for(Producto tmp:productos){
            if(tmp.getMarca().equals(marca)){
                buscar=tmp;
                break;
            }
        }
        if(buscar!=null){
            buscar.imprimirInformacion();
            return buscar;
        }else{
            System.out.println("Producto no  existe");
            return null;
        }
    }
    
    
    
    
    
    
}
