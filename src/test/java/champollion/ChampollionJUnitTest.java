package champollion;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ChampollionJUnitTest {
	Enseignant untel;
	UE uml, java;
		
	@BeforeEach
	public void setUp() {
		untel = new Enseignant("untel", "untel@gmail.com");
		uml = new UE("UML");
		java = new UE("Programmation en java");
	}
	

	@Test
	public void testNouvelEnseignantSansService() {
		assertEquals(0, untel.heuresPrevues(),
                        "Un nouvel enseignant doit avoir 0 heures prévues");
	}
	
	@Test
	public void testAjouteHeures() {
                // 10h TD pour UML
		untel.ajouteEnseignement(uml, 0, 10, 0);

		assertEquals(10, untel.heuresPrevuesPourUE(uml),
                        "L'enseignant doit maintenant avoir 10 heures prévues pour l'UE 'uml'");

		// 20h TD pour UML
        untel.ajouteEnseignement(uml, 0, 20, 0);
                
		assertEquals(10 + 20, untel.heuresPrevuesPourUE(uml),
                        "L'enseignant doit maintenant avoir 30 heures prévues pour l'UE 'uml'");		
		
	}

	@Test // test si heures d'ue négatives 
    public void testAjouteEnseignementInvalide() {
        assertThrows(IllegalArgumentException.class,
                () -> untel.ajouteEnseignement(null, 5, 5, 5));
        assertThrows(IllegalArgumentException.class,
                () -> untel.ajouteEnseignement(uml, -1, 0, 0));
        assertThrows(IllegalArgumentException.class,
                () -> untel.ajouteEnseignement(uml, 0, -2, 0));
        assertThrows(IllegalArgumentException.class,
                () -> untel.ajouteEnseignement(uml, 0, 0, -3));
    }

	@Test
    public void testSousService() {
        // 191h TD -> en sous-service
        untel.ajouteEnseignement(uml, 0, 191, 0);
        assertTrue(untel.enSousService());

        // +1h TD = 192h TD -> plus en sous-service
        untel.ajouteEnseignement(uml, 0, 1, 0);
        assertFalse(untel.enSousService());
    }

	@Test
    public void testCoeffEtArrondiEquiTD() {
        // 10h CM (15) + 10h TD (10) + 10h TP (7.5) = 32.5 -> arrondi à 33
        untel.ajouteEnseignement(uml, 10, 10, 10);
        assertEquals(33, untel.heuresPrevuesPourUE(uml));

        // 1h CM (1.5) + 0h TD + 1h TP (0.75) = 2.25  arrondi à 2
        untel.ajouteEnseignement(java, 1, 0, 1);
        assertEquals(2, untel.heuresPrevuesPourUE(java));

        // Total sur les deux UE : 34.75 arrondi à 35
        assertEquals(35, untel.heuresPrevues());

	
}

@Test
public void testCasLimitesHeuresPrevuesEtResteAPlanifier() {
    assertEquals(0, untel.heuresPrevuesPourUE(null));
    assertEquals(0, untel.heuresPrevuesPourUE(java));
    assertEquals(0, untel.resteAPlanifier(null, TypeIntervention.CM));
    assertEquals(0, untel.resteAPlanifier(uml, null));
}



}
