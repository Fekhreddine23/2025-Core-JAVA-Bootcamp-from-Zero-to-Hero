package exos;

public class birthday {
    
/*Essayez de résoudre le problème par vous-même

Questions pour ce devoir
Supposons que vous souhaitiez organiser une fête d'anniversaire sans fin, où chaque jour de l'année, un invité fête son anniversaire. Combien de personnes devez-vous réunir pour une telle fête ?

Votre tâche dans ce programme consiste à écrire une méthode « FêteAnniversaireNeverEnding » qui simule la création d'un groupe de personnes, une personne à la fois. Chaque personne est supposée avoir un anniversaire choisi aléatoirement parmi tous les anniversaires possibles. Lorsqu'un membre de votre groupe fête son anniversaire chaque jour de l'année, votre programme doit renvoyer le nombre de personnes dans le groupe et quitter le programme.

Pour écrire votre solution, vous devez supposer les éléments suivants :

• Il y a 366 anniversaires possibles (y compris le 29 février).

• Tous les anniversaires sont équiprobables, y compris le 29 février. Il peut être utile de représenter les anniversaires par des entiers compris entre 0 et 365 inclus. */



    public static void main(String[] args) {
        System.out.println("Le nombre de personnes nécessaires pour une fête d'anniversaire sans fin est : " + FêteAnniversaireNeverEnding());
    }

    public static int FêteAnniversaireNeverEnding() {
        boolean[] anniversaires = new boolean[366];
        int nombreDePersonnes = 0;
        int anniversairesFêtés = 0;

        while (anniversairesFêtés < 366) {
            int anniversaire = (int) (Math.random() * 366);
            nombreDePersonnes++;

            if (!anniversaires[anniversaire]) {
                anniversaires[anniversaire] = true;
                anniversairesFêtés++;
            }
        }

        return nombreDePersonnes;
    }
}
