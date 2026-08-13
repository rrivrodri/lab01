import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    // Soporte para generar una lista base de Digimons
    public static List<Digimon> inicializarDigimonsBase() {
        List<Digimon> lista = new ArrayList<>();
        lista.add(new Digimon("Agumon", "Fuego", 50, 30, new Digievolucion("Greymon (Adult)", 15, 40)));
        lista.add(new Digimon("Palmon", "Planta", 45, 35, new Digievolucion("Togemon (Adult)", 15, 40)));
        lista.add(new Digimon("Gabumon", "Agua", 48, 38, new Digievolucion("Garurumon (Adult)", 15, 40)));
        lista.add(new Digimon("Tentomon", "Eléctrico", 40, 45, new Digievolucion("Kabuterimon (Adult)", 15, 40)));
        lista.add(new Digimon("Guilmon", "Fuego", 55, 25, new Digievolucion("Megidramon (Mega)", 20, 25)));
        lista.add(new Digimon("Gomamon", "Agua", 42, 50, new Digievolucion("Zudomon (Ultimate)", -10, 50))); 
        return lista;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Digimon> poolDigimons = inicializarDigimonsBase();

        System.out.println("=== BIENVENIDO A LA BATALLA DIGIMON ===");
        
        Entrenador j1 = new Entrenador("Entrenador 1");
        Entrenador j2 = new Entrenador("Entrenador 2");


        for(int i = 0; i < 4; i++){
            j1.agregarDigimon(inicializarDigimonsBase().get(i));
            j2.agregarDigimon(inicializarDigimonsBase().get(poolDigimons.size() - 1 - i));
        }

        Batalla batalla = new Batalla(j1, j2);
        boolean juegoActivo = true;

        // Evitamos usar "break", controlando el ciclo con la bandera booleana
        while (juegoActivo && batalla.getRondaActual() <= 4) {
            System.out.println("\n--- INICIA RONDA " + batalla.getRondaActual() + " ---");
            
            // Turno J1
            System.out.println(j1.getNombre() + ", elige tu Digimon:");
            for (int i = 0; i < j1.getEquipo().size(); i++) {
                Digimon d = j1.getEquipo().get(i);
                if (!d.isUsado()) {
                    System.out.println(i + ". " + d.getNombre() + " (" + d.getTipo() + ")");
                }
            }
            int indexJ1 = sc.nextInt();
            System.out.println("¿Deseas intentar activar la habilidad especial? (1=Si, 0=No)");
            boolean habJ1 = sc.nextInt() == 1;

            // Turno J2
            System.out.println("\n" + j2.getNombre() + ", elige tu Digimon:");
            for (int i = 0; i < j2.getEquipo().size(); i++) {
                Digimon d = j2.getEquipo().get(i);
                if (!d.isUsado()) {
                    System.out.println(i + ". " + d.getNombre() + " (" + d.getTipo() + ")");
                }
            }
            int indexJ2 = sc.nextInt();
            System.out.println("¿Deseas intentar activar la habilidad especial? (1=Si, 0=No)");
            boolean habJ2 = sc.nextInt() == 1;

            // Se envía a la lógica y se recibe el resultado a imprimir
            String logRonda = batalla.jugarRonda(indexJ1, habJ1, indexJ2, habJ2);
            System.out.println(logRonda);

            if (batalla.getRondaActual() > 4) {
                juegoActivo = false;
            }
        }


        System.out.println("=== FIN DEL JUEGO ===");
        System.out.println(j1.getNombre() + " ganó " + j1.getRondasGanadas() + " rondas.");
        System.out.println(j2.getNombre() + " ganó " + j2.getRondasGanadas() + " rondas.");

        if (j1.getRondasGanadas() > j2.getRondasGanadas()) {
            System.out.println("¡" + j1.getNombre() + " es el GANADOR ABSOLUTO!");
        } else if (j2.getRondasGanadas() > j1.getRondasGanadas()) {
            System.out.println("¡" + j2.getNombre() + " es el GANADOR ABSOLUTO!");
        } else {
            System.out.println("¡El encuentro termina en EMPATE!");
        }

        sc.close();
    }
}