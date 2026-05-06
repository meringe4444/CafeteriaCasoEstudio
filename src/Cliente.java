public class Cliente {
    private String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    public Pedido hacerPedido() {
        System.out.println("Cliente " + nombre + ": quiero realizar un pedido.");
        return new Pedido();
    }

    public String getNombre() {
        return nombre;
    }
}
