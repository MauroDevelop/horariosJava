package modelo;
import java.time.LocalTime;

public class HoraParada {
    private Localidad localidad;
    private LocalTime hora;

    public HoraParada(LocalTime hora, Localidad localidad) {
        this.hora = hora;
        this.localidad = localidad;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public Localidad getParada() {
        return localidad;
    }

    public void setParada(Localidad localidad) {
        this.localidad = localidad;
    }

    @Override
    public String toString() {
        return this.localidad + " - " + this.hora;
    }
}
