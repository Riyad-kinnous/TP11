/**
 * @(#) Plongee.java
 */
package FFSSM;

import java.time.LocalDate;
import java.util.Set;
import java.util.HashSet;


public class Plongee {

	public Site lieu;

	public DiplomeDeMoniteur chefDePalanquee;

	public LocalDate date;

	public int profondeur;

	public int duree;

	private Set<Plongeur> participants;

	public Plongee(Site lieu, DiplomeDeMoniteur chefDePalanquee, LocalDate date, int profondeur, int duree) {
		this.lieu = lieu;
		this.chefDePalanquee = chefDePalanquee;
		this.date = date;
		this.profondeur = profondeur;
		this.duree = duree;
		this.participants = new HashSet<>();

	}

	 public void ajouteParticipant(Plongeur participant) {
        participants.add(participant);
    }

	/**
	 * Détermine si la plongée est conforme. 
	 * Une plongée est conforme si tous les plongeurs de la palanquée ont une
	 * licence valide à la date de la plongée
	 * @return vrai si la plongée est conforme
	 */
	public boolean estConforme() {
        for (Plongeur plongeur : participants) {
            if (!plongeur.licenceActuelle().estValide(date)) {
                return false;  // Si un plongeur n'a pas de licence valide, la plongée n'est pas conforme
            }
        }
        return true;  // La plongée est conforme si tous les plongeurs ont une licence valide
    }

}
