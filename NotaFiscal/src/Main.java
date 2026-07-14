class Produto {
    String nome;
    int quantidade;
    double preço;

    Produto(String nome, int quantidade, double preço) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.preço = preço;
    }
}
public class NotaFiscal {
    public static void main(String[] args) {

        Produto p1 = new Produto("Arroz", 1, 553.99);
        Produto p2 = new Produto("Feijão", 2, 1563.98);
        Produto p3 = new Produto("Leite", 3, 129.00);
        Produto p4 = new Produto("Pão", 10, 8.00);

        double total = 0;

        System.out.println("=== Mercado Argentino ===");

        Produto[] produtos = {p1, p2, p3, p4};

        for (Produto p : produtos) {
            double subtotal = p.quantidade * p.preço;

            System.out.println(
                    p.nome + " | Qtd: " + p.quantidade +
                            " | Preço: " + p.preço +
                            " | Subtotal: " + subtotal
            );

            total += subtotal;
        }

        System.out.println("Total: ARS " + total);
        System.out.println("Forma de Pagamento: PIX");
        System.out.println("Obrigado pela preferência");
    }
}