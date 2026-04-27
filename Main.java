package GestionDeVentas;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        // Instanciar la tienda
        Tienda tienda = new Tienda();

        // Registrar dos productos arbitrarios
        Producto producto1 = new Producto(1, "Camiseta", "Camiseta algodón talla M", 15.99);
        Producto producto2 = new Producto(2, "Pantalón", "Pantalón jeans talla 32", 34.5);

        tienda.addNuevoProducto(producto1);
        tienda.addNuevoProducto(producto2);

        // Registrar un cliente
        Cliente cliente = new Cliente(1, "Juan Pérez", "Calle Falsa 123", 987654321, "juan@email.com");
        tienda.addCliente(cliente);

        // Crear una instancia de fecha/hora usando abstracción (sin importar Date explícitamente aquí)
        Date fechaHora1 = new Date(); // Fecha y hora actual
        Date fechaHora2 = new Date(fechaHora1.getTime() + 60 * 60 * 1000); // 1 hora después
   
        // Registrar la primera venta con cliente
        Venta venta1 = new Venta(1, fechaHora1);
        venta1.agregarLineaDeVenta(producto1, 2); // 2 camisetas
        venta1.agregarLineaDeVenta(producto2, 1); // 1 pantalón
        venta1.calcularTotal();
        venta1.setCliente(cliente); // Suponiendo que la venta permite setear cliente después
        tienda.addNuevaVenta(venta1);

        // Registrar la segunda venta sin cliente
        Venta venta2 = new Venta(2, fechaHora2);
        venta2.agregarLineaDeVenta(producto2, 3); // 3 pantalones
        venta2.calcularTotal();
        tienda.addNuevaVenta(venta2);

        // Mostrar ventas al final
        tienda.mostrarVentas();
    }

}
