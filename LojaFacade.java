/**
 * Facade (padrao Facade): ponto de entrada unico e simples para o
 * processamento de pedidos, escondendo a orquestracao dos subsistemas
 * (estoque, pagamento e remessa).
 */
public class LojaFacade {

    /**
     * Simula toda a logica de processamento de um pedido:
     * <ol>
     *   <li>verifica disponibilidade no estoque;</li>
     *   <li>processa o pagamento;</li>
     *   <li>envia o produto (remessa).</li>
     * </ol>
     *
     * @param produto produto pedido
     * @return {@code true} se o pedido foi totalmente processado;
     *         {@code false} se interrompido (sem estoque ou pagamento recusado)
     */
    public boolean processarPedido(Produto produto) {
        // 1) Servico de estoque
        if (!ServicoEstoque.isAvailable(produto)) {
            return false;
        }
        // 2) Servico de pagamento
        if (!ServicoPagamento.makePayment()) {
            return false;
        }
        // 3) Servico de remessa
        ServicoRemessa.shipProduct(produto);
        return true;
    }
}
