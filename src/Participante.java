public abstract class Participante {
    protected String nombre;
    protected int edad;

    public Participante(String nombre, int edad) throws DatosInvalidosException {
        if (nombre == null || nombre.isEmpty()) {
            throw new DatosInvalidosException("El nombre no puede estar vacío.");
        }
        if (edad <= 0) {
            throw new DatosInvalidosException("La edad debe ser mayor a cero.");
        }
        this.nombre = nombre;
        this.edad = edad;
    }

    public abstract void mostrarInfo();
}
