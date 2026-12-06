import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

public class QuizEngine {

    public static final int MIN_QUESTIONS = 5;
    public static final int MAX_CONSECUTIVE_ERRORS = 3;
    public static final int STREAK_FOR_BONUS = 3;
    public static final int POINTS_PER_CORRECT = 10;
    public static final int BONUS_POINTS = 5;
    public static final int RANKING_SIZE = 3;

    /**
     * Missatges finals (fàcils de modificar). Posició 0: 0%-33%,
     * 1: 34%-66%, 2: 67%-99%, 3: 100%.
     */
    private static final String[] FINAL_MESSAGES = {
            "Estàs començant, però cada animal mereix una llar ben cuidada. Torna-ho a provar i aprendràs molt!",
            "Vas pel bon camí! Ja saps força coses sobre les mascotes. Una mica més i seràs un gran cuidador.",
            "Molt bé! Tens un gran nivell. Gairebé ets un expert en tinença responsable.",
            "PERFECTE! Ets un expert en benestar animal. Els animals tenen sort de tenir-te!"
    };

    private final QuestionBank bank;
    private final Scanner scanner;
    private final ArrayList<GameRecord> records;

    public QuizEngine(QuestionBank bank) {
        if (bank == null) {
            throw new IllegalArgumentException("El banc de preguntes no pot ser nul");
        }
        this.bank = bank;
        this.scanner = new Scanner(System.in);
        this.records = new ArrayList<>();
    }



    public static boolean isValidAnswer(String input) {
        if (input == null) {
            return false;
        }
        String clean = input.trim().toUpperCase();
        return clean.length() == 1 && clean.charAt(0) >= 'A' && clean.charAt(0) <= 'C';
    }

    public static boolean isPositiveInteger(String input) {
        if (input == null) {
            return false;
        }
        String clean = input.trim();
        if (clean.isEmpty() || clean.length() > 3) {
            return false;
        }
        for (int i = 0; i < clean.length(); i++) {
            if (!Character.isDigit(clean.charAt(i))) {
                return false;
            }
        }
        return true;
    }


    public static double calculatePercentage(int correct, int total) {
        if (total <= 0) {
            return 0.0;
        }
        return correct * 100.0 / total;
    }

    /**
     * Retorna el missatge final segons el percentatge. S'utilitza la part
     * entera: 33.33% -> 33 (nivell 1) i 66.67% -> 66 (nivell 2).
     */
    public static String getFeedbackMessage(double percentage) {
        int whole = (int) percentage;
        if (whole >= 100) {
            return FINAL_MESSAGES[3];
        } else if (whole >= 67) {
            return FINAL_MESSAGES[2];
        } else if (whole >= 34) {
            return FINAL_MESSAGES[1];
        }
        return FINAL_MESSAGES[0];
    }


