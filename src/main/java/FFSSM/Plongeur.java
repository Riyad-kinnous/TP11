package FFSSM;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Plongeur {

    private String nom;
    private String prenom;
    private Set<Licence> licences;

    // Constructeur
    public Plongeur(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
        this.licences = new HashSet<>();
    }

    // Méthode pour ajouter une licence
    public void ajouterLicence(Licence licence) {
        licences.add(licence);
    }

    // Méthode pour obtenir la licence actuelle (la plus récente)
    public Licence licenceActuelle() {
        return licences.isEmpty() ? null : licences.iterator().next(); // On simplifie ici pour l'exemple
    }
}
