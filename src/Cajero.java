public class Cajero {
    private String nombre;

    public Cajero(String nombre) {
        this.nombre = nombre;
    }

    public void recibirPedido(Pedido pedido) {
        System.out.println("Cajero " + nombre + ": he recibido el pedido. Estado actual: " + pedido.getEstado());
    }

    public void enviarACocina(Pedido pedido, Cocina cocina) {
        System.out.println("Cajero " + nombre + ": envio el pedido a cocina.");
        cocina.prepararPedido(pedido);
    }

    public void notificarCliente(Cliente cliente) {
        System.out.println("Cajero " + nombre + ": " + cliente.getNombre() + ", su pedido esta listo.");
    }
}


