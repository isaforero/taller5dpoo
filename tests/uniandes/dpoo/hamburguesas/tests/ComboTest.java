package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.*;

public class ComboTest {

    @Test
    void testPrecioConDescuentoDecimal() {
        ProductoMenu corral = new ProductoMenu("corral", 14000);
        ProductoMenu papas = new ProductoMenu("papas medianas", 8000);
        ProductoMenu gaseosa = new ProductoMenu("gaseosa", 5000);

        Combo combo = new Combo("combo especial", 0.095);
        combo.agregarItemACombo(corral);
        combo.agregarItemACombo(papas);
        combo.agregarItemACombo(gaseosa);

        int suma = 14000 + 8000 + 5000;
        int esperado = (int) Math.round(suma * (1 - 0.095));
        assertEquals(esperado, combo.getPrecio());

        String f = combo.generarTextoFactura();
        assertTrue(f.toLowerCase().contains("combo especial"));
    }

    @Test
    void testDescuentoCero() {
        ProductoMenu p = new ProductoMenu("corral", 14000);
        Combo c = new Combo("combo 0", 0.0);
        c.agregarItemACombo(p);
        assertEquals(14000, c.getPrecio());
    }
}
