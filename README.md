# Q4 - Logistica: padrao Facade

Processamento de pedidos de um e-commerce. Ao fazer um pedido, tres servicos
completam o processo:

- `ServicoEstoque.isAvailable(Produto)` -> verifica disponibilidade no estoque;
- `ServicoPagamento.makePayment()` -> conecta-se a servico externo de pagamento;
- `ServicoRemessa.shipProduct(Produto)` -> conecta-se a servico web de logistica.

## Solucao

Padrao **Facade**: `LojaFacade` oferece um ponto de entrada unico
`processarPedido(Produto)`, orquestrando os tres subsistemas na ordem
**estoque -> pagamento -> remessa** e escondendo a complexidade do cliente.
Retorna `false` se interrompido (sem estoque / pagamento recusado).

`Produto`, `ServicoEstoque`, `ServicoPagamento`, `ServicoRemessa` sao usados
exatamente como na questao. Artefatos minimos.

## Arquivos

- `Produto.java`
- `ServicoEstoque.java`, `ServicoPagamento.java`, `ServicoRemessa.java`
- `LojaFacade.java`
- `PedidoDemo.java`: classe de teste com `main()`.

## Como compilar e executar

```sh
mkdir -p out
javac -d out Produto.java ServicoEstoque.java ServicoPagamento.java ServicoRemessa.java LojaFacade.java PedidoDemo.java
java -cp out PedidoDemo
```

Saida esperada:

```
Pedido 'Notebook' processado com sucesso? true
```

## Uso de IA

Ver `AI_USAGE.md` e o historico de commits.
