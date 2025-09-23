

public class Pix extends Pagamento {

    @Override
    public void confirmarPagamento(double valor) {
        System.out.println("Pagamento de R$" + valor + " realizado via PIX.");
    }
}

