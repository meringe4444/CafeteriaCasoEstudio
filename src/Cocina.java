public class Cocina {
    public Cocina() {
    }

    public void prepararPedido(Pedido pedido) {
        System.out.println("Cocina: iniciando la preparacion del pedido.");
        pedido.cambiarEstado("En preparación");
        System.out.println("Cocina: Pedido preparado");
        pedido.cambiarEstado("Listo");

    }
}
