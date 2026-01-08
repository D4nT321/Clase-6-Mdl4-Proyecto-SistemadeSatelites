package com.devsenior.model;

import java.util.ArrayList;
import java.util.List;

public class Satelite {

    private String id;
    private Estado estado;
    private List<Double> mediciones; //Se declara con la interfaz


    //Constructor
    public Satelite(String id, Estado estado) {
        this.id = id;
        this.estado = estado;
        mediciones = new ArrayList<>(); //Siempre instanciar primero - ready(para ser usada)
    }


    //Getters y Setters
    public String getId() {
        return id;
    }


    public void setId(String id) {
        this.id = id;
    }


    public Estado getEstado() {
        return estado;
    }


    public void setEstado(Estado estado) {
        this.estado = estado;
    }


    public List<Double> getMediciones() {
        return mediciones;
    }


    public void agregarMedicion(double medicion) {
        this.mediciones.add(medicion); 
    }

      @Override
    public String toString() {  //Clase Object 
        // equals sirve para comparar objetos - si son iguales en memoria ram
        // satelite 1 son el mismo - referencias al mismo objeto 
        // satelite 2 son el mismo  - referencias
        // equals mira si estan aputando a la misma dirreccion 

        return "Satelite{" +
                "id='" + id + '\'' +
                ", estado=" + estado +
                ", mediciones=" + mediciones +
                '}';
    }

    @Override
    public boolean equals(Object obj) { //Clase Object 
        if (this == obj) return true;//apuntando a la misma referencia en memoria ram
        if (obj == null || getClass() != obj.getClass()) return false;//cuando es null o no son de la misma clase
        
        // conversion explicita satelite 
        Satelite satelite = (Satelite) obj;
        return this.id.equals(satelite.id);//si sus id son iguales entonces son iguales
    }


}