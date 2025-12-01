package FFSSM;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;


public class DiplomeDeMoniteur {

    private final int numeroDiplome;
    private final Plongeur possesseur;
    private List<Embauche> embauches;  
    public DiplomeDeMoniteur(Plongeur possesseur, int numeroDiplome) {
        this.numeroDiplome = numeroDiplome;
        this.possesseur = possesseur;
        this.embauches = new ArrayList<>();  
    }

    /**
     * Si ce moniteur n'a pas d'embauche, ou si sa dernière embauche est terminée,
     * ce moniteur n'a pas d'employeur.
     * @return l'employeur actuel de ce moniteur ou null s'il n'en a pas
     */
    public Club employeurActuel() {
        if (!embauches.isEmpty()) {
            
            Embauche derniereEmbauche = embauches.get(embauches.size() - 1);
            
            if (derniereEmbauche.getFin() == null || !derniereEmbauche.getFin().isBefore(LocalDate.now())) {
                return derniereEmbauche.getClub(); 
            }
        }
        return null;  // Si pas d'embauche en cours
    }

    /**
     * Enregistrer une nouvelle embauche pour cet employeur
     * @param employeur le club employeur
     * @param debutNouvelle la date de début de l'embauche
     */
    public void nouvelleEmbauche(Club employeur, LocalDate debutNouvelle) {
        // Créer une nouvelle embauche et l'ajouter à la liste
        Embauche embauche = new Embauche(debutNouvelle,this, employeur);
        embauches.add(embauche);  
    }

    /**
     * Récupérer la liste de toutes les embauches du moniteur
     * @return la liste des embauches
     */
    public List<Embauche> emplois() {
        return embauches;  
    }

   
    public int getNumeroDiplome() {
        return numeroDiplome;
    }

    public Plongeur getPossesseur() {
        return possesseur;
    }
}
