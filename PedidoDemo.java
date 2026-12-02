/** Classe de teste com main() demonstrando o funcionamento da facade. */
public class PedidoDemo {
    public static void main(String[] args) {
        Produto produto = new Produto(1, "Notebook");
        LojaFacade loja = new LojaFacade();

        boolean ok = loja.processarPedido(produto);

        System.out.println("Pedido '" + produto.name + "' processado com sucesso? " + ok);
    }
}
