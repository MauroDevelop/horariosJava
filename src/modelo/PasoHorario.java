package modelo;
import java.time.LocalTime;

public class PasoHorario {
    private Parada parada;
    private LocalTime hora;

    public PasoHorario(LocalTime hora, Parada parada) {
        this.hora = hora;
        this.parada = parada;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public Parada getParada() {
        return parada;
    }

    public void setParada(Parada parada) {
        this.parada = parada;
    }

    @Override
    public String toString() {
        return this.parada + " - " + this.hora;
    }
}
