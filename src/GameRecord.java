
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
    public class GameRecord {
        private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

        private String username;
        private LocalDateTime finishDate;
        private int correctAnswers;
        private int incorrectAnswers;
        private int score; // puntos, incluidos los bonus de racha

        public GameRecord(String username, LocalDateTime finishDate,
                          int correctAnswers, int incorrectAnswers, int score) {
            setUsername(username);
            setFinishDate(finishDate);
            setCorrectAnswers(correctAnswers);
            setIncorrectAnswers(incorrectAnswers);
            setScore(score);
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            if (username == null || username.trim().isEmpty()) {
                throw new IllegalArgumentException("El nom d'usuari no pot ser buit");
            }
            this.username = username.trim();
        }

        public LocalDateTime getFinishDate() {
            return finishDate;
        }

        public void setFinishDate(LocalDateTime finishDate) {
            if (finishDate == null) {
                throw new IllegalArgumentException("La data no pot ser nul·la");
            }
            this.finishDate = finishDate;
        }

        public int getCorrectAnswers() {
            return correctAnswers;
        }

        public void setCorrectAnswers(int correctAnswers) {
            if (correctAnswers < 0) {
                throw new IllegalArgumentException("Els encerts no poden ser negatius");
            }
            this.correctAnswers = correctAnswers;
        }

        public int getIncorrectAnswers() {
            return incorrectAnswers;
        }

        public void setIncorrectAnswers(int incorrectAnswers) {
            if (incorrectAnswers < 0) {
                throw new IllegalArgumentException("Els errors no poden ser negatius");
            }
            this.incorrectAnswers = incorrectAnswers;
        }

        public int getScore() {
            return score;
        }

        public void setScore(int score) {
            if (score < 0) {
                throw new IllegalArgumentException("La puntuació no pot ser negativa");
            }
            this.score = score;
        }

        /** Total de preguntas respondidas. */
        public int getTotalAnswers() {
            return correctAnswers + incorrectAnswers;
        }

        /** Porcentaje de aciertos (0.0 si no se ha respondido nada). */
        public double getPercentage() {
            if (getTotalAnswers() == 0) {
                return 0.0;
            }
            return correctAnswers * 100.0 / getTotalAnswers();
        }

        public String getFormattedDate() {
            return finishDate.format(DATE_FORMAT);
        }

        public String getFormattedTime() {
            return finishDate.format(TIME_FORMAT);
        }

        /** Una línea con formato para la tabla de estadísticas. */
        @Override
        public String toString() {
            return String.format("%-12s %-11s %-9s %8d %7d %9.2f%% %7d",
                    username, getFormattedDate(), getFormattedTime(),
                    correctAnswers, incorrectAnswers, getPercentage(), score);
        }
    }



