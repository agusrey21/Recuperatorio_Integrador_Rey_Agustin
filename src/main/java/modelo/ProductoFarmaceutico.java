/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author AGUSTIN
 */
public abstract class ProductoFarmaceutico implements Serializable{
    private static final long serialVersionUID = 1L;
    
    private String nombreComercio;
    private String dosis;
    private String fechaVencimiento;
    
    public ProductoFarmaceutico(String nombreComercial, String dosis, String fechaVencimiento){
        this.dosis = dosis;
        this.fechaVencimiento = fechaVencimiento;
        this.nombreComercio = nombreComercio;
        
    }
    
    public String getNombreComercio(){
        return nombreComercio;
    }
    
    public void setNombreComercio(String nombreComercio){
        this.nombreComercio = nombreComercio;
    }
    
    public String getDosis(){
        return dosis;
    }
    
    public void setDosis(String dosis){
        this.dosis = dosis;
    }
    
    public String getFechaVencimiento(){
        return fechaVencimiento;
    }
    
    public void setFechaVencimiento(String fechaVencimiento){
        this.fechaVencimiento = fechaVencimiento;
    }
    
    public abstract String getTipoProducto();
    public abstract String getDetalleEspecifico();
    
    @Override
    public boolean equals(Object o){
        if (this == o){
            return true;
        } if (!(o instanceof ProductoFarmaceutico)){
            return false;
        }
        
        ProductoFarmaceutico otro = (ProductoFarmaceutico) o;
        return Objects.equals(nombreComercio, otro.nombreComercio) && Objects.equals(dosis, otro.dosis) && Objects.equals(fechaVencimiento, otro.fechaVencimiento);
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(nombreComercio, dosis, fechaVencimiento);
    }
    
    @Override
    public String toString(){
        return nombreComercio + " (" + dosis + ") / vence: " + fechaVencimiento;
    }
}
