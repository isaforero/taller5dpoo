package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.*;

public class ProductoAjustadoTest {

    @Test
    void testSinAgregadosNiEliminados() {
        ProductoMenu base = new ProductoMenu("corral", 14000);
        ProductoAjustado pa = new ProductoAjustado(base);

        assertEquals(14000, pa.getPrecio());
        String f = pa.generarTextoFactura();
        assertTrue(f.toLowerCase().contains("corral"));
        assertTrue(f.contains("14000"));
    }

    @Test
    void testConAgregadosYEliminados() {
        ProductoMenu base = new ProductoMenu("corral", 14000);
        ProductoAjustado pa = new ProductoAjustado(base);

        Ingrediente queso = new Ingrediente("queso", 2500);
        Ingrediente tomate = new Ingrediente("tomate", 1000);
        pa.agregarIngrediente(queso);
        pa.agregarIngrediente(queso);
        pa.agregarIngrediente(tomate);

        Ingrediente cebolla = new Ingrediente("cebolla", 1000);
        pa.eliminarIngrediente(cebolla);

        assertEquals(14000 + 2500 + 2500 + 1000, pa.getPrecio());
        String f = pa.generarTextoFactura();
        assertTrue(f.contains("+queso"));
        assertTrue(f.contains("+tomate"));
        assertTrue(f.contains("-cebolla"));
        assertTrue(f.contains(String.valueOf(pa.getPrecio())));
    }
}
