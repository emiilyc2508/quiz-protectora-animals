import java.util.Random;
import java.util.Scanner;

public class QuizEngine {
    private Scanner teclat;
    private Random aleatori;
    private final int MIN_PREGUNTES = 5;
    private final int MAX_PREGUNTES = 20;

    public QuizEngine(Scanner teclat) {
        if (teclat == null) {
            this.teclat = new Scanner(System.in);
        } else {
            this.teclat = teclat;
        }
        this.aleatori = new Random();
    }

    public int getMinPreguntes() {
        return MIN_PREGUNTES;
    }

    public int getMaxPreguntes() {
        return MAX_PREGUNTES;
    }

    // Demana el nom i repeteix fins que no estigui buit
    public String demanarNom() {
        String nom = "";
        while (nom.equals("")) {
            System.out.print("Introdueix nom: ");
            nom = teclat.nextLine().trim();
            if (nom.equals("")) {
                System.out.println("El nom no pot estar buit.");
            }
        }
        return nom;
    }

    // Demana quantes preguntes vol respondre (entre 5 i 20)
    public int demanarNumPreguntes() {
        int numero = 0;
        while (numero == 0) {
            System.out.print("Quantes preguntes vols respondre? (" + MIN_PREGUNTES + "-" + MAX_PREGUNTES + "): ");
            String text = teclat.nextLine().trim();

            // Comparem el text amb cada número possible
            for (int i = MIN_PREGUNTES; i <= MAX_PREGUNTES; i++) {
                if (text.equals("" + i)) {
                    numero = i;
                }
            }

            if (numero == 0) {
                System.out.println("Entrada no vàlida. Escriu un número entre "
                        + MIN_PREGUNTES + " i " + MAX_PREGUNTES + ".");
            }
        }
        return numero;
    }

    // Juga una partida completa i retorna el seu resum
    public GameRecord jugarPartida(QuestionBank banc, String nomJugador, int totalPreguntes) {
        boolean[] usades = new boolean[banc.getTotalPreguntes()];
        int encerts = 0;
        int fetes = 0;

        System.out.println();
        System.out.println("=== Categoria: " + banc.getCategoria() + " ===");

        while (fetes < totalPreguntes) {
            int posicio = aleatori.nextInt(banc.getTotalPreguntes());

            if (!usades[posicio]) {
                usades[posicio] = true;
                fetes++;

                Question pregunta = banc.getPregunta(posicio);
                mostrarPregunta(pregunta, fetes, totalPreguntes);
                char resposta = llegirResposta();

                if (pregunta.esCorrecta(resposta)) {
                    System.out.println("Correcte!");
                    encerts++;
                } else {
                    System.out.println("Incorrecte. La resposta correcta era "
                            + pregunta.getLletraCorrecta() + ") "
                            + pregunta.getTextRespostaCorrecta());
                }
            }
        }

        GameRecord registre = new GameRecord(nomJugador, banc.getCategoria(), totalPreguntes, encerts);

        System.out.println();
        System.out.println("--- Estadístiques de la partida ---");
        registre.mostrarEstadistiques();
        return registre;
    }

    private void mostrarPregunta(Question pregunta, int numero, int total) {
        String lletres = "ABC";
        Answer[] respostes = pregunta.getRespostes();

        System.out.println();
        System.out.println("Pregunta " + numero + "/" + total + ": " + pregunta.getEnunciat());
        for (int i = 0; i < respostes.length; i++) {
            System.out.println(lletres.charAt(i) + ") " + respostes[i].getText());
        }
    }

    // Repeteix fins que l'usuari escrigui A, B o C
    private char llegirResposta() {
        char resposta = ' ';
        boolean valida = false;

        while (!valida) {
            System.out.print("La teva resposta (A, B o C): ");
            String text = teclat.nextLine().trim().toUpperCase();

            if (text.length() == 1) {
                char lletra = text.charAt(0);
                if (lletra == 'A' || lletra == 'B' || lletra == 'C') {
                    resposta = lletra;
                    valida = true;
                }
            }

            if (!valida) {
                System.out.println("Entrada no vàlida. Escriu només A, B o C.");
            }
        }
        return resposta;
    }
}
