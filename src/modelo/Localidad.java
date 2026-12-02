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
        if (o == null || getClass() != o.getClass()) return false;
        Localidad localidad = (Localidad) o;
        return id == localidad.id && Objects.equals(nombre, localidad.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nombre);
    }
}
