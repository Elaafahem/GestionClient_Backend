package gestCltient.backEnd;

import gestCltient.backEnd.model.Facture;
import gestCltient.backEnd.model.Reparation;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;

class FactureTest {

    @Test
    void testFactureConstructor() {
        Reparation reparation = new Reparation(); // Assuming a suitable constructor
        Facture facture = new Facture(1L, new Date(), 250.00, reparation);

        assertEquals(1L, facture.getId());
        assertNotNull(facture.getDate());
        assertEquals(250.00, facture.getMontantTotal());
        assertEquals(reparation, facture.getReparation());
    }

    @Test
    void testSettersAndGetters() {
        Reparation reparation = new Reparation(); // Assuming a suitable constructor
        Facture facture = new Facture();

        facture.setId(1L);
        facture.setDate(new Date());
        facture.setMontantTotal(250.00);
        facture.setReparation(reparation);

        assertEquals(1L, facture.getId());
        assertNotNull(facture.getDate());
        assertEquals(250.00, facture.getMontantTotal());
        assertEquals(reparation, facture.getReparation());
    }
}
