/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package modelo;

/**
 *
 * @author AGUSTIN
 */
public enum ObjetivoSuplemento {
    VITAMINAS("Vitaminas"),
    DEPORTIVO("Deportivo"),
    PROTEINAS("Proteinas"),
    ACIDOS_GRASOS("Acidos grasos");
    
    private final String descripcion;
    
    ObjetivoSuplemento(String descripcion){
        this.descripcion = descripcion;
    }
    
    public String getDescripcion(){
        return descripcion;
    }
    
    @Override
    public String toString(){
        return descripcion;
    }
}
