import java.util.ArrayList;

public class Pedido {
    private ArrayList<Producto> productos;
    private String estado;

    public Pedido() {
        this.productos = new ArrayList<>();
        this.estado = "Pendiente";
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
        System.out.println("Pedido: se agrego el producto " + producto.getNombre() + " por C$ " + producto.getPrecio());
    }

    public void cambiarEstado(String estado) {
        this.estado = estado;
        System.out.println("Pedido: el estado cambio a \"" + this.estado + "\".");
    }

    public ArrayList<Producto> getProductos() {
        return new ArrayList<>(productos);
    }

    public String getEstado() {
        return estado;
    }
}
