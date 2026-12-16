/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Gestion;


import Entidades.EstadoProducto;
import Entidades.Producto;
import Interfaces.OperadoresCRUD;
import java.util.ArrayList;
import java.util.List;
import Iteradores.ProductoIterator;
import java.util.Collections;
import comparadores.ComparadorPorNombre;
import comparadores.ComparadorPorStock;
import Persistencia.PersistenciaProductos;
import java.io.IOException;
import Excepciones.ProductoDuplicadoException;
import Excepciones.ProductoNoEncontradoException;

public class GestionProductos implements OperadoresCRUD<Producto> {
    
    private List<Producto> productos = new ArrayList<>();
    private PersistenciaProductos persistencia = new PersistenciaProductos();
    
    @Override
    public void agregar(Producto elemento){
        
        if(buscarPorId(elemento.getCodigo()) != null){
            
            throw new ProductoDuplicadoException("Ya existe un producto con este codigo: " + elemento.getCodigo());
        }
        
        productos.add(elemento);
    }
    
    @Override
    public Producto buscarPorId(int id) {

        for (Producto producto : productos) {

            if (producto.getCodigo() == id) {
                return producto;
            }
        }

        return null;
    }
    
    
    @Override
    public boolean modificar(int id, Producto elemento) {

        Producto productoEncontrado = buscarPorId(id);

        if (productoEncontrado == null) {
            
            throw new ProductoNoEncontradoException("No existe un producto con el codigo: " + id);
            
        }

        int posicion = productos.indexOf(productoEncontrado);

        productos.set(posicion, elemento);

        return true;

    }
    
    @Override
    public boolean eliminar(int id) {

        Producto productoEncontrado = buscarPorId(id);

        if (productoEncontrado == null) {
            
            throw new ProductoNoEncontradoException("No existe un producto con el codigo: " + id);
            
        }
        
        
        productos.remove(productoEncontrado);
        
        return true;
 
    }
    
    
    @Override
    public List<Producto> listar() {
        return productos;
    }
    
    public ProductoIterator iterator() {
        return new ProductoIterator(productos);
    }
    
    public void ordenarPorPrecio() { // no crea otra lista, solamente modifica el orden de la lista;  
        Collections.sort(productos); // como producto implementa Comparable, java ya sabe que debe utilizar el metodo "compareTo"
    }
    
    public void ordenarPorNombre(){
        Collections.sort(productos, new ComparadorPorNombre());
    }
    
    public void ordenarPorStock(){
        Collections.sort(productos, new ComparadorPorStock());
        
    }
    
    public List<Producto> filtrarPorEstado(EstadoProducto estado) {

        List<Producto> resultado = new ArrayList<>();

        for (Producto producto : productos) {
            if (producto.getEstado() == estado) {
                resultado.add(producto);
            }
        }

        return resultado;
    }
    
    public List<Producto> filtrarPorPrecio(List<? extends Producto> lista, double precioMaximo) {
        
        List<Producto> resultado = new ArrayList<>();
        
        for(Producto producto : lista){
            
            if(producto.getPrecio() <= precioMaximo){
                
                resultado.add(producto);
                
            }
            
        }
        
        return resultado;
        
    }
    
    public void copiarProductos(List<? super Producto> destino) {

        destino.addAll(productos);
    }
    
    
    
    public void guardarProductos(String ruta) throws IOException {
        persistencia.guardar(productos, ruta);
    }

    
    
    
    public void cargarProductos(String ruta) throws IOException, ClassNotFoundException {

        productos = persistencia.cargar(ruta); // guarda en binario
    }
    
    
    
    public void guardarCSV(String ruta) throws IOException {
        persistencia.guardarCSV(productos, ruta);// guarda en CSV
    }
    
    public void cargarCSV(String ruta) throws IOException {
        productos = persistencia.cargarCSV(ruta);
    }
    
    public void guardarJSON(String ruta) throws IOException {
        persistencia.guardarJSON(productos, ruta);
    }
    
    public void cargarJSON(String ruta) throws IOException {
        productos = persistencia.cargarJSON(ruta);
    }
    
    public void exportarProductosPorEstadoTXT(EstadoProducto estado, String ruta) throws IOException {

        List<Producto> productosFiltrados = filtrarPorEstado(estado);

        persistencia.exportarTXT(productosFiltrados, ruta);
    }
    
}
