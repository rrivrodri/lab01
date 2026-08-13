import java.util.ArrayList;
import java.util.List;

public class Entrenador {
    private String nombre;
    private List<Digimon> equipo;
    private int rondasGanadas;
    private int bonoSiguienteRonda; // Guarda el efecto para la siguiente ronda

    public Entrenador(String nombre) {
        this.nombre = nombre;
        this.equipo = new ArrayList<>();
        this.rondasGanadas = 0;
        this.bonoSiguienteRonda = 0;
    }

    public void agregarDigimon(Digimon d) {
        if (equipo.size() < 4) {
            equipo.add(d);
        }
    }

    public void agregarVictoria() {
        this.rondasGanadas++;
    }

    public String getNombre() { return nombre; }
    public List<Digimon> getEquipo() { return equipo; }
    public int getRondasGanadas() { return rondasGanadas; }
    public int getBonoSiguienteRonda() { return bonoSiguienteRonda; }
    
    public void setBonoSiguienteRonda(int bono) {
        this.bonoSiguienteRonda = bono;
    }
}