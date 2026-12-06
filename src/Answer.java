

    public class Answer {
        private String text;
        private boolean correcta;

        public Answer(String text, boolean correcta) {
            setText(text);
            this.correcta = correcta;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            if (text == null || text.trim().equals("")) {
                System.out.println("Error: el text de la resposta no pot estar buit");
                this.text = "Sense text";
            } else {
                this.text = text;
            }
        }

        public boolean isCorrecta() {
            return correcta;
        }

        public void setCorrecta(boolean correcta) {
            this.correcta = correcta;
        }
    }


