package modelo;

import java.util.Objects;

public class Localidad {
    private int id;
    private String nombre;

    public Localidad(String nombre, int id) {
        this.nombre = nombre;
        this.id = id;
    }
    public Localidad(String nombre) {
        this.nombre = nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }


    @Override
    public String toString() {
        return nombre;
    }

    @Override
    public boolean equals(Object o) {
        // comprueba si "o" es null o si "o" es la misma instacia en memoria de la clase
        if (o == null || getClass() != o.getClass()) return false;
        // Castea el objeto a Localidad
        Localidad localidad = (Localidad) o;
        return this.id == localidad.id && Objects.equals(this.nombre, localidad.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nombre);
    }
}
