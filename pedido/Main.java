package pedido;

import pedido.model.Order;

public class Main {
    public static void main(String[] args) {
        Order pedido = new Order();

        System.out.println("Estado inicial: " + pedido.getEstadoAtual());
        pedido.enviar();
        pedido.pagar();
        System.out.println("Estado atual: " + pedido.getEstadoAtual());

        pedido.enviar();
        System.out.println("Estado atual: " + pedido.getEstadoAtual());

        pedido.entregar();
        System.out.println("Estado atual: " + pedido.getEstadoAtual());

        pedido.cancelar();
        System.out.println("Estado final: " + pedido.getEstadoAtual());
    }
}
