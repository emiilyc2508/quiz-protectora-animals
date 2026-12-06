public class Question {
    private String enunciat;
    private Answer[] respostes; // nomes 3 resposts

    public Question(String enunciat, Answer[] respostes) {
        setEnunciat(enunciat);
        setRespostes(respostes);
    }

    public String getEnunciat() {
        return enunciat;
    }

    public void setEnunciat(String enunciat) {
        if (enunciat == null || enunciat.trim().equals("")) {
            System.out.println("Error: l'enunciat no pot estar buit");
            this.enunciat = "Pregunta sense enunciat";
        } else {
            this.enunciat = enunciat;
        }
    }

    public Answer[] getRespostes() {
        return respostes;
    }

    // Valida condicions (3 respostes, 1 correcte)
    public void setRespostes(Answer[] respostes) {
        boolean valid = true;

        if (respostes == null || respostes.length != 3) {
            valid = false;
        } else {
            int correctes = 0;
            for (Answer r : respostes) {
                if (r == null) {
                    valid = false;
                } else if (r.isCorrecta()) {
                    correctes++;
                }
            }
            if (correctes != 1) {
                valid = false;
            }
        }

        if (valid) {
            this.respostes = respostes;
        } else {
            System.out.println("Error:  tenir 3 respostes i només 1 correcta.");
            this.respostes = new Answer[3];
            this.respostes[0] = new Answer("Resposta A", true);
            this.respostes[1] = new Answer("Resposta B", false);
            this.respostes[2] = new Answer("Resposta C", false);
        }
    }

    // Quina es correcte
    public char getLletraCorrecta() {
        String lletres = "ABC";
        for (int i = 0; i < respostes.length; i++) {
            if (respostes[i].isCorrecta()) {
                return lletres.charAt(i);
            }
        }
        return 'A'; // no hauria d'arribar mai aquí
    }

    public String getTextRespostaCorrecta() {
        for (int i = 0; i < respostes.length; i++) {
            if (respostes[i].isCorrecta()) {
                return respostes[i].getText();
            }
        }
        return "";
    }

    public boolean esCorrecta(char lletra) {
        return lletra == getLletraCorrecta();
    }
}
