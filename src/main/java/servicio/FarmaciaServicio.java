/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

import com.mycompany.farmaciaventas.excepcion.ValidacionProductoException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import modelo.Medicamento;
import modelo.ObjetivoSuplemento;
import modelo.ProductoFarmaceutico;
import modelo.Suplemento;

/**
 *
 * @author AGUSTIN
 */
public class FarmaciaServicio {
    private static final String ARCHIVO_DAT = "productos_farmacia.dat";
    private ArrayList<ProductoFarmaceutico> productos;
    
    public FarmaciaServicio() throws IOException, ClassNotFoundException{
        this.productos = new ArrayList<>();
        cargarDesdeArchivo();
    }
    
    public ArrayList<ProductoFarmaceutico> getProducto(){
        return productos;
    }
    
    public void validarDatosComunes(String nombreComercio, String dosis, String fechaVencimiento) throws ValidacionProductoException{
        if (nombreComercio == null || nombreComercio.trim().isEmpty()){
            throw new ValidacionProductoException("Debe ingresar el nombre del producto.");
        } if (dosis == null || dosis.trim().isEmpty()){
            throw new ValidacionProductoException("Debe ingresar la dosis correcta.");
        } if (fechaVencimiento == null || fechaVencimiento.trim().isEmpty()){
            throw new ValidacionProductoException("Debe ingresar la fecha de vencimiento del producto..");
        }
    }
    
    public void agregarProducto(ProductoFarmaceutico producto) throws ValidacionProductoException, IOException{
        if (producto == null){
            throw new ValidacionProductoException("El producto no puede ser nulo.");
        }
        validarDatosComunes(producto.getNombreComercio(), producto.getDosis(), producto.getFechaVencimiento());
        if (producto instanceof Suplemento){
            Suplemento sup = (Suplemento) producto;
            if (sup.getObjetivo() == null){
                throw new ValidacionProductoException("Seleccionar un objetivo para el suplemento.");
        }
        }
        productos.add(producto);
        guardarEnArchivo();
    }
    
    public void modificarProducto(int indice, String nombreComercio, String dosis, String fechaVencimiento, boolean esMedicamento, boolean receta, ObjetivoSuplemento objetivo) throws ValidacionProductoException, IOException{
        if (indice < 0 || indice >= productos.size()){
            throw new ValidacionProductoException("Seleccione un producto de la lista a modificar.");
        }
        validarDatosComunes(nombreComercio, dosis,  fechaVencimiento);
        
        ProductoFarmaceutico actualizado;
        if (esMedicamento){
            actualizado = new Medicamento (nombreComercio.trim(), dosis.trim(), fechaVencimiento.trim(), receta);
        } else {
            if (objetivo == null){
                throw new ValidacionProductoException("Seleccionar objetivo para el suplemento.");
            }
            actualizado = new Suplemento(nombreComercio.trim(), dosis.trim(), fechaVencimiento.trim(), objetivo);
        }
        
        productos.set(indice, actualizado);
        guardarEnArchivo();
    }
    
    public void eliminarProducto(int indice) throws ValidacionProductoException, IOException{
        if (indice < 0 || indice >= productos.size()){
            throw new ValidacionProductoException("Seleccione un producto en la lista a eliminar.");
        }
        productos.remove(indice);
        guardarEnArchivo();
    }
    
    public void guardarEnArchivo() throws IOException{
        try (FileOutputStream fos = new FileOutputStream(ARCHIVO_DAT); ObjectOutputStream oos = new ObjectOutputStream(fos)){
            oos.writeObject(productos);
        }
    }
    
    @SuppressWarnings("unchecked")
    public void cargarDesdeArchivo(){
        File archivo = new File(ARCHIVO_DAT);
        if(!(archivo.exists())){
            productos = new ArrayList<>();
            return;
        }
        try (FileInputStream fis = new FileInputStream(archivo); ObjectInputStream ois = new ObjectInputStream(fis)){
            Object leido = ois.readObject();
            if (leido instanceof ArrayList){
                productos = (ArrayList<ProductoFarmaceutico>) leido;
            }
        } catch (IOException | ClassNotFoundException e){
            productos = new ArrayList<>();
        }
    }
}
