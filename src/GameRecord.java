public class GameRecord {
    private String nomJugador;
    private String categoria;
    private int totalPreguntes;
    private int encerts;

    public GameRecord(String nomJugador, String categoria, int totalPreguntes, int encerts) {
        setNomJugador(nomJugador);
        setCategoria(categoria);
        setTotalPreguntes(totalPreguntes);  // primer el total...
        setEncerts(encerts);                // ...perquè els encerts depenen d'ell
    }

    public String getNomJugador() {
        return nomJugador;
    }

    public void setNomJugador(String nomJugador) {
        if (nomJugador == null || nomJugador.trim().equals("")) {
            System.out.println("Error: el nom del jugador no pot estar buit.");
            this.nomJugador = "Anònim";
        } else {
            this.nomJugador = nomJugador.trim();
        }
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        if (categoria == null || categoria.trim().equals("")) {
            System.out.println("Error: la categoria no pot estar buida.");
            this.categoria = "Desconeguda";
        } else {
            this.categoria = categoria;
        }
    }

    public int getTotalPreguntes() {
        return totalPreguntes;
    }

    public void setTotalPreguntes(int totalPreguntes) {
        if (totalPreguntes < 0) {
            System.out.println("Error: el total de preguntes no pot ser negatiu.");
            this.totalPreguntes = 0;
        } else {
            this.totalPreguntes = totalPreguntes;
        }
    }

    public int getEncerts() {
        return encerts;
    }

    public void setEncerts(int encerts) {
        if (encerts < 0 || encerts > totalPreguntes) {
            System.out.println("Error: els encerts han d'estar entre 0 i el total de preguntes.");
            this.encerts = 0;
        } else {
            this.encerts = encerts;
        }
    }

    // Els errors es calculen, no es guarden
    public int getErrors() {
        return totalPreguntes - encerts;
    }

    // Percentatge amb un decimal, sense usar res fora del temari
    public double getPercentatge() {
        if (totalPreguntes == 0) {
            return 0;
        }
        int decimes = encerts * 1000 / totalPreguntes;
        return decimes / 10.0;
    }

    public void mostrarEstadistiques() {
        System.out.println("Jugador: " + nomJugador
                + " | Categoria: " + categoria
                + " | Preguntes: " + totalPreguntes
                + " | Encerts: " + encerts
                + " | Errors: " + getErrors()
                + " | Percentatge: " + getPercentatge() + "%");
    }
}
