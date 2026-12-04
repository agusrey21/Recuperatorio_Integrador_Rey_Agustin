/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Objects;

/**
 *
 * @author AGUSTIN
 */
public class Medicamento extends ProductoFarmaceutico{
    private static final long serialVersionUID = 1L;
    private boolean receta;
    
    public Medicamento(String nombreComercio, String dosis, String fechaVencimiento, boolean receta){
        super(nombreComercio, dosis, fechaVencimiento);
        this.receta = receta;
    }
    
    public boolean isReceta(){
        return receta;
    }
    
    public void setReceta(boolean receta){
        this.receta = receta;
    }
    
    @Override
    public String getTipoProducto(){
        return "Medicamento";
    }
    
    @Override
    public String getDetalleEspecifico(){
        return receta ? "Requiere receta" : "Venta libre";
    }
    
    @Override
    public boolean equals(Object o){
        if (this == o){
            return true;
        } if (!(o instanceof Medicamento)){
            return false;
        } if (!(super.equals(o))){
            return false;
        }
        
        Medicamento otro = (Medicamento) o;
        return receta == otro.receta;
    }
    
    @Override 
    public int hashCode(){
        return Objects.hash(super.hashCode(), receta);
    }
    
    @Override
    public String toString(){
        return super.toString() + " / " + getDetalleEspecifico();
    }
}
