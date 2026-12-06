public class QuestionBank {
    private String categoria;
    private Question[] preguntes;

    public QuestionBank(String categoria) {
        setCategoria(categoria);
        this.preguntes = new Question[20];
        if (this.categoria.equals("Abans d'adoptar")) {
            omplirAbansAdoptar();
        } else {
            omplirSalutHigiene();
        }
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        if (categoria == null || categoria.trim().equals("")) {
            System.out.println("Error: la categoria no pot estar buida.");
            this.categoria = "Sense categoria";
        } else {
            this.categoria = categoria;
        }
    }

    public int getTotalPreguntes() {
        return preguntes.length;
    }

    public Question getPregunta(int posicio) {
        if (posicio < 0 || posicio >= preguntes.length) {
            System.out.println("Error: posició de pregunta no vàlida.");
            return preguntes[0];
        }
        return preguntes[posicio];
    }

    // Crea una pregunta a partir dels textos; correcta val 0, 1 o 2
    private Question crearPregunta(String enunciat, String a, String b, String c, int correcta) {
        Answer[] respostes = new Answer[3];
        respostes[0] = new Answer(a, correcta == 0);
        respostes[1] = new Answer(b, correcta == 1);
        respostes[2] = new Answer(c, correcta == 2);
        return new Question(enunciat, respostes);
    }

    private void omplirAbansAdoptar() {
        preguntes[0] = crearPregunta("Quina és la primera pregunta que t'has de fer abans d'adoptar un animal?",
                "Quin és el més bonic", "Si podré assumir les seves cures i despeses durant tota la seva vida", "Quin és el més barat", 1);
        preguntes[1] = crearPregunta("Quant poden viure un gos o un gat?",
                "Uns 2 o 3 anys", "Uns 5 anys", "Més de 10 anys, de vegades fins a 15 o 20", 2);
        preguntes[2] = crearPregunta("On és millor aconseguir un animal de companyia?",
                "En una protectora o amb una adopció responsable", "Per Internet, sense conèixer el venedor", "Agafant-ne un al carrer sense avisar ningú", 0);
        preguntes[3] = crearPregunta("Es pot regalar un animal per sorpresa a algú sense preguntar-li?",
                "Sí, és un regal perfecte", "Sí, si és un cadell molt bufó", "No, la persona ha d'estar-hi d'acord i poder cuidar-lo", 2);
        preguntes[4] = crearPregunta("Què s'ha de valorar abans d'adoptar un animal?",
                "L'espai de casa, el temps lliure i la família", "Només el color del pèl", "Només el preu", 0);
        preguntes[5] = crearPregunta("Quin d'aquests és un cost habitual de tenir un animal?",
                "Cap, es mantenen sols", "Aliment, veterinari i vacunes", "Només la compra inicial", 1);
        preguntes[6] = crearPregunta("Per què no és bona idea adoptar un animal per impuls?",
                "Perquè costa massa decidir-se", "Perquè els animals no volen ser adoptats", "Perquè molts acaben abandonats quan passa la il·lusió", 2);
        preguntes[7] = crearPregunta("Què cal fer abans de portar l'animal a casa?",
                "Preparar un espai segur, aigua, menjar i un lloc per dormir", "Res, ja s'adaptarà", "Tancar-lo al balcó", 0);
        preguntes[8] = crearPregunta("Què s'ha de fer si algú de casa té al·lèrgia al pèl dels animals?",
                "Adoptar-lo igualment", "Consultar un metge i comprovar-ho abans", "Ignorar-ho", 1);
        preguntes[9] = crearPregunta("Quin element identifica legalment un gos?",
                "Una cinta de colors", "Un dibuix amb el seu nom", "El microxip registrat", 2);
        preguntes[10] = crearPregunta("Què significa ser responsable d'un animal?",
                "Cuidar-lo tota la vida i complir la llei", "Tenir-lo mentre és petit", "Deixar-lo anar si molesta", 0);
        preguntes[11] = crearPregunta("Què cal fer si has de marxar de vacances i tens un animal?",
                "Deixar-lo sol amb menjar per una setmana", "Deixar-lo al carrer", "Organitzar-li una cura segura amb una persona de confiança o una residència", 2);
        preguntes[12] = crearPregunta("Qui es fa càrrec dels danys que causa un animal?",
                "El propietari", "El veí", "Ningú", 0);
        preguntes[13] = crearPregunta("Si tens poc temps lliure, què és millor fer?",
                "Adoptar un gos molt actiu igualment", "Triar un animal que puguis cuidar bé o esperar a tenir més temps", "Adoptar-ne dos perquè es facin companyia", 1);
        preguntes[14] = crearPregunta("Per què cal informar-se sobre l'espècie o la raça abans d'adoptar?",
                "Per saber les seves necessitats d'espai, exercici i cures", "Només per saber el preu", "No cal informar-se", 0);
        preguntes[15] = crearPregunta("Es pot treure un animal salvatge del bosc per tenir-lo de mascota?",
                "Sí, si és petit", "Sí, si està sol", "No, normalment és il·legal i no s'adapta a viure a casa", 2);
        preguntes[16] = crearPregunta("Com és l'etapa inicial d'un cadell o d'un gatet?",
                "Necessita temps, paciència i educació", "No necessita res", "Es cria sol", 0);
        preguntes[17] = crearPregunta("Què has de fer si l'animal adoptat ha tingut un passat difícil?",
                "Castigar-lo", "Tenir paciència i, si cal, demanar ajuda a un professional", "Tornar-lo de seguida", 1);
        preguntes[18] = crearPregunta("Què acostuma a lliurar una protectora quan adoptes un animal?",
                "Res", "Un diploma", "Un contracte d'adopció i la cartilla sanitària", 2);
        preguntes[19] = crearPregunta("Si ja tens un animal, què has de fer abans d'incorporar-ne un altre?",
                "Res, ja es portaran bé", "Valorar si es portaran bé i presentar-los a poc a poc", "Posar-los junts i tancar la porta", 1);
    }

    private void omplirSalutHigiene() {
        preguntes[0] = crearPregunta("Cada quant s'ha de portar un animal de companyia al veterinari per fer-li una revisió?",
                "Mai, només si està malalt", "Almenys un cop a l'any", "Cada deu anys", 1);
        preguntes[1] = crearPregunta("Qui ha de pautar les vacunes i les desparasitacions?",
                "Un amic amb animals", "Una botiga de roba per a mascotes", "El veterinari", 2);
        preguntes[2] = crearPregunta("Què pot passar si no es desparasita un animal?",
                "Pot tenir paràsits i contagiar-los a altres animals i a persones", "Res", "Es torna més fort", 0);
        preguntes[3] = crearPregunta("Quina aigua ha de tenir sempre un animal?",
                "Aigua fresca i neta disponible tot el dia", "Aigua bruta", "Només quan menja", 0);
        preguntes[4] = crearPregunta("Quin d'aquests aliments és perillós per a gossos i gats?",
                "El pinso adequat a la seva edat", "La xocolata i la ceba", "L'aigua fresca", 1);
        preguntes[5] = crearPregunta("Per què és bo raspallar el pèl de l'animal?",
                "Per eliminar pèl mort i detectar paràsits o problemes a la pell", "Per fer-lo més alt", "Perquè pesi més", 0);
        preguntes[6] = crearPregunta("Es pot banyar un gos amb xampú per a persones?",
                "Sí, sempre", "No, cal un xampú adequat per a animals", "Només amb sabó de rentar plats", 1);
        preguntes[7] = crearPregunta("Per què és bo netejar les dents d'un animal?",
                "Per evitar el sarro i problemes a les genives", "Perquè estigui més content", "No serveix de res", 0);
        preguntes[8] = crearPregunta("Què s'ha de fer amb els excrements d'un gos al carrer?",
                "Deixar-los on són", "Tapar-los amb fulles", "Recollir-los amb una bossa i llençar-los a la paperera", 2);
        preguntes[9] = crearPregunta("Cada quant s'ha de netejar la sorrera d'un gat?",
                "Un cop al mes", "Retirar els excrements cada dia i canviar l'arena regularment", "Mai", 1);
        preguntes[10] = crearPregunta("Què has de fer si el teu animal vomita molt o no vol menjar durant dies?",
                "Esperar que passi sol", "Donar-li medicines de casa", "Anar al veterinari", 2);
        preguntes[11] = crearPregunta("Es poden donar medicines per a persones a un animal?",
                "Sí, sempre n'hi ha de bones", "Només si és petit", "No, només el que li receti el veterinari", 2);
        preguntes[12] = crearPregunta("Per a què serveix l'esterilització?",
                "Evita camades no desitjades i alguns problemes de salut", "Fa que mengi menys", "Fa que no es mogui", 0);
        preguntes[13] = crearPregunta("Què cal fer amb els animals en dies de molta calor?",
                "Deixar-los al sol", "Deixar-los dins d'un cotxe tancat", "Donar-los ombra, aigua fresca i evitar passejos a les hores més calentes", 2);
        preguntes[14] = crearPregunta("Per què cal una dieta equilibrada?",
                "Perquè només ha de menjar les sobres", "Perquè el pes i la salut depenen d'una bona alimentació", "Perquè no cal", 1);
        preguntes[15] = crearPregunta("Què pot passar si un animal té massa pes?",
                "Pot patir problemes de cor i d'articulacions", "Res", "Viu més anys", 0);
        preguntes[16] = crearPregunta("Per què cal revisar les orelles i les ungles de l'animal?",
                "Per detectar infeccions o ungles massa llargues que poden fer mal", "No cal revisar-les", "Només si ell ho demana", 0);
        preguntes[17] = crearPregunta("Què cal fer amb les puces i les paparres?",
                "Ignorar-les", "Fer servir antiparasitaris recomanats pel veterinari", "Banyar-lo amb colònia", 1);
        preguntes[18] = crearPregunta("Com ha de ser el lloc on dorm l'animal?",
                "Brut i humit", "A la intempèrie, sense cobertura", "Net, sec i protegit del fred i de la calor", 2);
        preguntes[19] = crearPregunta("Què és recomanable fer després de tocar animals o les seves coses?",
                "Rentar-se les mans", "Res", "Tocar-se la cara", 0);
    }
}
