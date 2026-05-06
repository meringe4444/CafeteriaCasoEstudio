public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Ethan");
        Cajero cajero = new Cajero("Gabriel");
        Cocina cocina = new Cocina();

        Producto cafe = new Producto("Powerade", 12.50);
        Producto pan = new Producto("Bimbolete", 8.00);
        Producto jugo = new Producto("Jugo Del Valle", 10.00);

        Pedido pedido = cliente.hacerPedido();
        cajero.recibirPedido(pedido);

        pedido.agregarProducto(cafe);
        pedido.agregarProducto(pan);
        pedido.agregarProducto(jugo);

        cajero.enviarACocina(pedido, cocina);
        cajero.notificarCliente(cliente);
    }
}
