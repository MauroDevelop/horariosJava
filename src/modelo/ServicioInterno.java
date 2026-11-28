package modelo;

public class ServicioInterno extends Servicio {
    private String linea;

    @Override
    public String getIdentificador() {
        return "Linea " + linea;
    }
}
