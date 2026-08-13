public class Batalla {
    private Entrenador entrenador1;
    private Entrenador entrenador2;
    private int rondaActual;

    public Batalla(Entrenador entrenador1, Entrenador entrenador2) {
        this.entrenador1 = entrenador1;
        this.entrenador2 = entrenador2;
        this.rondaActual = 1;
    }

    public int getRondaActual() {
        return rondaActual;
    }

    private int calcularMultiplicador(String tipoAtacante, String tipoDefensor) {
        if (tipoAtacante.equals("Fuego") && tipoDefensor.equals("Planta")) return 20;
        if (tipoAtacante.equals("Planta") && tipoDefensor.equals("Agua")) return 20;
        if (tipoAtacante.equals("Agua") && tipoDefensor.equals("Fuego")) return 20;
        if (tipoAtacante.equals("Eléctrico") && tipoDefensor.equals("Agua")) return 20;

        if (tipoDefensor.equals("Fuego") && tipoAtacante.equals("Planta")) return -10;
        if (tipoDefensor.equals("Planta") && tipoAtacante.equals("Agua")) return -10;
        if (tipoDefensor.equals("Agua") && tipoAtacante.equals("Fuego")) return -10;
        if (tipoDefensor.equals("Agua") && tipoAtacante.equals("Eléctrico")) return -10;

        return 0; // Neutral
    }

    public String jugarRonda(int indiceD1, boolean usarHab1, int indiceD2, boolean usarHab2) {
        StringBuilder log = new StringBuilder();
        log.append("\n--- RESULTADOS RONDA ").append(rondaActual).append(" ---\n");

        Digimon d1 = entrenador1.getEquipo().get(indiceD1);
        Digimon d2 = entrenador2.getEquipo().get(indiceD2);

        d1.marcarComoUsado();
        d2.marcarComoUsado();

        int ataqueD1 = d1.getAtaque();
        int ataqueD2 = d2.getAtaque();


        ataqueD1 += entrenador1.getBonoSiguienteRonda();
        ataqueD2 += entrenador2.getBonoSiguienteRonda();
        log.append("Bonos de ronda pasada aplicados.\n");


        entrenador1.setBonoSiguienteRonda(0);
        entrenador2.setBonoSiguienteRonda(0);


        int mod1 = calcularMultiplicador(d1.getTipo(), d2.getTipo());
        int mod2 = calcularMultiplicador(d2.getTipo(), d1.getTipo());
        
        ataqueD1 += mod1;
        ataqueD2 += mod2;

        log.append(d1.getNombre()).append(" ataca a ").append(d2.getNombre()).append(" con modificador de tipo: ").append(mod1).append("\n");
        log.append(d2.getNombre()).append(" ataca a ").append(d1.getNombre()).append(" con modificador de tipo: ").append(mod2).append("\n");


        if (usarHab1) {
            log.append(entrenador1.getNombre()).append(" intenta usar ").append(d1.getHabilidad().getNombre()).append("... ");
            if (d1.getHabilidad().intentarActivar()) {
                int bono = d1.getHabilidad().getEfectoAtaque();
                ataqueD1 += bono;
                entrenador1.setBonoSiguienteRonda(bono); // Sumar a la SIGUIENTE ronda
                log.append("¡ÉXITO! Añade ").append(bono).append(" al ataque.\n");
            } else {
                log.append("Falló.\n");
            }
        }

        if (usarHab2) {
            log.append(entrenador2.getNombre()).append(" intenta usar ").append(d2.getHabilidad().getNombre()).append("... ");
            if (d2.getHabilidad().intentarActivar()) {
                int bono = d2.getHabilidad().getEfectoAtaque();
                ataqueD2 += bono;
                entrenador2.setBonoSiguienteRonda(bono);
                log.append("¡ÉXITO! Añade ").append(bono).append(" al ataque.\n");
            } else {
                log.append("Falló.\n");
            }
        }


        log.append("\n[Ataque Total] ").append(entrenador1.getNombre()).append(": ").append(ataqueD1).append("\n");
        log.append("[Ataque Total] ").append(entrenador2.getNombre()).append(": ").append(ataqueD2).append("\n");

        if (ataqueD1 > ataqueD2) {
            entrenador1.agregarVictoria();
            log.append(">>> ¡").append(entrenador1.getNombre()).append(" GANA LA RONDA! <<<\n");
        } else if (ataqueD2 > ataqueD1) {
            entrenador2.agregarVictoria();
            log.append(">>> ¡").append(entrenador2.getNombre()).append(" GANA LA RONDA! <<<\n");
        } else {
            log.append(">>> ¡EMPATE EN LA RONDA! <<<\n");
        }

        rondaActual++;
        return log.toString();
    }
}