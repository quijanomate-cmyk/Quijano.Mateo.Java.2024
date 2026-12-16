/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Persistencia;

import Entidades.Producto;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;
import Entidades.Alimento;
import Entidades.Tecnologico;
import Entidades.Limpieza;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;
import Entidades.EstadoProducto;
import java.io.BufferedReader;
import java.io.FileReader;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

public class PersistenciaProductos {
    
    public void guardar(List<Producto> productos, String ruta) throws IOException {
        
        try(ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(ruta))){
            
            salida.writeObject(productos);
            
        }
        
    }
    
    @SuppressWarnings("unchecked")
    public List<Producto> cargar(String ruta) throws IOException, ClassNotFoundException {

        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(ruta))) {

            return (List<Producto>) entrada.readObject();
        }
    }
    
    public void guardarCSV(List<Producto> productos, String ruta) throws IOException {

        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(ruta))) {

            escritor.write("tipo;codigo;nombre;precio;stock;estado;"
                    + "diasParaVencer;requiereRefrigeracion;"
                    + "consumo;garantiaMeses;contenidoMl;tipoSuperficie");

            escritor.newLine();

            for (Producto producto : productos) {

                String dias = "";
                String refrigeracion = "";
                String consumo = "";
                String garantia = "";
                String contenido = "";
                String superficie = "";

                if (producto instanceof Alimento) {

                    Alimento alimento = (Alimento) producto;

                    dias = String.valueOf(alimento.getDiasParaVencer());
                    refrigeracion = String.valueOf(alimento.isRequiereRefrigeracion());
                }

                if (producto instanceof Tecnologico) {

                    Tecnologico tecnologico = (Tecnologico) producto;

                    consumo = String.valueOf(tecnologico.getConsumo());
                    garantia = String.valueOf(tecnologico.getGarantiaMeses());
                }

                if (producto instanceof Limpieza) {

                    Limpieza limpieza = (Limpieza) producto;

                    contenido = String.valueOf(limpieza.getContenidoMl());
                    superficie = limpieza.getTipoSuperficie();
                }

                String linea = producto.obtenerCategoria() + ";"
                        + producto.getCodigo() + ";"
                        + producto.getNombre() + ";"
                        + producto.getPrecio() + ";"
                        + producto.getStock() + ";"
                        + producto.getEstado() + ";"
                        + dias + ";"
                        + refrigeracion + ";"
                        + consumo + ";"
                        + garantia + ";"
                        + contenido + ";"
                        + superficie;

                escritor.write(linea);
                escritor.newLine();
            }
        }
    }
    
    public List<Producto> cargarCSV(String ruta) throws IOException {

        List<Producto> productos = new ArrayList<>();

        try (BufferedReader lector = new BufferedReader(new FileReader(ruta))) {

            // Saltamos el encabezado
            lector.readLine();

            String linea;

            while ((linea = lector.readLine()) != null) {

                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] datos = linea.split(";", -1);

                if (datos.length != 12) {
                    throw new IOException("Fila CSV invalida: " + linea);
                }

                String tipo = datos[0];

                int codigo = Integer.parseInt(datos[1]);
                String nombre = datos[2];
                double precio = Double.parseDouble(datos[3]);
                int stock = Integer.parseInt(datos[4]);
                EstadoProducto estado = EstadoProducto.valueOf(datos[5]);

                if (tipo.equals("Alimento")) {

                    int dias = Integer.parseInt(datos[6]);
                    boolean refrigeracion = Boolean.parseBoolean(datos[7]);

                    productos.add(new Alimento(codigo, nombre, precio, stock, estado, dias, refrigeracion));

                } else if (tipo.equals("Tecnologico")) {

                    double consumo = Double.parseDouble(datos[8]);
                    int garantia = Integer.parseInt(datos[9]);

                    productos.add(new Tecnologico(codigo, nombre, precio, stock, estado, consumo, garantia));

                } else if (tipo.equals("Limpieza")) {

                    double contenido = Double.parseDouble(datos[10]);
                    String superficie = datos[11];

                    productos.add(new Limpieza(codigo, nombre, precio, stock, estado, contenido, superficie));

                } else {
                    throw new IOException("Tipo de producto desconocido: " + tipo);
                }
            }
        }

        return productos;
    }
    
    // Archivo JSON
    
    public void guardarJSON(List<Producto> productos, String ruta) throws IOException {

        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        JsonArray arreglo = new JsonArray();

        for (Producto producto : productos) {

            JsonObject objeto = new JsonObject();

            objeto.addProperty("tipo", producto.obtenerCategoria());
            objeto.addProperty("codigo", producto.getCodigo());
            objeto.addProperty("nombre", producto.getNombre());
            objeto.addProperty("precio", producto.getPrecio());
            objeto.addProperty("stock", producto.getStock());
            objeto.addProperty("estado", producto.getEstado().name());

            if (producto instanceof Alimento) {

                Alimento alimento = (Alimento) producto;

                objeto.addProperty("diasParaVencer", alimento.getDiasParaVencer());

                objeto.addProperty("requiereRefrigeracion", alimento.isRequiereRefrigeracion());
            }

            if (producto instanceof Tecnologico) {

                Tecnologico tecnologico = (Tecnologico) producto;

                objeto.addProperty("consumo", tecnologico.getConsumo());

                objeto.addProperty("garantiaMeses", tecnologico.getGarantiaMeses());
            }

            if (producto instanceof Limpieza) {

                Limpieza limpieza = (Limpieza) producto;

                objeto.addProperty("contenidoMl", limpieza.getContenidoMl());

                objeto.addProperty("tipoSuperficie", limpieza.getTipoSuperficie());
            }

            arreglo.add(objeto);
        }

        try (FileWriter escritor = new FileWriter(ruta)) {
            gson.toJson(arreglo, escritor);
        }
    }
    
    
    public List<Producto> cargarJSON(String ruta) throws IOException {

        List<Producto> productos = new ArrayList<>();

        try (FileReader lector = new FileReader(ruta)) {

            JsonArray arreglo = JsonParser.parseReader(lector).getAsJsonArray();

            for (JsonElement elemento : arreglo) {

                JsonObject objeto = elemento.getAsJsonObject();

                String tipo = objeto.get("tipo").getAsString();

                int codigo = objeto.get("codigo").getAsInt();
                String nombre = objeto.get("nombre").getAsString();
                double precio = objeto.get("precio").getAsDouble();
                int stock = objeto.get("stock").getAsInt();

                EstadoProducto estado = EstadoProducto.valueOf(
                        objeto.get("estado").getAsString()
                );

                if (tipo.equals("Alimento")) {

                    int dias = objeto.get("diasParaVencer").getAsInt();

                    boolean refrigeracion = objeto
                            .get("requiereRefrigeracion").getAsBoolean();

                    productos.add(new Alimento(
                            codigo, nombre, precio, stock, estado,
                            dias, refrigeracion));

                } else if (tipo.equals("Tecnologico")) {

                    double consumo = objeto.get("consumo").getAsDouble();

                    int garantia = objeto.get("garantiaMeses").getAsInt();

                    productos.add(new Tecnologico(
                            codigo, nombre, precio, stock, estado,
                            consumo, garantia));

                } else if (tipo.equals("Limpieza")) {

                    double contenido = objeto.get("contenidoMl").getAsDouble();

                    String superficie = objeto
                            .get("tipoSuperficie").getAsString();

                    productos.add(new Limpieza(
                            codigo, nombre, precio, stock, estado,
                            contenido, superficie));

                } else {
                    throw new IOException("Tipo de producto desconocido: " + tipo);
                }
            }
        }

        return productos;
    }
    
    public void exportarTXT(List<Producto> productos, String ruta) throws IOException {

        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(ruta))) {

            escritor.write("====================================");
            escritor.newLine();

            escritor.write("       REPORTE DE PRODUCTOS");
            escritor.newLine();

            escritor.write("====================================");
            escritor.newLine();

            escritor.write("Cantidad de productos: " + productos.size());
            escritor.newLine();

            escritor.newLine();

            for (Producto producto : productos) {

                escritor.write("Codigo: " + producto.getCodigo());
                escritor.newLine();

                escritor.write("Nombre: " + producto.getNombre());
                escritor.newLine();

                escritor.write("Categoria: " + producto.obtenerCategoria());
                escritor.newLine();

                escritor.write("Precio: $" + producto.getPrecio());
                escritor.newLine();

                escritor.write("Stock: " + producto.getStock());
                escritor.newLine();

                escritor.write("Estado: " + producto.getEstado());
                escritor.newLine();

                if (producto instanceof Alimento) {

                    Alimento alimento = (Alimento) producto;

                    escritor.write("Dias para vencer: " + alimento.getDiasParaVencer());
                    escritor.newLine();

                    escritor.write("Requiere refrigeracion: " + alimento.isRequiereRefrigeracion());
                    escritor.newLine();
                }

                if (producto instanceof Tecnologico) {

                    Tecnologico tecnologico = (Tecnologico) producto;

                    escritor.write("Consumo: " + tecnologico.getConsumo());
                    escritor.newLine();

                    escritor.write("Garantia: " + tecnologico.getGarantiaMeses() + " meses");
                    escritor.newLine();
                }

                if (producto instanceof Limpieza) {

                    Limpieza limpieza = (Limpieza) producto;

                    escritor.write("Contenido: " + limpieza.getContenidoMl() + " ml");
                    escritor.newLine();

                    escritor.write("Tipo de superficie: " + limpieza.getTipoSuperficie());
                    escritor.newLine();
                }

                escritor.write("------------------------------------");
                escritor.newLine();
            }
        }
    }
    
    
}
