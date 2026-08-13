import java.util.Random;

public class Digievolucion {
    private String nombre;
    private int efectoAtaque;
    private int probabilidad;

    public Digievolucion(String nombre, int efectoAtaque, int probabilidad) {
        this.nombre = nombre;
        this.efectoAtaque = efectoAtaque;
        this.probabilidad = probabilidad;
    }

    // La habilidad base a la probabilidad (0-100)
    public boolean intentarActivar() {
        Random rand = new Random();
        int tirada = rand.nextInt(101); 
        return tirada <= probabilidad;
    }

    public String getNombre() { return nombre; }
    public int getEfectoAtaque() { return efectoAtaque; }
}