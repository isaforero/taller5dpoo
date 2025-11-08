package uniandes.dpoo.hamburguesas.mundo;

import java.util.ArrayList;

public class ProductoAjustado implements Producto {

    private final ProductoMenu productoBase;
    private final ArrayList<Ingrediente> agregados;
    private final ArrayList<Ingrediente> eliminados;

    public ProductoAjustado(ProductoMenu productoBase) {
        this.productoBase = productoBase;
        this.agregados = new ArrayList<>();
        this.eliminados = new ArrayList<>();
    }

    public void agregarIngrediente(Ingrediente ingrediente) {
        if (ingrediente != null) {
            agregados.add(ingrediente);
        }
    }

    public void eliminarIngrediente(Ingrediente ingrediente) {
        if (ingrediente != null) {
            eliminados.add(ingrediente);
        }
    }

    @Override
    public String getNombre() {
        return productoBase.getNombre();
    }

    @Override
    public int getPrecio() {
        int precio = productoBase.getPrecio();
        for (Ingrediente ing : agregados) {
            precio += ing.getCostoAdicional();
        }
        return precio;
    }

    @Override
    public String generarTextoFactura() {
        StringBuilder sb = new StringBuilder();
        sb.append(getNombre()).append(" - ").append(getPrecio()).append("\n");
        for (Ingrediente ing : agregados) {
            sb.append("+").append(ing.getNombre())
              .append(" ").append(ing.getCostoAdicional()).append("\n");
        }
        for (Ingrediente ing : eliminados) {
            sb.append("-").append(ing.getNombre()).append("\n");
        }
        return sb.toString();
    }
}
