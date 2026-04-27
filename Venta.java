package GestionDeVentas;

import java.util.Date;
import java.util.List;
import java.util.ArrayList;

public class Venta {
    private int id;
    private Date fechaYHora;
    private Cliente cliente;
    private List<LineaDeVenta> lineasDeVenta;
    private double total;

    public Venta(int id, Date fechaYHora) {
        this.id = id;
        this.fechaYHora = fechaYHora;
        this.lineasDeVenta = new ArrayList<>();
        this.total = 0.0;
    }

    public int getId() {
        return id;
    }

    public Date getFechaYHora() {
        return fechaYHora;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<LineaDeVenta> getLineasDeVenta() {
        return lineasDeVenta;
    }

    public double getTotal() {
        return total;
    }

    public void agregarLineaDeVenta(Producto producto, double cantidad) {
        LineaDeVenta linea = new LineaDeVenta(producto, cantidad);
        this.lineasDeVenta.add(linea);
        calcularTotal();
    }

    public void calcularTotal() {
        double suma = 0.0;
        for(LineaDeVenta linea : lineasDeVenta) {
            suma += linea.calcularSubtotal();
        }
        this.total = suma;
    }

    public void mostrarVenta() {
        System.out.println("Venta ID: " + id);
        System.out.println("Fecha y hora: " + fechaYHora);
        System.out.println("Detalles de la venta:");
        for(LineaDeVenta linea : lineasDeVenta) {
            System.out.println("- Producto: " + linea.getProducto().getNombre()
                                + " | Cantidad: " + linea.getCantidad()
                                + " | Precio unitario: " + linea.getProducto().getPrecio()
                                + " | Subtotal: " + linea.calcularSubtotal());
        }
        System.out.println("Total: " + total);
    }
}
