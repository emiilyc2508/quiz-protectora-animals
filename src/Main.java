import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        // Scanner creat directament al main i compartit amb el motor
        Scanner scanner = new Scanner(System.in);

        // 1. Càrrega de les preguntes en arrays estàtics (dins de QuestionBank)
        QuestionBank bank = new QuestionBank();

        // 2. Creació del motor, que rep el banc de preguntes i el Scanner
        QuizEngine engine = new QuizEngine(bank, scanner);

        // 3. Benvinguda i nom d'usuari (es demana una sola vegada)
        showWelcome();
        String username = engine.askUsername();
        System.out.println("\nHola, " + username + "! Anem a aprendre a cuidar les mascotes.");

        // 4. Bucle principal: jugar mentre l'usuari vulgui repetir
        boolean playAgain;
        do {
            engine.playGame(username);         // categoria, nre. de preguntes, partida i resultat
            playAgain = engine.askPlayAgain(); // S/N
        } while (playAgain);

        // 5. Estadístiques de totes les partides i rànquing
        engine.showStatistics();
        engine.showRanking();

        // 6. Comiat i tancament del Scanner
        System.out.println("\nGràcies per jugar, " + username + "! Adopta, no compris. 🐶🐱");
        scanner.close();
    }

    /** Mostra la capçalera del joc. */
    private static void showWelcome() {
        System.out.println("==========================================");
        System.out.println("🐾 QUIZ DE TINENÇA RESPONSABLE DE MASCOTES 🐾");
        System.out.println("==========================================");
        System.out.println("Respon amb A, B o C. Mínim 5 preguntes.");
        System.out.println("Tres encerts seguits donen bonus, però tres");
        System.out.println("errors seguits acaben la partida (GAME OVER).\n");
    }
}