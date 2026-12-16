/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entidades;


public class Alimento extends Producto{
    
    private int diasParaVencer;
    private boolean requiereRefrigeracion;
    
    
    // Constructor completo
    public Alimento(int codigo, String nombre, double precio, int stock, EstadoProducto estado, int diasParaVencer, boolean requiereRefrigeracion) {

        super(codigo, nombre, precio, stock, estado);

        if (diasParaVencer < 0) {
            throw new IllegalArgumentException("Dias invalidos");
        }

        this.diasParaVencer = diasParaVencer;
        this.requiereRefrigeracion = requiereRefrigeracion;
    }

    // Constructor con un parametro menos
    public Alimento(int codigo, String nombre, double precio,
                    int stock, int diasParaVencer,
                    boolean requiereRefrigeracion) {

        this(codigo, nombre, precio, stock,
                EstadoProducto.DISPONIBLE,
                diasParaVencer, requiereRefrigeracion);
    }

    // Tercera sobrecarga elegida
    public Alimento(int codigo, String nombre, double precio,
                    int diasParaVencer,
                    boolean requiereRefrigeracion) {

        this(codigo, nombre, precio, 0,
                EstadoProducto.DISPONIBLE,
                diasParaVencer, requiereRefrigeracion);
    }

    @Override
    public String obtenerCategoria() {
        return "Alimento";
    }

    public int getDiasParaVencer() {
        return diasParaVencer;
    }

    public boolean isRequiereRefrigeracion() {
        return requiereRefrigeracion;
    }
    
}
