public class AccionCorrectiva {
    private int idAccion;
    private String descripcion;
    private String responsable;
    private String fechaLimite;
    private String estado;
    private Incidente incidente;

    public AccionCorrectiva(Incidente incidente, String estado, String fechaLimite, String responsable, String descripcion, int idAccion) {
        this.incidente = incidente;
        this.estado = estado;
        this.fechaLimite = fechaLimite;
        this.responsable = responsable;
        this.descripcion = descripcion;
        this.idAccion = idAccion;
    }

    public AccionCorrectiva() {
    }

    public Incidente getIncidente() {
        return incidente;
    }

    public void setIncidente(Incidente incidente) {
        this.incidente = incidente;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFechaLimite() {
        return fechaLimite;
    }

    public void setFechaLimite(String fechaLimite) {
        this.fechaLimite = fechaLimite;
    }

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getIdAccion() {
        return idAccion;
    }

    public void setIdAccion(int idAccion) {
        this.idAccion = idAccion;
    }
}
