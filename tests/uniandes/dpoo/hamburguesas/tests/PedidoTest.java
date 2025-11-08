package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import java.io.File;
import java.io.FileNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;

import uniandes.dpoo.hamburguesas.mundo.*;

public class PedidoTest {

    @TempDir Path temp;

    @Test
    void testTotalesConMixtosYFactura() throws Exception {
        Pedido pedido = new Pedido("Ana", "Cra 1 #2-3");

        ProductoMenu corral = new ProductoMenu("corral", 14000);
        pedido.agregarProducto(corral);

        ProductoMenu base = new ProductoMenu("especial", 24000);
        ProductoAjustado pa = new ProductoAjustado(base);
        pa.agregarIngrediente(new Ingrediente("queso", 2500));
        pedido.agregarProducto(pa);

        ProductoMenu papas = new ProductoMenu("papas medianas", 8000);
        ProductoMenu gaseosa = new ProductoMenu("gaseosa", 5000);
        Combo combo = new Combo("combo especial", 0.095);
        combo.agregarItemACombo(base);
        combo.agregarItemACombo(papas);
        combo.agregarItemACombo(gaseosa);
        pedido.agregarProducto(combo);

        int neto = corral.getPrecio() + pa.getPrecio() + combo.getPrecio();
        assertEquals(neto, pedido.getPrecioNetoPedido());
        int iva = (int) Math.round(neto * 0.19);
        assertEquals(iva, pedido.getPrecioIVAPedido());
        assertEquals(neto + iva, pedido.getPrecioTotalPedido());

        String factura = pedido.generarTextoFactura();
        assertTrue(factura.contains("Ana"));
        assertTrue(factura.contains("Cra 1"));
        assertTrue(factura.contains(String.valueOf(neto)));
        assertTrue(factura.contains(String.valueOf(iva)));
        assertTrue(factura.contains(String.valueOf(neto + iva)));

        File archivo = temp.resolve("factura_test.txt").toFile();
        pedido.guardarFactura(archivo);
        assertTrue(archivo.exists());
        assertTrue(archivo.length() > 0);
    }

    @Test
    void testGuardarFacturaFallaPorRutaInvalida() {
        Pedido pedido = new Pedido("Ana", "Dir");
        assertThrows(FileNotFoundException.class, () -> {
            File imposible = new File("/no/existe/carpeta/factura.txt");
            pedido.guardarFactura(imposible);
        });
    }
}
