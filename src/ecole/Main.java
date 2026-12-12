package ecole;

public class Main {

    public static void main(String[] args) {

        Etudiant e1 = new Etudiant("Ben Ali", "Sami", "sami@ecole.tn", "ET001");
        e1.ajouterNote(14);
        e1.ajouterNote(16);
        e1.ajouterNote(12);

        Etudiant e2 = new Etudiant("Trabelsi", "Amira", "amira@ecole.tn", "ET002");
        e2.ajouterNote(17);
        e2.ajouterNote(15);

        Enseignant p1 = new Enseignant("Fathallah", "Karim", "karim@ecole.tn", "Java", 18);
        Enseignant p2 = new Enseignant("Jlassi", "Leila", "leila@ecole.tn", "Réseaux", 12);

        Personne[] personnes = { e1, e2, p1, p2 };

        for (Personne p : personnes) {
            p.afficherInfos();
            System.out.println("-------------------------");
        }
        Cours java = new Cours("Programmation Java", p1);
        java.inscrire(e1);
        java.inscrire(e2);
        java.afficherMeilleurEtudiant();
    }
}