/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import Entidades.Producto;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.scene.control.cell.PropertyValueFactory;
import Gestion.GestionProductos;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import Entidades.Alimento;
import Entidades.Tecnologico;
import Entidades.Limpieza;
import javafx.scene.control.Alert;
import java.io.File;
import java.io.IOException;
import javafx.stage.FileChooser;
import Entidades.EstadoProducto;
import javafx.scene.control.ChoiceDialog;
import Excepciones.ProductoDuplicadoException;
import Excepciones.ProductoNoEncontradoException;



public class ControladorProductos {
    
    @FXML
    private TextField txtCodigo;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtPrecio;

    @FXML
    private TextField txtStock;

    @FXML
    private ComboBox<String> cmbCategoria;

    @FXML
    private ComboBox<String> cmbFiltroCategoria;

    @FXML
    private ComboBox<String> cmbOrdenamiento;

    @FXML
    private VBox vboxAtributos;

    @FXML
    private TableView<Producto> tablaProductos;

    @FXML
    private TableColumn<Producto, Integer> colCodigo;

    @FXML
    private TableColumn<Producto, String> colNombre;

    @FXML
    private TableColumn<Producto, Double> colPrecio;

    @FXML
    private TableColumn<Producto, Integer> colStock;

    @FXML
    private TableColumn<Producto, String> colCategoria;
    
    @FXML
    private TableColumn<Producto, String> colDiasParaVencer;

    @FXML
    private TableColumn<Producto, String> colRefrigeracion;

    @FXML
    private TableColumn<Producto, String> colConsumo;

    @FXML
    private TableColumn<Producto, String> colGarantiaMeses;

    @FXML
    private TableColumn<Producto, String> colContenidoMl;

    @FXML
    private TableColumn<Producto, String> colTipoSuperficie;
    
    
    
