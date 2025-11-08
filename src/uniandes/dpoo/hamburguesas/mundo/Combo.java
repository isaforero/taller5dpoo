package uniandes.dpoo.hamburguesas.mundo;

import java.util.ArrayList;

public class Combo implements Producto {

    private final String nombre;
    private final double descuento;
    private final ArrayList<Producto> items;

    public Combo(String nombre, double descuento) {
        this.nombre = nombre;
        this.descuento = descuento;
        this.items = new ArrayList<>();
    }

    public Combo(String nombre, double descuento, ArrayList<ProductoMenu> itemsCombo) {
        this.nombre = nombre;
        this.descuento = descuento;
        this.items = new ArrayList<>();
        if (itemsCombo != null) {
            this.items.addAll(itemsCombo);
        }
    }

    public void agregarItemACombo(Producto item) {
        if (item != null) items.add(item);
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public int getPrecio() {
        int suma = 0;
        for (Producto p : items) suma += p.getPrecio();
        return (int) Math.round(suma * (1 - descuento));
    }

    @Override
    public String generarTextoFactura() {
        StringBuilder sb = new StringBuilder();
        sb.append(nombre).append(" - ").append(getPrecio()).append("\n");
        for (Producto p : items) {
            sb.append("  * ").append(p.getNombre()).append("\n");
        }
        return sb.toString();
    }
}
