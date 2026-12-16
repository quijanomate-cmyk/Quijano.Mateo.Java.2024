/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package comparadores;

import Entidades.Producto;
import java.util.Comparator;

public class ComparadorPorStock implements Comparator<Producto> {
    
    @Override
    public int compare(Producto p1, Producto p2){
        
        return Integer.compare(p1.getStock(), p2.getStock());
        
    }
    
    
}
