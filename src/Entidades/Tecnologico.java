/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;

import Interfaces.Descontable;


public class Tecnologico extends Producto implements Descontable {
    
    private double consumo;
    private int garantiaMeses;

    public Tecnologico(int codigo, String nombre, double precio, int stock, EstadoProducto estado, double consumo, int garantiaMeses) {
        super(codigo, nombre, precio, stock, estado);
        
        if (consumo <= 0 || garantiaMeses < 0){
            throw new IllegalArgumentException("DatoInvalido");
        }
        
        this.consumo = consumo;
        this.garantiaMeses = garantiaMeses;    
    }
    
    
    

    public Tecnologico(int codigo, String nombre, double precio, int stock, double consumo, int garantiaMeses ) {
        
        this(codigo, nombre, precio, stock, EstadoProducto.DISPONIBLE, consumo, garantiaMeses);
    }
    
    
    
    public Tecnologico(int codigo, String nombre, double precio, double consumo, int garantiaMeses){
        
        this(codigo, nombre, precio, 0, EstadoProducto.DISPONIBLE, consumo, garantiaMeses);
    }

    
    
   @Override
    public String obtenerCategoria() {
        return "Tecnologico";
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

    public double getConsumo() {
        return consumo;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }
    
    
    
    
    
    
    
}