    @FXML
    private void agregarProducto() {

        try {

            // Obtener los datos comunes
            int codigo = Integer.parseInt(txtCodigo.getText());
            String nombre = txtNombre.getText();
            double precio = Double.parseDouble(txtPrecio.getText());
            int stock = Integer.parseInt(txtStock.getText());

            String categoria = cmbCategoria.getValue();

            Producto nuevo = null;

            // Crear producto según su categoría
            if (categoria.equals("Alimento")) {

                int dias = Integer.parseInt(txtDiasParaVencer.getText());

                boolean refrigeracion = chkRefrigeracion.isSelected();

                nuevo = new Alimento(codigo, nombre, precio, stock, dias, refrigeracion);

            } else if (categoria.equals("Tecnologico")) {

                double consumo = Double.parseDouble(txtConsumo.getText());

                int garantia = Integer.parseInt(txtGarantiaMeses.getText());

                nuevo = new Tecnologico(codigo, nombre, precio, stock, consumo, garantia);

            } else if (categoria.equals("Limpieza")) {

                int contenido = Integer.parseInt(txtContenidoMl.getText());

                String superficie = txtTipoSuperficie.getText();

                nuevo = new Limpieza(codigo, nombre, precio, stock, contenido, superficie);
            }

            // Agregar al gestor
            gestion.agregar(nuevo);

            // Actualizar la tabla
            actualizarTabla();

            mostrarMensaje(Alert.AlertType.INFORMATION,"Producto agregado correctamente.");

        } catch (NumberFormatException e) {

            mostrarMensaje(Alert.AlertType.ERROR, "Revisá los campos numéricos.");
            
        }catch (ProductoDuplicadoException e) {

            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());

        } catch (IllegalArgumentException e) {

            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
        }
    }
    
    
    @FXML
    private void modificarProducto() {
        
            // Obtener el producto seleccionado
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarMensaje(Alert.AlertType.WARNING, "Primero seleccioná un producto de la tabla.");
            return;
        }

        try {

            // Obtener los datos comunes
            int codigo = Integer.parseInt(txtCodigo.getText());
            String nombre = txtNombre.getText();
            double precio = Double.parseDouble(txtPrecio.getText());
            int stock = Integer.parseInt(txtStock.getText());

            String categoria = cmbCategoria.getValue();

            if (categoria == null) {
                mostrarMensaje(Alert.AlertType.WARNING, "Seleccioná una categoría.");
                return;
            }

            // Comprobar que el nuevo código no pertenezca a otro producto
            Producto existente = gestion.buscarPorId(codigo);

            if (existente != null && existente != seleccionado) {
                mostrarMensaje(Alert.AlertType.ERROR, "Ya existe un producto con ese código.");
                return;
            }
            
            // Seleccionar el estado del producto
            ChoiceDialog<EstadoProducto> selectorEstado = new ChoiceDialog<>(seleccionado.getEstado(), EstadoProducto.values());

            selectorEstado.setTitle("Modificar estado");
            selectorEstado.setHeaderText("Seleccionar el estado del producto");
            selectorEstado.setContentText("Estado:");

            EstadoProducto estadoSeleccionado = selectorEstado.showAndWait().orElse(null);

            if (estadoSeleccionado == null) {
                return;
            }
            
            Producto actualizado = null;

            // Crear nuevamente el objeto según su categoría
            if (categoria.equals("Alimento")) {

                int dias = Integer.parseInt(txtDiasParaVencer.getText());
                boolean refrigeracion = chkRefrigeracion.isSelected();

                actualizado = new Alimento(codigo, nombre, precio, stock, dias, refrigeracion);

            } else if (categoria.equals("Tecnologico")) {

                double consumo = Double.parseDouble(txtConsumo.getText());
                int garantia = Integer.parseInt(txtGarantiaMeses.getText());

                actualizado = new Tecnologico(codigo, nombre, precio, stock, consumo, garantia);

            } else if (categoria.equals("Limpieza")) {

                double contenido = Double.parseDouble(txtContenidoMl.getText());
                String superficie = txtTipoSuperficie.getText();

                actualizado = new Limpieza(codigo, nombre, precio, stock, contenido, superficie);
            }
            
            // Aplica el estado seleccionado
            actualizado.cambiarEstado(estadoSeleccionado);
            // Modificar el producto dentro del gestor
            boolean modificado = gestion.modificar(seleccionado.getCodigo(), actualizado);

            if (modificado) {

                actualizarTabla();

                mostrarMensaje(Alert.AlertType.INFORMATION,"Producto modificado correctamente.");

            }

        } catch (NumberFormatException e) {

            mostrarMensaje(Alert.AlertType.ERROR, "Revisá los campos numéricos.");

        } catch (IllegalArgumentException e) {

            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
            
        }catch (ProductoNoEncontradoException e) {

            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    private void eliminarProducto() {
        
         // Obtener el producto seleccionado
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarMensaje(Alert.AlertType.WARNING, "Primero seleccioná un producto de la tabla.");
            
            return;
        }
        
        try{
            // Eliminar el producto del gestor
            boolean eliminado = gestion.eliminar(seleccionado.getCodigo());

            if (eliminado) {

                // Actualizar la tabla
                actualizarTabla();

                mostrarMensaje(Alert.AlertType.INFORMATION, "Producto eliminado correctamente.");
            }
        } catch(ProductoNoEncontradoException e){
            
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
            
        }
        
    }

    @FXML
    private void limpiarCampos() {
        
        // Limpiar los campos comunes
        txtCodigo.clear();
        txtNombre.clear();
        txtPrecio.clear();
        txtStock.clear();

        // Quitar la categoría seleccionada
        cmbCategoria.setValue(null);

        // Eliminar los campos particulares dinámicos
        vboxAtributos.getChildren().clear();

        // Quitar la selección de la tabla
        tablaProductos.getSelectionModel().clearSelection();
        
    }

    @FXML
    private void guardarBIN() {
        
        // FileChooser -> abre una ventana para elegir donde guardar el archivo
        FileChooser selector = new FileChooser();

        selector.setTitle("Guardar productos");
        
        selector.setInitialFileName("productos.dat");

        selector.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivos DAT", "*.dat"));
        
        // showSaveDialog -> muestra el cuadro de diálogo para guardar.
        File archivo = selector.showSaveDialog(tablaProductos.getScene().getWindow());

        if (archivo == null) {
            return;
        }
        
        
         // Agregar .dat si el usuario no escribió la extensión
        if (!archivo.getName().toLowerCase().endsWith(".dat")) {
            archivo = new File(archivo.getParentFile(), archivo.getName() + ".dat");
            
        }

        try {
            // getAbsolutePath -> obtiene la ruta completa del archivo
            gestion.guardarProductos(archivo.getAbsolutePath());

            mostrarMensaje(Alert.AlertType.INFORMATION, "Productos guardados correctamente.");

        } catch (IOException e) {

            mostrarMensaje(Alert.AlertType.ERROR, "Error al guardar los productos: " + e.getMessage());
        }
        
    }

    @FXML
    private void cargarBIN() {
        
        FileChooser selector = new FileChooser();

        selector.setTitle("Cargar productos");

        // ExtensionFilter -> Nos permite filtrar entre los distintos tipos de archivos (bin, csv, json)
        selector.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivos DAT", "*.dat"));

        // showOpenDialog -> permite seleccionar un archivo existente
        File archivo = selector.showOpenDialog(tablaProductos.getScene().getWindow());

        if (archivo == null) {
            return;
        }

        try {

            gestion.cargarProductos(archivo.getAbsolutePath());

            actualizarTabla();

            mostrarMensaje(Alert.AlertType.INFORMATION, "Productos cargados correctamente.");

        } catch (IOException | ClassNotFoundException e) {

            mostrarMensaje(Alert.AlertType.ERROR, "Error al cargar los productos: " + e.getMessage());
        }
        
    }

    @FXML
    private void guardarCSV() {
        
         FileChooser selector = new FileChooser();

        selector.setTitle("Guardar productos CSV");

        selector.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivos CSV", "*.csv"));
        
        // showSaveDialog -> Permite que el usuario eliga una carpeta, escribir el nombre del archivo y seleccionar donde guardarlo 
        File archivo = selector.showSaveDialog(tablaProductos.getScene().getWindow());
        
        // salta el null si el usuario cancela la operacion
        if (archivo == null) {
            return;
        }

        try {

            gestion.guardarCSV(archivo.getAbsolutePath());

            mostrarMensaje(Alert.AlertType.INFORMATION, "Productos exportados a CSV correctamente.");

        } catch (IOException e) {

            mostrarMensaje(Alert.AlertType.ERROR, "Error al guardar CSV: " + e.getMessage());
        }
        
    }

    @FXML
    private void cargarCSV() {
        
        FileChooser selector = new FileChooser();

        selector.setTitle("Cargar productos CSV");

        selector.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivos CSV", "*.csv"));

        File archivo = selector.showOpenDialog(tablaProductos.getScene().getWindow());

        if (archivo == null) {
            return;
        }

        try {

            gestion.cargarCSV(archivo.getAbsolutePath());

            actualizarTabla();

            mostrarMensaje(Alert.AlertType.INFORMATION, "Productos cargados desde CSV correctamente.");

        } catch (IOException e) {

            mostrarMensaje(Alert.AlertType.ERROR, "Error al cargar CSV: " + e.getMessage());
        }
        
        
    }

    @FXML
    private void guardarJSON() {
        
        FileChooser selector = new FileChooser();

        selector.setTitle("Guardar productos JSON");

        selector.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivos JSON", "*.json"));

        File archivo = selector.showSaveDialog(tablaProductos.getScene().getWindow());

        if (archivo == null) {
            return;
        }

        try {

            gestion.guardarJSON(archivo.getAbsolutePath());

            mostrarMensaje(Alert.AlertType.INFORMATION, "Productos exportados a JSON correctamente.");

        } catch (IOException e) {

            mostrarMensaje(Alert.AlertType.ERROR, "Error al guardar JSON: " + e.getMessage());
        }
        
    }

    @FXML
    private void cargarJSON() {
        
        FileChooser selector = new FileChooser();

        selector.setTitle("Cargar productos JSON");

        selector.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivos JSON", "*.json"));

        File archivo = selector.showOpenDialog(tablaProductos.getScene().getWindow());

        if (archivo == null) {
            return;
        }

        try {

            gestion.cargarJSON(archivo.getAbsolutePath());

            actualizarTabla();

            mostrarMensaje(Alert.AlertType.INFORMATION, "Productos cargados desde JSON correctamente.");

        } catch (IOException e) {

            mostrarMensaje(Alert.AlertType.ERROR, "Error al cargar JSON: " + e.getMessage());
        }
        
    }

    @FXML
    private void exportarTXT() {
        
        // Seleccionar el estado de los productos
        // ChoiceDialog -> permite mostrar una ventana con opciones para que el usuario elija una.
        ChoiceDialog<EstadoProducto> selectorEstado = new ChoiceDialog<>(EstadoProducto.DISPONIBLE, EstadoProducto.values());

        selectorEstado.setTitle("Exportar productos TXT");
        selectorEstado.setHeaderText("Seleccionar estado");
        selectorEstado.setContentText("Estado:");

        EstadoProducto estado = selectorEstado.showAndWait().orElse(null);

        if (estado == null) {
            return;
        }

        // Seleccionar dónde guardar el archivo
        FileChooser selector = new FileChooser();

        selector.setTitle("Exportar productos TXT");

        selector.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Archivos TXT", "*.txt"));

        File archivo = selector.showSaveDialog(tablaProductos.getScene().getWindow());

        if (archivo == null) {
            return;
        }

        try {

            gestion.exportarProductosPorEstadoTXT(estado, archivo.getAbsolutePath());

            mostrarMensaje(Alert.AlertType.INFORMATION, "Archivo TXT exportado correctamente.");

        } catch (IOException e) {

            mostrarMensaje(Alert.AlertType.ERROR, "Error al exportar TXT: " + e.getMessage());
        }
        
        
    }
    
    
    @FXML
    private void initialize(){
        
         
        
    
        // Categorias para agregar prouctos
        cmbCategoria.getItems().addAll("Alimento", "Tecnologico", "Limpieza"); // getItems().addAll -> carga las opciones en el combobox
        
        
        
        cmbCategoria.setOnAction(event -> mostrarAtributos());
        // Opciones para filtrar
        cmbFiltroCategoria.getItems().addAll("Todas", "Alimento", "Tecnologico", "Limpieza");

        // Opciones para ordenar
        cmbOrdenamiento.getItems().addAll("Codigo", "Nombre", "Precio", "Stock");

        // Vincula las columnas con los atributos de Producto
        //  PropertyValueFactory ->  indica qué atributo de Producto debe mostrar cada columna.
        // setCellValueFactory -> configura de dónde obtiene esa columna su información.
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));

        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));

        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));

        colCategoria.setCellValueFactory(
                celda -> new ReadOnlyStringWrapper(celda.getValue().obtenerCategoria()));
        
        cmbFiltroCategoria.setOnAction(event -> filtrarProductos());
        
        cmbOrdenamiento.setOnAction(event -> ordenarProductos());
        
        
        
        colDiasParaVencer.setCellValueFactory(celda -> {
                Producto producto = celda.getValue();

                if (producto instanceof Alimento) {
                    Alimento alimento = (Alimento) producto;

                    return new ReadOnlyStringWrapper(String.valueOf(alimento.getDiasParaVencer()));
                }

                return new ReadOnlyStringWrapper("");
            });
        
        colRefrigeracion.setCellValueFactory(celda -> {
                Producto producto = celda.getValue();

                if (producto instanceof Alimento) {
                    Alimento alimento = (Alimento) producto;

                    String valor = alimento.isRequiereRefrigeracion()
                            ? "Sí" : "No";

                    return new ReadOnlyStringWrapper(valor);
                }

                return new ReadOnlyStringWrapper("");
            });
        
        
        colConsumo.setCellValueFactory(celda -> {
                Producto producto = celda.getValue();

                if (producto instanceof Tecnologico) {
                    Tecnologico tecnologico = (Tecnologico) producto;

                    return new ReadOnlyStringWrapper(
                            String.valueOf(tecnologico.getConsumo())
                    );
                }

                return new ReadOnlyStringWrapper("");
            });
        
        
        colGarantiaMeses.setCellValueFactory(celda -> {
                Producto producto = celda.getValue();

                if (producto instanceof Tecnologico) {
                    Tecnologico tecnologico = (Tecnologico) producto;

                    return new ReadOnlyStringWrapper(
                            String.valueOf(tecnologico.getGarantiaMeses())
                    );
                }

                return new ReadOnlyStringWrapper("");
            });
        
        
        
        colContenidoMl.setCellValueFactory(celda -> {
                Producto producto = celda.getValue();

                if (producto instanceof Limpieza) {
                    Limpieza limpieza = (Limpieza) producto;

                    return new ReadOnlyStringWrapper(
                            String.valueOf(limpieza.getContenidoMl())
                    );
                }

                return new ReadOnlyStringWrapper("");
            });
        
        
        colTipoSuperficie.setCellValueFactory(celda -> {
                Producto producto = celda.getValue();

                if (producto instanceof Limpieza) {
                    Limpieza limpieza = (Limpieza) producto;

                    return new ReadOnlyStringWrapper(
                            limpieza.getTipoSuperficie()
                    );
                }

                return new ReadOnlyStringWrapper("");
            });

        
        
        datos.setAll(gestion.listar());

        tablaProductos.setItems(datos); // setItems -> establece que lista de elementos debe mostrar la tabla y se conecta a la tabla
                                        // gestion.listar -> Su trabajo es solo devolver la lista de productos que administra el gestor. 
                                        
        tablaProductos.getSelectionModel().selectedItemProperty().addListener((observable, anterior, seleccionado) -> {
                seleccionarProducto(seleccionado);
            });                                
        }
    
    
    
    
    private void mostrarAtributos() {

        vboxAtributos.getChildren().clear();

        String categoria = cmbCategoria.getValue();

        if (categoria == null) {
            return;
        }

        if (categoria.equals("Alimento")) {

            txtDiasParaVencer = new TextField();
            txtDiasParaVencer.setPromptText("Ingrese los días");

            chkRefrigeracion = new CheckBox("Requiere refrigeración");

            HBox fila1 = new HBox(10, new Label("Días para vencer:"), txtDiasParaVencer);

            HBox fila2 = new HBox(10, chkRefrigeracion);

            vboxAtributos.getChildren().addAll(fila1, fila2);

        } else if (categoria.equals("Tecnologico")) {

            txtConsumo = new TextField();
            txtConsumo.setPromptText("Ingrese el consumo");

            txtGarantiaMeses = new TextField();
            txtGarantiaMeses.setPromptText("Ingrese la garantía");

            HBox fila1 = new HBox(10, new Label("Consumo:"), txtConsumo);

            HBox fila2 = new HBox(10, new Label("Garantía en meses:"), txtGarantiaMeses);

            vboxAtributos.getChildren().addAll(fila1, fila2);

        } else if (categoria.equals("Limpieza")) {

            txtContenidoMl = new TextField();
            txtContenidoMl.setPromptText("Ingrese el contenido");

            txtTipoSuperficie = new TextField();
            txtTipoSuperficie.setPromptText("Ingrese la superficie");

            HBox fila1 = new HBox(10, new Label("Contenido en ml:"), txtContenidoMl);

            HBox fila2 = new HBox(10, new Label("Tipo de superficie:"), txtTipoSuperficie);

            vboxAtributos.getChildren().addAll(fila1, fila2);
        }
    }
    
    private void seleccionarProducto(Producto producto) {

        if (producto == null) {
            return;
        }

        // Cargar los datos comunes
        txtCodigo.setText(String.valueOf(producto.getCodigo()));
        txtNombre.setText(producto.getNombre());
        txtPrecio.setText(String.valueOf(producto.getPrecio()));
        txtStock.setText(String.valueOf(producto.getStock()));

        // Identificar la categoría
        if (producto instanceof Alimento) {

            cmbCategoria.setValue("Alimento");
            mostrarAtributos();

            Alimento alimento = (Alimento) producto;

            txtDiasParaVencer.setText(String.valueOf(alimento.getDiasParaVencer()));

            chkRefrigeracion.setSelected(alimento.isRequiereRefrigeracion());

        } else if (producto instanceof Tecnologico) {

            cmbCategoria.setValue("Tecnologico");
            mostrarAtributos();

            Tecnologico tecnologico = (Tecnologico) producto;

            txtConsumo.setText(String.valueOf(tecnologico.getConsumo()));

            txtGarantiaMeses.setText(String.valueOf(tecnologico.getGarantiaMeses()));

        } else if (producto instanceof Limpieza) {

            cmbCategoria.setValue("Limpieza");
            mostrarAtributos();

            Limpieza limpieza = (Limpieza) producto;

            txtContenidoMl.setText(String.valueOf(limpieza.getContenidoMl()));

            txtTipoSuperficie.setText(limpieza.getTipoSuperficie());
        }
    }

    
    
    private GestionProductos gestion = new GestionProductos();
        
        
        // "ObservableList" -> es una lista que JavaFX puede observar para actualizar la tabla cuando cambian sus elementos.
    private ObservableList<Producto> datos = FXCollections.observableArrayList(); // estamos creando una lista observable llamada datos, preparada para trabajar con JavaFX.
        
    private void actualizarTabla() {
        datos.setAll(gestion.listar());
    }
    
    
    private void filtrarProductos() {

        String categoria = cmbFiltroCategoria.getValue();

        // Si no hay filtro o se selecciona "Todas"
        if (categoria == null || categoria.equals("Todas")) {
            actualizarTabla();
            return;
        }

        // Limpiar la tabla
        datos.clear();

        // Recorrer todos los productos del gestor
        for (Producto producto : gestion.listar()) {

            // Comprobar si pertenece a la categoría seleccionada
            if (producto.obtenerCategoria().equals(categoria)) {
                datos.add(producto);
            }
        }
    }
    
    
    private void ordenarProductos() {

        String criterio = cmbOrdenamiento.getValue();

        if (criterio == null) {
            return;
        }

        switch (criterio) {

            case "Codigo":
                gestion.listar().sort(
                        (p1, p2) -> Integer.compare(p1.getCodigo(), p2.getCodigo()));
                break;

            case "Nombre":
                gestion.ordenarPorNombre();
                break;

            case "Precio":
                gestion.ordenarPorPrecio();
                break;

            case "Stock":
                gestion.ordenarPorStock();
                break;
        }

        // Actualizar la tabla respetando el filtro seleccionado
        filtrarProductos();
    }
    
    
    
    
    
    private void mostrarMensaje(Alert.AlertType tipo, String mensaje) {

        Alert alerta = new Alert(tipo);

        alerta.setTitle("Gestión de productos");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);

        alerta.showAndWait();
    }
        
        // Campos de Alimento
    private TextField txtDiasParaVencer;
    private CheckBox chkRefrigeracion;

        // Campos de Tecnologico
    private TextField txtConsumo;
    private TextField txtGarantiaMeses;

        // Campos de Limpieza
    private TextField txtContenidoMl;
    private TextField txtTipoSuperficie;
        
    
}
