package ui;

import model.PedidoComida;
import model.PedidoEncomienda;
import model.PedidoExpress;

public class Main {
    public static void main(String[] args) {

        PedidoComida pedidoComida =
                new PedidoComida(1, "Calle Alta");
        PedidoEncomienda pedidoEncomienda =
                new PedidoEncomienda(2, "Calle Media");
        PedidoExpress pedidoExpress =
                new PedidoExpress(3, "Calle Baja");

        // Comida
        pedidoComida.asignarRepartidor();
        pedidoComida.asignarRepartidor("Cristian Castro");

        // Encomienda
        pedidoEncomienda.asignarRepartidor();
        pedidoEncomienda.asignarRepartidor("Jorge Migueles");

        // Express
        pedidoExpress.asignarRepartidor();
        pedidoExpress.asignarRepartidor("Freddy Reyes");
    }
}
