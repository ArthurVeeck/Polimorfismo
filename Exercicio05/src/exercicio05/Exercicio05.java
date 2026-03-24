
package exercicio05;


public class Exercicio05 {

    
    public static void main(String[] args) {
        Pagamento p1 = new CartaoCredito(150.0, "22/03/2026", "Compra online",
                "1234-5678-9999", "Pablo Emilho", "12/28");

        Pagamento p2 = new Pix(80.0, "22/03/2026", "Pagamento restaurante",
                "email@pix.com", "Banco do Brasil", "Henrique");

        Pagamento p3 = new Dinheiro(50.0, "22/03/2026", "Compra padaria",
                100.0, 50.0, "Real");

        Pagamento p4 = new Boleto(200.0, "22/03/2026", "Conta de internet",
                "12345678901234567890", "Caixa", "20/03/2026");

        Pagamento p5 = new TransferenciaBancaria(500.0, "22/03/2026", "Pagamento fornecedor",
                "Bradesco", "Itaú", "12345-6");

        p1.processarPagamento();
        p2.processarPagamento();
        p3.processarPagamento();
        p4.processarPagamento();
        p5.processarPagamento();
    }
}
