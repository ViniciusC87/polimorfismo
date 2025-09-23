


public class Main {
    public static void main(String[] args) {

        // Polimorfismo: referência da superclasse para objetos das subclasses
        Pagamento p1 = new CartaoCredito();
        Pagamento p2 = new CartaoDebito();
        Pagamento p3 = new Boleto();
        Pagamento p4 = new Pix();

        // Testando sobrecarga (overload)
        p1.processarPagamento(200.0);
        p2.processarPagamento(150.0, "22/09/2025");

        // Testando sobreposição (override)
        p1.confirmarPagamento(200.0);
        p2.confirmarPagamento(150.0);
        p3.confirmarPagamento(300.0);
        p4.confirmarPagamento(50.0);
    }
}
