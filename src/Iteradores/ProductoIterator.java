/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Iteradores;

import Entidades.EstadoProducto;
import Entidades.Producto;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.function.Consumer;


public class ProductoIterator implements Iterator<Producto>{
    
    private List<Producto> productos;
    private int posicion;
    
    public ProductoIterator(List<Producto> productos ){
        this.productos = productos;
        this.posicion= 0;
    }
    
    @Override
    public boolean hasNext() {
        return posicion < productos.size();
    }

    @Override
    public Producto next() {
        
        if(!hasNext()){
            throw new NoSuchElementException();
        }
        
        return productos.get(posicion++);
    }
    
    
    public List<Producto> filtrarPorEstado(EstadoProducto estado) {
        
        List<Producto> resultado = new ArrayList<>();
        
        for(Producto producto : productos) {
            
            if(producto.getEstado() == estado){
                
                resultado.add(producto);
                
            }
            
        }
       return resultado; 
    }
    
    public void modificarTodos(Consumer<Producto> modificacion) {
        for (Producto producto : productos) {
            modificacion.accept(producto);
        }
    }
    
    
    
}
