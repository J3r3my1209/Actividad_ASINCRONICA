import java.util.ArrayList;

public class Evento {
    private String nombreEvento;
    private ArrayList<Participante> participantes;

    public Evento(String nombreEvento) {
        this.nombreEvento = nombreEvento;
        this.participantes = new ArrayList<>();
    }

    public void agregarParticipante(Participante p) {
        participantes.add(p);
    }

    public void mostrarParticipantes() {
        System.out.println("Evento: " + nombreEvento);
        if (participantes.isEmpty()) {
            System.out.println("No hay participantes registrados.");
        } else {
            for (Participante p : participantes) {
                p.mostrarInfo(); // Polimorfismo
            }
        }
    }
}
