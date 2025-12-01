package FFSSM;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class ClubTest {

    private Plongeur plongeur;
    private Club club;
    private Licence licence;
    private DiplomeDeMoniteur diplome;
    private Plongee plongee;

    @BeforeEach
    public void setUp() {
        // Initialisation des objets avant chaque test
        plongeur = new Plongeur("Pierre", "Dupont");
        club = new Club(new DiplomeDeMoniteur(plongeur, 12345), "Plongée Club");
        licence = new Licence(plongeur, "L12345", LocalDate.of(2023, 1, 1), club);
        diplome = new DiplomeDeMoniteur(plongeur, 12345);
        plongeur.ajouterLicence(licence);

        // Créer une plongée
        Site site = new Site("Site1", "Plongée autour du Mont Saint Michel");
        plongee = new Plongee(site, new DiplomeDeMoniteur(plongeur, 12345), LocalDate.of(2023, 6, 1), 20, 40);
        plongee.ajouteParticipant(plongeur);
    }

    // Test de la validité de la licence
  @Test
   void testLicenceValide() {
    // La licence doit être valide à la date du 1er juin 2023
         assertTrue(licence.estValide(LocalDate.of(2023, 6, 1)), "La licence doit être valide à cette date");

    
}



    

    // Test de la conformité d'une plongée
    @Test
    void testPlongeeConforme() {
        assertTrue(plongee.estConforme(), "La plongée doit être conforme si tous les plongeurs ont une licence valide");
    }

    // Test de l'ajout d'une plongée à un club
    @Test
    void testOrganiserPlongee() {
        club.organisePlongee(plongee);
        assertEquals(0, club.plongeesNonConformes().size(), "Le club doit avoir organisé une plongée conforme");
    }

    // Test de l'employeur actuel d'un moniteur (enregistrement d'une embauche)
    @Test
    void testEmbaucheMoniteur() {
        Club employeur = new Club(new DiplomeDeMoniteur(plongeur, 12345), "Plongée Club");
        diplome.nouvelleEmbauche(employeur, LocalDate.of(2023, 1, 1));

        assertEquals(employeur, diplome.employeurActuel(), "Le moniteur doit avoir un employeur actuel");
    }

    // Test de la création d'une nouvelle embauche
    @Test
    void testNouvelleEmbauche() {
        Club employeur = new Club(new DiplomeDeMoniteur(plongeur, 12345), "Plongée Club");
        diplome.nouvelleEmbauche(employeur, LocalDate.of(2023, 1, 1));

        assertEquals(1, diplome.emplois().size(), "Il doit y avoir une embauche dans la liste");
    }

    // Test d'une plongée non conforme (plongeur sans licence valide)
    
}
