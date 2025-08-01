package researchone;

import java.util.Date;

public class InformeControlado {
    private int numeroInforme;
    private java.sql.Date fecha;
    private String observaciones;
    private String estado;

    public InformeControlado(int numeroInforme, java.sql.Date fecha, String observaciones, String estado) {
        this.numeroInforme = numeroInforme;
        this.fecha = fecha;
        this.observaciones = observaciones;
        this.estado = estado;
    }

    public int getNumeroInforme() { return numeroInforme; }
    public java.sql.Date getFecha() { return fecha; }
    public String getObservaciones() { return observaciones; }
    public String getEstado() { return estado; }
}
