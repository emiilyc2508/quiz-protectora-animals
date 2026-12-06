public class QuestionBank {

    private Question[] preguntesAdopcio;
    private Question[] preguntesGossos;
    private Question[] preguntesGats;
    private Question[] preguntesSalutAnimal;

    public QuestionBank() {

        preguntesAdopcio = new Question[11];
        preguntesGossos = new Question[10];
        preguntesGats = new Question[11];
        preguntesSalutAnimal = new Question[11];

        carregarPreguntesAdopcio();
        carregarPreguntesGossos();
        carregarPreguntesGats();
        carregarPreguntesSalutAnimal();
    }

    private void carregarPreguntesAdopcio() {

        preguntesAdopcio[0] = new Question("Què és millor per ajudar els animals abandonats?",
                "Adopció responsable",
                new String[]{"Comprar un cadell", "Adoptar", "Regalar-ne un"}, 'B');

        preguntesAdopcio[1] = new Question("On pots adoptar un animal de companyia?",
                "Adopció responsable",
                new String[]{"En una protectora", "Agafant-ne un del carrer sense avisar", "En un mercat ambulant"}, 'A');

        preguntesAdopcio[2] = new Question("Què vol dir que un animal ha estat abandonat?",
                "Adopció responsable",
                new String[]{"Que s'ha perdut un moment", "Que l'amo el deixa sense cura ni atenció", "Que viu en un zoològic"}, 'B');

        preguntesAdopcio[3] = new Question("Abans d'adoptar, què és el més important pensar?",
                "Adopció responsable",
                new String[]{"Si està de moda", "Si t'agrada el seu color", "Si pots cuidar-lo durant tota la seva vida"}, 'C');

        preguntesAdopcio[4] = new Question("Quants anys pot viure un gos o un gat?",
                "Adopció responsable",
                new String[]{"Uns 6 mesos", "Entre 10 i 20 anys, segons l'animal", "Uns 100 anys"}, 'B');

        preguntesAdopcio[5] = new Question("Què cal fer si ja no pots cuidar la teva mascota?",
                "Adopció responsable",
                new String[]{"L'abandones al camp", "Busques una nova llar responsable o la portes a una protectora", "La deixes anar al parc"}, 'B');

        preguntesAdopcio[6] = new Question("Què és el microxip?",
                "Adopció responsable",
                new String[]{"Una joguina electrònica", "Una vacuna", "Un xip sota la pell que identifica l'animal"}, 'C');

        preguntesAdopcio[7] = new Question("Esterilitzar una mascota ajuda a...",
                "Adopció responsable",
                new String[]{"Evitar camades no desitjades i abandonaments", "Que no creixi", "Que aprengui més trucs"}, 'A');

        preguntesAdopcio[8] = new Question("Abandonar un animal és...",
                "Adopció responsable",
                new String[]{"Normal si és petit", "Un acte prohibit per la llei", "Una bona opció si és al camp"}, 'B');

        preguntesAdopcio[9] = new Question("Quina és la millor raó per adoptar?",
                "Adopció responsable",
                new String[]{"Perquè està de moda una raça", "Per fer fotos a les xarxes", "Perquè un animal necessita una llar i et comprometes a cuidar-lo"}, 'C');

        preguntesAdopcio[10] = new Question("Què sol incloure l'adopció en una protectora?",
                "Adopció responsable",
                new String[]{"Vacunes, xip i revisió veterinària", "Només un nom", "Res, només l'animal"}, 'A');
    }

    private void carregarPreguntesGossos() {

        preguntesGossos[0] = new Question("Cada quant ha de passejar un gos?",
                "Gossos",
                new String[]{"Un cop a la setmana", "Cada dia, diverses vegades", "Només si plou"}, 'B');

        preguntesGossos[1] = new Question("Quin aliment és perillós per a un gos?",
                "Gossos",
                new String[]{"La xocolata", "L'arròs bullit", "El pollastre cuit sense os"}, 'A');

        preguntesGossos[2] = new Question("Quanta aigua ha de tenir un gos?",
                "Gossos",
                new String[]{"Només la que demana", "Un cop al dia", "Sempre aigua fresca i neta"}, 'C');

        preguntesGossos[3] = new Question("Quin és el millor mètode per educar un gos?",
                "Gossos",
                new String[]{"Cridar-li i pegar-li", "Premis i paraules amables", "Ignorar-lo"}, 'B');

        preguntesGossos[4] = new Question("Quina cura sanitària necessita un gos?",
                "Gossos",
                new String[]{"Vacunes i revisions veterinàries", "Cap si sembla sa", "Només banys"}, 'A');

        preguntesGossos[5] = new Question("Què has de portar als passejos?",
                "Gossos",
                new String[]{"Un paraigua", "Un pal gran", "Una bossa per recollir les deposicions"}, 'C');

        preguntesGossos[6] = new Question("Es pot deixar un gos tancat al cotxe a l'estiu?",
                "Gossos",
                new String[]{"No, la calor pot ser mortal", "Sí, uns minuts amb les finestres tancades", "Sí, si dorm"}, 'A');

        preguntesGossos[7] = new Question("Per què cal raspallar el pèl d'un gos?",
                "Gossos",
                new String[]{"Perquè creixi més", "Per treure pèl mort i cuidar la pell", "Per canviar-li el color"}, 'B');

        preguntesGossos[8] = new Question("Què pot voler dir que un gos borda molt?",
                "Gossos",
                new String[]{"Que sempre és feliç", "Que no té aigua", "Que pot estar avorrit, ansiós o avisar-te de quelcom"}, 'C');

        preguntesGossos[9] = new Question("Què és socialitzar un gos?",
                "Gossos",
                new String[]{"Acostumar-lo de manera positiva a persones, animals i llocs", "Tancar-lo a casa", "Ensenyar-li a bordar"}, 'A');
    }

    private void carregarPreguntesGats() {

        preguntesGats[0] = new Question("Quantes hores al dia dorm un gat aproximadament?",
                "Gats",
                new String[]{"Unes 2 hores", "Entre 12 i 16 hores", "Mai no dorm"}, 'B');

        preguntesGats[1] = new Question("Què necessita tenir un gat a casa?",
                "Gats",
                new String[]{"Una caixa de sorra neta", "Una piscina", "Una cadena"}, 'A');

        preguntesGats[2] = new Question("Els gats adults poden beure llet de vaca?",
                "Gats",
                new String[]{"Sí, és el seu aliment ideal", "Només si és calenta", "No cal, molts són intolerants a la lactosa"}, 'C');

        preguntesGats[3] = new Question("Per què serveix un rascador?",
                "Gats",
                new String[]{"Per esmolar ungles, estirar-se i marcar territori", "Per rentar-se", "Per dormir"}, 'A');

        preguntesGats[4] = new Question("Quin aliment és tòxic per als gats?",
                "Gats",
                new String[]{"El pinso per a gats", "La ceba", "L'aigua"}, 'B');

        preguntesGats[5] = new Question("Quina alimentació necessita un gat?",
                "Gats",
                new String[]{"Només fruita", "Només verdures", "Rica en proteïna animal"}, 'C');

        preguntesGats[6] = new Question("Cada quant s'ha de netejar la caixa de sorra?",
                "Gats",
                new String[]{"Un cop al mes", "Cada dia, retirant els excrements", "Mai"}, 'B');

        preguntesGats[7] = new Question("Què vol dir quan un gat ronrona?",
                "Gats",
                new String[]{"Sol estar content, però també pot ser per estrès o dolor", "Sempre és feliç", "Té fam"}, 'A');

        preguntesGats[8] = new Question("Un gat que viu a casa necessita jocs?",
                "Gats",
                new String[]{"No, mai", "Només si és vell", "Sí, per fer exercici i evitar l'avorriment"}, 'C');

        preguntesGats[9] = new Question("Com ajudem un gat a beure més aigua?",
                "Gats",
                new String[]{"Aigua fresca en diversos punts o una font", "Donant-li refrescos", "Traient-li el bol"}, 'A');

        preguntesGats[10] = new Question("Cal raspallar un gat de pèl llarg?",
                "Gats",
                new String[]{"Mai", "Només si es mulla", "Sí, sovint, per evitar nusos i boles de pèl"}, 'C');
    }

    private void carregarPreguntesSalutAnimal() {

        preguntesSalutAnimal[0] = new Question("Què són les cinc llibertats del benestar animal?",
                "Salut i benestar animal",
                new String[]{"Normes d'un joc", "Cinc trucs d'ensinistrament", "Condicions bàsiques perquè l'animal no passi gana, dolor, por ni malestar i pugui ser ell mateix"}, 'C');

        // Continúa igual con las demás preguntas de salutAnimal...
    }

    public Question[] getPreguntesAdopcio() {
        return preguntesAdopcio;
    }

    public Question[] getPreguntesGossos() {
        return preguntesGossos;
    }

    public Question[] getPreguntesGats() {
        return preguntesGats;
    }

    public Question[] getPreguntesSalutAnimal() {
        return preguntesSalutAnimal;
    }
}