    /** Demana el nom d'usuari fins que no sigui buit. */
    public String askUsername() {
        String name = "";
        while (name.isEmpty()) {
            System.out.print("Introdueix el teu nom d'usuari: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Error: el nom no pot estar buit.");
            }
        }
        return name;
    }

    /** Mostra el menú de categories i retorna la triada. */
    private String chooseCategory() {
        String[] categories = bank.getCategories();
        System.out.println("\n=== MENÚ PRINCIPAL: CATEGORIES ===");
        for (int i = 0; i < categories.length; i++) {
            System.out.printf("%d) %s%n", i + 1, categories[i]);
        }
        int option = readNumberInRange("Tria una categoria", 1, categories.length);
        return categories[option - 1];
    }

    /** Demana quantes preguntes es volen respondre (mínim 5). */
    private int askNumberOfQuestions(int max) {
        return readNumberInRange("Quantes preguntes vols respondre", MIN_QUESTIONS, max);
    }

    /** Llegeix un enter dins d'un rang, repetint fins que sigui vàlid. */
    private int readNumberInRange(String prompt, int min, int max) {
        while (true) {
            System.out.printf("%s (%d-%d): ", prompt, min, max);
            String input = scanner.nextLine();
            if (isPositiveInteger(input)) {
                int value = Integer.parseInt(input.trim());
                if (value >= min && value <= max) {
                    return value;
                }
            }
            System.out.printf("Error: introdueix un número entre %d i %d.%n", min, max);
        }
    }

    /** Llegeix una resposta A/B/C, repetint fins que sigui vàlida. */
    private char readAnswer() {
        while (true) {
            System.out.print("La teva resposta (A/B/C): ");
            String input = scanner.nextLine();
            if (isValidAnswer(input)) {
                return input.trim().toUpperCase().charAt(0);
            }
            System.out.println("Error: només s'accepta A, B o C.");
        }
    }

    /** Pregunta si es vol tornar a jugar (S/N). */
    public boolean askPlayAgain() {
        while (true) {
            System.out.print("\nVols tornar a jugar? (S/N): ");
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("S")) {
                return true;
            } else if (input.equals("N")) {
                return false;
            }
            System.out.println("Error: respon S o N.");
        }
    }

    // =====================================================
    // Partida
    // =====================================================

    /** Juga una partida completa i en guarda el resultat. */
    public void playGame(String username) {
        private int triarCategoria() {

            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Adopció responsable");
            System.out.println("2. Gossos");
            System.out.println("3. Gats");
            System.out.println("4. Salut i benestar animal");

            return readNumberInRange("Tria una categoria", 1, 4);
        }
        int amount = askNumberOfQuestions(bank.countQuestions(category));
        Question[] questions = bank.getRandomQuestions(category, amount);

        int correct = 0;
        int incorrect = 0;
        int streak = 0;
        int consecutiveErrors = 0;
        int score = 0;
        boolean gameOver = false;

        for (int i = 0; i < questions.length && !gameOver; i++) {
            System.out.printf("%nPregunta %d/%d%n", i + 1, amount);
            questions[i].display();
            char answer = readAnswer();

            if (questions[i].isCorrect(answer)) {
                correct++;
                streak++;
                consecutiveErrors = 0;
                score += POINTS_PER_CORRECT;
                System.out.println("✅ Correcte! +" + POINTS_PER_CORRECT + " punts");
                if (streak % STREAK_FOR_BONUS == 0) {
                    score += BONUS_POINTS;
                    System.out.println("🔥 Ratxa de " + streak + "! Bonus +" + BONUS_POINTS + " punts");
                }
            } else {
                incorrect++;
                streak = 0;
                consecutiveErrors++;
                System.out.println("❌ Incorrecte. La resposta correcta era la "
                        + questions[i].getCorrectLabel());
                if (consecutiveErrors >= MAX_CONSECUTIVE_ERRORS) {
                    gameOver = true;
                    System.out.println("\n💀 GAME OVER: " + MAX_CONSECUTIVE_ERRORS
                            + " errors consecutius.");
                }
            }
        }

        GameRecord record = new GameRecord(username, LocalDateTime.now(),
                correct, incorrect, score);
        records.add(record);
        showGameSummary(record);
    }

    /** Mostra el resum final d'una partida (percentatge sobre les respostes donades). */
    private void showGameSummary(GameRecord record) {
        double percentage = calculatePercentage(
                record.getCorrectAnswers(), record.getTotalAnswers());
        System.out.println("\n=== RESULTAT ===");
        System.out.println("Encerts: " + record.getCorrectAnswers());
        System.out.println("Errors: " + record.getIncorrectAnswers());
        System.out.printf("Percentatge d'encerts: %.2f%%%n", percentage);
        System.out.println("Puntuació: " + record.getScore());
        System.out.println(getFeedbackMessage(percentage));
    }

    // =====================================================
    // Estadístiques i rànquing
    // =====================================================

    /** Mostra totes les partides jugades. */
    public void showStatistics() {
        System.out.println("\n=== ESTADÍSTIQUES DE LES PARTIDES ===");
        if (records.isEmpty()) {
            System.out.println("No s'ha jugat cap partida.");
            return;
        }
        System.out.println(String.format("%-12s %-11s %-9s %8s %7s %10s %7s",
                "Usuari", "Data", "Hora", "Encerts", "Errors", "Percentatge", "Punts"));
        for (GameRecord record : records) {
            System.out.println(record);
        }
    }

    /** Mostra les millors partides ordenades per puntuació. */
    public void showRanking() {
        if (records.isEmpty()) {
            return;
        }
        // Còpia de la llista per no alterar l'ordre original
        ArrayList<GameRecord> sorted = new ArrayList<>(records);
        // Ordenació per selecció (de més a menys puntuació)
        for (int i = 0; i < sorted.size() - 1; i++) {
            int best = i;
            for (int j = i + 1; j < sorted.size(); j++) {
                if (sorted.get(j).getScore() > sorted.get(best).getScore()) {
                    best = j;
                }
            }
            GameRecord temp = sorted.get(i);
            sorted.set(i, sorted.get(best));
            sorted.set(best, temp);
        }

        System.out.println("\n=== RÀNQUING: MILLORS PARTIDES ===");
        int limit = Math.min(RANKING_SIZE, sorted.size());
        for (int i = 0; i < limit; i++) {
            GameRecord r = sorted.get(i);
            System.out.printf("%d. %-12s %4d punts (%.2f%% d'encerts)%n",
                    i + 1, r.getUsername(), r.getScore(), r.getPercentage());
        }
    }

    /** Número de partides guardades. */
    public int getGamesPlayed() {
        return records.size();
    }
    public QuizEngine(QuestionBank bank, Scanner scanner) {
        if (bank == null || scanner == null) {
            throw new IllegalArgumentException("El banc i el scanner no poden ser nuls");
        }
        this.bank = bank;
        this.scanner = scanner;
        this.records = new ArrayList<>();
    }

}