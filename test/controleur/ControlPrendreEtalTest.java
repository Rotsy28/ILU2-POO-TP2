package controleur;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import personnages.Chef;
import personnages.Gaulois;
import villagegaulois.Village;

class ControlPrendreEtalTest {
	private Village village;
	private Chef abraracourcix;
	private ControlVerifierIdentite controlVerifierIdentite;
	private ControlPrendreEtal controlPrendreEtal;

	@BeforeEach
	void initialiserSituation() {
		village= new Village("le village des irréductibles", 10, 5);
		abraracourcix = new Chef("Abraracourcix", 10, village);
		village.setChef(abraracourcix);
		controlVerifierIdentite = new ControlVerifierIdentite(village);
		controlPrendreEtal = new ControlPrendreEtal(controlVerifierIdentite,village);
	}

	@Test
	void testControlPrendreEtal() {
		assertNotNull(controlPrendreEtal);
	}
	
	@Test
	void testresteEtals() {
		assertTrue(controlPrendreEtal.resteEtals());
		
		for (int i = 1; i <= 5; i++) {
            Gaulois gaulois = new Gaulois("Gaulois" + i, 10);
            village.ajouterHabitant(gaulois);
            village.installerVendeur(gaulois, "fleurs", 5);
        }
		
		assertFalse(controlPrendreEtal.resteEtals());
	}
	
	@Test
	void testprendreEtal() {
		Gaulois bonemine = new Gaulois("Bonemine", 10);
		village.ajouterHabitant(bonemine);
		int numeroEtal=controlPrendreEtal.prendreEtal("Bonemine", "fleurs", 5);
		assertNotEquals(-1, numeroEtal);
		
	}
	
	@Test
	void testverifierIdentite() {
		Gaulois bonemine = new Gaulois("Bonemine", 10);
		village.ajouterHabitant(bonemine);
		assertTrue(controlPrendreEtal.verifierIdentite("Bonemine"));
		assertFalse(controlPrendreEtal.verifierIdentite("Inconnu"));
		
	}

}
