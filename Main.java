
package ecole;

public class Main {

    public static void main(String[] args) {

        Etudiant e1 = new Etudiant(
            "Ahmed", "Ali", "ahmed@gmail.com", "E001"
        );

        Etudiant e2 = new Etudiant(
            "Sarra", "Mohamed", "sarra@gmail.com", "E002"
        );

        // Ajouter les notes
        e1.ajouterNote(14);
        e1.ajouterNote(16);
        e1.ajouterNote(12);

        e2.ajouterNote(18);
        e2.ajouterNote(15);
        e2.ajouterNote(17);

        Enseignant ens1 = new Enseignant(
            "Sami", "Ben Ali",
            "sami@gmail.com", "Informatique", 20
        );

        Enseignant ens2 = new Enseignant(
            "Amira", "Haddad",
            "amira@gmail.com", "Gestion", 15
        );

        Personne[] personnes = {
            e1, e2, ens1, ens2
        };

        for (int i = 0; i < personnes.length; i++) {

            personnes[i].afficherInfos();

        }
    }
}
