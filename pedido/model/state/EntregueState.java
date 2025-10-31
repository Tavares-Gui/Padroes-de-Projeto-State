package pedido.model.state;

import pedido.model.Order;

public class EntregueState implements OrderState {

    @Override
    public void pagar(Order order) {
        System.out.println("O pedido ja foi pago e entregue.");
    }

    @Override
    public void enviar(Order order) {
        System.out.println("O pedido ja foi entregue. Nao e possivel reenvia-lo.");
    }

    @Override
    public void entregar(Order order) {
        System.out.println("O pedido ja foi entregue.");
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("Nao e possivel cancelar um pedido ja entregue.");
    }

    @Override
    public String getNomeEstado() {
        return "Entregue";
    }
}
