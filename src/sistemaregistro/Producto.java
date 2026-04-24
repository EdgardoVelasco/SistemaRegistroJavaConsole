/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaregistro;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 *
 * @author egar2
 */
public abstract class Producto {
    private String marca;
    private double precio;
    private String capacidad;
    private int stock;
    private LocalDateTime fechaRegistro;

    public Producto(String marca, double precio, String capacidad, int stock, LocalDateTime fechaRegistro) {
        this.marca = marca;
        this.precio = precio;
        this.capacidad = capacidad;
        this.stock = stock;
        this.fechaRegistro = fechaRegistro;
    }
    
    public Producto(){}

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(String capacidad) {
        this.capacidad = capacidad;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    public void imprimirInformacion(){
        DateTimeFormatter formato=DateTimeFormatter
                .ofPattern("EEEE dd MMMM yyyy hh:mm a", Locale.forLanguageTag("es"));
        System.out.println("-*-*-*-*-*Producto-*-*-*-*-*");
        System.out.println("Marca: "+marca);
        System.out.println("Precio: "+precio);
        System.out.println("Capacidad: "+capacidad);
        System.out.println("Stock: "+stock);
        System.out.println("Fecha registro: "+fechaRegistro.format(formato));
        
    }
    
}
