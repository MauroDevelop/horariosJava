package modelo;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Servicio {
    private int id;
    private Recorrido recorrido;
    private TipoDia tipoDia;
    private String observaciones;
    private List<HoraParada> paradasHorarios;

    public Servicio() {
        this.paradasHorarios = new ArrayList<>();
    }

    public Servicio(int id, Recorrido recorrido, TipoDia tipoDia, String observaciones) {
        this.id = id;
        this.recorrido = recorrido;
        this.tipoDia = tipoDia;
        this.observaciones = observaciones;
        this.paradasHorarios = new ArrayList<>();
    }

    public abstract String getIdentificador();

    public void agregarParada(HoraParada horaParada) {
        this.paradasHorarios.add(horaParada);
    }

    public LocalTime getHoraEnParada(Localidad localidadBuscada) {
        if (localidadBuscada == null) {
            return null;
        }
        for (HoraParada horaParada : this.paradasHorarios) {
            if (localidadBuscada.equals(horaParada.getParada())) {
                return horaParada.getHora();
            }
        }
        return null;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Recorrido getRecorrido() {
        return recorrido;
    }

    public void setRecorrido(Recorrido recorrido) {
        this.recorrido = recorrido;
    }

    public TipoDia getTipoDia() {
        return tipoDia;
    }

    public void setTipoDia(TipoDia tipoDia) {
        this.tipoDia = tipoDia;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public List<HoraParada> getParadasHorarios() {
        return paradasHorarios;
    }

    public void setParadasHorarios(List<HoraParada> paradasHorarios) {
        this.paradasHorarios = paradasHorarios;
    }
}
