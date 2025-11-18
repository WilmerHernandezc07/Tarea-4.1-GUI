/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tarea41.gui;

/**
 *
 * @author Owner
 */
public class ProcesarDatos {
    
    // Variables donde vamos a guardar lo que el usuario digite
    private String matricula;
    private String nombres;
    private String apellidos;
    private String cuatrimestre;
    
    // Este metodo agarra los datos que vienen del formulario y los guarda aquí
    public void capturarDatos(String m, String n, String a, String c) {
        this.matricula = m;
        this.nombres = n;
        this.apellidos = a;
        this.cuatrimestre = c;
    }
    
    // Este metodo arma un texto bonito para mostrar los datos guardados
    public String presentarDatos() {
        return "Matrícula: " + matricula + "\n"
                + "Nombres: " + nombres + "\n"
                + "Apellidos: " + apellidos + "\n"
                + "Cuatrimestre: " + cuatrimestre;
    }
    
}
