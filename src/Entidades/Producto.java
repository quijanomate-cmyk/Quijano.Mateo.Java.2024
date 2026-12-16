/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;
import java.io.Serializable;

public abstract class Producto implements Comparable<Producto>, Serializable{
    private static final long serialVersionUID = 1L;
    
    private int codigo;
    private String nombre;
    private double precio;
    private int stock;
    private EstadoProducto estado;

    public Producto(int codigo, String nombre, double precio, int stock, EstadoProducto estado) {
        
        if(codigo <= 0){
            throw new IllegalArgumentException("Codigo invalido");
        }
        
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("Nombre Invalido");
        }
        
        if(precio<= 0){
            throw new IllegalArgumentException("Precio Invalido");
        }
        
        if(stock < 0){
            throw new IllegalArgumentException("Stock Invalido");
        }
        if(estado == null){
            throw new IllegalArgumentException("Estado Invalido");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.estado = estado;
    }
    
     public Producto(int codigo, String nombre, double precio,
                    int stock) {

        this(codigo, nombre, precio, stock, EstadoProducto.DISPONIBLE);
    }

    // Tercera sobrecarga elegida
    public Producto(int codigo, String nombre, double precio) {

        this(codigo, nombre, precio, 0, EstadoProducto.DISPONIBLE);
    }
    
    public void actualizarPrecio(double nuevoPrecio) {

        if (nuevoPrecio <= 0) {
            throw new IllegalArgumentException("Precio invalido");
        }

        this.precio = nuevoPrecio;
    }

    // Comportamiento 2
    public void agregarStock(int cantidad) {

        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad invalida");
        }

        this.stock += cantidad;

        if (estado == EstadoProducto.AGOTADO) {
            estado = EstadoProducto.DISPONIBLE;
        }
    }

    // Comportamiento 3
    public double calcularValorStock() {

        return precio * stock;
    }

    // Cambio de estado utilizando un enum como parametro
    public void cambiarEstado(EstadoProducto nuevoEstado) {

        if (nuevoEstado == null) {
            throw new IllegalArgumentException("Estado invalido");
        }

        this.estado = nuevoEstado;
    }

    // Getters
    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public EstadoProducto getEstado() {
        return estado;
    }

    // Metodo abstracto
    public abstract String obtenerCategoria();
    
    
    @Override
    public int compareTo(Producto otro) {
        return Double.compare(this.precio, otro.precio);
    }
    
    
    
    
    
}
