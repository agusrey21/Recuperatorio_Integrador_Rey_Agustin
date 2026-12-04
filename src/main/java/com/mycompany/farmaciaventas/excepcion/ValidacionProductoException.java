/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.farmaciaventas.excepcion;

/**
 *
 * @author AGUSTIN
 */
public class ValidacionProductoException extends Exception {
    private static final long serialVersionUID = 1L;
    
    public ValidacionProductoException(String mensaje){
        super(mensaje);
    }
}
