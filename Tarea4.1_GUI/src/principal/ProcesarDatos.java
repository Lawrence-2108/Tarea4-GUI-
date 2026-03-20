package principal;

/**
 * Clase encargada de almacenar y presentar los datos del participante.
 */
public class ProcesarDatos {

    private String matricula;
    private String nombres;
    private String apellidos;
    private String cuatrimestre;

    public void capturarDatos(String matricula, String nombres, String apellidos, String cuatrimestre) {
        this.matricula = matricula == null ? "" : matricula.trim();
        this.nombres = nombres == null ? "" : nombres.trim();
        this.apellidos = apellidos == null ? "" : apellidos.trim();
        this.cuatrimestre = cuatrimestre == null ? "" : cuatrimestre.trim();
    }

    public String presentarDatos() {
        if (!hayDatosCapturados()) {
            return "No hay datos capturados todavía.";
        }

        return "DATOS DEL PARTICIPANTE\n"
                + "======================\n"
                + "Matrícula: " + matricula + "\n"
                + "Nombres: " + nombres + "\n"
                + "Apellidos: " + apellidos + "\n"
                + "Cuatrimestre cursado: " + cuatrimestre;
    }

    public boolean hayDatosCapturados() {
        return !matricula.isBlank()
                && !nombres.isBlank()
                && !apellidos.isBlank()
                && !cuatrimestre.isBlank();
    }
}
