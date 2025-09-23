

// Classe base abstrata
public abstract class Pagamento {

    // Sobrecarga (Overload)
    public void processarPagamento(double valor) {
        System.out.println("Processando pagamento genérico no valor de R$" + valor);
    }

    public void processarPagamento(double valor, String data) {
        System.out.println("Processando pagamento de R$" + valor + " na data " + data);
    }

    // Método abstrato que será sobrescrito
    public abstract void confirmarPagamento(double valor);
}

