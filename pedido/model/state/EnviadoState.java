package pedido.model.state;

import pedido.model.Order;

public class EnviadoState implements OrderState {

    @Override
    public void pagar(Order order) {
        System.out.println("O pedido ja foi pago.");
    }

    @Override
    public void enviar(Order order) {
        System.out.println("O pedido ja foi enviado.");
    }

    @Override
    public void entregar(Order order) {
        System.out.println("Entrega confirmada!");
        order.setState(new EntregueState());
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("Nao e possível cancelar um pedido ja enviado.");
    }

    @Override
    public String getNomeEstado() {
        return "Enviado";
    }
}
