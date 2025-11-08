package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest {

    @Test
    void testGettersYFacturaBasica() {
        ProductoMenu p = new ProductoMenu("papas medianas", 8000);

        assertEquals("papas medianas", p.getNombre());
        assertEquals(8000, p.getPrecio());

        String factura = p.generarTextoFactura();
        assertTrue(factura.toLowerCase().contains("papas medianas"));
        assertTrue(factura.contains("8000"));
    }

    @Test
    void testNombreConEspaciosYPrecioCeroPermitido() {
        ProductoMenu p = new ProductoMenu("agua sin gas", 0);
        assertEquals(0, p.getPrecio());
        assertTrue(p.generarTextoFactura().toLowerCase().contains("agua sin gas"));
    }
}
