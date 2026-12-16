/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import Interfaces.Descontable;


public class Limpieza extends Producto implements Descontable{
    
    private double contenidoMl;
    private String tipoSuperficie;

    public Limpieza(int codigo, String nombre, double precio, int stock, EstadoProducto estado, double contenidoMl, String tipoSuperficie ) {
        super(codigo, nombre, precio, stock, estado);
        
        if(contenidoMl <= 0 || tipoSuperficie == null || tipoSuperficie.trim().isEmpty()){
            throw new IllegalArgumentException("Dato Invalido");   
        }
        
        this.contenidoMl = contenidoMl;
        this.tipoSuperficie = tipoSuperficie;
    }
    
    public Limpieza(int codigo, String nombre, double precio, int stock, double contenidoMl, String tipoSuperficie){
        
        this(codigo, nombre, precio, stock, EstadoProducto.DISPONIBLE, contenidoMl, tipoSuperficie);
        
    }
    
    public Limpieza(int codigo, String nombre, double precio, double contenidoMl, String tipoSuperficie){
        
        this(codigo, nombre, precio, 0, EstadoProducto.DISPONIBLE, contenidoMl, tipoSuperficie);
    }
    
    @Override
    public String obtenerCategoria() {
        return "Limpieza";
    }

    @Override
    public void aplicarDescuento(double porcentaje) {

        if (porcentaje <= 0 || porcentaje >= 100) {
            throw new IllegalArgumentException("Descuento invalido");
        }

        double nuevoPrecio = getPrecio()
                - (getPrecio() * porcentaje / 100);

        actualizarPrecio(nuevoPrecio);
    }

    public double getContenidoMl() {
        return contenidoMl;
    }

    public String getTipoSuperficie() {
        return tipoSuperficie;
    }
    
    
    
        
}
