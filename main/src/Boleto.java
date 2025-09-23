

public class Boleto extends Pagamento {

    @Override
    public void confirmarPagamento(double valor) {
        System.out.println("Pagamento de R$" + valor + " realizado via BOLETO.");
    }
}

