package controleur;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import personnages.Chef;
import personnages.Gaulois;
import villagegaulois.Village;

class ControlAfficherMarcheTest {

    private Village village;
    private Chef abraracourcix;
    private ControlAfficherMarche controlAfficherMarche;

    @BeforeEach
    public void initialiserSituation() {
        village = new Village("le village des irréductibles", 10, 5);

        abraracourcix = new Chef("Abraracourcix", 10, village);
        village.setChef(abraracourcix);

        controlAfficherMarche = new ControlAfficherMarche(village);
    }
     
    
    @Test
    void testControlAfficherMarche() {
        assertNotNull(controlAfficherMarche);
    }
    
    @Test
    void testDonnerInfosMarcheVide() {
        String[] infos = controlAfficherMarche.donnerInfosMarche();

        assertNotNull(infos); 
        assertEquals(0, infos.length);
    }
    
    
    @Test
    void testDonnerInfosMarcheAvecVendeur() {
        Gaulois bonemine = new Gaulois("Bonemine", 10);
        village.installerVendeur(bonemine, "fleurs", 5);

        String[] infos = controlAfficherMarche.donnerInfosMarche();

        assertEquals(3, infos.length);
        assertEquals("Bonemine", infos[0]);
        assertEquals("5", infos[1]);
        assertEquals("fleurs", infos[2]);
    }
    

}