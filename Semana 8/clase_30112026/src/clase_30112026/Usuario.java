/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clase_30112026;

/**
 *
 * @author claudiacortes
 */
public class Usuario {
    private String nombre;
    private String apellido;
    private int acceso;

    public Usuario(String nombre, String apellido, int acceso) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.acceso = acceso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getAcceso() {
        return acceso;
    }

    public void setAcceso(int acceso) {
        this.acceso = acceso;
    }

    public static void ejemploStatico(){
        System.out.println("");
    }
    @Override
    public String toString() {
        return "Usuario{" + "nombre=" + nombre + ", apellido=" + apellido + ", acceso=" + acceso + '}';
    }
    
    
}
