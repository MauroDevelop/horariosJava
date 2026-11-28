package modelo;

import java.util.List;

public class Recorrido {
    private int id;
    private String nombre;
    private TipoRuta tipoRuta;
    private List<Parada> paradas;

    public Recorrido(int id, String nombre, TipoRuta tipoRuta, List<Parada> paradas) {
        this.id = id;
        this.nombre = nombre;
        this.tipoRuta = tipoRuta;
        this.paradas = paradas;
    }

    public void agregarParada(Parada parada){
        this.paradas.add(parada);
    }

    public int getOrdenParada(Parada parada){
        return paradas.indexOf(parada);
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

    public List<Parada> getParadas() {
        return paradas;
    }

    public void setParadas(List<Parada> paradas) {
        this.paradas = paradas;
    }
}
