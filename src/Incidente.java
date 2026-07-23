public class Incidente {
    private int idIncidente;
    private String descripcion;
    private String fecha;
    private String gravedad;
    private Empleado empleado;

    public Incidente(Empleado empleado, String gravedad, String fecha, String descripcion, int idIncidente) {
        this.empleado = empleado;
        this.gravedad = gravedad;
        this.fecha = fecha;
        this.descripcion = descripcion;
        this.idIncidente = idIncidente;
    }

    public Incidente() {
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public String getGravedad() {
        return gravedad;
    }

    public void setGravedad(String gravedad) {
        this.gravedad = gravedad;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getIdIncidente() {
        return idIncidente;
    }

    public void setIdIncidente(int idIncidente) {
        this.idIncidente = idIncidente;
    }
}
