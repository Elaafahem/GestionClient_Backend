package gestCltient.backEnd;


import gestCltient.backEnd.model.DemandeReparation;
import gestCltient.backEnd.model.PieceRechange;
import gestCltient.backEnd.model.Reparation;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;

class ReparationTest {

    @Test
    void testReparationConstructor() {
        DemandeReparation demandeReparation = new DemandeReparation(); // Assuming a suitable constructor
        PieceRechange pieceRechange = new PieceRechange(); // Assuming a suitable constructor

        Reparation reparation = new Reparation(1L, new Date(), "Test Description", 100.00, 2.5, demandeReparation, pieceRechange);

        assertEquals(1L, reparation.getId());
        assertNotNull(reparation.getDateRep());
        assertEquals("Test Description", reparation.getDescription());
        assertEquals(100.00, reparation.getTarifHMO());
        assertEquals(2.5, reparation.getTempsMO());
        assertEquals(demandeReparation, reparation.getDemandeReparation());
        assertEquals(pieceRechange, reparation.getPieceRechange());
    }

    @Test
    void testSettersAndGetters() {
        DemandeReparation demandeReparation = new DemandeReparation(); // Assuming a suitable constructor
        PieceRechange pieceRechange = new PieceRechange(); // Assuming a suitable constructor

        Reparation reparation = new Reparation();

        reparation.setId(1L);
        reparation.setDateRep(new Date());
        reparation.setDescription("Updated Description");
        reparation.setTarifHMO(150.00);
        reparation.setTempsMO(3.0);
        reparation.setDemandeReparation(demandeReparation);
        reparation.setPieceRechange(pieceRechange);

        assertEquals(1L, reparation.getId());
        assertNotNull(reparation.getDateRep());
        assertEquals("Updated Description", reparation.getDescription());
        assertEquals(150.00, reparation.getTarifHMO());
        assertEquals(3.0, reparation.getTempsMO());
        assertEquals(demandeReparation, reparation.getDemandeReparation());
        assertEquals(pieceRechange, reparation.getPieceRechange());
    }
}
