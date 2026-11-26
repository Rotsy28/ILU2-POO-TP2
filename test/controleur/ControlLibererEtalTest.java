package controleur;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import personnages.Chef;
import personnages.Gaulois;
import villagegaulois.Village;

class ControlLibererEtalTest {
	
	private Village village;
    private Chef abraracourcix;
    private ControlLibererEtal controlLibererEtal;
    private ControlTrouverEtalVendeur controlTrouverEtalVendeur;

    @BeforeEach
    public void initialiserSituation() {
        village = new Village("le village des irréductibles", 10, 5);

        abraracourcix = new Chef("Abraracourcix", 10, village);
        village.setChef(abraracourcix);
        controlTrouverEtalVendeur = new ControlTrouverEtalVendeur(village);
        controlLibererEtal = new ControlLibererEtal(controlTrouverEtalVendeur);
		  
    }

	@Test
	void testControlLibererEtalTest() {
		assertNotNull(controlLibererEtal);
	}

	@Test
	void testlibererEtal() {
		Gaulois bonemine = new Gaulois("Bonemine", 10);
        village.installerVendeur(bonemine, "fleurs", 5);
        village.ajouterHabitant(bonemine);
        
		String[] libereretal= controlLibererEtal.libererEtal("Bonemine");
		assertNotNull(libereretal);
		
        assertEquals("true", libereretal[0]);
        assertEquals("Bonemine", libereretal[1]);
        assertEquals("fleurs", libereretal[2]);
        assertEquals("5", libereretal[3]);
        assertEquals("0", libereretal[4]);
	} 
	
	@Test
	void testControlLibererEtalTestvendeurnull() {
		String[] libereretal= controlLibererEtal.libererEtal("Bonemine");
		assertNull(libereretal);
		
	}
	
	@Test
	void testControlLibererEtalTestetalnull() {
		Gaulois bonemine = new Gaulois("Bonemine", 10);
        village.ajouterHabitant(bonemine);
        
		String[] libereretal= controlLibererEtal.libererEtal("Bonemine");
		assertNull(libereretal);

	}
	
	
	
}
