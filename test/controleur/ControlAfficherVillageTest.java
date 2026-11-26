package controleur;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import personnages.Chef;
import villagegaulois.Village;

class ControlAfficherVillageTest {

    private Village village;
    private Chef abraracourcix;
    private ControlAfficherVillage controlAfficherVillage;

    @BeforeEach
    public void initialiserSituation() {
        village = new Village("le village des irréductibles", 10, 5);

        abraracourcix = new Chef("Abraracourcix", 10, village);
        village.setChef(abraracourcix);

        controlAfficherVillage = new ControlAfficherVillage(village);
    }

    @Test
    void testcontrolAfficherVillage() {
        assertNotNull(controlAfficherVillage, "Constructeur ne renvoie pas null");
    }
    
    @Test
    void testdonnerNomVillage() {
    	String nomvillage= controlAfficherVillage.donnerNomVillage();
    	assertEquals("le village des irréductibles", nomvillage);
    }
    
    @Test 
    void testdonnerNbEtals() {
    	int nbetals= controlAfficherVillage.donnerNbEtals();
    	assertEquals(5, nbetals);
    }
    
    @Test
    void testdonnerNomsVillageois() {
    	String[] nomvillageois= controlAfficherVillage.donnerNomsVillageois();
    	assertEquals(nomvillageois[0],"Abraracourcix");
    } 
    
    
}