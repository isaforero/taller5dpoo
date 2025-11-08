package uniandes.dpoo.hamburguesas.mundo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class Pedido {

    private static int contadorId = 1;

    private final int idPedido;
    private final String nombreCliente;
    private final String direccionCliente;
    private final ArrayList<Producto> items;

    public Pedido(String nombreCliente, String direccionCliente) {
        this.idPedido = contadorId++;
        this.nombreCliente = nombreCliente;
        this.direccionCliente = direccionCliente;
        this.items = new ArrayList<>();
    }

    public int getIdPedido() {
        return idPedido;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public String getDireccionCliente() {
        return direccionCliente;
    }

    public void agregarProducto(Producto nuevoItem) {
        if (nuevoItem != null) items.add(nuevoItem);
    }

    public int getPrecioNetoPedido() {
        int neto = 0;
        for (Producto p : items) neto += p.getPrecio();
        return neto;
    }

    public int getPrecioIVAPedido() {
        return (int) Math.round(getPrecioNetoPedido() * 0.19);
    }

    public int getPrecioTotalPedido() {
        return getPrecioNetoPedido() + getPrecioIVAPedido();
    }

    public String generarTextoFactura() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pedido #").append(idPedido).append("\n");
        sb.append("Cliente: ").append(nombreCliente).append("\n");
        sb.append("Direccion: ").append(direccionCliente).append("\n");
        sb.append("\nItems:\n");
        for (Producto p : items) {
            sb.append(p.generarTextoFactura());
        }
        sb.append("\nNeto: ").append(getPrecioNetoPedido()).append("\n");
        sb.append("IVA (19%): ").append(getPrecioIVAPedido()).append("\n");
        sb.append("Total: ").append(getPrecioTotalPedido()).append("\n");
        return sb.toString();
    }

    public void guardarFactura(File archivo) throws FileNotFoundException {
        try (PrintWriter pw = new PrintWriter(archivo)) {
            pw.print(generarTextoFactura());
        }
    }
}

