public class Equipo extends Participante {
    private String nombreEquipo;
    private int integrantes;

    public Equipo(String nombre, int edad, String nombreEquipo, int integrantes) throws DatosInvalidosException {
        super(nombre, edad);
        if (nombreEquipo == null || nombreEquipo.isEmpty()) {
            throw new DatosInvalidosException("El nombre del equipo no puede estar vacío.");
        }
        if (integrantes <= 0) {
            throw new DatosInvalidosException("El equipo debe tener al menos un integrante.");
        }
        this.nombreEquipo = nombreEquipo;
        this.integrantes = integrantes;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Equipo: " + nombreEquipo + " | Representante: " + nombre +
                " | Edad: " + edad + " | Integrantes: " + integrantes);
    }
}
