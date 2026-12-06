import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        QuestionBank bancAbans = new QuestionBank("Abans d'adoptar");
        QuestionBank bancSalut = new QuestionBank("Salut i higiene");
        QuizEngine motor = new QuizEngine(teclat);
        ArrayList<GameRecord> partides = new ArrayList<GameRecord>();

        System.out.println("=== QUIZ: TINENÇA RESPONSABLE D'ANIMALS ===");
        String nomJugador = motor.demanarNom();
        System.out.println("Hola, " + nomJugador + "!");

        boolean tornarAJugar = true;
        while (tornarAJugar) {

            // Menú de categories amb validació
            int opcio = 0;
            while (opcio != 1 && opcio != 2) {
                System.out.println();
                System.out.println("Tria una categoria:");
                System.out.println("1) Abans d'adoptar");
                System.out.println("2) Salut i higiene");
                System.out.print("Opció: ");
                String text = teclat.nextLine().trim();

                if (text.equals("1")) {
                    opcio = 1;
                } else if (text.equals("2")) {
                    opcio = 2;
                } else {
                    System.out.println("Opció no vàlida. Escriu 1 o 2.");
                }
            }

            // Quantes preguntes vol aquesta partida
            int numPreguntes = motor.demanarNumPreguntes();

            GameRecord registre;
            if (opcio == 1) {
                registre = motor.jugarPartida(bancAbans, nomJugador, numPreguntes);
            } else {
                registre = motor.jugarPartida(bancSalut, nomJugador, numPreguntes);
            }
            partides.add(registre);

            // Tornar a jugar amb validació
            String resposta = "";
            while (!resposta.equals("S") && !resposta.equals("N")) {
                System.out.println();
                System.out.print("Vols jugar un altre cop? (S/N): ");
                resposta = teclat.nextLine().trim().toUpperCase();
                if (!resposta.equals("S") && !resposta.equals("N")) {
                    System.out.println("Entrada no vàlida. Escriu S o N.");
                }
            }
            if (resposta.equals("N")) {
                tornarAJugar = false;
            }
        }

        // Estadístiques acumulades
        System.out.println();
        System.out.println("=== ESTADÍSTIQUES ACUMULADES ===");
        int totalEncerts = 0;
        int totalPreguntes = 0;
        int numero = 1;

        for (GameRecord partida : partides) {
            System.out.print("Partida " + numero + " -> ");
            partida.mostrarEstadistiques();
            totalEncerts = totalEncerts + partida.getEncerts();
            totalPreguntes = totalPreguntes + partida.getTotalPreguntes();
            numero++;
        }

        int decimes = totalEncerts * 1000 / totalPreguntes;
        System.out.println();
        System.out.println("Jugador: " + nomJugador);
        System.out.println("Partides jugades: " + partides.size());
        System.out.println("Encerts totals: " + totalEncerts + " de " + totalPreguntes);
        System.out.println("Percentatge global: " + (decimes / 10.0) + "%");
        System.out.println("Gràcies per jugar, " + nomJugador + "!");

        teclat.close();
    }
}
