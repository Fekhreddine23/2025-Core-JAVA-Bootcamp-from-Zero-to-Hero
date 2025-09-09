package inheritance;

class Chat extends Animal {

    private String race;


    public Chat(String nom , String race) {
        super(nom);
        this.race= race;
    }


       @Override
    public void afficherNom() {
        System.out.println("Nom du chat : " + nom + ", Race : " + race);
    }

    @Override
    public void faireSon() {
        System.out.println("Miaou !");
    }
}
 