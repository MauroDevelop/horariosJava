package modelo;

import java.util.List;

public class Recorrido {
    private int id;
    private String nombre;
    private TipoRuta tipoRuta;
    private List<Localidad> localidads;

    public Recorrido(int id, String nombre, TipoRuta tipoRuta, List<Localidad> localidads) {
        this.id = id;
        this.nombre = nombre;
        this.tipoRuta = tipoRuta;
        this.localidads = localidads;
    }

    public void agregarParada(Localidad localidad){
        this.localidads.add(localidad);
    }

    public int getOrdenParada(Localidad localidad){
        return this.localidads.indexOf(localidad);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public TipoRuta getTipoRuta() {
        return tipoRuta;
    }

    public void setTipoRuta(TipoRuta tipoRuta) {
        this.tipoRuta = tipoRuta;
    }

    public List<Localidad> getParadas() {
        return localidads;
    }

    public void setParadas(List<Localidad> localidads) {
        this.localidads = localidads;
    }
}
