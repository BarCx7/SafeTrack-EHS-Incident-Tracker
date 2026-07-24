public class TecnicoEHS extends Empleado {
    private String especialidad;
    private boolean certificacionVigente;

    public TecnicoEHS(String nombre,
                      String puesto,
                      String departamento,
                      int id,
                      String especialidad,
                      boolean certificacionVigente) {

        super(id, nombre, puesto, departamento);

        this.especialidad = especialidad;
        this.certificacionVigente = certificacionVigente;
    }

    public void inspeccionarArea() {
        System.out.println(
                getNombre() + " inspecciona el área de trabajo y detecta posibles riesgos."
        );
    }
    @Override
    public void mostrarInformacion() {

        super.mostrarInformacion();

        System.out.println("Especialidad: " + especialidad);
        System.out.println("Certificación vigente: " + (certificacionVigente ? "Sí" : "No"));

    }
    @Override
    public void realizarActividad() {

        System.out.println(
                getNombre() + " realiza inspecciones y apoya en la atención de incidentes."
        );

    }
}
