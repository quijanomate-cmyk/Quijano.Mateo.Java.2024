/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interfaces;

import java.util.List;


public interface OperadoresCRUD<T> {
    
    void agregar(T elemento);

    T buscarPorId(int id);

    boolean modificar(int id, T elemento);

    boolean eliminar(int id);

    List<T> listar();
}
