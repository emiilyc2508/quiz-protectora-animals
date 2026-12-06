public class answer {

    private char lletra;
    private String text;
    private boolean correcta;

    public answer(char lletra, String text, boolean correcta) {
        setLletra(lletra);
        setText(text);
        this.correcta = correcta;
    }

    public char getLletra() {
        return lletra;
    }

    public void setLletra(char lletra) {
        lletra = Character.toUpperCase(lletra);

        if (lletra < 'A' || lletra > 'C') {
            throw new IllegalArgumentException("La lletra ha de ser A, B o C");
        }

        this.lletra = lletra;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("El text no pot ser buit");
        }

        this.text = text.trim();
    }

    public boolean isCorrecta() {
        return correcta;
    }

    public void setCorrecta(boolean correcta) {
        this.correcta = correcta;
    }
}