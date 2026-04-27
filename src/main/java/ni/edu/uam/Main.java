package ni.edu.uam;

import ni.edu.uam.servicios.ProductoServicio;

public class Main {
    static void main() {
        ProductoServicio productos = new ProductoServicio();

        productos.agregarProducto("Cafe", 40, 3);
        productos. agregarProducto("Pan con mantequilla y jalea ", 60, 3);

        System.out.println("Factura");
        System.out.println(productos.getProductos());
        System.out.println("Total pagar " + productos.getMonto());
    }
}
