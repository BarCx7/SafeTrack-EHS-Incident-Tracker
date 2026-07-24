//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        Empleado empleado1 = new Empleado(
                1,
                "Lia Torres",
                "Analista EHS",
                "Seguridad Industrial"
        );

        Incidente incidente1 = new Incidente(
                empleado1,
                "Media",
                "22/07/2026",
                "Resbalón por presencia de agua en el piso.",
                1001
        );

        AccionCorrectiva accion1 = new AccionCorrectiva(
                incidente1,
                "Pendiente",
                "25/07/2026",
                "Laura Hernández",
                "Colocar señalización y revisar el procedimiento de limpieza.",
                5001
        );

        System.out.println("===== DATOS DEL EMPLEADO =====");
        System.out.println(empleado1.getNombre());
        System.out.println(empleado1.getPuesto());
        System.out.println(empleado1.getDepartamento());

        System.out.println();

        System.out.println("===== DATOS DEL INCIDENTE =====");
        System.out.println(incidente1.getIdIncidente());
        System.out.println(incidente1.getDescripcion());
        System.out.println(incidente1.getFecha());
        System.out.println(incidente1.getGravedad());

        System.out.println();

        System.out.println("===== EMPLEADO DEL INCIDENTE =====");
        System.out.println(incidente1.getEmpleado().getNombre());

        System.out.println();

        System.out.println("===== ACCIÓN CORRECTIVA =====");
        System.out.println(accion1.getIdAccion());
        System.out.println(accion1.getDescripcion());
        System.out.println(accion1.getResponsable());
        System.out.println(accion1.getFechaLimite());
        System.out.println(accion1.getEstado());

        System.out.println();

        System.out.println("===== INCIDENTE RELACIONADO =====");
        System.out.println(accion1.getIncidente().getDescripcion());
        System.out.println(accion1.getIncidente().getEmpleado().getNombre());
        System.out.println();

        System.out.println("===== SUPERVISOR EHS =====");

        SupervisorEHS supervisor = new SupervisorEHS(
                "Mariana Cruz",
                "Supervisora EHS",
                "Seguridad Industrial",
                2,
                8,
                "Alta"
        );

        supervisor.mostrarInformacion();
        supervisor.realizarActividad();
        supervisor.realizarAuditoria();

        System.out.println();

        System.out.println("===== TÉCNICO EHS =====");

        TecnicoEHS tecnico = new TecnicoEHS(
                "Carlos Ramírez",
                "Técnico EHS",
                "Seguridad Industrial",
                3,
                "Prevención de riesgos",
                true
        );

        tecnico.mostrarInformacion();
        tecnico.realizarActividad();
        tecnico.inspeccionarArea();

        System.out.println();

        System.out.println("===== PRUEBA DE HERENCIA =====");

        Empleado empleadoSupervisor = supervisor;
        Empleado empleadoTecnico = tecnico;

        empleadoSupervisor.realizarActividad();
        empleadoTecnico.realizarActividad();
    }
}
