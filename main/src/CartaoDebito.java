

public class CartaoDebito extends Pagamento {

    @Override
    public void confirmarPagamento(double valor) {
        System.out.println("Pagamento de R$" + valor + " realizado no cartão de DÉBITO.");
    }
}

