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
public class Suplemento extends ProductoFarmaceutico {
    
    private static final long serialVersionUID = 1L;
    private ObjetivoSuplemento objetivo;
    
    public Suplemento(String nombreComercio, String dosis, String fechaVencimiento, ObjetivoSuplemento objetivo){
        super(nombreComercio, dosis, fechaVencimiento);
        this.objetivo = objetivo;
    }
    
    public ObjetivoSuplemento getObjetivo(){
        return objetivo;
    }
    
    public void setObjetivo(ObjetivoSuplemento objetivo){
        this.objetivo = objetivo;
    }
    
    @Override
    public String getTipoProducto(){
        return "Suplemento";
    }
    
    @Override
    public String getDetalleEspecifico(){
        return objetivo != null ? "Objetivo: " + objetivo.getDescripcion() : "";
    }
    
    @Override
    public boolean equals(Object o){
        if (this == o){
            return true;
        } if (!(o instanceof Suplemento)){
            return false;
        } if (!(super.equals(o))){
            return false;
        }
        
        Suplemento otro = (Suplemento) o;
        return objetivo == otro.objetivo;
    }
    
    @Override 
    public int hashCode(){
        return Objects.hash(super.hashCode(), objetivo);
    }
    
    @Override
    public String toString(){
        return super.toString() + " / " + getDetalleEspecifico();
    }
}
