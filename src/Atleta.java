public class Atleta extends Participante {
    private String disciplina;

    public Atleta(String nombre, int edad, String disciplina) throws DatosInvalidosException {
        super(nombre, edad);
        if (disciplina == null || disciplina.isEmpty()) {
            throw new DatosInvalidosException("La disciplina no puede estar vacía.");
        }
        this.disciplina = disciplina;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Atleta: " + nombre + " | Edad: " + edad + " | Disciplina: " + disciplina);
    }
}
