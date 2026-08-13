public class Digimon {
    private String nombre;
    private String tipo;
    private int ataque;
    private int defensa;
    private boolean usado;
    private Digievolucion habilidad;

    public Digimon(String nombre, String tipo, int ataque, int defensa, Digievolucion habilidad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataque = ataque;
        this.defensa = defensa;
        this.habilidad = habilidad;
        this.usado = false;
    }

    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public int getAtaque() { return ataque; }
    public int getDefensa() { return defensa; }
    public Digievolucion getHabilidad() { return habilidad; }
    public boolean isUsado() { return usado; }

    public void marcarComoUsado() {
        this.usado = true;
    }
}