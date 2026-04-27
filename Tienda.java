package GestionDeVentas;

import java.util.ArrayList;
import java.util.List;

public class Tienda {
    private List<Producto> inventario;
    private List<Venta> ventas;
    private List<Cliente> clientes;

    public Tienda() {
        this.inventario = new ArrayList<>();
        this.ventas = new ArrayList<>();
        this.clientes = new ArrayList<>();
    }

    public void addNuevoProducto(Producto producto) {
        inventario.add(producto);
    }

    public void addNuevaVenta(Venta venta) {
        ventas.add(venta);
    }

    public void addCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public void mostrarInventario() {
        System.out.println("Inventario de productos:");
        for (Producto producto : inventario) {
            System.out.println(producto.getNombre() + " - Precio: " + producto.getPrecio());
        }
    }

    public void mostrarVentas() {
        System.out.println("Lista de ventas:");
        for (Venta venta : ventas) {
            venta.mostrarVenta();
            System.out.println("-----------");
        }
    }

    public void mostrarClientes() {
        System.out.println("Lista de clientes:");
        for (Cliente cliente : clientes) {
            System.out.println(cliente.getNombre() + ", Email: " + cliente.getEmail());
        }
    }
}
