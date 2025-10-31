package pedido.model.state;

import pedido.model.Order;

public class NovoState implements OrderState {

    @Override
    public void pagar(Order order) {
        System.out.println("Pagamento realizado com sucesso!");
        order.setState(new PagoState());
    }

    @Override
    public void enviar(Order order) {
        System.out.println("O pedido ainda nao foi pago. Nao e possivel envia-lo.");
    }

    @Override
    public void entregar(Order order) {
        System.out.println("O pedido ainda nao foi enviado. Nao e possivel entrega-lo.");
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("Pedido cancelado com sucesso.");
        order.setState(new CanceladoState());
    }

    @Override
    public String getNomeEstado() {
        return "Novo";
    }
}
