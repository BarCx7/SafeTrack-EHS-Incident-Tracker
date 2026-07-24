public class SupervisorEHS extends Empleado {

    private int numeroAuditorias;
    private String nivelResponsabilidad;

    public SupervisorEHS(String nombre,
                         String puesto,
                         String departamento,
                         int id,
                         int numeroAuditorias,
                         String nivelResponsabilidad) {

        super(id, nombre, puesto, departamento);

        this.numeroAuditorias = numeroAuditorias;
        this.nivelResponsabilidad = nivelResponsabilidad;
    }

    public void realizarAuditoria() {
        System.out.println(
                getNombre() + " realiza una auditoría de seguridad y medio ambiente."
        );
    }

    @Override
    public void mostrarInformacion() {

        super.mostrarInformacion();

        System.out.println("Número de auditorías: " + numeroAuditorias);
        System.out.println("Nivel de responsabilidad: " + nivelResponsabilidad);

    }

    @Override
    public void realizarActividad() {
        System.out.println(
                getNombre() + " supervisa incidentes, auditorías y acciones correctivas."
        );
    }
}
