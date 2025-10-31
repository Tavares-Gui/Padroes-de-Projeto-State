package pedido.model.state;

import pedido.model.Order;

public class CanceladoState implements OrderState {

    @Override
    public void pagar(Order order) {
        System.out.println("O pedido foi cancelado. Nao e possivel pagar.");
    }

    @Override
    public void enviar(Order order) {
        System.out.println("O pedido foi cancelado. Nao e possivel enviar.");
    }

    @Override
    public void entregar(Order order) {
        System.out.println("O pedido foi cancelado. Nao e possivel entregar.");
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("O pedido ja esta cancelado.");
    }

    @Override
    public String getNomeEstado() {
        return "Cancelado";
    }
}
