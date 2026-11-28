package modelo;

public class ServicioEstandar extends Servicio {
    private String turno;

    public ServicioEstandar() {
        super();
    }

    public ServicioEstandar(int id, Recorrido recorrido, TipoDia tipoDia, String observaciones, String turno) {
        super(id, recorrido, tipoDia, observaciones);
        this.turno = turno;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    @Override
    public String getIdentificador() {
        return "Turno " + turno;
    }
}