package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;

import uniandes.dpoo.hamburguesas.mundo.*;
import uniandes.dpoo.hamburguesas.excepciones.*;

public class RestauranteTest {

    @TempDir Path temp;

    private File escribir(String nombre, String contenido) throws Exception {
        File f = temp.resolve(nombre).toFile();
        Files.writeString(f.toPath(), contenido);
        return f;
    }

    @Test
    void testCargaOKEMenuBasicoYCombos() throws Exception {
        File ing = escribir("ingredientes.txt", "queso;2500\ntomate;1000\n");
        File men = escribir("menu.txt", "corral;14000\npapas medianas;8000\ngaseosa;5000\n");
        File cmb = escribir("combos.txt", "combo corral;10%;corral;papas medianas;gaseosa\n");

        Restaurante r = new Restaurante();
        r.cargarInformacionRestaurante(ing, men, cmb);

        assertTrue(r.getMenuBase().stream().anyMatch(p -> p.getNombre().equals("corral")));
        assertTrue(r.getMenuCombos().stream().anyMatch(c -> c.getNombre().equals("combo corral")));
    }

    @Test
    void testIngredientesRepetidos() throws Exception {
        File ing = escribir("ingredientes.txt", "tomate;1000\ntomate;1200\n");
        File men = escribir("menu.txt", "corral;14000\n");
        File cmb = escribir("combos.txt", "");
        Restaurante r = new Restaurante();
        assertThrows(IngredienteRepetidoException.class, () -> r.cargarInformacionRestaurante(ing, men, cmb));
    }

    @Test
    void testProductosRepetidosYProductoFaltante() throws Exception {
        File ing = escribir("ingredientes.txt", "");
        File men = escribir("menu.txt", "corral;14000\ncorral;15000\n");
        File cmb = escribir("combos.txt", "");
        Restaurante r = new Restaurante();
        assertThrows(ProductoRepetidoException.class, () -> r.cargarInformacionRestaurante(ing, men, cmb));

        File men2 = escribir("menu2.txt", "corral;14000\n");
        File cmb2 = escribir("combos2.txt", "combo x;10%;corral;papas medianas\n");
        Restaurante r2 = new Restaurante();
        assertThrows(ProductoFaltanteException.class, () -> r2.cargarInformacionRestaurante(ing, men2, cmb2));
    }

    @Test
    void testFlujoPedidoCompletoYGestionDeEstados() throws Exception {
        File ing = escribir("ingredientes.txt", "");
        File men = escribir("menu.txt", "corral;14000\n");
        File cmb = escribir("combos.txt", "");
        Restaurante r = new Restaurante();
        r.cargarInformacionRestaurante(ing, men, cmb);

        r.iniciarPedido("Luis", "Calle 1");
        assertThrows(YaHayUnPedidoEnCursoException.class, () -> r.iniciarPedido("Ana", "Calle 2"));

        ProductoMenu p = r.getMenuBase().stream().filter(x -> x.getNombre().equals("corral")).findFirst().get();
        r.getPedidoEnCurso().agregarProducto(p);

        new File("./facturas/").mkdirs();

        r.cerrarYGuardarPedido();
        assertThrows(NoHayPedidoEnCursoException.class, () -> r.cerrarYGuardarPedido());
    }
}
