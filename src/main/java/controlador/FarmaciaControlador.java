/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import com.mycompany.farmaciaventas.excepcion.ValidacionProductoException;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.RadioButton;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.cell.PropertyValueFactory;
import modelo.Medicamento;
import modelo.ObjetivoSuplemento;
import modelo.ProductoFarmaceutico;
import modelo.Suplemento;
import servicio.FarmaciaServicio;

/**
 *
 * @author AGUSTIN
 */
public class FarmaciaControlador implements Initializable{
    
    @FXML
    private TextField txtNombreComercio;
    
    @FXML
    private TextField txtDosis;
    
    @FXML
    private TextField txtFechaVencimiento;
    
    @FXML
    private RadioButton rbMedicamento;
    
    @FXML
    private RadioButton rbSuplemento;
    
    @FXML
    private CheckBox chkReceta;
    
    @FXML
    private ComboBox<ObjetivoSuplemento> cmbObjetivo;
    
    @FXML
    private TableView<ProductoFarmaceutico> tablaProductos;
    
    @FXML
    private TableColumn<ProductoFarmaceutico, String> colTipo;
    
    @FXML
    private TableColumn<ProductoFarmaceutico, String> colNombre;
    
    @FXML
    private TableColumn<ProductoFarmaceutico, String> colDosis;
    
    @FXML
    private TableColumn<ProductoFarmaceutico, String> colVencimiento;
    
    @FXML
    private TableColumn<ProductoFarmaceutico, String> colDetalle;
    
    @FXML
    private Label lblMensaje;
    
    @FXML
    private Label lblTotal;
    
    private FarmaciaServicio servicio;
    private ToggleGroup grupoTipo;
    
    @Override
    public void initialize(URL url, ResourceBundle rb){
        try {
            servicio = new FarmaciaServicio();
        } catch (IOException ex) {
            System.getLogger(FarmaciaControlador.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (ClassNotFoundException ex) {
            System.getLogger(FarmaciaControlador.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        grupoTipo = new ToggleGroup();
        rbMedicamento.setToggleGroup(grupoTipo);
        rbSuplemento.setToggleGroup(grupoTipo);
        rbMedicamento.setSelected(true);
        
        cmbObjetivo.getItems().setAll(ObjetivoSuplemento.values());
        cmbObjetivo.getSelectionModel().selectFirst();
        
        actualizarControlesPorTipo();
        rbMedicamento.setOnAction(e -> actualizarControlesPorTipo());
        rbSuplemento.setOnAction(e -> actualizarControlesPorTipo());
        
        colTipo.setCellValueFactory(new PropertyValueFactory<ProductoFarmaceutico, String>("tipoProducto"));
        colNombre.setCellValueFactory(new PropertyValueFactory<ProductoFarmaceutico, String>("nombreComercial"));
        colDosis.setCellValueFactory(new PropertyValueFactory<ProductoFarmaceutico, String>("dosis"));
        colVencimiento.setCellValueFactory(new PropertyValueFactory<ProductoFarmaceutico, String>("fechaVencimiento"));
        colDetalle.setCellValueFactory(new PropertyValueFactory<ProductoFarmaceutico, String>("detalle"));
        
        tablaProductos.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel)->{
        if (newSel != null){
                cargarFormulario(newSel);
            }
        });
        refrescarTabla();
        lblMensaje.setText("Productos cargados.");
    }
    
    private void cargarFormulario(ProductoFarmaceutico p){
        txtNombreComercio.setText(p.getNombreComercio());
        txtDosis.setText(p.getDosis());
        txtFechaVencimiento.setText(p.getFechaVencimiento());
        
        if(p instanceof Medicamento){
        rbMedicamento.setSelected(true);
        chkReceta.setSelected(((Medicamento) p).isReceta());
        } else if (p instanceof Suplemento){
            rbSuplemento.setSelected(true);
            cmbObjetivo.setValue(((Suplemento) p).getObjetivo());
        }
        actualizarControlesPorTipo();
                
    }
    
    @FXML
    private void agregarProducto(){
        try{
            String nombre = txtNombreComercio.getText();
            String dosis = txtDosis.getText();
            String vencimiento = txtFechaVencimiento.getText();
            servicio.validarDatosComunes(nombre, dosis, vencimiento);
            
            ProductoFarmaceutico nuevo;
            if(rbMedicamento.isSelected()){
                nuevo = new Medicamento(nombre.trim(), dosis.trim(), vencimiento.trim(), chkReceta.isSelected());
            } else {
                ObjetivoSuplemento obj = cmbObjetivo.getValue();
                nuevo = new Suplemento(nombre.trim(), dosis.trim(), vencimiento.trim(), obj);
            }
            
            servicio.agregarProducto(nuevo);
            refrescarTabla();
            limpiarCampos();
            lblMensaje.setText("Producto agregado correctamente");
            
        } catch(ValidacionProductoException e){
            lblMensaje.setText("Validacion: " + e.getMessage());
        } catch (IOException e){
            lblMensaje.setText("ERROR AL GUARDAR ARCHIVO" + e.getMessage());
        }
    }
    
    @FXML
    private void modificarProducto(){
        try{
            int indice = tablaProductos.getSelectionModel().getSelectedIndex();
            servicio.modificarProducto(indice, txtNombreComercio.getText(), txtDosis.getText(), txtFechaVencimiento.getText(), rbMedicamento.isSelected(), chkReceta.isSelected(), cmbObjetivo.getValue());
            refrescarTabla();
            limpiarCampos();
            lblMensaje.setText("Producto modificado y guardado.");
        } catch (ValidacionProductoException e){
            lblMensaje.setText("Validacion: " + e.getMessage());
        } catch (IOException e){
            lblMensaje.setText("ERROR AL MODIFICAR" + e.getMessage());
        }
    }
    
    @FXML
    private void eliminarProducto(){
        try{
            int indice = tablaProductos.getSelectionModel().getSelectedIndex();
            servicio.eliminarProducto(indice);
            refrescarTabla();
            limpiarCampos();
            lblMensaje.setText("Producto eliminado.");
        } catch (ValidacionProductoException e){
            lblMensaje.setText("Validacion: " + e.getMessage());
        } catch (IOException e){
            lblMensaje.setText("ERROR AL MODIFICAR" + e.getMessage());
        }
    }
    
    @FXML 
    private void limpiarCampos(){
        txtNombreComercio.clear();
        txtDosis.clear();
        txtFechaVencimiento.clear();
        rbMedicamento.setSelected(true);
        chkReceta.setSelected(false);
        if(!cmbObjetivo.getItems().isEmpty()){
            cmbObjetivo.getSelectionModel().selectFirst();
        }
        actualizarControlesPorTipo();
        tablaProductos.getSelectionModel().clearSelection();
    }
    
    private void refrescarTabla(){
        tablaProductos.getItems().setAll(servicio.getProducto());
        tablaProductos.refresh();
        lblTotal.setText("TOTAL PRODUCTOS: " + servicio.getProducto().size());
    }
    
    private void actualizarControlesPorTipo(){
        boolean esMed = rbMedicamento.isSelected();
        chkReceta.setDisable(!esMed);
        cmbObjetivo.setDisable(esMed);
        if(!esMed){
            chkReceta.setSelected(false);
        }
    }
    

}
