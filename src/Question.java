public class Question {

    private static final int NUM_RESPOSTES = 3;

    private String text;
    private String categoria;
    private answer[] respostes;

    public Question(String text, String categoria, String[] textosRespostes, char lletraCorrecta) {

        setText(text);
        setCategoria(categoria);

        if (textosRespostes == null || textosRespostes.length != NUM_RESPOSTES) {
            throw new IllegalArgumentException("Cal exactament 3 respostes");
        }

        lletraCorrecta = Character.toUpperCase(lletraCorrecta);

        this.respostes = new answer[NUM_RESPOSTES];

        for (int i = 0; i < NUM_RESPOSTES; i++) {
            char lletra = (char) ('A' + i);

            this.respostes[i] = new answer(
                    lletra,
                    textosRespostes[i],
                    lletra == lletraCorrecta
            );
        }
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("La pregunta no pot ser buida");
        }

        this.text = text.trim();
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("La categoria no pot ser buida");
        }

        this.categoria = categoria.trim();
    }

    public answer[] getRespostes() {
        return respostes;
    }

    public void mostrar() {
        System.out.println(text);

        for (answer resposta : respostes) {
            System.out.printf(
                    "  %c) %s%n",
                    resposta.getLletra(),
                    resposta.getText()
            );
        }
    }

    public boolean esCorrecta(char lletra) {

        lletra = Character.toUpperCase(lletra);

        for (answer resposta : respostes) {

            if (resposta.getLletra() == lletra) {
                return resposta.isCorrecta();
            }
        }

        return false;
    }

    public char getLletraCorrecta() {

        for (answer resposta : respostes) {

            if (resposta.isCorrecta()) {
                return resposta.getLletra();
            }
        }

        return ' ';
    }
}