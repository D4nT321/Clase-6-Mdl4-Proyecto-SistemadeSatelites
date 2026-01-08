package com.devsenior.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.devsenior.excepciones.SateliteNoEncontradoException;
import com.devsenior.model.Estado;
import com.devsenior.model.Satelite;

public class ControlRadiacionService {
    
    private Map<String, Satelite> satelites;

    public ControlRadiacionService() {
        satelites = new HashMap<>();
    }

    public void registrarSatelite(Satelite satelite) {
        satelites.put(satelite.getId(), satelite);  //Put es para agregar un satelite - es para los Map

    }

    //Consultar Estado del satelite
    public Estado consultarEstado(String id) throws SateliteNoEncontradoException { //Siempre hay que agregar la exepcion en esta linea
        Satelite satelite = satelites.get(id);  //Estamos obteniendo el objeto de tipo satelite 
        if(satelite != null) {
            return satelite.getEstado();  //Rompe el metodo aqui porque el return garantiza la salida del metodo 
        }

        throw new SateliteNoEncontradoException("Satelite no encontrado"); // O salnzar una excepcion si el satelite no existe 
    }

    public List<Double> ConsultarHistorial(String id) throws SateliteNoEncontradoException {
        Satelite satelite = satelites.get(id); //La busqueda del satelite en el mapa
        if(satelite != null) {
            return satelite.getMediciones();  //Rompe el metodo aqui porque el return garantiza la salida del metodo 
        }

        throw new SateliteNoEncontradoException("Satelite no encontrado"); 
    }

    public boolean agregarMedicion(String id, double medicion) throws SateliteNoEncontradoException {
         Satelite satelite = satelites.get(id);
        if(satelite != null) {
            satelite.agregarMedicion(medicion);
            return true;
        }
        //si no exite el satelite, no hago nada 
        throw new SateliteNoEncontradoException("Satelite no encontrado"); // O salnzar una excepcion si el satelite no existe 
    }
    

    public void cambiarEstado(String id, Estado nuevEstado) throws SateliteNoEncontradoException {
        buscSatelite(id).setEstado(nuevEstado);

    }
    

    public Satelite buscSatelite(String id) throws SateliteNoEncontradoException {
         Satelite satelite = satelites.get(id);
        if(satelite != null) {
            return satelite;
        }
         throw new SateliteNoEncontradoException("Satelite no encontrado"); // O salnzar una excepcion si el satelite no existe 
    }


}
